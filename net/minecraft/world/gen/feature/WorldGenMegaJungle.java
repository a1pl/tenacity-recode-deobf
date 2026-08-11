package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaJungle extends WorldGenHugeTrees {
    public WorldGenMegaJungle(boolean par0, int par1, int par2, IBlockState par3, IBlockState par4) {
        super(par0, par1, par2, par3, par4);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = this.func_150533_a(par1);
        if (!this.func_175929_a(par0, par1, par2, var4)) {
            return false;
        }

        this.func_175930_c(par0, par2.up(var4), 2);

        for (int var5 = par2.getY() + var4 - 2 - par1.nextInt(4);
            var5 > par2.getY() + var4 / 2;
            var5 -= 2 + par1.nextInt(4)
        ) {
            float var6 = par1.nextFloat() * (float) Math.PI * 2.0F;
            int var7 = par2.getX() + (int)(0.5F + MathHelper.cos(var6) * 4.0F);
            int var8 = par2.getZ() + (int)(0.5F + MathHelper.sin(var6) * 4.0F);

            for (int var9 = 0; var9 < 5; var9++) {
                var7 = par2.getX() + (int)(1.5F + MathHelper.cos(var6) * var9);
                var8 = par2.getZ() + (int)(1.5F + MathHelper.sin(var6) * var9);
                this.setBlockAndNotifyAdequately(par0, new BlockPos(var7, var5 - 3 + var9 / 2, var8), this.woodMetadata);
            }

            int var17 = 1 + par1.nextInt(2);
            int var10 = var5;

            for (int var11 = var5 - var17; var11 <= var10; var11++) {
                int var12 = var11 - var10;
                this.func_175928_b(par0, new BlockPos(var7, var11, var8), 1 - var12);
            }
        }

        for (int var13 = 0; var13 < var4; var13++) {
            BlockPos var14 = par2.up(var13);
            if (this.func_150523_a(par0.getBlockState(var14).getBlock())) {
                this.setBlockAndNotifyAdequately(par0, var14, this.woodMetadata);
                if (var13 > 0) {
                    this.func_181632_a(par0, par1, var14.west(), BlockVine.EAST);
                    this.func_181632_a(par0, par1, var14.north(), BlockVine.SOUTH);
                }
            }

            if (var13 < var4 - 1) {
                BlockPos var15 = var14.east();
                if (this.func_150523_a(par0.getBlockState(var15).getBlock())) {
                    this.setBlockAndNotifyAdequately(par0, var15, this.woodMetadata);
                    if (var13 > 0) {
                        this.func_181632_a(par0, par1, var15.east(), BlockVine.WEST);
                        this.func_181632_a(par0, par1, var15.north(), BlockVine.SOUTH);
                    }
                }

                BlockPos var16 = var14.south().east();
                if (this.func_150523_a(par0.getBlockState(var16).getBlock())) {
                    this.setBlockAndNotifyAdequately(par0, var16, this.woodMetadata);
                    if (var13 > 0) {
                        this.func_181632_a(par0, par1, var16.east(), BlockVine.WEST);
                        this.func_181632_a(par0, par1, var16.south(), BlockVine.NORTH);
                    }
                }

                BlockPos var18 = var14.south();
                if (this.func_150523_a(par0.getBlockState(var18).getBlock())) {
                    this.setBlockAndNotifyAdequately(par0, var18, this.woodMetadata);
                    if (var13 > 0) {
                        this.func_181632_a(par0, par1, var18.west(), BlockVine.EAST);
                        this.func_181632_a(par0, par1, var18.south(), BlockVine.NORTH);
                    }
                }
            }
        }

        return true;
    }

    private void func_181632_a(World par0, Random par1, BlockPos par2, PropertyBool par3) {
        if (par1.nextInt(3) > 0 && par0.isAirBlock(par2)) {
            this.setBlockAndNotifyAdequately(par0, par2, Blocks.vine.getDefaultState().withProperty(par3, true));
        }
    }

    private void func_175930_c(World par0, BlockPos par1, int par2) {
        byte var4 = 2;

        for (int var5 = -var4; var5 <= 0; var5++) {
            this.func_175925_a(par0, par1.up(var5), par2 + 1 - var5);
        }
    }
}
