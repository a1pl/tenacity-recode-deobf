package net.optifine.util;

public class SmoothFloat {
    private float valueLast;
    private float timeFadeUpSec;
    private float timeFadeDownSec;
    private long timeLastMs;

    public SmoothFloat(float par0, float par1) {
        this(par0, par1, par1);
    }

    public SmoothFloat(float par0, float par1, float par2) {
        this.valueLast = par0;
        this.timeFadeUpSec = par1;
        this.timeFadeDownSec = par2;
        this.timeLastMs = System.currentTimeMillis();
    }

    public float getValueLast() {
        return this.valueLast;
    }

    public float getTimeFadeUpSec() {
        return this.timeFadeUpSec;
    }

    public float getTimeFadeDownSec() {
        return this.timeFadeDownSec;
    }

    public long getTimeLastMs() {
        return this.timeLastMs;
    }

    public float getSmoothValue(float par0, float par1, float par2) {
        this.timeFadeUpSec = par1;
        this.timeFadeDownSec = par2;
        return this.getSmoothValue(par0);
    }

    public float getSmoothValue(float par0) {
        long var2 = System.currentTimeMillis();
        float var4 = this.valueLast;
        long var5 = this.timeLastMs;
        float var7 = (float)(var2 - var5) / 1000.0F;
        float var8 = par0 >= var4 ? this.timeFadeUpSec : this.timeFadeDownSec;
        float var9 = getSmoothValue(var4, par0, var7, var8);
        this.valueLast = var9;
        this.timeLastMs = var2;
        return var9;
    }

    public static float getSmoothValue(float par0, float par1, float par2, float par3) {
        if (par2 <= 0.0F) {
            return par0;
        }

        float var4 = par1 - par0;
        float var5;
        if (par3 > 0.0F && par2 < par3 && Math.abs(var4) > 1.0E-6F) {
            float var6 = par3 / par2;
            float var7 = 4.61F;
            float var8 = 0.13F;
            float var9 = 10.0F;
            float var10 = var7 - 1.0F / (var8 + var6 / var9);
            float var11 = par2 / par3 * var10;
            var11 = NumUtils.limit(var11, 0.0F, 1.0F);
            var5 = par0 + var4 * var11;
        } else {
            var5 = par1;
        }

        return var5;
    }
}
