package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;

public class MapGenRavine extends MapGenBase {
    private float[] field_75046_d = new float[1024];

    protected void func_180707_a(
        long par0,
        int par1,
        int par2,
        ChunkPrimer par3,
        double par4,
        double par5,
        double par6,
        float par7,
        float par8,
        float par9,
        int par10,
        int par11,
        double par12
    ) {
        Random var19 = new Random(par0);
        double var20 = par2 * 16 + 8;
        double var22 = par3 * 16 + 8;
        float var24 = 0.0F;
        float var25 = 0.0F;
        if (par11 <= 0) {
            int var26 = this.range * 16 - 16;
            par11 = var26 - var19.nextInt(var26 / 4);
        }

        boolean var64 = false;
        if (par10 == -1) {
            par10 = par11 / 2;
            var64 = true;
        }

        float var27 = 1.0F;

        for (int var28 = 0; var28 < 256; var28++) {
            if (var28 == 0 || var19.nextInt(3) == 0) {
                var27 = 1.0F + var19.nextFloat() * var19.nextFloat() * 1.0F;
            }

            this.field_75046_d[var28] = var27 * var27;
        }

        for (; par10 < par11; par10++) {
            double var65 = 1.5 + MathHelper.sin(par10 * (float) Math.PI / par11) * par11 * 1.0F;
            double var30 = var65 * par12;
            var65 *= var19.nextFloat() * 0.25 + 0.75;
            var30 *= var19.nextFloat() * 0.25 + 0.75;
            float var32 = MathHelper.cos(par9);
            float var33 = MathHelper.sin(par9);
            par5 += MathHelper.cos((float)par12) * var32;
            par7 += var33;
            par9 += MathHelper.sin((float)par12) * var32;
            par9 *= 0.7F;
            par9 += var25 * 0.05F;
            par12 += var24 * 0.05F;
            var25 *= 0.8F;
            var24 *= 0.5F;
            var25 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 2.0F;
            var24 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 4.0F;
            if (var64 || var19.nextInt(4) != 0) {
                double var34 = par5 - var20;
                double var36 = par9 - var22;
                double var38 = par11 - par10;
                double var40 = par11 + 2.0F + 16.0F;
                if (var34 * var34 + var36 * var36 - var38 * var38 > var40 * var40) {
                    return;
                }

                if (par5 >= var20 - 16.0 - var65 * 2.0
                    && par9 >= var22 - 16.0 - var65 * 2.0
                    && par5 <= var20 + 16.0 + var65 * 2.0
                    && par9 <= var22 + 16.0 + var65 * 2.0) {
                    int var42 = MathHelper.floor_double(par5 - var65) - par2 * 16 - 1;
                    int var43 = MathHelper.floor_double(par5 + var65) - par2 * 16 + 1;
                    int var44 = MathHelper.floor_double(par7 - var30) - 1;
                    int var45 = MathHelper.floor_double(par7 + var30) + 1;
                    int var46 = MathHelper.floor_double(par9 - var65) - par3 * 16 - 1;
                    int var47 = MathHelper.floor_double(par9 + var65) - par3 * 16 + 1;
                    if (var42 < 0) {
                        var42 = 0;
                    }

                    if (var43 > 16) {
                        var43 = 16;
                    }

                    if (var44 < 1) {
                        var44 = 1;
                    }

                    if (var45 > 248) {
                        var45 = 248;
                    }

                    if (var46 < 0) {
                        var46 = 0;
                    }

                    if (var47 > 16) {
                        var47 = 16;
                    }

                    boolean var48 = false;

                    for (int var49 = var42; !var48 && var49 < var43; var49++) {
                        for (int var50 = var46; !var48 && var50 < var47; var50++) {
                            for (int var51 = var45 + 1; !var48 && var51 >= var44 - 1; var51--) {
                                if (var51 >= 0 && var51 < 256) {
                                    IBlockState var52 = par4.getBlockState(var49, var51, var50);
                                    if (var52.getBlock() == Blocks.flowing_water || var52.getBlock() == Blocks.water) {
                                        var48 = true;
                                    }

                                    if (var51 != var44 - 1
                                        && var49 != var42
                                        && var49 != var43 - 1
                                        && var50 != var46
                                        && var50 != var47 - 1) {
                                        var51 = var44;
                                    }
                                }
                            }
                        }
                    }

                    if (!var48) {
                        BlockPos.MutableBlockPos var68 = new BlockPos.MutableBlockPos();

                        for (int var69 = var42; var69 < var43; var69++) {
                            double var70 = (var69 + par2 * 16 + 0.5 - par5) / var65;

                            for (int var53 = var46; var53 < var47; var53++) {
                                double var54 = (var53 + par3 * 16 + 0.5 - par9) / var65;
                                boolean var56 = false;
                                if (var70 * var70 + var54 * var54 < 1.0) {
                                    for (int var57 = var45; var57 > var44; var57--) {
                                        double var58 = (var57 - 1 + 0.5 - par7) / var30;
                                        if ((var70 * var70 + var54 * var54) * this.field_75046_d[var57 - 1]
                                                + var58 * var58 / 6.0
                                            < 1.0) {
                                            IBlockState var60 = par4.getBlockState(var69, var57, var53);
                                            if (var60.getBlock() == Blocks.grass) {
                                                var56 = true;
                                            }

                                            if (var60.getBlock() == Blocks.stone
                                                || var60.getBlock() == Blocks.dirt
                                                || var60.getBlock() == Blocks.grass) {
                                                if (var57 - 1 < 10) {
                                                    par4.setBlockState(
                                                        var69, var57, var53, Blocks.flowing_lava.getDefaultState()
                                                    );
                                                } else {
                                                    par4.setBlockState(
                                                        var69, var57, var53, Blocks.air.getDefaultState()
                                                    );
                                                    if (var56
                                                        && par4.getBlockState(var69, var57 - 1, var53).getBlock()
                                                            == Blocks.dirt) {
                                                        var68.set(var69 + par2 * 16, 0, var53 + par3 * 16);
                                                        par4.setBlockState(
                                                            var69,
                                                            var57 - 1,
                                                            var53,
                                                            this.worldObj.getBiomeGenForCoords(var68).topBlock
                                                        );
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (var64) {
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void recursiveGenerate(World par0, int par1, int par2, int par3, int par4, ChunkPrimer par5) {
        if (this.rand.nextInt(50) == 0) {
            double var7 = par1 * 16 + this.rand.nextInt(16);
            double var9 = this.rand.nextInt(this.rand.nextInt(40) + 8) + 20;
            double var11 = par2 * 16 + this.rand.nextInt(16);
            byte var13 = 1;

            for (int var14 = 0; var14 < var13; var14++) {
                float var15 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
                float var16 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float var17 = (this.rand.nextFloat() * 2.0F + this.rand.nextFloat()) * 2.0F;
                this.func_180707_a(
                    this.rand.nextLong(), par3, par4, par5, var7, var9, var11, var17, var15, var16, 0, 0, 3.0
                );
            }
        }
    }
}
