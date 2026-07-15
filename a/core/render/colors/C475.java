package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class C475 implements C387 {
   private static final C449 f3068 = new C449("gradientMask");
   private static final C449 f3069 = new C449("gradient");

   public static void drawGradient(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Color var7, Color var8) {
      ScaledResolution var9 = C333.getScaledResolution();
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.startBlend();
      f3069.init();

      try {
         f3069.setUniformf(
            "location", var0 * var9.getScaleFactor(), Minecraft.getMinecraft().displayHeight - var3 * var9.getScaleFactor() - var1 * var9.getScaleFactor()
         );
         f3069.setUniformf("rectSize", var2 * var9.getScaleFactor(), var3 * var9.getScaleFactor());
         f3069.setUniformf("color1", var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, var4);
         f3069.setUniformf("color2", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var4);
         f3069.setUniformf("color3", var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var4);
         f3069.setUniformf("color4", var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F, var4);
         C449.drawQuads(var0, var1, var2, var3);
      } finally {
         f3069.unload();
         C258.endBlend();
      }
   }

   public static void drawGradient(float var0, float var1, float var2, float var3, Color var4, Color var5, Color var6, Color var7) {
      ScaledResolution var8 = C333.getScaledResolution();
      C333.resetColor();
      C258.startBlend();
      f3069.init();

      try {
         f3069.setUniformf(
            "location", var0 * var8.getScaleFactor(), Minecraft.getMinecraft().displayHeight - var3 * var8.getScaleFactor() - var1 * var8.getScaleFactor()
         );
         f3069.setUniformf("rectSize", var2 * var8.getScaleFactor(), var3 * var8.getScaleFactor());
         f3069.setUniformf("color1", var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
         f3069.setUniformf("color2", var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, var5.getAlpha() / 255.0F);
         f3069.setUniformf("color3", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
         f3069.setUniformf("color4", var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha() / 255.0F);
         C449.drawQuads(var0, var1, var2, var3);
      } finally {
         f3069.unload();
         C258.endBlend();
      }
   }

   public static void drawGradientLR(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      drawGradient(var0, var1, var2, var3, var4, var5, var5, var6, var6);
   }

   public static void drawGradientTB(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      drawGradient(var0, var1, var2, var3, var4, var6, var5, var6, var5);
   }

   public static void applyGradientHorizontal(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Runnable var7) {
      applyGradient(var0, var1, var2, var3, var4, var5, var5, var6, var6, var7);
   }

   public static void applyGradientVertical(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Runnable var7) {
      applyGradient(var0, var1, var2, var3, var4, var6, var5, var6, var5, var7);
   }

   public static void applyGradientCornerRL(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Runnable var7) {
      Color var8 = C132.interpolateColorC(var6, var5, 0.5F);
      applyGradient(var0, var1, var2, var3, var4, var5, var8, var8, var6, var7);
   }

   public static void applyGradientCornerLR(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Runnable var7) {
      Color var8 = C132.interpolateColorC(var5, var6, 0.5F);
      applyGradient(var0, var1, var2, var3, var4, var8, var6, var5, var8, var7);
   }

   public static void applyGradient(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Color var7, Color var8, Runnable var9) {
      C333.resetColor();
      C258.startBlend();
      f3068.init();

      try {
         ScaledResolution var10 = C333.getScaledResolution();
         f3068.setUniformf(
            "location", var0 * var10.getScaleFactor(), Minecraft.getMinecraft().displayHeight - var3 * var10.getScaleFactor() - var1 * var10.getScaleFactor()
         );
         f3068.setUniformf("rectSize", var2 * var10.getScaleFactor(), var3 * var10.getScaleFactor());
         f3068.setUniformf("alpha", var4);
         f3068.setUniformi("tex", 0);
         f3068.setUniformf("color1", var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F);
         f3068.setUniformf("color2", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F);
         f3068.setUniformf("color3", var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F);
         f3068.setUniformf("color4", var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F);
         var9.run();
      } finally {
         f3068.unload();
         C258.endBlend();
      }
   }
}
