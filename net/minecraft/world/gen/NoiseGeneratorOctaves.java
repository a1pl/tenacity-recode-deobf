package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.util.MathHelper;

public class NoiseGeneratorOctaves extends NoiseGenerator {
    private NoiseGeneratorImproved[] generatorCollection;
    private int octaves;

    public NoiseGeneratorOctaves(Random par0, int par1) {
        this.octaves = par1;
        this.generatorCollection = new NoiseGeneratorImproved[par1];

        for (int var3 = 0; var3 < par1; var3++) {
            this.generatorCollection[var3] = new NoiseGeneratorImproved(par0);
        }
    }

    public double[] generateNoiseOctaves(
        double[] par0,
        int par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        double par7,
        double par8,
        double par9
    ) {
        if (par0 == null) {
            par0 = new double[par4 * par5 * par6];
        } else {
            for (int var14 = 0; var14 < par0.length; var14++) {
                par0[var14] = 0.0;
            }
        }

        double var27 = 1.0;

        for (int var16 = 0; var16 < this.octaves; var16++) {
            double var17 = par1 * var27 * par7;
            double var19 = par2 * var27 * par9;
            double var21 = par3 * var27 * par9;
            long var23 = MathHelper.floor_double_long(var17);
            long var25 = MathHelper.floor_double_long(var21);
            var17 -= var23;
            var21 -= var25;
            var23 %= 16777216L;
            var25 %= 16777216L;
            var17 += var23;
            var21 += var25;
            this.generatorCollection[var16]
                .populateNoiseArray(
                    par0, var17, var19, var21, par4, par5, par6, par7 * var27, par9 * var27, par9 * var27, var27
                );
            var27 /= 2.0;
        }

        return par0;
    }

    public double[] generateNoiseOctaves(
        double[] par0, int par1, int par2, int par3, int par4, double par5, double par6, double par7
    ) {
        return this.generateNoiseOctaves(par0, par1, 10, par2, par3, 1, par4, par5, 1.0, par7);
    }
}
