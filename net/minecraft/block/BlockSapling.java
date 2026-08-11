package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenCanopyTree;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenMegaJungle;
import net.minecraft.world.gen.feature.WorldGenMegaPineTree;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenTrees;

public class BlockSapling extends BlockBush implements IGrowable {
    public static final PropertyEnum<BlockPlanks.EnumType> TYPE = PropertyEnum.create(
        "type", BlockPlanks.EnumType.class
    );
    public static final PropertyInteger STAGE = PropertyInteger.create("stage", 0, 1);

    protected BlockSapling() {
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(TYPE, BlockPlanks.EnumType.OAK).withProperty(STAGE, 0)
        );
        float var1 = 0.4F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var1 * 2.0F, 0.5F + var1);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal(
            this.getUnlocalizedName() + "." + BlockPlanks.EnumType.OAK.getUnlocalizedName() + ".name"
        );
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            super.updateTick(par0, par1, par2, par3);
            if (par0.getLightFromNeighbors(par1.up()) >= 9 && par3.nextInt(7) == 0) {
                this.grow(par0, par1, par2, par3);
            }
        }
    }

    public void grow(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par2.getValue(STAGE) == 0) {
            par0.setBlockState(par1, par2.cycleProperty(STAGE), 4);
        } else {
            this.generateTree(par0, par1, par2, par3);
        }
    }

    public void generateTree(World par0, BlockPos par1, IBlockState par2, Random par3) {
        WorldGenAbstractTree var5 = par3.nextInt(10) == 0 ? new WorldGenBigTree(true) : new WorldGenTrees(true);
        int var6 = 0;
        int var7 = 0;
        boolean var8 = false;
        switch ((BlockPlanks.EnumType)par2.getValue(TYPE)) {
            case SPRUCE:
                label68:
                for (var6 = 0; var6 >= -1; var6--) {
                    for (var7 = 0; var7 >= -1; var7--) {
                        if (this.func_181624_a(par0, par1, var6, var7, BlockPlanks.EnumType.SPRUCE)) {
                            var5 = new WorldGenMegaPineTree(false, par3.nextBoolean());
                            var8 = true;
                            break label68;
                        }
                    }
                }

                if (!var8) {
                    var7 = 0;
                    var6 = 0;
                    var5 = new WorldGenTaiga2(true);
                }
                break;
            case BIRCH:
                var5 = new WorldGenForest(true, false);
                break;
            case JUNGLE:
                IBlockState var9 = Blocks.log
                    .getDefaultState()
                    .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.JUNGLE);
                IBlockState var10 = Blocks.leaves
                    .getDefaultState()
                    .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.JUNGLE)
                    .withProperty(BlockLeaves.CHECK_DECAY, false);

                label82:
                for (var6 = 0; var6 >= -1; var6--) {
                    for (var7 = 0; var7 >= -1; var7--) {
                        if (this.func_181624_a(par0, par1, var6, var7, BlockPlanks.EnumType.JUNGLE)) {
                            var5 = new WorldGenMegaJungle(true, 10, 20, var9, var10);
                            var8 = true;
                            break label82;
                        }
                    }
                }

                if (!var8) {
                    var7 = 0;
                    var6 = 0;
                    var5 = new WorldGenTrees(true, 4 + par3.nextInt(7), var9, var10, false);
                }
                break;
            case ACACIA:
                var5 = new WorldGenSavannaTree(true);
                break;
            case DARK_OAK:
                label96:
                for (var6 = 0; var6 >= -1; var6--) {
                    for (var7 = 0; var7 >= -1; var7--) {
                        if (this.func_181624_a(par0, par1, var6, var7, BlockPlanks.EnumType.DARK_OAK)) {
                            var5 = new WorldGenCanopyTree(true);
                            var8 = true;
                            break label96;
                        }
                    }
                }

                if (!var8) {
                    return;
                }
            case OAK:
        }

        IBlockState var11 = Blocks.air.getDefaultState();
        if (var8) {
            par0.setBlockState(par1.add(var6, 0, var7), var11, 4);
            par0.setBlockState(par1.add(var6 + 1, 0, var7), var11, 4);
            par0.setBlockState(par1.add(var6, 0, var7 + 1), var11, 4);
            par0.setBlockState(par1.add(var6 + 1, 0, var7 + 1), var11, 4);
        } else {
            par0.setBlockState(par1, var11, 4);
        }

        if (!var5.generate(par0, par3, par1.add(var6, 0, var7))) {
            if (var8) {
                par0.setBlockState(par1.add(var6, 0, var7), par2, 4);
                par0.setBlockState(par1.add(var6 + 1, 0, var7), par2, 4);
                par0.setBlockState(par1.add(var6, 0, var7 + 1), par2, 4);
                par0.setBlockState(par1.add(var6 + 1, 0, var7 + 1), par2, 4);
            } else {
                par0.setBlockState(par1, par2, 4);
            }
        }
    }

    private boolean func_181624_a(World par0, BlockPos par1, int par2, int par3, BlockPlanks.EnumType par4) {
        return this.isTypeAt(par0, par1.add(par2, 0, par3), par4)
            && this.isTypeAt(par0, par1.add(par2 + 1, 0, par3), par4)
            && this.isTypeAt(par0, par1.add(par2, 0, par3 + 1), par4)
            && this.isTypeAt(par0, par1.add(par2 + 1, 0, par3 + 1), par4);
    }

    public boolean isTypeAt(World par0, BlockPos par1, BlockPlanks.EnumType par2) {
        IBlockState var4 = par0.getBlockState(par1);
        return var4.getBlock() == this && var4.getValue(TYPE) == par2;
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(TYPE).getMetadata();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockPlanks.EnumType var7 : BlockPlanks.EnumType.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMetadata()));
        }
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return true;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return par0.rand.nextFloat() < 0.45;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        this.grow(par0, par2, par3, par1);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(TYPE, BlockPlanks.EnumType.byMetadata(par0 & 7))
            .withProperty(STAGE, (par0 & 8) >> 3);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(TYPE).getMetadata();
        return var2 | par0.getValue(STAGE) << 3;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, TYPE, STAGE);
    }
}
