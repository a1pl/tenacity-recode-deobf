package net.optifine;

import net.minecraft.src.Config;
import net.minecraft.world.World;

public class LightMap {
    private CustomColormap lightMapRgb = null;
    private float[][] sunRgbs = new float[16][3];
    private float[][] torchRgbs = new float[16][3];

    public LightMap(CustomColormap par0) {
        this.lightMapRgb = par0;
    }

    public CustomColormap getColormap() {
        return this.lightMapRgb;
    }

    public boolean updateLightmap(World par0, float par1, int[] par2, boolean par3) {
        if (this.lightMapRgb == null) {
            return false;
        }

        int var5 = this.lightMapRgb.getHeight();
        if (par3 && var5 < 64) {
            return false;
        }

        int var6 = this.lightMapRgb.getWidth();
        if (var6 < 16) {
            warn("Invalid lightmap width: " + var6);
            this.lightMapRgb = null;
            return false;
        }

        int var7 = 0;
        if (par3) {
            var7 = var6 * 16 * 2;
        }

        float var8 = 1.1666666F * (par0.getSunBrightness(1.0F) - 0.2F);
        if (par0.getLastLightningBolt() > 0) {
            var8 = 1.0F;
        }

        var8 = Config.limitTo1(var8);
        float var9 = var8 * (var6 - 1);
        float var10 = Config.limitTo1(par1 + 0.5F) * (var6 - 1);
        float var11 = Config.limitTo1(Config.getGameSettings().gammaSetting);
        boolean var12 = var11 > 1.0E-4F;
        float[][] var13 = this.lightMapRgb.getColorsRgb();
        this.getLightMapColumn(var13, var9, var7, var6, this.sunRgbs);
        this.getLightMapColumn(var13, var10, var7 + 16 * var6, var6, this.torchRgbs);
        float[] var14 = new float[3];

        for (int var15 = 0; var15 < 16; var15++) {
            for (int var16 = 0; var16 < 16; var16++) {
                for (int var17 = 0; var17 < 3; var17++) {
                    float var18 = Config.limitTo1(this.sunRgbs[var15][var17] + this.torchRgbs[var16][var17]);
                    if (var12) {
                        float var19 = 1.0F - var18;
                        var19 = 1.0F - var19 * var19 * var19 * var19;
                        var18 = var11 * var19 + (1.0F - var11) * var18;
                    }

                    var14[var17] = var18;
                }

                int var21 = (int)(var14[0] * 255.0F);
                int var22 = (int)(var14[1] * 255.0F);
                int var24 = (int)(var14[2] * 255.0F);
                par2[var15 * 16 + var16] = 0xFF000000 | var21 << 16 | var22 << 8 | var24;
            }
        }

        return true;
    }

    private void getLightMapColumn(float[][] par0, float par1, int par2, int par3, float[][] par4) {
        int var6 = (int)Math.floor(par1);
        int var7 = (int)Math.ceil(par1);
        if (var6 == var7) {
            for (int var8 = 0; var8 < 16; var8++) {
                float[] var9 = par0[par2 + var8 * par3 + var6];
                float[] var10 = par4[var8];

                for (int var11 = 0; var11 < 3; var11++) {
                    var10[var11] = var9[var11];
                }
            }
        } else {
            float var15 = 1.0F - (par1 - var6);
            float var16 = 1.0F - (var7 - par1);

            for (int var17 = 0; var17 < 16; var17++) {
                float[] var18 = par0[par2 + var17 * par3 + var6];
                float[] var12 = par0[par2 + var17 * par3 + var7];
                float[] var13 = par4[var17];

                for (int var14 = 0; var14 < 3; var14++) {
                    var13[var14] = var18[var14] * var15 + var12[var14] * var16;
                }
            }
        }
    }

    private static void dbg(String par0) {
        Config.dbg("CustomColors: " + par0);
    }

    private static void warn(String par0) {
        Config.warn("CustomColors: " + par0);
    }
}
