package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenBigMushroom;

public class BlockMushroom extends BlockBush implements IGrowable {
    protected BlockMushroom() {
        float var1 = 0.2F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var1 * 2.0F, 0.5F + var1);
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par3.nextInt(25) == 0) {
            int var5 = 5;
            byte var6 = 4;

            for (BlockPos var8 : BlockPos.getAllInBoxMutable(par1.add(-4, -1, -4), par1.add(4, 1, 4))) {
                if (par0.getBlockState(var8).getBlock() == this) {
                    if (--var5 <= 0) {
                        return;
                    }
                }
            }

            BlockPos var9 = par1.add(par3.nextInt(3) - 1, par3.nextInt(2) - par3.nextInt(2), par3.nextInt(3) - 1);

            for (int var10 = 0; var10 < 4; var10++) {
                if (par0.isAirBlock(var9) && this.canBlockStay(par0, var9, this.getDefaultState())) {
                    par1 = var9;
                }

                var9 = par1.add(par3.nextInt(3) - 1, par3.nextInt(2) - par3.nextInt(2), par3.nextInt(3) - 1);
            }

            if (par0.isAirBlock(var9) && this.canBlockStay(par0, var9, this.getDefaultState())) {
                par0.setBlockState(var9, this.getDefaultState(), 2);
            }
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) && this.canBlockStay(par0, par1, this.getDefaultState());
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0.isFullBlock();
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        if (par1.getY() >= 0 && par1.getY() < 256) {
            IBlockState var4 = par0.getBlockState(par1.down());
            return var4.getBlock() == Blocks.mycelium
                ? true
                : (
                    var4.getBlock() == Blocks.dirt && var4.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.PODZOL
                        ? true
                        : par0.getLight(par1) < 13 && this.canPlaceBlockOn(var4.getBlock())
                );
        } else {
            return false;
        }
    }

    public boolean generateBigMushroom(World par0, BlockPos par1, IBlockState par2, Random par3) {
        par0.setBlockToAir(par1);
        WorldGenBigMushroom var5 = null;
        if (this == Blocks.brown_mushroom) {
            var5 = new WorldGenBigMushroom(Blocks.brown_mushroom_block);
        } else if (this == Blocks.red_mushroom) {
            var5 = new WorldGenBigMushroom(Blocks.red_mushroom_block);
        }

        if (var5 != null && var5.generate(par0, par3, par1)) {
            return true;
        }

        par0.setBlockState(par1, par2, 3);
        return false;
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return true;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return par1.nextFloat() < 0.4;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        this.generateBigMushroom(par0, par2, par3, par1);
    }
}
