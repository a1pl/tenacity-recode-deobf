package a.core.render.colors;

import java.awt.Color;
import java.awt.image.BufferedImage;

public class C132 {
   public static Color tripleColor(int var0) {
      return tripleColor(var0, 1.0F);
   }

   public static Color tripleColor(int var0, float var1) {
      var1 = Math.min(1.0F, Math.max(0.0F, var1));
      return new Color(var0, var0, var0, (int)(255.0F * var1));
   }

   public static Color[] getAnalogousColor(Color var0) {
      Color[] var1 = new Color[2];
      float[] var2 = Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), null);
      float var4 = var2[0] + 0.083333336F;
      var1[0] = new Color(Color.HSBtoRGB(var4, var2[1], var2[2]));
      float var5 = var2[0] - 0.083333336F;
      var1[1] = new Color(Color.HSBtoRGB(var5, var2[1], var2[2]));
      return var1;
   }

   public static Color getRandomColor() {
      return new Color(Color.HSBtoRGB((float)Math.random(), (float)(0.5 + Math.random() / 2.0), (float)(0.5 + Math.random() / 2.0)));
   }

   public static Color hslToRGB(float[] var0) {
      float var1;
      float var2;
      float var3;
      if (var0[1] == 0.0F) {
         var3 = 1.0F;
         var2 = 1.0F;
         var1 = 1.0F;
      } else {
         float var4 = var0[2] < 0.5 ? var0[2] * (1.0F + var0[1]) : var0[2] + var0[1] - var0[2] * var0[1];
         float var5 = 2.0F * var0[2] - var4;
         var1 = hueToRGB(var5, var4, var0[0] + 0.33333334F);
         var2 = hueToRGB(var5, var4, var0[0]);
         var3 = hueToRGB(var5, var4, var0[0] - 0.33333334F);
      }

      var1 *= 255.0F;
      var2 *= 255.0F;
      var3 *= 255.0F;
      return new Color((int)var1, (int)var2, (int)var3);
   }

   public static float hueToRGB(float var0, float var1, float var2) {
      float var3 = var2;
      if (var2 < 0.0F) {
         var3 = var2 + 1.0F;
      }

      if (var3 > 1.0F) {
         var3--;
      }

      if (var3 < 0.16666667F) {
         return var0 + (var1 - var0) * 6.0F * var3;
      } else if (var3 < 0.5F) {
         return var1;
      } else {
         return var3 < 0.6666667F ? var0 + (var1 - var0) * (0.6666667F - var3) * 6.0F : var0;
      }
   }

   public static float[] rgbToHSL(Color var0) {
      float var1 = var0.getRed() / 255.0F;
      float var2 = var0.getGreen() / 255.0F;
      float var3 = var0.getBlue() / 255.0F;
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

   public static Color imitateTransparency(Color var0, Color var1, float var2) {
      return new Color(interpolateColor(var0, var1, 255.0F * var2 / 255.0F));
   }

   public static int applyOpacity(int var0, float var1) {
      Color var2 = new Color(var0);
      return applyOpacity(var2, var1).getRGB();
   }

   public static Color applyOpacity(Color var0, float var1) {
      var1 = Math.min(1.0F, Math.max(0.0F, var1));
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), (int)(var0.getAlpha() * var1));
   }

   public static Color darker(Color var0, float var1) {
      return new Color(
         Math.max((int)(var0.getRed() * var1), 0), Math.max((int)(var0.getGreen() * var1), 0), Math.max((int)(var0.getBlue() * var1), 0), var0.getAlpha()
      );
   }

   public static Color brighter(Color var0, float var1) {
      int var2 = var0.getRed();
      int var3 = var0.getGreen();
      int var4 = var0.getBlue();
      int var5 = var0.getAlpha();
      int var6 = (int)(1.0 / (1.0 - var1));
      if (var2 == 0 && var3 == 0 && var4 == 0) {
         return new Color(var6, var6, var6, var5);
      } else {
         if (var2 > 0 && var2 < var6) {
            var2 = var6;
         }

         if (var3 > 0 && var3 < var6) {
            var3 = var6;
         }

         if (var4 > 0 && var4 < var6) {
            var4 = var6;
         }

         return new Color(Math.min((int)(var2 / var1), 255), Math.min((int)(var3 / var1), 255), Math.min((int)(var4 / var1), 255), var5);
      }
   }

   public static Color averageColor(BufferedImage var0, int var1, int var2, int var3) {
      int[] var4 = new int[3];
      int var5 = 0;

      while (var5 < var1) {
         for (int var6 = 0; var6 < var2; var6 += var3) {
            Color var7 = new Color(var0.getRGB(var5, var6));
            var4[0] += var7.getRed();
            var4[1] += var7.getGreen();
            var4[2] += var7.getBlue();
         }

         var5 += var3;
      }

      var5 = var1 * var2 / (var3 * var3);
      return new Color(var4[0] / var5, var4[1] / var5, var4[2] / var5);
   }

   public static Color rainbow(int var0, int var1, float var2, float var3, float var4) {
      int var5 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      float var6 = var5 / 360.0F;
      Color var7 = new Color(Color.HSBtoRGB(var6, var2, var3));
      return new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.max(0, Math.min(255, (int)(var4 * 255.0F))));
   }

   public static Color interpolateColorsBackAndForth(int var0, int var1, Color var2, Color var3, boolean var4) {
      int var5 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      var5 = (var5 >= 180 ? 360 - var5 : var5) * 2;
      return var4 ? interpolateColorHue(var2, var3, var5 / 360.0F) : interpolateColorC(var2, var3, var5 / 360.0F);
   }

   public static int interpolateColor(Color var0, Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      return interpolateColorC(var0, var1, var2).getRGB();
   }

   public static int interpolateColor(int var0, int var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      Color var3 = new Color(var0);
      Color var4 = new Color(var1);
      return interpolateColorC(var3, var4, var2).getRGB();
   }

   public static Color interpolateColorC(Color var0, Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      return new Color(
         C42.interpolateInt(var0.getRed(), var1.getRed(), var2),
         C42.interpolateInt(var0.getGreen(), var1.getGreen(), var2),
         C42.interpolateInt(var0.getBlue(), var1.getBlue(), var2),
         C42.interpolateInt(var0.getAlpha(), var1.getAlpha(), var2)
      );
   }

   public static Color interpolateColorHue(Color var0, Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      float[] var3 = Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), null);
      float[] var4 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      Color var5 = Color.getHSBColor(
         C42.interpolateFloat(var3[0], var4[0], var2), C42.interpolateFloat(var3[1], var4[1], var2), C42.interpolateFloat(var3[2], var4[2], var2)
      );
      return applyOpacity(var5, C42.interpolateInt(var0.getAlpha(), var1.getAlpha(), var2) / 255.0F);
   }

   public static Color fade(int var0, int var1, Color var2, float var3) {
      float[] var4 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      int var5 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      var5 = (var5 > 180 ? 360 - var5 : var5) + 180;
      Color var6 = new Color(Color.HSBtoRGB(var4[0], var4[1], var5 / 360.0F));
      return new Color(var6.getRed(), var6.getGreen(), var6.getBlue(), Math.max(0, Math.min(255, (int)(var3 * 255.0F))));
   }

   private static float m550(int var0, int var1) {
      int var2 = (int)((System.currentTimeMillis() / var1 + var0) % 360L);
      return ((var2 > 180 ? 360 - var2 : var2) + 180) / 360.0F;
   }

   public static int[] createColorArray(int var0) {
      return new int[]{m551(var0, 16), m551(var0, 8), m551(var0, 0), m551(var0, 24)};
   }

   public static int getOppositeColor(int var0) {
      int var1 = m551(var0, 0);
      int var2 = m551(var0, 8);
      int var3 = m551(var0, 16);
      int var4 = m551(var0, 24);
      var1 = 255 - var1;
      var2 = 255 - var2;
      var3 = 255 - var3;
      return var1 + (var2 << 8) + (var3 << 16) + (var4 << 24);
   }

   public static Color getOppositeColor(Color var0) {
      return new Color(getOppositeColor(var0.getRGB()));
   }

   private static int m551(int var0, int var1) {
      return var0 >> var1 & 0xFF;
   }
}
