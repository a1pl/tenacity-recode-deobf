package dev.tenacity.utils.player;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class FakeRotationUtil {
    private static final Minecraft f146 = Minecraft.getMinecraft();
    private static int f147 = -1;
    private static float f148;
    private static float f149;
    private static float f150;
    private static float f151;
    private static float f152;
    private static float f153;
    private static float f154;
    private static int f155;
    private static float f156 = Float.NaN;
    private static float f157 = Float.NaN;
    private static float f158 = Float.NaN;
    private static final float f159 = 0.55F;
    private static final float[] f160 = new float[4];
    private static final float[] f161 = new float[4];
    private static final float[] f162 = new float[4];
    private static float f163;
    private static float f164;
    private static float f165;
    private static int f166 = 0;
    private static int f167 = 0;

    public static void acquireMovementBypass() {
        f167++;
    }

    public static void releaseMovementBypass() {
        if (f167 > 0) {
            f167--;
        }
    }

    public static boolean isMovementBypassed() {
        return f167 > 0;
    }

    private static float m132(float par0, float par1) {
        float var2 = par1;
        double var3 = f146.thePlayer.posX - f146.thePlayer.prevPosX;
        double var5 = f146.thePlayer.posZ - f146.thePlayer.prevPosZ;
        if ((float)(var3 * var3 + var5 * var5) > 0.0025000002F) {
            var2 = (float)MathHelper.atan2(var5, var3) * 180.0F / (float) Math.PI - 90.0F;
        }

        if (f146.thePlayer.swingProgress > 0.0F) {
            var2 = par1 + MathHelper.wrapAngleTo180_float(par0 - par1) * 0.5F;
        }

        float var7 = MathHelper.wrapAngleTo180_float(var2 - par1);
        float var9;
        float var8 = MathHelper.wrapAngleTo180_float(par0 - (var9 = par1 + var7 * 0.3F));
        if (var8 < -75.0F) {
            var8 = -75.0F;
        }

        if (var8 >= 75.0F) {
            var8 = 75.0F;
        }

        var2 = par0 - var8;
        if (var8 * var8 > 2500.0F) {
            var2 += var8 * 0.2F;
        }

        return var2;
    }

    public static void applyState(boolean par0, float par1, float par2, float par3, int par4) {
        f147 = par0 ? 0 : f147 + 1;
        f148 = f149;
        f150 = f151;
        f152 = f153;
        if (!Float.isNaN(f158)) {
            f149 = f158;
        } else {
            f149 = par0 ? m132(par1, f149) : f146.thePlayer.renderYawOffset;
        }

        f151 = !Float.isNaN(f156) ? f156 : (par0 ? par1 : f146.thePlayer.rotationYawHead);
        f153 = !Float.isNaN(f157) ? f157 : (par0 ? par2 : f146.thePlayer.rotationPitch);
        f154 = par3;
        f155 = par4;
        m133(f151, f149, f153);
    }

    private static void m133(float par0, float par1, float par2) {
        if (f166 == 0) {
            f163 = par0;
            f164 = par1;
            f165 = par2;
        } else {
            f163 = MathHelper.wrapAngleTo180_float(f163 + 0.55F * MathHelper.wrapAngleTo180_float(par0 - f163));
            f164 = MathHelper.wrapAngleTo180_float(f164 + 0.55F * MathHelper.wrapAngleTo180_float(par1 - f164));
            f165 = f165 + 0.55F * (par2 - f165);
        }

        m134(f160, f163);
        m134(f161, f164);
        m134(f162, f165);
        if (f166 < 4) {
            f166++;
        }
    }

    private static void m134(float[] par0, float par1) {
        par0[0] = par0[1];
        par0[1] = par0[2];
        par0[2] = par0[3];
        par0[3] = par1;
    }

    public static void setFakeYaw(float par0, float par1) {
        f156 = par0;
        f157 = par1;
    }

    public static void clearFakeYaw() {
        f156 = Float.NaN;
        f157 = Float.NaN;
    }

    public static void setBodyYaw(float par0) {
        f158 = par0;
    }

    public static void setRotateBody(boolean par0) {
    }

    public static boolean hasFakeYaw() {
        return !Float.isNaN(f156);
    }

    public static boolean hasBodyYaw() {
        return !Float.isNaN(f158);
    }

    public static boolean isActived() {
        return isRotated(0);
    }

    public static boolean isRotated(int par0) {
        return f147 < 0 ? false : f147 <= par0;
    }

    public static float getPrevRenderYawOffset() {
        return f148;
    }

    public static float getRenderYawOffset() {
        return f149;
    }

    public static float getPrevRotationYawHead() {
        return f150;
    }

    public static float getRotationYawHead() {
        return f151;
    }

    public static float getPrevRotationPitch() {
        return f152;
    }

    public static float getRotationPitch() {
        return f153;
    }

    public static float getRenderYawOffset(float par0) {
        return m135(f148, f149, par0);
    }

    public static float getRotationYawHead(float par0) {
        return m135(f150, f151, par0);
    }

    public static float getRotationPitch(float par0) {
        return f152 + (f153 - f152) * par0;
    }

    public static float getSmoothedYaw() {
        return f154;
    }

    public static float getPriority() {
        return f155;
    }

    public static float getVisualRotationYawHead(float par0) {
        return f166 < 4 ? getRotationYawHead(par0) : MathHelper.wrapAngleTo180_float(m136(f160, par0));
    }

    public static float getVisualRenderYawOffset(float par0) {
        return f166 < 4 ? getRenderYawOffset(par0) : MathHelper.wrapAngleTo180_float(m136(f161, par0));
    }

    public static float getVisualRotationPitch(float par0) {
        if (f166 < 4) {
            return getRotationPitch(par0);
        }

        float var1 = m137(f162[0], f162[1], f162[2], f162[3], par0);
        return MathHelper.clamp_float(var1, -90.0F, 90.0F);
    }

    private static float m135(float par0, float par1, float par2) {
        return par0 + MathHelper.wrapAngleTo180_float(par1 - par0) * par2;
    }

    private static float m136(float[] par0, float par1) {
        float var2 = par0[0];
        float var3 = var2 + MathHelper.wrapAngleTo180_float(par0[1] - par0[0]);
        float var4 = var3 + MathHelper.wrapAngleTo180_float(par0[2] - par0[1]);
        float var5 = var4 + MathHelper.wrapAngleTo180_float(par0[3] - par0[2]);
        return m137(var2, var3, var4, var5, par1);
    }

    private static float m137(float par0, float par1, float par2, float par3, float par4) {
        float var5 = par4 * par4;
        float var6 = var5 * par4;
        return 0.5F
            * (
                2.0F * par1
                    + (-par0 + par2) * par4
                    + (2.0F * par0 - 5.0F * par1 + 4.0F * par2 - par3) * var5
                    + (-par0 + 3.0F * par1 - 3.0F * par2 + par3) * var6
            );
    }
}
