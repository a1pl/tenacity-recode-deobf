package net.minecraft.block;

import dev.tenacity.module.impl.render.XRay;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public abstract class BlockLeaves extends BlockLeavesBase {
    public static final PropertyBool DECAYABLE = PropertyBool.create("decayable");
    public static final PropertyBool CHECK_DECAY = PropertyBool.create("check_decay");
    int[] surroundings;
    protected int iconIndex;
    protected boolean isTransparent;

    public BlockLeaves() {
        super(Material.leaves, false);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setHardness(0.2F);
        this.setLightOpacity(1);
        this.setStepSound(soundTypeGrass);
    }

    @Override
    public int getBlockColor() {
        return ColorizerFoliage.getFoliageColor(0.5, 1.0);
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        return ColorizerFoliage.getFoliageColorBasic();
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return BiomeColorHelper.getFoliageColorAtPos(par0, par1);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        byte var4 = 1;
        int var5 = var4 + 1;
        int var6 = par1.getX();
        int var7 = par1.getY();
        int var8 = par1.getZ();
        if (par0.isAreaLoaded(
            new BlockPos(var6 - var5, var7 - var5, var8 - var5), new BlockPos(var6 + var5, var7 + var5, var8 + var5)
        )) {
            for (int var9 = -var4; var9 <= var4; var9++) {
                for (int var10 = -var4; var10 <= var4; var10++) {
                    for (int var11 = -var4; var11 <= var4; var11++) {
                        BlockPos var12 = par1.add(var9, var10, var11);
                        IBlockState var13 = par0.getBlockState(var12);
                        if (var13.getBlock().getMaterial() == Material.leaves && !var13.getValue(CHECK_DECAY)) {
                            par0.setBlockState(var12, var13.withProperty(CHECK_DECAY, true), 4);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && par2.getValue(CHECK_DECAY) && par2.getValue(DECAYABLE)) {
            byte var5 = 4;
            int var6 = var5 + 1;
            int var7 = par1.getX();
            int var8 = par1.getY();
            int var9 = par1.getZ();
            byte var10 = 32;
            int var11 = var10 * var10;
            int var12 = var10 / 2;
            if (this.surroundings == null) {
                this.surroundings = new int[var10 * var10 * var10];
            }

            if (par0.isAreaLoaded(
                new BlockPos(var7 - var6, var8 - var6, var9 - var6),
                new BlockPos(var7 + var6, var8 + var6, var9 + var6)
            )) {
                BlockPos.MutableBlockPos var13 = new BlockPos.MutableBlockPos();

                for (int var14 = -var5; var14 <= var5; var14++) {
                    for (int var15 = -var5; var15 <= var5; var15++) {
                        for (int var16 = -var5; var16 <= var5; var16++) {
                            Block var17 = par0.getBlockState(var13.set(var7 + var14, var8 + var15, var9 + var16))
                                .getBlock();
                            if (var17 != Blocks.log && var17 != Blocks.log2) {
                                if (var17.getMaterial() == Material.leaves) {
                                    this.surroundings[(var14 + var12) * var11 + (var15 + var12) * var10 + var16 + var12] = -2;
                                } else {
                                    this.surroundings[(var14 + var12) * var11 + (var15 + var12) * var10 + var16 + var12] = -1;
                                }
                            } else {
                                this.surroundings[(var14 + var12) * var11 + (var15 + var12) * var10 + var16 + var12] = 0;
                            }
                        }
                    }
                }

                for (int var19 = 1; var19 <= 4; var19++) {
                    for (int var20 = -var5; var20 <= var5; var20++) {
                        for (int var21 = -var5; var21 <= var5; var21++) {
                            for (int var22 = -var5; var22 <= var5; var22++) {
                                if (this.surroundings[(var20 + var12) * var11 + (var21 + var12) * var10 + var22 + var12]
                                    == var19 - 1) {
                                    if (this.surroundings[(var20 + var12 - 1) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12]
                                        == -2) {
                                        this.surroundings[(var20 + var12 - 1) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12] = var19;
                                    }

                                    if (this.surroundings[(var20 + var12 + 1) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12]
                                        == -2) {
                                        this.surroundings[(var20 + var12 + 1) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12] = var19;
                                    }

                                    if (this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12 - 1) * var10
                                            + var22
                                            + var12]
                                        == -2) {
                                        this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12 - 1) * var10
                                            + var22
                                            + var12] = var19;
                                    }

                                    if (this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12 + 1) * var10
                                            + var22
                                            + var12]
                                        == -2) {
                                        this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12 + 1) * var10
                                            + var22
                                            + var12] = var19;
                                    }

                                    if (this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12) * var10
                                            + (var22 + var12 - 1)]
                                        == -2) {
                                        this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12) * var10
                                            + (var22 + var12 - 1)] = var19;
                                    }

                                    if (this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12
                                            + 1]
                                        == -2) {
                                        this.surroundings[(var20 + var12) * var11
                                            + (var21 + var12) * var10
                                            + var22
                                            + var12
                                            + 1] = var19;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            int var18 = this.surroundings[var12 * var11 + var12 * var10 + var12];
            if (var18 >= 0) {
                par0.setBlockState(par1, par2.withProperty(CHECK_DECAY, false), 4);
            } else {
                this.destroy(par0, par1);
            }
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par0.isRainingAt(par1.up())
            && !World.doesBlockHaveSolidTopSurface(par0, par1.down())
            && par3.nextInt(15) == 1) {
            double var5 = par1.getX() + par3.nextFloat();
            double var7 = par1.getY() - 0.05;
            double var9 = par1.getZ() + par3.nextFloat();
            par0.spawnParticle(EnumParticleTypes.DRIP_WATER, var5, var7, var9, 0.0, 0.0, 0.0);
        }
    }

    private void destroy(World par0, BlockPos par1) {
        this.dropBlockAsItem(par0, par1, par0.getBlockState(par1), 0);
        par0.setBlockToAir(par1);
    }

    @Override
    public int quantityDropped(Random par0) {
        return par0.nextInt(20) == 0 ? 1 : 0;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.sapling);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote) {
            int var6 = this.getSaplingDropChance(par2);
            if (par4 > 0) {
                var6 -= 2 << par4;
                if (var6 < 10) {
                    var6 = 10;
                }
            }

            if (par0.rand.nextInt(var6) == 0) {
                Item var7 = this.getItemDropped(par2, par0.rand, par4);
                spawnAsEntity(par0, par1, new ItemStack(var7, 1, this.damageDropped(par2)));
            }

            var6 = 200;
            if (par4 > 0) {
                var6 -= 10 << par4;
                if (var6 < 40) {
                    var6 = 40;
                }
            }

            this.dropApple(par0, par1, par2, var6);
        }
    }

    protected void dropApple(World par0, BlockPos par1, IBlockState par2, int par3) {
    }

    protected int getSaplingDropChance(IBlockState par0) {
        return 20;
    }

    @Override
    public boolean isOpaqueCube() {
        return !this.fancyGraphics;
    }

    public void setGraphicsLevel(boolean par0) {
        this.isTransparent = par0;
        this.fancyGraphics = par0;
        this.iconIndex = par0 ? 0 : 1;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return XRay.enabled
            ? EnumWorldBlockLayer.TRANSLUCENT
            : (this.isTransparent ? EnumWorldBlockLayer.CUTOUT_MIPPED : EnumWorldBlockLayer.SOLID);
    }

    @Override
    public boolean isVisuallyOpaque() {
        return false;
    }

    public abstract BlockPlanks.EnumType getWoodType(int par0);
}
