package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockCrops extends BlockBush implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 7);

    protected BlockCrops() {
        this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0));
        this.setTickRandomly(true);
        float var1 = 0.5F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 0.25F, 0.5F + var1);
        this.setCreativeTab((CreativeTabs)null);
        this.setHardness(0.0F);
        this.setStepSound(soundTypeGrass);
        this.disableStats();
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.farmland;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        super.updateTick(par0, par1, par2, par3);
        if (par0.getLightFromNeighbors(par1.up()) >= 9) {
            int var5 = par2.getValue(AGE);
            if (var5 < 7) {
                float var6 = getGrowthChance(this, par0, par1);
                if (par3.nextInt((int)(25.0F / var6) + 1) == 0) {
                    par0.setBlockState(par1, par2.withProperty(AGE, var5 + 1), 2);
                }
            }
        }
    }

    public void grow(World par0, BlockPos par1, IBlockState par2) {
        int var4 = par2.getValue(AGE) + MathHelper.getRandomIntegerInRange(par0.rand, 2, 5);
        if (var4 > 7) {
            var4 = 7;
        }

        par0.setBlockState(par1, par2.withProperty(AGE, var4), 2);
    }

    protected static float getGrowthChance(Block par0, World par1, BlockPos par2) {
        float var3 = 1.0F;
        BlockPos var4 = par2.down();

        for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
                float var7 = 0.0F;
                IBlockState var8 = par1.getBlockState(var4.add(var5, 0, var6));
                if (var8.getBlock() == Blocks.farmland) {
                    var7 = 1.0F;
                    if (var8.getValue(BlockFarmland.MOISTURE) > 0) {
                        var7 = 3.0F;
                    }
                }

                if (var5 != 0 || var6 != 0) {
                    var7 /= 4.0F;
                }

                var3 += var7;
            }
        }

        BlockPos var12 = par2.north();
        BlockPos var13 = par2.south();
        BlockPos var14 = par2.west();
        BlockPos var15 = par2.east();
        boolean var9 = par0 == par1.getBlockState(var14).getBlock() || par0 == par1.getBlockState(var15).getBlock();
        boolean var10 = par0 == par1.getBlockState(var12).getBlock() || par0 == par1.getBlockState(var13).getBlock();
        if (var9 && var10) {
            var3 /= 2.0F;
        } else {
            boolean var11 = par0 == par1.getBlockState(var14.north()).getBlock()
                || par0 == par1.getBlockState(var15.north()).getBlock()
                || par0 == par1.getBlockState(var15.south()).getBlock()
                || par0 == par1.getBlockState(var14.south()).getBlock();
            if (var11) {
                var3 /= 2.0F;
            }
        }

        return var3;
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        return (par0.getLight(par1) >= 8 || par0.canSeeSky(par1))
            && this.canPlaceBlockOn(par0.getBlockState(par1.down()).getBlock());
    }

    protected Item getSeed() {
        return Items.wheat_seeds;
    }

    protected Item getCrop() {
        return Items.wheat;
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        super.dropBlockAsItemWithChance(par0, par1, par2, par3, 0);
        if (!par0.isRemote) {
            int var6 = par2.getValue(AGE);
            if (var6 >= 7) {
                int var7 = 3 + par4;

                for (int var8 = 0; var8 < var7; var8++) {
                    if (par0.rand.nextInt(15) <= var6) {
                        spawnAsEntity(par0, par1, new ItemStack(this.getSeed(), 1, 0));
                    }
                }
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return par0.getValue(AGE) == 7 ? this.getCrop() : this.getSeed();
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return this.getSeed();
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return par2.getValue(AGE) < 7;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        this.grow(par0, par2, par3);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(AGE, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(AGE);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AGE);
    }
}
