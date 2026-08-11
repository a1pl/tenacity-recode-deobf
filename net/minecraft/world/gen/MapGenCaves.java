package net.minecraft.world.gen;

import com.google.common.base.MoreObjects;
import java.util.Random;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;

public class MapGenCaves extends MapGenBase {
    protected void func_180703_a(long par0, int par1, int par2, ChunkPrimer par3, double par4, double par5, double par6) {
        this.func_180702_a(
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

    protected void func_180702_a(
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

        boolean var66 = false;
        if (par10 == -1) {
            par10 = par11 / 2;
            var66 = true;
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
            if (!var66 && par10 == var27 && par11 > 1.0F && par11 > 0) {
                this.func_180702_a(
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
                this.func_180702_a(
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

            if (var66 || var25.nextInt(4) != 0) {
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

                    if (var46 > 248) {
                        var46 = 248;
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
                                if (var52 >= 0 && var52 < 256) {
                                    IBlockState var53 = par4.getBlockState(var50, var52, var51);
                                    if (var53.getBlock() == Blocks.flowing_water || var53.getBlock() == Blocks.water) {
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
                        BlockPos.MutableBlockPos var67 = new BlockPos.MutableBlockPos();

                        for (int var68 = var43; var68 < var44; var68++) {
                            double var69 = (var68 + par2 * 16 + 0.5 - par5) / var29;

                            for (int var54 = var47; var54 < var48; var54++) {
                                double var55 = (var54 + par3 * 16 + 0.5 - par9) / var29;
                                boolean var57 = false;
                                if (var69 * var69 + var55 * var55 < 1.0) {
                                    for (int var58 = var46; var58 > var45; var58--) {
                                        double var59 = (var58 - 1 + 0.5 - par7) / var31;
                                        if (var59 > -0.7 && var69 * var69 + var59 * var59 + var55 * var55 < 1.0) {
                                            IBlockState var61 = par4.getBlockState(var68, var58, var54);
                                            IBlockState var62 = (IBlockState)MoreObjects.firstNonNull(
                                                par4.getBlockState(var68, var58 + 1, var54),
                                                Blocks.air.getDefaultState()
                                            );
                                            if (var61.getBlock() == Blocks.grass || var61.getBlock() == Blocks.mycelium
                                                )
                                             {
                                                var57 = true;
                                            }

                                            if (this.func_175793_a(var61, var62)) {
                                                if (var58 - 1 < 10) {
                                                    par4.setBlockState(
                                                        var68, var58, var54, Blocks.lava.getDefaultState()
                                                    );
                                                } else {
                                                    par4.setBlockState(
                                                        var68, var58, var54, Blocks.air.getDefaultState()
                                                    );
                                                    if (var62.getBlock() == Blocks.sand) {
                                                        par4.setBlockState(
                                                            var68,
                                                            var58 + 1,
                                                            var54,
                                                            var62.getValue(BlockSand.VARIANT)
                                                                    == BlockSand.EnumType.RED_SAND
                                                                ? Blocks.red_sandstone.getDefaultState()
                                                                : Blocks.sandstone.getDefaultState()
                                                        );
                                                    }

                                                    if (var57
                                                        && par4.getBlockState(var68, var58 - 1, var54).getBlock()
                                                            == Blocks.dirt) {
                                                        var67.set(var68 + par2 * 16, 0, var54 + par3 * 16);
                                                        par4.setBlockState(
                                                            var68,
                                                            var58 - 1,
                                                            var54,
                                                            this.worldObj
                                                                .getBiomeGenForCoords(var67)
                                                                .topBlock
                                                                .getBlock()
                                                                .getDefaultState()
                                                        );
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (var66) {
                            break;
                        }
                    }
                }
            }

            par10++;
        }
    }

    protected boolean func_175793_a(IBlockState par0, IBlockState par1) {
        return par0.getBlock() == Blocks.stone
            ? true
            : (
                par0.getBlock() == Blocks.dirt
                    ? true
                    : (
                        par0.getBlock() == Blocks.grass
                            ? true
                            : (
                                par0.getBlock() == Blocks.hardened_clay
                                    ? true
                                    : (
                                        par0.getBlock() == Blocks.stained_hardened_clay
                                            ? true
                                            : (
                                                par0.getBlock() == Blocks.sandstone
                                                    ? true
                                                    : (
                                                        par0.getBlock() == Blocks.red_sandstone
                                                            ? true
                                                            : (
                                                                par0.getBlock() == Blocks.mycelium
                                                                    ? true
                                                                    : (
                                                                        par0.getBlock() == Blocks.snow_layer
                                                                            ? true
                                                                            : (
                                                                                    par0.getBlock() == Blocks.sand
                                                                                        || par0.getBlock()
                                                                                            == Blocks.gravel
                                                                                )
                                                                                && par1.getBlock().getMaterial()
                                                                                    != Material.water
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    protected void recursiveGenerate(World par0, int par1, int par2, int par3, int par4, ChunkPrimer par5) {
        int var7 = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(15) + 1) + 1);
        if (this.rand.nextInt(7) != 0) {
            var7 = 0;
        }

        for (int var8 = 0; var8 < var7; var8++) {
            double var9 = par1 * 16 + this.rand.nextInt(16);
            double var11 = this.rand.nextInt(this.rand.nextInt(120) + 8);
            double var13 = par2 * 16 + this.rand.nextInt(16);
            int var15 = 1;
            if (this.rand.nextInt(4) == 0) {
                this.func_180703_a(this.rand.nextLong(), par3, par4, par5, var9, var11, var13);
                var15 += this.rand.nextInt(4);
            }

            for (int var16 = 0; var16 < var15; var16++) {
                float var17 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
                float var18 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float var19 = this.rand.nextFloat() * 2.0F + this.rand.nextFloat();
                if (this.rand.nextInt(10) == 0) {
                    var19 *= this.rand.nextFloat() * this.rand.nextFloat() * 3.0F + 1.0F;
                }

                this.func_180702_a(
                    this.rand.nextLong(), par3, par4, par5, var9, var11, var13, var19, var17, var18, 0, 0, 1.0
                );
            }
        }
    }
}
