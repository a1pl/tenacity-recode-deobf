package a.core.util;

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

   public static int getRandomInRange(int var0, int var1) {
      return (int)(Math.random() * (var1 - var0) + var0);
   }

   public static double[] yawPos(double var0) {
      return yawPos(Minecraft.getMinecraft().thePlayer.rotationYaw * MathHelper.deg2Rad, var0);
   }

   public static double[] yawPos(float var0, double var1) {
      return new double[]{-MathHelper.sin(var0) * var1, MathHelper.cos(var0) * var1};
   }

   public static float getRandomInRange(float var0, float var1) {
      return secureRandom.nextFloat() * (var1 - var0) + var0;
   }

   public static double getRandomInRange(double var0, double var2) {
      return var0 == var2 ? var0 : secureRandom.nextDouble() * (var2 - var0) + var0;
   }

   public static int getRandomNumberUsingNextInt(int var0, int var1) {
      Random var2 = new Random();
      return var2.nextInt(var1 - var0) + var0;
   }

   public static double lerp(double var0, double var2, double var4) {
      return (1.0 - var4) * var0 + var4 * var2;
   }

   public static double interpolate(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static float interpolateFloat(float var0, float var1, double var2) {
      return (float)(var0 + (var1 - var0) * var2);
   }

   public static int interpolateInt(int var0, int var1, double var2) {
      return (int)(var0 + (var1 - var0) * var2);
   }

   public static float calculateGaussianValue(float var0, float var1) {
      double var2 = 1.0 / Math.sqrt((Math.PI * 2) * (var1 * var1));
      return (float)(var2 * Math.exp(-(var0 * var0) / (2.0 * (var1 * var1))));
   }

   public static double roundToHalf(double var0) {
      return Math.round(var0 * 2.0) / 2.0;
   }

   @Deprecated
   public static double round(double var0, double var2) {
      return round(var0, (int)var2);
   }

   public static double round(double var0, int var2) {
      if (var2 < 0) {
         throw new IllegalArgumentException();
      } else {
         BigDecimal var3 = new BigDecimal(var0);
         var3 = var3.setScale(var2, RoundingMode.HALF_UP);
         return var3.doubleValue();
      }
   }

   public static String round(String var0, int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      } else {
         BigDecimal var2 = new BigDecimal(var0);
         var2 = var2.stripTrailingZeros();
         var2 = var2.setScale(var1, RoundingMode.HALF_UP);
         return var2.toString();
      }
   }

   public static float getRandomFloat(float var0, float var1) {
      return secureRandom.nextFloat() * (var0 - var1) + var1;
   }

   public static int getNumberOfDecimalPlace(double var0) {
      BigDecimal var2 = new BigDecimal(var0);
      return Math.max(0, var2.stripTrailingZeros().scale());
   }
}
