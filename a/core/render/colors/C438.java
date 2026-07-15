package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class C438 {
   public static C449 roundedShader = new C449("roundedRect");
   public static C449 roundedOutlineShader = new C449("roundRectOutline");
   private static final C449 f2725 = new C449("roundRectTexture");
   private static final C449 f2726 = new C449("roundedRectGradient");

   public static void drawRound(float var0, float var1, float var2, float var3, float var4, Color var5) {
      drawRound(var0, var1, var2, var3, var4, false, var5);
   }

   public static void drawGradientHorizontal(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      drawGradientRound(var0, var1, var2, var3, var4, var5, var5, var6, var6);
   }

   public static void drawGradientVertical(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      drawGradientRound(var0, var1, var2, var3, var4, var6, var5, var6, var5);
   }

   public static void drawGradientCornerLR(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Color var7 = C132.interpolateColorC(var5, var6, 0.5F);
      drawGradientRound(var0, var1, var2, var3, var4, var7, var5, var6, var7);
   }

   public static void drawGradientCornerRL(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Color var7 = C132.interpolateColorC(var6, var5, 0.5F);
      drawGradientRound(var0, var1, var2, var3, var4, var5, var7, var7, var6);
   }

   public static void drawGradientRound(float var0, float var1, float var2, float var3, float var4, Color var5, Color var6, Color var7, Color var8) {
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.startBlend();
      f2726.init();

      try {
         m2740(var0, var1, var2, var3, var4, f2726);
         f2726.setUniformf("color1", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
         f2726.setUniformf("color2", var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, var5.getAlpha() / 255.0F);
         f2726.setUniformf("color3", var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F, var8.getAlpha() / 255.0F);
         f2726.setUniformf("color4", var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha() / 255.0F);
         C449.drawQuads(var0 - 1.0F, var1 - 1.0F, var2 + 2.0F, var3 + 2.0F);
      } finally {
         f2726.unload();
         C258.endBlend();
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void drawRound(float var0, float var1, float var2, float var3, float var4, boolean var5, Color var6) {
      C333.resetColor();
      C258.startBlend();
      GL11.glBlendFunc(770, 771);
      C333.setAlphaLimit(0.0F);
      roundedShader.init();
      boolean var12 = false /* VF: Semaphore variable */;

      C449 var10000;
      String var10001;
      int[] var10002;
      int[] var10003;
      byte var10004;
      byte var10005;
      label53: {
         label52: {
            try {
               var12 = true;
               m2740(var0, var1, var2, var3, var4, roundedShader);
               var10000 = roundedShader;
               var10001 = "blur";
               var10002 = new int[1];
               var10003 = var10002;
               var10004 = 0;
               if (var5) {
                  var12 = false;
                  break label52;
               }

               var12 = false;
            } finally {
               if (var12) {
                  roundedShader.unload();
                  C258.endBlend();
               }
            }

            var10005 = 0;
            break label53;
         }

         var10005 = 1;
      }

      try {
         var10003[var10004] = var10005;
         var10000.setUniformi(var10001, var10002);
         roundedShader.setUniformf("color", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
         C449.drawQuads(var0 - 1.0F, var1 - 1.0F, var2 + 2.0F, var3 + 2.0F);
      } finally {
         roundedShader.unload();
         C258.endBlend();
      }
   }

   public static void drawRoundOutline(float var0, float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      C333.resetColor();
      C258.startBlend();
      GL11.glBlendFunc(770, 771);
      C333.setAlphaLimit(0.0F);
      roundedOutlineShader.init();

      try {
         ScaledResolution var8 = C333.getScaledResolution();
         m2740(var0, var1, var2, var3, var4, roundedOutlineShader);
         roundedOutlineShader.setUniformf("outlineThickness", var5 * var8.getScaleFactor());
         roundedOutlineShader.setUniformf("color", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
         roundedOutlineShader.setUniformf("outlineColor", var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha() / 255.0F);
         C449.drawQuads(var0 - (2.0F + var5), var1 - (2.0F + var5), var2 + (4.0F + var5 * 2.0F), var3 + (4.0F + var5 * 2.0F));
      } finally {
         roundedOutlineShader.unload();
         C258.endBlend();
      }
   }

   public static void drawRoundTextured(float var0, float var1, float var2, float var3, float var4, float var5) {
      C333.resetColor();
      C333.setAlphaLimit(0.0F);
      C258.startBlend();
      f2725.init();

      try {
         f2725.setUniformi("textureIn", 0);
         m2740(var0, var1, var2, var3, var4, f2725);
         f2725.setUniformf("alpha", var5);
         C449.drawQuads(var0 - 1.0F, var1 - 1.0F, var2 + 2.0F, var3 + 2.0F);
      } finally {
         f2725.unload();
         C258.endBlend();
      }
   }

   private static void m2740(float var0, float var1, float var2, float var3, float var4, C449 var5) {
      ScaledResolution var6 = C333.getScaledResolution();
      var5.setUniformf(
         "location", var0 * var6.getScaleFactor(), Minecraft.getMinecraft().displayHeight - var3 * var6.getScaleFactor() - var1 * var6.getScaleFactor()
      );
      var5.setUniformf("rectSize", var2 * var6.getScaleFactor(), var3 * var6.getScaleFactor());
      var5.setUniformf("radius", var4 * var6.getScaleFactor());
   }
}
