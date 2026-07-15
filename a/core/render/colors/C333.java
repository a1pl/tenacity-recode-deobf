package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C333 implements C387 {
   private static ScaledResolution f2063;
   private static int f2064 = -1;
   private static int f2065 = -1;
   private static int f2066 = -1;
   public static double ticks = 0.0;
   public static long lastFrame = 0L;

   public static ScaledResolution getScaledResolution() {
      int var0 = mc.gameSettings.guiScale;
      if (f2063 == null || mc.displayWidth != f2064 || mc.displayHeight != f2065 || var0 != f2066) {
         f2063 = new ScaledResolution(mc);
         f2064 = mc.displayWidth;
         f2065 = mc.displayHeight;
         f2066 = var0;
      }

      return f2063;
   }

   public static Framebuffer createFrameBuffer(Framebuffer var0) {
      return createFrameBuffer(var0, false);
   }

   public static Framebuffer createFrameBuffer(Framebuffer var0, boolean var1) {
      if (needsNewFramebuffer(var0)) {
         if (var0 != null) {
            var0.deleteFramebuffer();
         }

         return new Framebuffer(mc.displayWidth, mc.displayHeight, var1);
      } else {
         return var0;
      }
   }

   public static boolean needsNewFramebuffer(Framebuffer var0) {
      return var0 == null || var0.framebufferWidth != mc.displayWidth || var0.framebufferHeight != mc.displayHeight;
   }

   public static void drawTracerLine(Entity var0, float var1, Color var2, float var3) {
      float var4 = mc.timer.renderPartialTicks;
      GL11.glPushMatrix();
      GL11.glLoadIdentity();
      mc.entityRenderer.orientCamera(var4);
      double[] var5 = C169.getInterpolatedPos(var0);
      GL11.glDisable(2929);
      C258.setup2DRendering();
      double var6 = var5[1] + var0.height / 2.0F;
      GL11.glEnable(2848);
      GL11.glLineWidth(var1);
      GL11.glBegin(3);
      color(var2.getRGB(), var3);
      GL11.glVertex3d(var5[0], var6, var5[2]);
      GL11.glVertex3d(0.0, mc.thePlayer.getEyeHeight(), 0.0);
      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glEnable(2929);
      C258.end2DRendering();
      GL11.glPopMatrix();
   }

   public static void drawMicrosoftLogo(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var2 / 2.0F - var3;
      int var6 = (int)(255.0F * var4);
      Gui.drawRect2(var0, var1, var5, var5, new Color(244, 83, 38, var6).getRGB());
      Gui.drawRect2(var0 + var5 + var3, var1, var5, var5, new Color(130, 188, 6, var6).getRGB());
      Gui.drawRect2(var0, var1 + var3 + var5, var5, var5, new Color(5, 166, 241, var6).getRGB());
      Gui.drawRect2(var0 + var5 + var3, var1 + var3 + var5, var5, var5, new Color(254, 186, 7, var6).getRGB());
   }

   public static void drawMicrosoftLogo(float var0, float var1, float var2, float var3) {
      drawMicrosoftLogo(var0, var1, var2, var3, 1.0F);
   }

   public static void drawImage(ResourceLocation var0, float var1, float var2, float var3, float var4) {
      C258.startBlend();
      mc.getTextureManager().bindTexture(var0);
      Gui.drawModalRectWithCustomSizedTexture(var1, var2, 0.0F, 0.0F, var3, var4, var3, var4);
      C258.endBlend();
   }

   public static void fixBlendIssues() {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, 0.0F);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
   }

   public static void drawUnfilledCircle(double var0, double var2, float var4, float var5, int var6) {
      C258.setup2DRendering();
      color(var6);
      GL11.glLineWidth(var5);
      GL11.glEnable(2848);
      GL11.glBegin(2);

      for (int var7 = 0; var7 <= 360; var7++) {
         GL11.glVertex2d(var0 + Math.sin(var7 * 3.141526 / 180.0) * var4, var2 + Math.cos(var7 * 3.141526 / 180.0) * var4);
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      C258.end2DRendering();
   }

   public static void drawCircle(Entity var0, float var1, double var2, int var4, float var5) {
      ticks = ticks + 0.004 * (System.currentTimeMillis() - lastFrame);
      lastFrame = System.currentTimeMillis();
      GL11.glPushMatrix();
      GL11.glDisable(3553);
      GL11.glEnable(3042);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GL11.glShadeModel(7425);
      GlStateManager.disableCull();
      double var6 = C42.interpolate(var0.lastTickPosX, var0.posX, mc.timer.renderPartialTicks) - mc.getRenderManager().renderPosX;
      double var8 = C42.interpolate(var0.lastTickPosY, var0.posY, mc.timer.renderPartialTicks) - mc.getRenderManager().renderPosY + Math.sin(ticks) + 1.0;
      double var10 = C42.interpolate(var0.lastTickPosZ, var0.posZ, mc.timer.renderPartialTicks) - mc.getRenderManager().renderPosZ;
      GL11.glBegin(5);

      for (float var12 = 0.0F; var12 < Math.PI * 2; var12 = (float)(var12 + 0.09817477042468103)) {
         double var13 = var6 + var2 * Math.cos(var12);
         double var15 = var10 + var2 * Math.sin(var12);
         color(var4, 0.0F);
         GL11.glVertex3d(var13, var8 - Math.sin(ticks + 1.0) / 2.7F, var15);
         color(var4, 0.52F * var5);
         GL11.glVertex3d(var13, var8, var15);
      }

      GL11.glEnd();
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GL11.glLineWidth(1.5F);
      GL11.glBegin(3);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      color(var4, 0.5F * var5);

      for (int var17 = 0; var17 <= 180; var17++) {
         GL11.glVertex3d(var6 - Math.sin(var17 * MathHelper.PI2 / 90.0F) * var2, var8, var10 + Math.cos(var17 * MathHelper.PI2 / 90.0F) * var2);
      }

      GL11.glEnd();
      GL11.glShadeModel(7424);
      GL11.glDepthMask(true);
      GL11.glEnable(2929);
      GlStateManager.enableCull();
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glPopMatrix();
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void drawFilledCircleNoGL(int var0, int var1, double var2, int var4, int var5) {
      resetColor();
      setAlphaLimit(0.0F);
      C258.setup2DRendering();
      color(var4);
      GL11.glBegin(6);

      for (int var6 = 0; var6 <= 360 / var5; var6++) {
         double var7 = Math.sin(var6 * var5 * Math.PI / 180.0) * var2;
         double var9 = Math.cos(var6 * var5 * Math.PI / 180.0) * var2;
         GL11.glVertex2d(var0 + var7, var1 + var9);
      }

      GL11.glEnd();
      C258.end2DRendering();
   }

   public static void renderBoundingBox(EntityLivingBase var0, Color var1, float var2) {
      AxisAlignedBB var3 = C169.getInterpolatedBoundingBox(var0);
      GlStateManager.pushMatrix();
      C258.setup2DRendering();
      C258.enableCaps(3042, 2832, 2881, 2848);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GL11.glLineWidth(3.0F);
      float var4 = 0.3F * var2;
      GL11.glColor4f(var1.getRed(), var1.getGreen(), var1.getBlue(), var4);
      color(var1.getRGB(), var4);
      RenderGlobal.renderCustomBoundingBox(var3, true, true);
      GL11.glDepthMask(true);
      GL11.glEnable(2929);
      C258.disableCaps();
      C258.end2DRendering();
      GlStateManager.popMatrix();
   }

   public static void circleNoSmoothRGB(double var0, double var2, double var4, int var6) {
      var4 /= 2.0;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glDisable(2884);
      color(var6);
      GL11.glBegin(6);

      for (double var7 = 0.0; var7 <= 360.0; var7++) {
         double var9 = var7 * (Math.PI * 2) / 360.0;
         GL11.glVertex2d(var0 + var4 * Math.cos(var9) + var4, var2 + var4 * Math.sin(var9) + var4);
      }

      GL11.glEnd();
      GL11.glEnable(2884);
      GL11.glEnable(3553);
   }

   public static void drawBorderedRect(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      Gui.drawRect2(var0, var1, var2, var3, var5);
      GL11.glEnable(2848);
      color(var6);
      C258.setup2DRendering();
      GL11.glLineWidth(var4);
      float var7 = (float)(var4 * 0.19);
      GL11.glBegin(1);
      GL11.glVertex2d(var0, var1 - var7);
      GL11.glVertex2d(var0, var1 + var3 + var7);
      GL11.glVertex2d(var0 + var2, var1 + var3 + var7);
      GL11.glVertex2d(var0 + var2, var1 - var7);
      GL11.glVertex2d(var0, var1);
      GL11.glVertex2d(var0 + var2, var1);
      GL11.glVertex2d(var0, var1 + var3);
      GL11.glVertex2d(var0 + var2, var1 + var3);
      GL11.glEnd();
      C258.end2DRendering();
      GL11.glDisable(2848);
   }

   public static void renderRoundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
      drawGoodCircle(var0 + var4, var1 + var4, var4, var5);
      drawGoodCircle(var0 + var2 - var4, var1 + var4, var4, var5);
      drawGoodCircle(var0 + var4, var1 + var3 - var4, var4, var5);
      drawGoodCircle(var0 + var2 - var4, var1 + var3 - var4, var4, var5);
      Gui.drawRect2(var0 + var4, var1, var2 - var4 * 2.0F, var3, var5);
      Gui.drawRect2(var0, var1 + var4, var2, var3 - var4 * 2.0F, var5);
   }

   public static void scaleStart(float var0, float var1, float var2) {
      GL11.glPushMatrix();
      GL11.glTranslatef(var0, var1, 0.0F);
      GL11.glScalef(var2, var2, 1.0F);
      GL11.glTranslatef(-var0, -var1, 0.0F);
   }

   public static void scaleEnd() {
      GL11.glPopMatrix();
   }

   public static void drawGoodCircle(double var0, double var2, float var4, int var5) {
      color(var5);
      C258.setup2DRendering();
      GL11.glEnable(2832);
      GL11.glHint(3153, 4354);
      GL11.glPointSize(var4 * (2 * mc.gameSettings.guiScale));
      GL11.glBegin(0);
      GL11.glVertex2d(var0, var2);
      GL11.glEnd();
      C258.end2DRendering();
   }

   public static void fakeCircleGlow(float var0, float var1, float var2, Color var3, float var4) {
      setAlphaLimit(0.0F);
      GL11.glShadeModel(7425);
      C258.setup2DRendering();
      color(var3.getRGB(), var4);
      GL11.glBegin(6);
      GL11.glVertex2d(var0, var1);
      color(var3.getRGB(), 0.0F);

      for (int var5 = 0; var5 <= 100; var5++) {
         double var6 = var5 * 0.06283 + 3.1415;
         double var8 = Math.sin(var6) * var2;
         double var10 = Math.cos(var6) * var2;
         GL11.glVertex2d(var0 + var8, var1 + var10);
      }

      GL11.glEnd();
      C258.end2DRendering();
      GL11.glShadeModel(7424);
      setAlphaLimit(1.0F);
   }

   public static double animate(double var0, double var2, double var4) {
      boolean var6 = var0 > var2;
      if (var4 < 0.0) {
         var4 = 0.0;
      } else if (var4 > 1.0) {
         var4 = 1.0;
      }

      double var7 = Math.max(var0, var2) - Math.min(var0, var2);
      double var9 = var7 * var4;
      return var2 + (var6 ? var9 : -var9);
   }

   public static void rotateStart(float var0, float var1, float var2, float var3, float var4) {
      GL11.glPushMatrix();
      var0 += var2 / 2.0F;
      var1 += var3 / 3.0F;
      GL11.glTranslatef(var0, var1, 0.0F);
      GL11.glRotatef(var4, 0.0F, 0.0F, 1.0F);
      GL11.glTranslatef(-var0, -var1, 0.0F);
   }

   public static void rotateStartReal(float var0, float var1, float var2, float var3, float var4) {
      GL11.glPushMatrix();
      GL11.glTranslatef(var0, var1, 0.0F);
      GL11.glRotatef(var4, 0.0F, 0.0F, 1.0F);
      GL11.glTranslatef(-var0, -var1, 0.0F);
   }

   public static void rotateEnd() {
      GL11.glPopMatrix();
   }

   public static void drawClickGuiArrow(float var0, float var1, float var2, C148 var3, int var4) {
      GL11.glTranslatef(var0, var1, 0.0F);
      color(var4);
      C258.setup2DRendering();
      GL11.glBegin(5);
      double var5 = C42.interpolate(0.0, var2 / 2.0, var3.getOutput().floatValue());
      if (var3.getOutput().floatValue() >= 0.48) {
         GL11.glVertex2d(var2 / 2.0F, C42.interpolate(var2 / 2.0, 0.0, var3.getOutput().floatValue()));
      }

      GL11.glVertex2d(0.0, var5);
      if (var3.getOutput().floatValue() < 0.48) {
         GL11.glVertex2d(var2 / 2.0F, C42.interpolate(var2 / 2.0, 0.0, var3.getOutput().floatValue()));
      }

      GL11.glVertex2d(var2, var5);
      GL11.glEnd();
      C258.end2DRendering();
      GL11.glTranslatef(-var0, -var1, 0.0F);
   }

   public static void drawCircleNotSmooth(double var0, double var2, double var4, int var6) {
      var4 /= 2.0;
      C258.setup2DRendering();
      GL11.glDisable(2884);
      color(var6);
      GL11.glBegin(6);

      for (double var7 = 0.0; var7 <= 360.0; var7++) {
         double var9 = var7 * 0.01745;
         GL11.glVertex2d(var0 + var4 * Math.cos(var9) + var4, var2 + var4 * Math.sin(var9) + var4);
      }

      GL11.glEnd();
      GL11.glEnable(2884);
      C258.end2DRendering();
   }

   public static void scissor(double var0, double var2, double var4, double var6, Runnable var8) {
      GL11.glEnable(3089);
      scissor(var0, var2, var4, var6);
      var8.run();
      GL11.glDisable(3089);
   }

   public static void scissor(double var0, double var2, double var4, double var6) {
      ScaledResolution var8 = getScaledResolution();
      double var9 = var8.getScaleFactor();
      double var11 = var6 * var9;
      double var13 = (var8.getScaledHeight() - var2) * var9;
      double var15 = var0 * var9;
      double var17 = var4 * var9;
      GL11.glScissor((int)var15, (int)(var13 - var11), (int)var17, (int)var11);
   }

   public static void scissorStart(double var0, double var2, double var4, double var6) {
      GL11.glEnable(3089);
      ScaledResolution var8 = getScaledResolution();
      double var9 = var8.getScaleFactor();
      double var11 = var6 * var9;
      double var13 = (var8.getScaledHeight() - var2) * var9;
      double var15 = var0 * var9;
      double var17 = var4 * var9;
      GL11.glScissor((int)var15, (int)(var13 - var11), (int)var17, (int)var11);
   }

   public static void scissorEnd() {
      GL11.glDisable(3089);
   }

   public static void setAlphaLimit(float var0) {
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, (float)(var0 * 0.01));
   }

   public static void color(int var0, float var1) {
      float var2 = (var0 >> 16 & 0xFF) / 255.0F;
      float var3 = (var0 >> 8 & 0xFF) / 255.0F;
      float var4 = (var0 & 0xFF) / 255.0F;
      GlStateManager.color(var2, var3, var4, var1);
   }

   public static void color(int var0) {
      color(var0, (var0 >> 24 & 0xFF) / 255.0F);
   }

   public static void bindTexture(int var0) {
      GL11.glBindTexture(3553, var0);
   }

   public static void resetColor() {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static boolean isHovered(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var0 >= var2 && var1 >= var3 && var0 < var2 + var4 && var1 < var3 + var5;
   }

   public static void drawGradientRect(double var0, double var2, double var4, double var6, int var8, int var9) {
      C258.setup2DRendering();
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glPushMatrix();
      GL11.glBegin(7);
      color(var8);
      GL11.glVertex2d(var0, var2);
      GL11.glVertex2d(var0, var6);
      color(var9);
      GL11.glVertex2d(var4, var6);
      GL11.glVertex2d(var4, var2);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glDisable(2848);
      C258.end2DRendering();
      resetColor();
   }

   public static void drawGradientRectBordered(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int var12, int var13) {
      drawGradientRect(var0 + var8, var2 + var8, var4 - var8, var6 - var8, var10, var11);
      drawGradientRect(var0 + var8, var2, var4 - var8, var2 + var8, var12, var13);
      drawGradientRect(var0, var2, var0 + var8, var6, var12, var13);
      drawGradientRect(var4 - var8, var2, var4, var6, var12, var13);
      drawGradientRect(var0 + var8, var6 - var8, var4 - var8, var6, var12, var13);
   }

   public static void drawEntityBox(EntityLivingBase var0, int var1, int var2, int var3) {
      renderBoundingBox(var0, new Color(var1, var2, var3), 1.0F);
   }

   public static void enableRenderState() {
      GL11.glPushMatrix();
      GL11.glEnable(2848);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glDepthMask(false);
   }

   public static void disableRenderState() {
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glPopMatrix();
      resetColor();
   }
}
