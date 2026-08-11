package dev.tenacity;

import java.awt.Color;
import java.awt.image.BufferedImage;

public class C132 {
    public static Color tripleColor(int par0) {
        return tripleColor(par0, 1.0F);
    }

    public static Color tripleColor(int par0, float par1) {
        par1 = Math.min(1.0F, Math.max(0.0F, par1));
        return new Color(par0, par0, par0, (int)(255.0F * par1));
    }

    public static Color[] getAnalogousColor(Color par0) {
        Color[] var1 = new Color[2];
        float[] var2 = Color.RGBtoHSB(par0.getRed(), par0.getGreen(), par0.getBlue(), null);
        float var3 = 0.083333336F;
        float var4 = var2[0] + var3;
        var1[0] = new Color(Color.HSBtoRGB(var4, var2[1], var2[2]));
        float var5 = var2[0] - var3;
        var1[1] = new Color(Color.HSBtoRGB(var5, var2[1], var2[2]));
        return var1;
    }

    public static Color getRandomColor() {
        return new Color(
            Color.HSBtoRGB((float)Math.random(), (float)(0.5 + Math.random() / 2.0), (float)(0.5 + Math.random() / 2.0))
        );
    }

    public static Color hslToRGB(float[] par0) {
        float var1;
        float var2;
        float var3;
        if (par0[1] == 0.0F) {
            var3 = 1.0F;
            var2 = 1.0F;
            var1 = 1.0F;
        } else {
            float var4 = par0[2] < 0.5 ? par0[2] * (1.0F + par0[1]) : par0[2] + par0[1] - par0[2] * par0[1];
            float var5 = 2.0F * par0[2] - var4;
            var1 = hueToRGB(var5, var4, par0[0] + 0.33333334F);
            var2 = hueToRGB(var5, var4, par0[0]);
            var3 = hueToRGB(var5, var4, par0[0] - 0.33333334F);
        }

        var1 *= 255.0F;
        var2 *= 255.0F;
        var3 *= 255.0F;
        return new Color((int)var1, (int)var2, (int)var3);
    }

    public static float hueToRGB(float par0, float par1, float par2) {
        float var3 = par2;
        if (var3 < 0.0F) {
            var3++;
        }

        if (var3 > 1.0F) {
            var3--;
        }

        if (var3 < 0.16666667F) {
            return par0 + (par1 - par0) * 6.0F * var3;
        } else if (var3 < 0.5F) {
            return par1;
        } else {
            return var3 < 0.6666667F ? par0 + (par1 - par0) * (0.6666667F - var3) * 6.0F : par0;
        }
    }

    public static float[] rgbToHSL(Color par0) {
        float var1 = par0.getRed() / 255.0F;
        float var2 = par0.getGreen() / 255.0F;
        float var3 = par0.getBlue() / 255.0F;
        float var4 = Math.max(Math.max(var1, var2), var3);
        float var5 = Math.min(Math.min(var1, var2), var3);
        float var6 = (var4 + var5) / 2.0F;
        float[] var7 = new float[]{var6, var6, var6};
        if (var4 == var5) {
            var7[0] = var7[1] = 0.0F;
        } else {
            float var8 = var4 - var5;
            var7[1] = var7[2] > 0.5 ? var8 / (2.0F - var4 - var5) : var8 / (var4 + var5);
            if (var4 == var1) {
                var7[0] = (var2 - var3) / var8 + (var2 < var3 ? 6 : 0);
            } else if (var4 == var2) {
                var7[0] = (var3 - var1) / var8 + 2.0F;
            } else {
                var7[0] = (var1 - var2) / var8 + 4.0F;
            }

            var7[0] /= 6.0F;
        }

        return var7;
    }

    public static Color imitateTransparency(Color par0, Color par1, float par2) {
        return new Color(interpolateColor(par0, par1, 255.0F * par2 / 255.0F));
    }

    public static int applyOpacity(int par0, float par1) {
        Color var2 = new Color(par0);
        return applyOpacity(var2, par1).getRGB();
    }

    public static Color applyOpacity(Color par0, float par1) {
        par1 = Math.min(1.0F, Math.max(0.0F, par1));
        return new Color(par0.getRed(), par0.getGreen(), par0.getBlue(), (int)(par0.getAlpha() * par1));
    }

    public static Color darker(Color par0, float par1) {
        return new Color(
            Math.max((int)(par0.getRed() * par1), 0),
            Math.max((int)(par0.getGreen() * par1), 0),
            Math.max((int)(par0.getBlue() * par1), 0),
            par0.getAlpha()
        );
    }

    public static Color brighter(Color par0, float par1) {
        int var2 = par0.getRed();
        int var3 = par0.getGreen();
        int var4 = par0.getBlue();
        int var5 = par0.getAlpha();
        int var6 = (int)(1.0 / (1.0 - par1));
        if (var2 == 0 && var3 == 0 && var4 == 0) {
            return new Color(var6, var6, var6, var5);
        }

        if (var2 > 0 && var2 < var6) {
            var2 = var6;
        }

        if (var3 > 0 && var3 < var6) {
            var3 = var6;
        }

        if (var4 > 0 && var4 < var6) {
            var4 = var6;
        }

        return new Color(
            Math.min((int)(var2 / par1), 255),
            Math.min((int)(var3 / par1), 255),
            Math.min((int)(var4 / par1), 255),
            var5
        );
    }

    public static Color averageColor(BufferedImage par0, int par1, int par2, int par3) {
        int[] var4 = new int[3];
        int var5 = 0;

        while (var5 < par1) {
            for (int var6 = 0; var6 < par2; var6 += par3) {
                Color var7 = new Color(par0.getRGB(var5, var6));
                var4[0] += var7.getRed();
                var4[1] += var7.getGreen();
                var4[2] += var7.getBlue();
            }

            var5 += par3;
        }

        var5 = par1 * par2 / (par3 * par3);
        return new Color(var4[0] / var5, var4[1] / var5, var4[2] / var5);
    }

    public static Color rainbow(int par0, int par1, float par2, float par3, float par4) {
        int var5 = (int)((System.currentTimeMillis() / par0 + par1) % 360L);
        float var6 = var5 / 360.0F;
        Color var7 = new Color(Color.HSBtoRGB(var6, par2, par3));
        return new Color(
            var7.getRed(), var7.getGreen(), var7.getBlue(), Math.max(0, Math.min(255, (int)(par4 * 255.0F)))
        );
    }

    public static Color interpolateColorsBackAndForth(int par0, int par1, Color par2, Color par3, boolean par4) {
        int var5 = (int)((System.currentTimeMillis() / par0 + par1) % 360L);
        var5 = (var5 >= 180 ? 360 - var5 : var5) * 2;
        return par4 ? interpolateColorHue(par2, par3, var5 / 360.0F) : interpolateColorC(par2, par3, var5 / 360.0F);
    }

    public static int interpolateColor(Color par0, Color par1, float par2) {
        par2 = Math.min(1.0F, Math.max(0.0F, par2));
        return interpolateColorC(par0, par1, par2).getRGB();
    }

    public static int interpolateColor(int par0, int par1, float par2) {
        par2 = Math.min(1.0F, Math.max(0.0F, par2));
        Color var3 = new Color(par0);
        Color var4 = new Color(par1);
        return interpolateColorC(var3, var4, par2).getRGB();
    }

    public static Color interpolateColorC(Color par0, Color par1, float par2) {
        par2 = Math.min(1.0F, Math.max(0.0F, par2));
        return new Color(
            C42.interpolateInt(par0.getRed(), par1.getRed(), par2),
            C42.interpolateInt(par0.getGreen(), par1.getGreen(), par2),
            C42.interpolateInt(par0.getBlue(), par1.getBlue(), par2),
            C42.interpolateInt(par0.getAlpha(), par1.getAlpha(), par2)
        );
    }

    public static Color interpolateColorHue(Color par0, Color par1, float par2) {
        par2 = Math.min(1.0F, Math.max(0.0F, par2));
        float[] var3 = Color.RGBtoHSB(par0.getRed(), par0.getGreen(), par0.getBlue(), null);
        float[] var4 = Color.RGBtoHSB(par1.getRed(), par1.getGreen(), par1.getBlue(), null);
        Color var5 = Color.getHSBColor(
            C42.interpolateFloat(var3[0], var4[0], par2),
            C42.interpolateFloat(var3[1], var4[1], par2),
            C42.interpolateFloat(var3[2], var4[2], par2)
        );
        return applyOpacity(var5, C42.interpolateInt(par0.getAlpha(), par1.getAlpha(), par2) / 255.0F);
    }

    public static Color fade(int par0, int par1, Color par2, float par3) {
        float[] var4 = Color.RGBtoHSB(par2.getRed(), par2.getGreen(), par2.getBlue(), null);
        int var5 = (int)((System.currentTimeMillis() / par0 + par1) % 360L);
        var5 = (var5 > 180 ? 360 - var5 : var5) + 180;
        Color var6 = new Color(Color.HSBtoRGB(var4[0], var4[1], var5 / 360.0F));
        return new Color(
            var6.getRed(), var6.getGreen(), var6.getBlue(), Math.max(0, Math.min(255, (int)(par3 * 255.0F)))
        );
    }

    private static float m589(int par0, int par1) {
        int var2 = (int)((System.currentTimeMillis() / par1 + par0) % 360L);
        return ((var2 > 180 ? 360 - var2 : var2) + 180) / 360.0F;
    }

    public static int[] createColorArray(int par0) {
        return new int[]{m590(par0, 16), m590(par0, 8), m590(par0, 0), m590(par0, 24)};
    }

    public static int getOppositeColor(int par0) {
        int var1 = m590(par0, 0);
        int var2 = m590(par0, 8);
        int var3 = m590(par0, 16);
        int var4 = m590(par0, 24);
        var1 = 255 - var1;
        var2 = 255 - var2;
        var3 = 255 - var3;
        return var1 + (var2 << 8) + (var3 << 16) + (var4 << 24);
    }

    public static Color getOppositeColor(Color par0) {
        return new Color(getOppositeColor(par0.getRGB()));
    }

    private static int m590(int par0, int par1) {
        return par0 >> par1 & 0xFF;
    }
}
