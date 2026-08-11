package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class WorldGenHugeTrees extends WorldGenAbstractTree {
    protected final int baseHeight;
    protected final IBlockState woodMetadata;
    protected final IBlockState leavesMetadata;
    protected int extraRandomHeight;

    public WorldGenHugeTrees(boolean par0, int par1, int par2, IBlockState par3, IBlockState par4) {
        super(par0);
        this.baseHeight = par1;
        this.extraRandomHeight = par2;
        this.woodMetadata = par3;
        this.leavesMetadata = par4;
    }

    protected int func_150533_a(Random par0) {
        int var2 = par0.nextInt(3) + this.baseHeight;
        if (this.extraRandomHeight > 1) {
            var2 += par0.nextInt(this.extraRandomHeight);
        }

        return var2;
    }

    private boolean func_175926_c(World par0, BlockPos par1, int par2) {
        boolean var4 = true;
        if (par1.getY() >= 1 && par1.getY() + par2 + 1 <= 256) {
            for (int var5 = 0; var5 <= 1 + par2; var5++) {
                byte var6 = 2;
                if (var5 == 0) {
                    var6 = 1;
                } else if (var5 >= 1 + par2 - 2) {
                    var6 = 2;
                }

                for (int var7 = -var6; var7 <= var6 && var4; var7++) {
                    for (int var8 = -var6; var8 <= var6 && var4; var8++) {
                        if (par1.getY() + var5 < 0
                            || par1.getY() + var5 >= 256
                            || !this.func_150523_a(par0.getBlockState(par1.add(var7, var5, var8)).getBlock())) {
                            var4 = false;
                        }
                    }
                }
            }

            return var4;
        } else {
            return false;
        }
    }

    private boolean func_175927_a(BlockPos par0, World par1) {
        BlockPos var3 = par0.down();
        Block var4 = par1.getBlockState(var3).getBlock();
        if ((var4 == Blocks.grass || var4 == Blocks.dirt) && par0.getY() >= 2) {
            this.func_175921_a(par1, var3);
            this.func_175921_a(par1, var3.east());
            this.func_175921_a(par1, var3.south());
            this.func_175921_a(par1, var3.south().east());
            return true;
        } else {
            return false;
        }
    }

    protected boolean func_175929_a(World par0, Random par1, BlockPos par2, int par3) {
        return this.func_175926_c(par0, par2, par3) && this.func_175927_a(par2, par0);
    }

    protected void func_175925_a(World par0, BlockPos par1, int par2) {
        int var4 = par2 * par2;

        for (int var5 = -par2; var5 <= par2 + 1; var5++) {
            for (int var6 = -par2; var6 <= par2 + 1; var6++) {
                int var7 = var5 - 1;
                int var8 = var6 - 1;
                if (var5 * var5 + var6 * var6 <= var4
                    || var7 * var7 + var8 * var8 <= var4
                    || var5 * var5 + var8 * var8 <= var4
                    || var7 * var7 + var6 * var6 <= var4) {
                    BlockPos var9 = par1.add(var5, 0, var6);
                    Material var10 = par0.getBlockState(var9).getBlock().getMaterial();
                    if (var10 == Material.air || var10 == Material.leaves) {
                        this.setBlockAndNotifyAdequately(par0, var9, this.leavesMetadata);
                    }
                }
            }
        }
    }

    protected void func_175928_b(World par0, BlockPos par1, int par2) {
        int var4 = par2 * par2;

        for (int var5 = -par2; var5 <= par2; var5++) {
            for (int var6 = -par2; var6 <= par2; var6++) {
                if (var5 * var5 + var6 * var6 <= var4) {
                    BlockPos var7 = par1.add(var5, 0, var6);
                    Material var8 = par0.getBlockState(var7).getBlock().getMaterial();
                    if (var8 == Material.air || var8 == Material.leaves) {
                        this.setBlockAndNotifyAdequately(par0, var7, this.leavesMetadata);
                    }
                }
            }
        }
    }
}
