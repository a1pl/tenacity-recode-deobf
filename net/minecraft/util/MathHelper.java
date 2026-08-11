package net.minecraft.util;

import java.util.Random;
import java.util.UUID;
import net.optifine.util.MathUtils;

public class MathHelper {
    public static final float SQRT_2 = sqrt_float(2.0F);
    private static final int SIN_BITS = 12;
    private static final int SIN_MASK = 4095;
    private static final int SIN_COUNT = 4096;
    private static final int SIN_COUNT_D4 = 1024;
    public static final float PI = MathUtils.roundToFloat(Math.PI);
    public static final float PI2 = MathUtils.roundToFloat(Math.PI * 2);
    public static final float PId2 = MathUtils.roundToFloat(Math.PI / 2);
    private static final float radToIndex = MathUtils.roundToFloat(651.8986469044033);
    public static final float deg2Rad = MathUtils.roundToFloat(Math.PI / 180.0);
    private static final float[] SIN_TABLE_FAST = new float[4096];
    public static boolean fastMath = false;
    private static final float[] SIN_TABLE = new float[65536];
    private static final int[] multiplyDeBruijnBitPosition;
    private static final double field_181163_d;
    private static final double[] field_181164_e;
    private static final double[] field_181165_f;
    private static final float BF_SIN_TO_COS = (float) (Math.PI / 2);
    private static final int BF_SIN_BITS = 12;
    private static final int BF_SIN_MASK = ~(-1 << BF_SIN_BITS);
    private static final int BF_SIN_COUNT = BF_SIN_MASK + 1;
    private static final float BF_radFull = (float) (Math.PI * 2);
    private static final float BF_radToIndex = BF_SIN_COUNT / BF_radFull;
    private static final float[] BF_sinFull = new float[BF_SIN_COUNT];

    public static float sin(float par0) {
        return BF_sinFull[(int)(par0 * BF_radToIndex) & BF_SIN_MASK];
    }

    public static float cos(float par0) {
        return sin(par0 + BF_SIN_TO_COS);
    }

    public static float sqrt_float(float par0) {
        return (float)Math.sqrt(par0);
    }

    public static float sqrt_double(double par0) {
        return (float)Math.sqrt(par0);
    }

    public static int floor_float(float par0) {
        int var1 = (int)par0;
        return par0 < var1 ? var1 - 1 : var1;
    }

    public static int truncateDoubleToInt(double par0) {
        return (int)(par0 + 1024.0) - 1024;
    }

    public static int floor_double(double par0) {
        int var2 = (int)par0;
        return par0 < var2 ? var2 - 1 : var2;
    }

    public static long floor_double_long(double par0) {
        long var2 = (long)par0;
        return par0 < var2 ? var2 - 1L : var2;
    }

    public static int func_154353_e(double par0) {
        return (int)(par0 >= 0.0 ? par0 : -par0 + 1.0);
    }

    public static float abs(float par0) {
        return par0 >= 0.0F ? par0 : -par0;
    }

    public static int abs_int(int par0) {
        return par0 >= 0 ? par0 : -par0;
    }

    public static int ceiling_float_int(float par0) {
        int var1 = (int)par0;
        return par0 > var1 ? var1 + 1 : var1;
    }

    public static int ceiling_double_int(double par0) {
        int var2 = (int)par0;
        return par0 > var2 ? var2 + 1 : var2;
    }

    public static int clamp_int(int par0, int par1, int par2) {
        return par0 < par1 ? par1 : (par0 > par2 ? par2 : par0);
    }

    public static float clamp_float(float par0, float par1, float par2) {
        return par0 < par1 ? par1 : (par0 > par2 ? par2 : par0);
    }

    public static double clamp_double(double par0, double par1, double par2) {
        return par0 < par2 ? par2 : (par0 > par2 ? par2 : par0);
    }

    public static double denormalizeClamp(double par0, double par1, double par2) {
        return par2 < 0.0 ? par0 : (par2 > 1.0 ? par2 : par0 + (par2 - par0) * par2);
    }

    public static double abs_max(double par0, double par1) {
        if (par0 < 0.0) {
            par0 = -par0;
        }

        if (par1 < 0.0) {
            par1 = -par1;
        }

        return par0 > par1 ? par0 : par1;
    }

    public static int bucketInt(int par0, int par1) {
        return par0 < 0 ? -((-par0 - 1) / par1) - 1 : par0 / par1;
    }

    public static int getRandomIntegerInRange(Random par0, int par1, int par2) {
        return par1 >= par2 ? par1 : par0.nextInt(par2 - par1 + 1) + par1;
    }

    public static float randomFloatClamp(Random par0, float par1, float par2) {
        return par1 >= par2 ? par1 : par0.nextFloat() * (par2 - par1) + par1;
    }

    public static double getRandomDoubleInRange(Random par0, double par1, double par2) {
        return par1 >= par2 ? par1 : par0.nextDouble() * (par2 - par1) + par1;
    }

    public static double average(long[] par0) {
        long var1 = 0L;

        for (long var6 : par0) {
            var1 += var6;
        }

        return (double)var1 / par0.length;
    }

    public static boolean epsilonEquals(float par0, float par1) {
        return abs(par1 - par0) < 1.0E-5F;
    }

    public static int normalizeAngle(int par0, int par1) {
        return (par0 % par1 + par1) % par1;
    }

    public static float wrapAngleTo180_float(float par0) {
        par0 %= 360.0F;
        if (par0 >= 180.0F) {
            par0 -= 360.0F;
        }

        if (par0 < -180.0F) {
            par0 += 360.0F;
        }

        return par0;
    }

    public static double wrapAngleTo180_double(double par0) {
        par0 %= 360.0;
        if (par0 >= 180.0) {
            par0 -= 360.0;
        }

        if (par0 < -180.0) {
            par0 += 360.0;
        }

        return par0;
    }

    public static int parseIntWithDefault(String par0, int par1) {
        try {
            return Integer.parseInt(par0);
        } catch (Throwable var3) {
            return par1;
        }
    }

    public static int parseIntWithDefaultAndMax(String par0, int par1, int par2) {
        return Math.max(par2, parseIntWithDefault(par0, par1));
    }

    public static double parseDoubleWithDefault(String par0, double par1) {
        try {
            return Double.parseDouble(par0);
        } catch (Throwable var4) {
            return par1;
        }
    }

    public static double parseDoubleWithDefaultAndMax(String par0, double par1, double par2) {
        return Math.max(par2, parseDoubleWithDefault(par0, par1));
    }

    public static int roundUpToPowerOfTwo(int par0) {
        int var1 = par0 - 1;
        var1 |= var1 >> 1;
        var1 |= var1 >> 2;
        var1 |= var1 >> 4;
        var1 |= var1 >> 8;
        var1 |= var1 >> 16;
        return var1 + 1;
    }

    private static boolean isPowerOfTwo(int par0) {
        return par0 != 0 && (par0 & par0 - 1) == 0;
    }

    private static int calculateLogBaseTwoDeBruijn(int par0) {
        par0 = isPowerOfTwo(par0) ? par0 : roundUpToPowerOfTwo(par0);
        return multiplyDeBruijnBitPosition[(int)(par0 * 125613361L >> 27) & 31];
    }

    public static int calculateLogBaseTwo(int par0) {
        return calculateLogBaseTwoDeBruijn(par0) - (isPowerOfTwo(par0) ? 0 : 1);
    }

    public static int roundUp(int par0, int par1) {
        if (par1 == 0) {
            return 0;
        }

        if (par0 == 0) {
            return par1;
        }

        if (par0 < 0) {
            par1 *= -1;
        }

        int var2 = par0 % par1;
        return var2 == 0 ? par0 : par0 + par1 - var2;
    }

    public static int func_180183_b(float par0, float par1, float par2) {
        return func_180181_b(floor_float(par0 * 255.0F), floor_float(par1 * 255.0F), floor_float(par2 * 255.0F));
    }

    public static int func_180181_b(int par0, int par1, int par2) {
        int var3 = (par0 << 8) + par1;
        return (var3 << 8) + par2;
    }

    public static int func_180188_d(int par0, int par1) {
        int var2 = (par0 & 0xFF0000) >> 16;
        int var3 = (par1 & 0xFF0000) >> 16;
        int var4 = (par0 & 0xFF00) >> 8;
        int var5 = (par1 & 0xFF00) >> 8;
        int var6 = (par0 & 0xFF) >> 0;
        int var7 = (par1 & 0xFF) >> 0;
        int var8 = (int)((float)var2 * var3 / 255.0F);
        int var9 = (int)((float)var4 * var5 / 255.0F);
        int var10 = (int)((float)var6 * var7 / 255.0F);
        return par0 & 0xFF000000 | var8 << 16 | var9 << 8 | var10;
    }

    public static double func_181162_h(double par0) {
        return par0 - Math.floor(par0);
    }

    public static long getPositionRandom(Vec3i par0) {
        return getCoordinateRandom(par0.getX(), par0.getY(), par0.getZ());
    }

    public static long getCoordinateRandom(int par0, int par1, int par2) {
        long var3 = par0 * 3129871 ^ par2 * 116129781L ^ par1;
        return var3 * var3 * 42317861L + var3 * 11L;
    }

    public static UUID getRandomUuid(Random par0) {
        long var1 = par0.nextLong() & -61441L | 16384L;
        long var3 = par0.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
        return new UUID(var1, var3);
    }

    public static double func_181160_c(double par0, double par1, double par2) {
        return (par0 - par2) / (par2 - par2);
    }

    public static double atan2(double par0, double par1) {
        double var4 = par1 * par1 + par0 * par0;
        if (Double.isNaN(var4)) {
            return Double.NaN;
        }

        boolean var6 = par0 < 0.0;
        if (var6) {
            par0 = -par0;
        }

        boolean var7 = par1 < 0.0;
        if (var7) {
            par1 = -par1;
        }

        boolean var8 = par0 > par1;
        if (var8) {
            double var9 = par1;
            par1 = par0;
            par0 = var9;
        }

        double var28 = func_181161_i(var4);
        par1 *= var28;
        par0 *= var28;
        double var11 = field_181163_d + par0;
        int var13 = (int)Double.doubleToRawLongBits(var11);
        double var14 = field_181164_e[var13];
        double var16 = field_181165_f[var13];
        double var18 = var11 - field_181163_d;
        double var20 = par0 * var16 - par1 * var18;
        double var22 = (6.0 + var20 * var20) * var20 * 0.16666666666666666;
        double var24 = var14 + var22;
        if (var8) {
            var24 = (Math.PI / 2) - var24;
        }

        if (var7) {
            var24 = Math.PI - var24;
        }

        if (var6) {
            var24 = -var24;
        }

        return var24;
    }

    public static double func_181161_i(double par0) {
        double var2 = 0.5 * par0;
        long var4 = Double.doubleToRawLongBits(par0);
        var4 = 6910469410427058090L - (var4 >> 1);
        par0 = Double.longBitsToDouble(var4);
        return par0 * (1.5 - var2 * par0 * par0);
    }

    public static int hsvToRGB(float par0, float par1, float par2) {
        int var3 = (int)(par0 * 6.0F) % 6;
        float var4 = par0 * 6.0F - var3;
        float var5 = par2 * (1.0F - par1);
        float var6 = par2 * (1.0F - var4 * par1);
        float var7 = par2 * (1.0F - (1.0F - var4) * par1);
        float var8;
        float var9;
        float var10;
        switch (var3) {
            case 0:
                var8 = par2;
                var9 = var7;
                var10 = var5;
                break;
            case 1:
                var8 = var6;
                var9 = par2;
                var10 = var5;
                break;
            case 2:
                var8 = var5;
                var9 = par2;
                var10 = var7;
                break;
            case 3:
                var8 = var5;
                var9 = var6;
                var10 = par2;
                break;
            case 4:
                var8 = var7;
                var9 = var5;
                var10 = par2;
                break;
            case 5:
                var8 = par2;
                var9 = var5;
                var10 = var6;
                break;
            default:
                throw new RuntimeException(
                    "Something went wrong when converting from HSV to RGB. Input was "
                        + par0
                        + ", "
                        + par1
                        + ", "
                        + par2
                );
        }

        int var11 = clamp_int((int)(var8 * 255.0F), 0, 255);
        int var12 = clamp_int((int)(var9 * 255.0F), 0, 255);
        int var13 = clamp_int((int)(var10 * 255.0F), 0, 255);
        return var11 << 16 | var12 << 8 | var13;
    }

    static {
        for (int var0 = 0; var0 < BF_SIN_COUNT; var0++) {
            BF_sinFull[var0] = (float)Math.sin(
                (var0 + Math.min(1, var0 % (BF_SIN_COUNT / 4)) * 0.5) / BF_SIN_COUNT * BF_radFull
            );
        }

        for (int var5 = 0; var5 < 65536; var5++) {
            SIN_TABLE[var5] = (float)Math.sin(var5 * Math.PI * 2.0 / 65536.0);
        }

        for (int var6 = 0; var6 < SIN_TABLE_FAST.length; var6++) {
            SIN_TABLE_FAST[var6] = MathUtils.roundToFloat(Math.sin(var6 * Math.PI * 2.0 / 4096.0));
        }

        multiplyDeBruijnBitPosition = new int[]{
            0,
            1,
            28,
            2,
            29,
            14,
            24,
            3,
            30,
            22,
            20,
            15,
            25,
            17,
            4,
            8,
            31,
            27,
            13,
            23,
            21,
            19,
            16,
            7,
            26,
            12,
            18,
            6,
            11,
            5,
            10,
            9
        };
        field_181163_d = Double.longBitsToDouble(4805340802404319232L);
        field_181164_e = new double[257];
        field_181165_f = new double[257];

        for (int var7 = 0; var7 < 257; var7++) {
            double var1 = var7 / 256.0;
            double var3 = Math.asin(var1);
            field_181165_f[var7] = Math.cos(var3);
            field_181164_e[var7] = var3;
        }
    }
}
