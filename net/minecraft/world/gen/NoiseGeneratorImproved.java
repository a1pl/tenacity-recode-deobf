package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorImproved extends NoiseGenerator {
    private int[] permutations = new int[512];
    public double xCoord;
    public double yCoord;
    public double zCoord;
    private static final double[] field_152381_e = new double[]{
        1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0
    };
    private static final double[] field_152382_f = new double[]{
        1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0
    };
    private static final double[] field_152383_g = new double[]{
        0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0
    };
    private static final double[] field_152384_h = new double[]{
        1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0
    };
    private static final double[] field_152385_i = new double[]{
        0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0
    };

    public NoiseGeneratorImproved() {
        this(new Random());
    }

    public NoiseGeneratorImproved(Random par0) {
        this.xCoord = par0.nextDouble() * 256.0;
        this.yCoord = par0.nextDouble() * 256.0;
        this.zCoord = par0.nextDouble() * 256.0;
        int var2 = 0;

        while (var2 < 256) {
            this.permutations[var2] = var2++;
        }

        for (int var5 = 0; var5 < 256; var5++) {
            int var3 = par0.nextInt(256 - var5) + var5;
            int var4 = this.permutations[var5];
            this.permutations[var5] = this.permutations[var3];
            this.permutations[var3] = var4;
            this.permutations[var5 + 256] = this.permutations[var5];
        }
    }

    public final double lerp(double par0, double par1, double par2) {
        return par2 + par0 * (par2 - par2);
    }

    public final double func_76309_a(int par0, double par1, double par2) {
        int var6 = par0 & 15;
        return field_152384_h[var6] * par1 + field_152385_i[var6] * par2;
    }

    public final double grad(int par0, double par1, double par2, double par3) {
        int var8 = par0 & 15;
        return field_152381_e[var8] * par1 + field_152382_f[var8] * par3 + field_152383_g[var8] * par3;
    }

    public void populateNoiseArray(
        double[] par0,
        double par1,
        double par2,
        double par3,
        int par4,
        int par5,
        int par6,
        double par7,
        double par8,
        double par9,
        double par10
    ) {
        if (par8 == 1) {
            int var19 = 0;
            int var20 = 0;
            int var21 = 0;
            int var22 = 0;
            double var23 = 0.0;
            double var25 = 0.0;
            int var27 = 0;
            double var28 = 1.0 / par10;

            for (int var30 = 0; var30 < par7; var30++) {
                double var31 = par1 + var30 * par10 + this.xCoord;
                int var33 = (int)var31;
                if (var31 < var33) {
                    var33--;
                }

                int var34 = var33 & 0xFF;
                var31 -= var33;
                double var35 = var31 * var31 * var31 * (var31 * (var31 * 6.0 - 15.0) + 10.0);

                for (int var37 = 0; var37 < par9; var37++) {
                    double var38 = par5 + var37 * par9 + this.zCoord;
                    int var40 = (int)var38;
                    if (var38 < var40) {
                        var40--;
                    }

                    int var41 = var40 & 0xFF;
                    var38 -= var40;
                    double var42 = var38 * var38 * var38 * (var38 * (var38 * 6.0 - 15.0) + 10.0);
                    var19 = this.permutations[var34] + 0;
                    var20 = this.permutations[var19] + var41;
                    var21 = this.permutations[var34 + 1] + 0;
                    var22 = this.permutations[var21] + var41;
                    var23 = this.lerp(
                        var35,
                        this.func_76309_a(this.permutations[var20], var31, var38),
                        this.grad(this.permutations[var22], var31 - 1.0, 0.0, var38)
                    );
                    var25 = this.lerp(
                        var35,
                        this.grad(this.permutations[var20 + 1], var31, 0.0, var38 - 1.0),
                        this.grad(this.permutations[var22 + 1], var31 - 1.0, 0.0, var38 - 1.0)
                    );
                    double var44 = this.lerp(var42, var23, var25);
                    int var46 = var27++;
                    par0[var46] += var44 * var28;
                }
            }
        } else {
            int var66 = 0;
            double var68 = 1.0 / par10;
            int var71 = -1;
            int var73 = 0;
            int var24 = 0;
            int var77 = 0;
            int var26 = 0;
            int var80 = 0;
            int var82 = 0;
            double var29 = 0.0;
            double var85 = 0.0;
            double var86 = 0.0;
            double var87 = 0.0;

            for (int var88 = 0; var88 < par7; var88++) {
                double var90 = par1 + var88 * par10 + this.xCoord;
                int var92 = (int)var90;
                if (var90 < var92) {
                    var92--;
                }

                int var93 = var92 & 0xFF;
                var90 -= var92;
                double var94 = var90 * var90 * var90 * (var90 * (var90 * 6.0 - 15.0) + 10.0);

                for (int var95 = 0; var95 < par9; var95++) {
                    double var45 = par5 + var95 * par9 + this.zCoord;
                    int var47 = (int)var45;
                    if (var45 < var47) {
                        var47--;
                    }

                    int var48 = var47 & 0xFF;
                    var45 -= var47;
                    double var49 = var45 * var45 * var45 * (var45 * (var45 * 6.0 - 15.0) + 10.0);

                    for (int var51 = 0; var51 < par8; var51++) {
                        double var52 = par3 + var51 * par8 + this.yCoord;
                        int var54 = (int)var52;
                        if (var52 < var54) {
                            var54--;
                        }

                        int var55 = var54 & 0xFF;
                        var52 -= var54;
                        double var56 = var52 * var52 * var52 * (var52 * (var52 * 6.0 - 15.0) + 10.0);
                        if (var51 == 0 || var55 != var71) {
                            var71 = var55;
                            var73 = this.permutations[var93] + var55;
                            var24 = this.permutations[var73] + var48;
                            var77 = this.permutations[var73 + 1] + var48;
                            var26 = this.permutations[var93 + 1] + var55;
                            var80 = this.permutations[var26] + var48;
                            var82 = this.permutations[var26 + 1] + var48;
                            var29 = this.lerp(
                                var94,
                                this.grad(this.permutations[var24], var90, var52, var45),
                                this.grad(this.permutations[var80], var90 - 1.0, var52, var45)
                            );
                            var85 = this.lerp(
                                var94,
                                this.grad(this.permutations[var77], var90, var52 - 1.0, var45),
                                this.grad(this.permutations[var82], var90 - 1.0, var52 - 1.0, var45)
                            );
                            var86 = this.lerp(
                                var94,
                                this.grad(this.permutations[var24 + 1], var90, var52, var45 - 1.0),
                                this.grad(this.permutations[var80 + 1], var90 - 1.0, var52, var45 - 1.0)
                            );
                            var87 = this.lerp(
                                var94,
                                this.grad(this.permutations[var77 + 1], var90, var52 - 1.0, var45 - 1.0),
                                this.grad(this.permutations[var82 + 1], var90 - 1.0, var52 - 1.0, var45 - 1.0)
                            );
                        }

                        double var58 = this.lerp(var56, var29, var85);
                        double var60 = this.lerp(var56, var86, var87);
                        double var62 = this.lerp(var49, var58, var60);
                        int var64 = var66++;
                        par0[var64] += var62 * var68;
                    }
                }
            }
        }
    }
}
