package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C48 implements C387 {
   private static int f230;
   private static ResourceLocation f231;
   private static Framebuffer f232;
   static ResourceLocation image = new ResourceLocation("Tenacity/splashscreen.png");
   private static int f233;
   private static C148 f234;
   private static C148 f235;
   private static C148 f236;
   private static C148 f237;
   private static C148 f238;

   public static void continueCount() {
      continueCount(true);
   }

   public static void continueCount(boolean var0) {
      m168();
      if (var0) {
         f233++;
      }
   }

   private static void m168() {
      ScaledResolution var0 = new ScaledResolution(Minecraft.getMinecraft());
      int var1 = var0.getScaleFactor();
      f232 = C333.createFrameBuffer(f232);
      f232.framebufferClear();
      f232.bindFramebuffer(true);
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      GlStateManager.ortho(0.0, var0.getScaledWidth(), var0.getScaledHeight(), 0.0, 1000.0, 3000.0);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      GlStateManager.translate(0.0F, 0.0F, -2000.0F);
      GlStateManager.disableLighting();
      GlStateManager.disableFog();
      GlStateManager.disableDepth();
      GlStateManager.enableTexture2D();
      GlStateManager.color(0.0F, 0.0F, 0.0F, 0.0F);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      drawSplashBackground(var0.getScaledWidth(), var0.getScaledHeight(), 1.0F);
      C333.resetColor();
      GL11.glEnable(3042);
      C333.setAlphaLimit(0.0F);
      C213 var2 = tenacityBoldFont80;
      if (f233 > 3) {
         f233 = 0;
      }

      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < f233; var4++) {
         var3.append(".");
      }

      var2.drawCenteredString("Authenticating" + var3, var0.getScaledWidth() / 2.0F, var2.getMiddleOfBox(var0.getScaledHeight()), -1);
      f232.unbindFramebuffer();
      f232.framebufferRender(var0.getScaledWidth() * var1, var0.getScaledHeight() * var1);
      C333.setAlphaLimit(1.0F);
      Minecraft.getMinecraft().updateDisplay();
   }

   private static void m169(float var0, float var1) {
      Gui.drawRect2(0.0, 0.0, var0, var1, Color.BLACK.getRGB());
      if (f234 == null) {
         f234 = new C324(600, 1.0);
         f235 = new C324(600, 1.0);
      }

      drawSplashBackground(var0, var1, 1.0F);
      C213 var2 = tenacityBoldFont80;
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < f233; var4++) {
         var3.append(".");
      }

      var2.drawCenteredString("Authenticating" + var3, var0 / 2.0F, var2.getMiddleOfBox(var1), C132.applyOpacity(-1, 1.0F - f234.getOutput().floatValue()));
      float var15 = f237 != null && f237.getDirection().backwards() ? 1.0F - f237.getOutput().floatValue() : 0.0F;
      float var5 = var2.getMiddleOfBox(var1) - 40.0F - 48.0F * var15;
      var2.drawCenteredString("Tenacity", var0 / 2.0F, var5, C132.applyOpacity(-1, f235.getOutput().floatValue()));
      if (f235.isDone() && f236 == null) {
         f236 = new C43(500, 1.0, 2.0F);
      }

      if (f236 != null) {
         float var6 = tenacityFont32.getStringWidth("5.12.4") / 2.0F;
         float var7 = var0 / 2.0F + var2.getStringWidth("Tenacity") / 2.0F - var6;
         float var8 = tenacityFont32.getMiddleOfBox(var1) - 57.0F - 48.0F * var15;
         C333.scaleStart(var7 + var6, var8 + tenacityFont32.getHeight() / 2.0F, f236.getOutput().floatValue());
         tenacityFont32.drawSmoothString("5.12.4", var7, var8, C132.applyOpacity(-1, f236.getOutput().floatValue()));
         C333.scaleEnd();
      }

      if (f237 == null) {
         if (f235.isDone()) {
            f237 = new C324(250, 1.0);
            f238 = new C324(1800, 1.0);
         }
      } else {
         float var16 = var2.getStringWidth("Tenacity") + 10.0F;
         float var17 = var0 / 2.0F - var16 / 2.0F;
         float var9 = var1 / 2.0F - 2.5F;
         float var10 = f237.getOutput().floatValue();
         C438.drawRound(var17, var1 / 2.0F - 2.5F, var16, 5.0F, 2.25F, C132.tripleColor(50, var10));
         float var11 = f238.getOutput().floatValue();
         Color var12 = C132.interpolateColorC(C359.INSTANCE.getClientColor(), C359.INSTANCE.getAlternateClientColor(), var11);
         Color var13 = C132.interpolateColorC(C359.INSTANCE.getAlternateClientColor(), C359.INSTANCE.getClientColor(), var11);
         C438.drawGradientHorizontal(var17, var9, var16 * var11, 5.0F, 2.25F, C132.applyOpacity(var12, var10), C132.applyOpacity(var13, var10));
         float var14 = f238.getDirection().forwards() ? f238.getOutput().floatValue() : 1.0F;
         tenacityFont18.drawCenteredString("by xootw and dotory", var0 / 2.0F, var5 + 42.0F, C132.applyOpacity(-1, var14));
         if (f237.finished(C155.FORWARDS) && f238.finished(C155.FORWARDS)) {
            f237.changeDirection();
         }
      }
   }

   public static void drawScreen() {
      ScaledResolution var0 = new ScaledResolution(Minecraft.getMinecraft());
      int var1 = var0.getScaleFactor();
      f232 = C333.createFrameBuffer(f232);

      while (f237 == null || !f237.finished(C155.BACKWARDS)) {
         f232.framebufferClear();
         f232.bindFramebuffer(true);
         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, var0.getScaledWidth(), var0.getScaledHeight(), 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.loadIdentity();
         GlStateManager.translate(0.0F, 0.0F, -2000.0F);
         GlStateManager.disableLighting();
         GlStateManager.disableFog();
         GlStateManager.disableDepth();
         GlStateManager.enableTexture2D();
         GlStateManager.color(0.0F, 0.0F, 0.0F, 0.0F);
         GlStateManager.enableBlend();
         GlStateManager.blendFunc(770, 771);
         m169(var0.getScaledWidth(), var0.getScaledHeight());
         f232.unbindFramebuffer();
         f232.framebufferRender(var0.getScaledWidth() * var1, var0.getScaledHeight() * var1);
         C333.setAlphaLimit(1.0F);
         Minecraft.getMinecraft().updateDisplay();
      }
   }

   public static void drawSplashBackground(float var0, float var1, float var2) {
      C333.resetColor();
      GlStateManager.color(1.0F, 1.0F, 1.0F, var2);
      mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/splashscreen.png"));
      Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 0.0F, 0.0F, var0, var1, var0, var1);
   }
}
