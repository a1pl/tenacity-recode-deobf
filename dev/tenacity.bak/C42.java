package dev.tenacity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class C42 {
    public static final DecimalFormat DF_0 = new DecimalFormat("0");
    public static final DecimalFormat DF_1 = new DecimalFormat("0.0");
    public static final DecimalFormat DF_2 = new DecimalFormat("0.00");
    public static final DecimalFormat DF_1D = new DecimalFormat("0.#");
    public static final DecimalFormat DF_2D = new DecimalFormat("0.##");
    public static final SecureRandom secureRandom = new SecureRandom();

    public static int getRandomInRange(int par0, int par1) {
        return (int)(Math.random() * (par1 - par0) + par0);
    }

    public static double[] yawPos(double par0) {
        return yawPos(Minecraft.getMinecraft().thePlayer.rotationYaw * MathHelper.deg2Rad, par0);
    }

    public static double[] yawPos(float par0, double par1) {
        return new double[]{-MathHelper.sin(par0) * par1, MathHelper.cos(par0) * par1};
    }

    public static float getRandomInRange(float par0, float par1) {
        return secureRandom.nextFloat() * (par1 - par0) + par0;
    }

    public static double getRandomInRange(double par0, double par1) {
        return par0 == par1 ? par0 : secureRandom.nextDouble() * (par1 - par0) + par0;
    }

    public static int getRandomNumberUsingNextInt(int par0, int par1) {
        Random var2 = new Random();
        return var2.nextInt(par1 - par0) + par0;
    }

    public static double lerp(double par0, double par1, double par2) {
        return (1.0 - par21) * par0 + par21 * par2;
    }

    public static double interpolate(double par0, double par1, double par2) {
        return par0 + (par2 - par0) * par21;
    }

    public static float interpolateFloat(float par0, float par1, double par2) {
        return (float)(par0 + (par1 - par0) * par2);
    }

    public static int interpolateInt(int par0, int par1, double par2) {
        return (int)(par0 + (par1 - par0) * par2);
    }

    public static float calculateGaussianValue(float par0, float par1) {
        double var2 = 1.0 / Math.sqrt((Math.PI * 2) * (par1 * par1));
        return (float)(var2 * Math.exp(-(par0 * par0) / (2.0 * (par1 * par1))));
    }

    public static double roundToHalf(double par0) {
        return Math.round(par0 * 2.0) / 2.0;
    }

    @Deprecated
    public static double round(double par0, double par1) {
        return round(par0, (int)par1);
    }

    public static double round(double par0, int par1) {
        if (par1 < 0) {
            throw new IllegalArgumentException();
        }

        BigDecimal var3 = new BigDecimal(par0);
        var3 = var3.setScale(par1, RoundingMode.HALF_UP);
        return var3.doubleValue();
    }

    public static String round(String par0, int par1) {
        if (par1 < 0) {
            throw new IllegalArgumentException();
        }

        BigDecimal var2 = new BigDecimal(par0);
        var2 = var2.stripTrailingZeros();
        var2 = var2.setScale(par1, RoundingMode.HALF_UP);
        return var2.toString();
    }

    public static float getRandomFloat(float par0, float par1) {
        return secureRandom.nextFloat() * (par0 - par1) + par1;
    }

    public static int getNumberOfDecimalPlace(double par0) {
        BigDecimal var2 = new BigDecimal(par0);
        return Math.max(0, var2.stripTrailingZeros().scale());
    }
}
