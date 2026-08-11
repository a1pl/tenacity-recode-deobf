package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;

public class MapGenCavesHell extends MapGenBase {
    protected void func_180705_a(long par0, int par1, int par2, ChunkPrimer par3, double par4, double par5, double par6) {
        this.func_180704_a(
            par0,
            par2,
            (int)par3,
            par4,
            par5,
            par5,
            par6,
            1.0F + this.rand.nextFloat() * 6.0F,
            0.0F,
            0.0F,
            -1,
            -1,
            0.5
        );
    }

    protected void func_180704_a(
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
        double var19 = par2 * 16 + 8;
        double var21 = par3 * 16 + 8;
        float var23 = 0.0F;
        float var24 = 0.0F;
        Random var25 = new Random(par0);
        if (par11 <= 0) {
            int var26 = this.range * 16 - 16;
            par11 = var26 - var25.nextInt(var26 / 4);
        }

        boolean var63 = false;
        if (par10 == -1) {
            par10 = par11 / 2;
            var63 = true;
        }

        int var27 = var25.nextInt(par11 / 2) + par11 / 4;
        boolean var28 = var25.nextInt(6) == 0;

        while (par10 < par11) {
            double var29 = 1.5 + MathHelper.sin(par10 * (float) Math.PI / par11) * par11 * 1.0F;
            double var31 = var29 * par12;
            float var33 = MathHelper.cos(par9);
            float var34 = MathHelper.sin(par9);
            par5 += MathHelper.cos((float)par12) * var33;
            par7 += var34;
            par9 += MathHelper.sin((float)par12) * var33;
            if (var28) {
                par9 *= 0.92F;
            } else {
                par9 *= 0.7F;
            }

            par9 += var24 * 0.1F;
            par12 += var23 * 0.1F;
            var24 *= 0.9F;
            var23 *= 0.75F;
            var24 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 2.0F;
            var23 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 4.0F;
            if (!var63 && par10 == var27 && par11 > 1.0F) {
                this.func_180704_a(
                    var25.nextLong(),
                    par2,
                    (int)par3,
                    par4,
                    par5,
                    (double)par7,
                    (double)par9,
                    var25.nextFloat() * 0.5F + 0.5F,
                    (float)(par12 - (float) (Math.PI / 2)),
                    par9 / 3.0F,
                    par10,
                    par11,
                    1.0
                );
                this.func_180704_a(
                    var25.nextLong(),
                    par2,
                    (int)par3,
                    par4,
                    par5,
                    (double)par7,
                    (double)par9,
                    var25.nextFloat() * 0.5F + 0.5F,
                    (float)(par12 + (float) (Math.PI / 2)),
                    par9 / 3.0F,
                    par10,
                    par11,
                    1.0
                );
                return;
            }

            if (var63 || var25.nextInt(4) != 0) {
                double var35 = par5 - var19;
                double var37 = par9 - var21;
                double var39 = par11 - par10;
                double var41 = par11 + 2.0F + 16.0F;
                if (var35 * var35 + var37 * var37 - var39 * var39 > var41 * var41) {
                    return;
                }

                if (par5 >= var19 - 16.0 - var29 * 2.0
                    && par9 >= var21 - 16.0 - var29 * 2.0
                    && par5 <= var19 + 16.0 + var29 * 2.0
                    && par9 <= var21 + 16.0 + var29 * 2.0) {
                    int var43 = MathHelper.floor_double(par5 - var29) - par2 * 16 - 1;
                    int var44 = MathHelper.floor_double(par5 + var29) - par2 * 16 + 1;
                    int var45 = MathHelper.floor_double(par7 - var31) - 1;
                    int var46 = MathHelper.floor_double(par7 + var31) + 1;
                    int var47 = MathHelper.floor_double(par9 - var29) - par3 * 16 - 1;
                    int var48 = MathHelper.floor_double(par9 + var29) - par3 * 16 + 1;
                    if (var43 < 0) {
                        var43 = 0;
                    }

                    if (var44 > 16) {
                        var44 = 16;
                    }

                    if (var45 < 1) {
                        var45 = 1;
                    }

                    if (var46 > 120) {
                        var46 = 120;
                    }

                    if (var47 < 0) {
                        var47 = 0;
                    }

                    if (var48 > 16) {
                        var48 = 16;
                    }

                    boolean var49 = false;

                    for (int var50 = var43; !var49 && var50 < var44; var50++) {
                        for (int var51 = var47; !var49 && var51 < var48; var51++) {
                            for (int var52 = var46 + 1; !var49 && var52 >= var45 - 1; var52--) {
                                if (var52 >= 0 && var52 < 128) {
                                    IBlockState var53 = par4.getBlockState(var50, var52, var51);
                                    if (var53.getBlock() == Blocks.flowing_lava || var53.getBlock() == Blocks.lava) {
                                        var49 = true;
                                    }

                                    if (var52 != var45 - 1
                                        && var50 != var43
                                        && var50 != var44 - 1
                                        && var51 != var47
                                        && var51 != var48 - 1) {
                                        var52 = var45;
                                    }
                                }
                            }
                        }
                    }

                    if (!var49) {
                        for (int var64 = var43; var64 < var44; var64++) {
                            double var65 = (var64 + par2 * 16 + 0.5 - par5) / var29;

                            for (int var66 = var47; var66 < var48; var66++) {
                                double var54 = (var66 + par3 * 16 + 0.5 - par9) / var29;

                                for (int var56 = var46; var56 > var45; var56--) {
                                    double var57 = (var56 - 1 + 0.5 - par7) / var31;
                                    if (var57 > -0.7 && var65 * var65 + var57 * var57 + var54 * var54 < 1.0) {
                                        IBlockState var59 = par4.getBlockState(var64, var56, var66);
                                        if (var59.getBlock() == Blocks.netherrack
                                            || var59.getBlock() == Blocks.dirt
                                            || var59.getBlock() == Blocks.grass) {
                                            par4.setBlockState(var64, var56, var66, Blocks.air.getDefaultState());
                                        }
                                    }
                                }
                            }
                        }

                        if (var63) {
                            break;
                        }
                    }
                }
            }

            par10++;
        }
    }

    @Override
    protected void recursiveGenerate(World par0, int par1, int par2, int par3, int par4, ChunkPrimer par5) {
        int var7 = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(10) + 1) + 1);
        if (this.rand.nextInt(5) != 0) {
            var7 = 0;
        }

        for (int var8 = 0; var8 < var7; var8++) {
            double var9 = par1 * 16 + this.rand.nextInt(16);
            double var11 = this.rand.nextInt(128);
            double var13 = par2 * 16 + this.rand.nextInt(16);
            int var15 = 1;
            if (this.rand.nextInt(4) == 0) {
                this.func_180705_a(this.rand.nextLong(), par3, par4, par5, var9, var11, var13);
                var15 += this.rand.nextInt(4);
            }

            for (int var16 = 0; var16 < var15; var16++) {
                float var17 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
                float var18 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float var19 = this.rand.nextFloat() * 2.0F + this.rand.nextFloat();
                this.func_180704_a(
                    this.rand.nextLong(), par3, par4, par5, var9, var11, var13, var19 * 2.0F, var17, var18, 0, 0, 0.5
                );
            }
        }
    }
}
