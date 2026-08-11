package net.optifine.util;

import net.minecraft.util.MathHelper;

public class MathUtils {
    public static final float PI = (float) Math.PI;
    public static final float PI2 = (float) (Math.PI * 2);
    public static final float PId2 = (float) (Math.PI / 2);
    private static final float[] ASIN_TABLE = new float[65536];

    public static float asin(float par0) {
        return ASIN_TABLE[(int)((par0 + 1.0F) * 32767.5) & 65535];
    }

    public static float acos(float par0) {
        return (float) (Math.PI / 2) - ASIN_TABLE[(int)((par0 + 1.0F) * 32767.5) & 65535];
    }

    public static int getAverage(int[] par0) {
        if (par0.length <= 0) {
            return 0;
        }

        int var1 = getSum(par0);
        return var1 / par0.length;
    }

    public static int getSum(int[] par0) {
        if (par0.length <= 0) {
            return 0;
        }

        int var1 = 0;

        for (int var2 = 0; var2 < par0.length; var2++) {
            int var3 = par0[var2];
            var1 += var3;
        }

        return var1;
    }

    public static int roundDownToPowerOfTwo(int par0) {
        int var1 = MathHelper.roundUpToPowerOfTwo(par0);
        return par0 == var1 ? var1 : var1 / 2;
    }

    public static boolean equalsDelta(float par0, float par1, float par2) {
        return Math.abs(par0 - par1) <= par2;
    }

    public static float toDeg(float par0) {
        return par0 * 180.0F / MathHelper.PI;
    }

    public static float toRad(float par0) {
        return par0 / 180.0F * MathHelper.PI;
    }

    public static float roundToFloat(double par0) {
        return (float)(Math.round(par0 * 1.0E8) / 1.0E8);
    }

    static {
        for (int var0 = 0; var0 < 65536; var0++) {
            ASIN_TABLE[var0] = (float)Math.asin(var0 / 32767.5 - 1.0);
        }

        for (int var1 = -1; var1 < 2; var1++) {
            ASIN_TABLE[(int)((var1 + 1.0) * 32767.5) & 65535] = (float)Math.asin(var1);
        }
    }
}
