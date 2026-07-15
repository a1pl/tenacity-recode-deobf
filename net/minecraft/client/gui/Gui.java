package net.minecraft.client.gui;

import a.core.enum.C150;
import a.modules.impl.render.C258;
import a.modules.impl.render.C296;
import a.modules.impl.render.C333;
import a.modules.impl.render.C407;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class Gui {
   public static final ResourceLocation optionsBackground = new ResourceLocation("textures/gui/options_background.png");
   public static final ResourceLocation statIcons = new ResourceLocation("textures/gui/container/stats_icons.png");
   public static final ResourceLocation icons = new ResourceLocation("textures/gui/icons.png");

   protected C407 getFont() {
      return (C407)(C296.customFont.isEnabled() ? C150.tenacityFont20 : Minecraft.getMinecraft().fontRendererObj);
   }

   protected void drawHorizontalLine(int var1, int var2, int var3, int var4) {
      if (var2 < var1) {
         int var5 = var1;
         var1 = var2;
         var2 = var5;
      }

      drawRect(var1, var3, var2 + 1, var3 + 1, var4);
   }

   protected void drawVerticalLine(int var1, int var2, int var3, int var4) {
      if (var3 < var2) {
         int var5 = var2;
         var2 = var3;
         var3 = var5;
      }

      drawRect(var1, var2 + 1, var1 + 1, var3, var4);
   }

   public static void drawRect2(double var0, double var2, double var4, double var6, int var8) {
      C333.resetColor();
      C333.setAlphaLimit(0.0F);
      C258.setup2DRendering(true);
      Tessellator var9 = Tessellator.getInstance();
      WorldRenderer var10 = var9.getWorldRenderer();
      var10.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var10.pos(var0, var2, 0.0).color(var8).endVertex();
      var10.pos(var0, var2 + var6, 0.0).color(var8).endVertex();
      var10.pos(var0 + var4, var2 + var6, 0.0).color(var8).endVertex();
      var10.pos(var0 + var4, var2, 0.0).color(var8).endVertex();
      var9.draw();
      C258.end2DRendering();
   }

   public static void drawRect(double var0, double var2, double var4, double var6, int var8) {
      if (var0 < var4) {
         double var9 = var0;
         var0 = var4;
         var4 = var9;
      }

      if (var2 < var6) {
         double var11 = var2;
         var2 = var6;
         var6 = var11;
      }

      C333.resetColor();
      C333.setAlphaLimit(0.0F);
      C258.setup2DRendering(true);
      Tessellator var12 = Tessellator.getInstance();
      WorldRenderer var10 = var12.getWorldRenderer();
      var10.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var10.pos(var0, var6, 0.0).color(var8).endVertex();
      var10.pos(var4, var6, 0.0).color(var8).endVertex();
      var10.pos(var4, var2, 0.0).color(var8).endVertex();
      var10.pos(var0, var2, 0.0).color(var8).endVertex();
      var12.draw();
      C258.end2DRendering();
   }

   public static void drawGradientRectSideways2(double var0, double var2, double var4, double var6, int var8, int var9) {
      drawGradientRectSideways(var0, var2, var0 + var4, var2 + var6, var8, var9);
   }

   public static void drawGradientRectSideways(double var0, double var2, double var4, double var6, int var8, int var9) {
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.setup2DRendering(true);
      GlStateManager.shadeModel(7425);
      var11.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var11.pos(var4, var2, 0.0).color(var9).endVertex();
      var11.pos(var0, var2, 0.0).color(var8).endVertex();
      var11.pos(var0, var6, 0.0).color(var8).endVertex();
      var11.pos(var4, var6, 0.0).color(var9).endVertex();
      var10.draw();
      GlStateManager.shadeModel(7424);
      C258.end2DRendering();
   }

   public static void drawGradientRect2(double var0, double var2, double var4, double var6, int var8, int var9) {
      drawGradientRect(var0, var2, var0 + var4, var2 + var6, var8, var9);
   }

   public static void drawGradientRect(double var0, double var2, double var4, double var6, int var8, int var9) {
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.setup2DRendering(true);
      GlStateManager.shadeModel(7425);
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      var11.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var11.pos(var4, var2, 0.0).color(var8).endVertex();
      var11.pos(var0, var2, 0.0).color(var8).endVertex();
      var11.pos(var0, var6, 0.0).color(var9).endVertex();
      var11.pos(var4, var6, 0.0).color(var9).endVertex();
      var10.draw();
      GlStateManager.shadeModel(7424);
      C258.end2DRendering();
   }

   public void drawCenteredString(IFontRenderer var1, String var2, int var3, int var4, int var5) {
      var1.drawStringWithShadow(var2, var3 - var1.getStringWidth(var2) / 2.0F, var4, var5);
   }

   public void drawString(IFontRenderer var1, String var2, int var3, int var4, int var5) {
      var1.drawStringWithShadow(var2, var3, var4, var5);
   }

   public void drawTexturedModalRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      Tessellator var9 = Tessellator.getInstance();
      WorldRenderer var10 = var9.getWorldRenderer();
      var10.begin(7, DefaultVertexFormats.POSITION_TEX);
      var10.pos(var1, var2 + var6, 0.0).tex(var3 * 0.00390625F, (var4 + var6) * 0.00390625F).endVertex();
      var10.pos(var1 + var5, var2 + var6, 0.0).tex((var3 + var5) * 0.00390625F, (var4 + var6) * 0.00390625F).endVertex();
      var10.pos(var1 + var5, var2, 0.0).tex((var3 + var5) * 0.00390625F, var4 * 0.00390625F).endVertex();
      var10.pos(var1, var2, 0.0).tex(var3 * 0.00390625F, var4 * 0.00390625F).endVertex();
      var9.draw();
   }

   public static void drawTexturedModalRect(float var0, float var1, int var2, int var3, int var4, int var5) {
      Tessellator var8 = Tessellator.getInstance();
      WorldRenderer var9 = var8.getWorldRenderer();
      var9.begin(7, DefaultVertexFormats.POSITION_TEX);
      var9.pos(var0 + 0.0F, var1 + var5, 0.0).tex(var2 * 0.00390625F, (var3 + var5) * 0.00390625F).endVertex();
      var9.pos(var0 + var4, var1 + var5, 0.0).tex((var2 + var4) * 0.00390625F, (var3 + var5) * 0.00390625F).endVertex();
      var9.pos(var0 + var4, var1 + 0.0F, 0.0).tex((var2 + var4) * 0.00390625F, var3 * 0.00390625F).endVertex();
      var9.pos(var0 + 0.0F, var1 + 0.0F, 0.0).tex(var2 * 0.00390625F, var3 * 0.00390625F).endVertex();
      var8.draw();
   }

   public void drawTexturedModalRect(int var1, int var2, TextureAtlasSprite var3, int var4, int var5) {
      Tessellator var6 = Tessellator.getInstance();
      WorldRenderer var7 = var6.getWorldRenderer();
      var7.begin(7, DefaultVertexFormats.POSITION_TEX);
      var7.pos(var1, var2 + var5, 0.0).tex(var3.getMinU(), var3.getMaxV()).endVertex();
      var7.pos(var1 + var4, var2 + var5, 0.0).tex(var3.getMaxU(), var3.getMaxV()).endVertex();
      var7.pos(var1 + var4, var2, 0.0).tex(var3.getMaxU(), var3.getMinV()).endVertex();
      var7.pos(var1, var2, 0.0).tex(var3.getMinU(), var3.getMinV()).endVertex();
      var6.draw();
   }

   public static void drawModalRectWithCustomSizedTexture(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 1.0F / var6;
      float var9 = 1.0F / var7;
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      var11.begin(7, DefaultVertexFormats.POSITION_TEX);
      var11.pos(var0, var1 + var5, 0.0).tex(var2 * var8, (var3 + var5) * var9).endVertex();
      var11.pos(var0 + var4, var1 + var5, 0.0).tex((var2 + var4) * var8, (var3 + var5) * var9).endVertex();
      var11.pos(var0 + var4, var1, 0.0).tex((var2 + var4) * var8, var3 * var9).endVertex();
      var11.pos(var0, var1, 0.0).tex(var2 * var8, var3 * var9).endVertex();
      var10.draw();
   }

   public static void drawScaledCustomSizeModalRect(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      float var10 = 1.0F / var8;
      float var11 = 1.0F / var9;
      Tessellator var12 = Tessellator.getInstance();
      WorldRenderer var13 = var12.getWorldRenderer();
      var13.begin(7, DefaultVertexFormats.POSITION_TEX);
      var13.pos(var0, var1 + var7, 0.0).tex(var2 * var10, (var3 + var5) * var11).endVertex();
      var13.pos(var0 + var6, var1 + var7, 0.0).tex((var2 + var4) * var10, (var3 + var5) * var11).endVertex();
      var13.pos(var0 + var6, var1, 0.0).tex((var2 + var4) * var10, var3 * var11).endVertex();
      var13.pos(var0, var1, 0.0).tex(var2 * var10, var3 * var11).endVertex();
      var12.draw();
   }
}
