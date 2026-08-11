package net.optifine;

import net.minecraft.world.World;

public class LightMapPack {
    private LightMap lightMap;
    private LightMap lightMapRain;
    private LightMap lightMapThunder;
    private int[] colorBuffer1 = new int[0];
    private int[] colorBuffer2 = new int[0];

    public LightMapPack(LightMap par0, LightMap par1, LightMap par2) {
        if (par1 != null || par2 != null) {
            if (par1 == null) {
                par1 = par0;
            }

            if (par2 == null) {
                par2 = par1;
            }
        }

        this.lightMap = par0;
        this.lightMapRain = par1;
        this.lightMapThunder = par2;
    }

    public boolean updateLightmap(World par0, float par1, int[] par2, boolean par3, float par4) {
        if (this.lightMapRain == null && this.lightMapThunder == null) {
            return this.lightMap.updateLightmap(par0, par1, par2, par3);
        }

        int var6 = par0.provider.getDimensionId();
        if (var6 != 1 && var6 != -1) {
            float var7 = par0.getRainStrength(par4);
            float var8 = par0.getThunderStrength(par4);
            float var9 = 1.0E-4F;
            boolean var10 = var7 > var9;
            boolean var11 = var8 > var9;
            if (!var10 && !var11) {
                return this.lightMap.updateLightmap(par0, par1, par2, par3);
            }

            if (var7 > 0.0F) {
                var8 /= var7;
            }

            float var12 = 1.0F - var7;
            float var13 = var7 - var8;
            if (this.colorBuffer1.length != par2.length) {
                this.colorBuffer1 = new int[par2.length];
                this.colorBuffer2 = new int[par2.length];
            }

            int var14 = 0;
            int[][] var15 = new int[][]{par2, this.colorBuffer1, this.colorBuffer2};
            float[] var16 = new float[3];
            if (var12 > var9 && this.lightMap.updateLightmap(par0, par1, var15[var14], par3)) {
                var16[var14] = var12;
                var14++;
            }

            if (var13 > var9
                && this.lightMapRain != null
                && this.lightMapRain.updateLightmap(par0, par1, var15[var14], par3)) {
                var16[var14] = var13;
                var14++;
            }

            if (var8 > var9
                && this.lightMapThunder != null
                && this.lightMapThunder.updateLightmap(par0, par1, var15[var14], par3)) {
                var16[var14] = var8;
                var14++;
            }

            return var14 == 2
                ? this.blend(var15[0], var16[0], var15[1], var16[1])
                : (var14 == 3 ? this.blend(var15[0], var16[0], var15[1], var16[1], var15[2], var16[2]) : true);
        } else {
            return this.lightMap.updateLightmap(par0, par1, par2, par3);
        }
    }

    private boolean blend(int[] par0, float par1, int[] par2, float par3) {
        if (par2.length != par0.length) {
            return false;
        }

        for (int var5 = 0; var5 < par0.length; var5++) {
            int var6 = par0[var5];
            int var7 = var6 >> 16 & 0xFF;
            int var8 = var6 >> 8 & 0xFF;
            int var9 = var6 & 0xFF;
            int var10 = par2[var5];
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            int var14 = (int)(var7 * par1 + var11 * par3);
            int var15 = (int)(var8 * par1 + var12 * par3);
            int var16 = (int)(var9 * par1 + var13 * par3);
            par0[var5] = 0xFF000000 | var14 << 16 | var15 << 8 | var16;
        }

        return true;
    }

    private boolean blend(int[] par0, float par1, int[] par2, float par3, int[] par4, float par5) {
        if (par2.length == par0.length && par4.length == par0.length) {
            for (int var7 = 0; var7 < par0.length; var7++) {
                int var8 = par0[var7];
                int var9 = var8 >> 16 & 0xFF;
                int var10 = var8 >> 8 & 0xFF;
                int var11 = var8 & 0xFF;
                int var12 = par2[var7];
                int var13 = var12 >> 16 & 0xFF;
                int var14 = var12 >> 8 & 0xFF;
                int var15 = var12 & 0xFF;
                int var16 = par4[var7];
                int var17 = var16 >> 16 & 0xFF;
                int var18 = var16 >> 8 & 0xFF;
                int var19 = var16 & 0xFF;
                int var20 = (int)(var9 * par1 + var13 * par3 + var17 * par5);
                int var21 = (int)(var10 * par1 + var14 * par3 + var18 * par5);
                int var22 = (int)(var11 * par1 + var15 * par3 + var19 * par5);
                par0[var7] = 0xFF000000 | var20 << 16 | var21 << 8 | var22;
            }

            return true;
        } else {
            return false;
        }
    }
}
