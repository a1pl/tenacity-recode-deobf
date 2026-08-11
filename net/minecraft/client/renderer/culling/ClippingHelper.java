package net.minecraft.client.renderer.culling;

public class ClippingHelper {
    public float[][] frustum = new float[6][4];
    public float[] projectionMatrix = new float[16];
    public float[] modelviewMatrix = new float[16];
    public float[] clippingMatrix = new float[16];
    public boolean disabled = false;

    private float dot(float[] par0, float par1, float par2, float par3) {
        return par0[0] * par1 + par0[1] * par2 + par0[2] * par3 + par0[3];
    }

    public boolean isBoxInFrustum(double par0, double par1, double par2, double par3, double par4, double par5) {
        if (this.disabled) {
            return true;
        }

        float var13 = (float)par0;
        float var14 = (float)par2;
        float var15 = (float)par4;
        float var16 = (float)par3;
        float var17 = (float)par4;
        float var18 = (float)par5;

        for (int var19 = 0; var19 < 6; var19++) {
            float[] var20 = this.frustum[var19];
            float var21 = var20[0];
            float var22 = var20[1];
            float var23 = var20[2];
            float var24 = var20[3];
            if (var21 * var13 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                && var21 * var16 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                && var21 * var13 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                && var21 * var16 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                && var21 * var13 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                && var21 * var16 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                && var21 * var13 + var22 * var17 + var23 * var18 + var24 <= 0.0F
                && var21 * var16 + var22 * var17 + var23 * var18 + var24 <= 0.0F) {
                return false;
            }
        }

        return true;
    }

    public boolean isBoxInFrustumFully(double par0, double par1, double par2, double par3, double par4, double par5) {
        if (this.disabled) {
            return true;
        }

        float var13 = (float)par0;
        float var14 = (float)par2;
        float var15 = (float)par4;
        float var16 = (float)par3;
        float var17 = (float)par4;
        float var18 = (float)par5;

        for (int var19 = 0; var19 < 6; var19++) {
            float[] var20 = this.frustum[var19];
            float var21 = var20[0];
            float var22 = var20[1];
            float var23 = var20[2];
            float var24 = var20[3];
            if (var19 < 4) {
                if (var21 * var13 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                    || var21 * var16 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                    || var21 * var13 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                    || var21 * var16 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                    || var21 * var13 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                    || var21 * var16 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                    || var21 * var13 + var22 * var17 + var23 * var18 + var24 <= 0.0F
                    || var21 * var16 + var22 * var17 + var23 * var18 + var24 <= 0.0F) {
                    return false;
                }
            } else if (var21 * var13 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                && var21 * var16 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                && var21 * var13 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                && var21 * var16 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                && var21 * var13 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                && var21 * var16 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                && var21 * var13 + var22 * var17 + var23 * var18 + var24 <= 0.0F
                && var21 * var16 + var22 * var17 + var23 * var18 + var24 <= 0.0F) {
                return false;
            }
        }

        return true;
    }
}
