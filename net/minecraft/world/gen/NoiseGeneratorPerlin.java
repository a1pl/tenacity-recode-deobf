package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorPerlin extends NoiseGenerator {
    private NoiseGeneratorSimplex[] field_151603_a;
    private int field_151602_b;

    public NoiseGeneratorPerlin(Random par0, int par1) {
        this.field_151602_b = par1;
        this.field_151603_a = new NoiseGeneratorSimplex[par1];

        for (int var3 = 0; var3 < par1; var3++) {
            this.field_151603_a[var3] = new NoiseGeneratorSimplex(par0);
        }
    }

    public double func_151601_a(double par0, double par1) {
        double var5 = 0.0;
        double var7 = 1.0;

        for (int var9 = 0; var9 < this.field_151602_b; var9++) {
            var5 += this.field_151603_a[var9].func_151605_a(par0 * var7, par1 * var7) / var7;
            var7 /= 2.0;
        }

        return var5;
    }

    public double[] func_151599_a(
        double[] par0, double par1, double par2, int par3, int par4, double par5, double par6, double par7
    ) {
        return this.func_151600_a(par0, par1, (double)par3, (int)par5, (int)par6, par7, par6, par7, 0.5);
    }

    public double[] func_151600_a(
        double[] par0, double par1, double par2, int par3, int par4, double par5, double par6, double par7, double par8
    ) {
        if (par0 != null && par0.length >= par5 * par6) {
            for (int var16 = 0; var16 < par0.length; var16++) {
                par0[var16] = 0.0;
            }
        } else {
            par0 = new double[par5 * par6];
        }

        double var21 = 1.0;
        double var18 = 1.0;

        for (int var20 = 0; var20 < this.field_151602_b; var20++) {
            this.field_151603_a[var20]
                .func_151606_a(
                    par0,
                    par1,
                    (double)par3,
                    (int)par5,
                    (int)par6,
                    par7 * var18 * var21,
                    par6 * var18 * var21,
                    0.55 / var21
                );
            var18 *= par7;
            var21 *= par8;
        }

        return par0;
    }
}
