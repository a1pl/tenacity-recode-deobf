package net.minecraft.client.gui;

import dev.tenacity.utils.font.FontUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.font.AbstractFontRenderer;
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
    public static float zLevel;

    protected AbstractFontRenderer getFont() {
        return HUDMod.customFont.isEnabled() ? FontUtil.tenacityFont20 : Minecraft.getMinecraft().fontRendererObj;
    }

    protected void drawHorizontalLine(int par0, int par1, int par2, int par3) {
        if (par1 < par0) {
            int var5 = par0;
            par0 = par1;
            par1 = var5;
        }

        drawRect(par0, par2, par1 + 1, par2 + 1, par3);
    }

    protected void drawVerticalLine(int par0, int par1, int par2, int par3) {
        if (par2 < par1) {
            int var5 = par1;
            par1 = par2;
            par2 = var5;
        }

        drawRect(par0, par1 + 1, par0 + 1, par2, par3);
    }

    public static void drawRect2(double par0, double par1, double par2, double par3, int par4) {
        RenderUtil.resetColor();
        RenderUtil.setAlphaLimit(0.0F);
        GLUtil.setup2DRendering(true);
        Tessellator var9 = Tessellator.getInstance();
        WorldRenderer var10 = var9.getWorldRenderer();
        var10.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var10.pos(par0, par2, 0.0).color(par4).endVertex();
        var10.pos(par0, par2 + par3, 0.0).color(par4).endVertex();
        var10.pos(par0 + par4, par2 + par3, 0.0).color(par4).endVertex();
        var10.pos(par0 + par4, par2, 0.0).color(par4).endVertex();
        var9.draw();
        GLUtil.end2DRendering();
    }

    public static void drawRect(double par0, double par1, double par2, double par3, int par4) {
        if (par0 < par4) {
            double var9 = par0;
            par0 = (double)par4;
            par4 = (int)var9;
        }

        if (par2 < par3) {
            double var11 = par2;
            par2 = par3;
            par3 = var11;
        }

        RenderUtil.resetColor();
        RenderUtil.setAlphaLimit(0.0F);
        GLUtil.setup2DRendering(true);
        Tessellator var12 = Tessellator.getInstance();
        WorldRenderer var10 = var12.getWorldRenderer();
        var10.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var10.pos(par0, par3, 0.0).color(par4).endVertex();
        var10.pos((double)par4, par3, 0.0).color(par4).endVertex();
        var10.pos((double)par4, par2, 0.0).color(par4).endVertex();
        var10.pos(par0, par2, 0.0).color(par4).endVertex();
        var12.draw();
        GLUtil.end2DRendering();
    }

    public static void drawGradientRectSideways2(double par0, double par1, double par2, double par3, int par4, int par5) {
        drawGradientRectSideways(par0, par2, par0 + par4, par2 + par3, par4, par5);
    }

    public static void drawGradientRectSideways(double par0, double par1, double par2, double par3, int par4, int par5) {
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        RenderUtil.setAlphaLimit(0.0F);
        RenderUtil.resetColor();
        GLUtil.setup2DRendering(true);
        GlStateManager.shadeModel(7425);
        var11.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var11.pos((double)par4, par2, zLevel).color(par5).endVertex();
        var11.pos(par0, par2, zLevel).color(par4).endVertex();
        var11.pos(par0, par3, zLevel).color(par4).endVertex();
        var11.pos((double)par4, par3, zLevel).color(par5).endVertex();
        var10.draw();
        GlStateManager.shadeModel(7424);
        GLUtil.end2DRendering();
    }

    public static void drawGradientRect2(double par0, double par1, double par2, double par3, int par4, int par5) {
        drawGradientRect(par0, par2, par0 + par4, par2 + par3, par4, par5);
    }

    public static void drawGradientRect(double par0, double par1, double par2, double par3, int par4, int par5) {
        RenderUtil.setAlphaLimit(0.0F);
        RenderUtil.resetColor();
        GLUtil.setup2DRendering(true);
        GlStateManager.shadeModel(7425);
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        var11.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var11.pos((double)par4, par2, zLevel).color(par4).endVertex();
        var11.pos(par0, par2, zLevel).color(par4).endVertex();
        var11.pos(par0, par3, zLevel).color(par5).endVertex();
        var11.pos((double)par4, par3, zLevel).color(par5).endVertex();
        var10.draw();
        GlStateManager.shadeModel(7424);
        GLUtil.end2DRendering();
    }

    public void drawCenteredString(IFontRenderer par0, String par1, int par2, int par3, int par4) {
        par0.drawStringWithShadow(par1, par2 - par0.getStringWidth(par1) / 2.0F, par3, par4);
    }

    public void drawString(IFontRenderer par0, String par1, int par2, int par3, int par4) {
        par0.drawStringWithShadow(par1, par2, par3, par4);
    }

    public void drawTexturedModalRect(int par0, int par1, int par2, int par3, int par4, int par5) {
        float var7 = 0.00390625F;
        float var8 = 0.00390625F;
        Tessellator var9 = Tessellator.getInstance();
        WorldRenderer var10 = var9.getWorldRenderer();
        var10.begin(7, DefaultVertexFormats.POSITION_TEX);
        var10.pos(par0, par1 + par5, zLevel).tex(par2 * var7, (par3 + par5) * var8).endVertex();
        var10.pos(par0 + par4, par1 + par5, zLevel).tex((par2 + par4) * var7, (par3 + par5) * var8).endVertex();
        var10.pos(par0 + par4, par1, zLevel).tex((par2 + par4) * var7, par3 * var8).endVertex();
        var10.pos(par0, par1, zLevel).tex(par2 * var7, par3 * var8).endVertex();
        var9.draw();
    }

    public static void drawTexturedModalRect(float par0, float par1, int par2, int par3, int par4, int par5) {
        float var6 = 0.00390625F;
        float var7 = 0.00390625F;
        Tessellator var8 = Tessellator.getInstance();
        WorldRenderer var9 = var8.getWorldRenderer();
        var9.begin(7, DefaultVertexFormats.POSITION_TEX);
        var9.pos(par0 + 0.0F, par1 + par5, zLevel).tex(par2 * var6, (par3 + par5) * var7).endVertex();
        var9.pos(par0 + par4, par1 + par5, zLevel).tex((par2 + par4) * var6, (par3 + par5) * var7).endVertex();
        var9.pos(par0 + par4, par1 + 0.0F, zLevel).tex((par2 + par4) * var6, par3 * var7).endVertex();
        var9.pos(par0 + 0.0F, par1 + 0.0F, zLevel).tex(par2 * var6, par3 * var7).endVertex();
        var8.draw();
    }

    public void drawTexturedModalRect(int par0, int par1, TextureAtlasSprite par2, int par3, int par4) {
        Tessellator var6 = Tessellator.getInstance();
        WorldRenderer var7 = var6.getWorldRenderer();
        var7.begin(7, DefaultVertexFormats.POSITION_TEX);
        var7.pos(par0, par1 + par4, zLevel).tex(par2.getMinU(), par2.getMaxV()).endVertex();
        var7.pos(par0 + par3, par1 + par4, zLevel).tex(par2.getMaxU(), par2.getMaxV()).endVertex();
        var7.pos(par0 + par3, par1, zLevel).tex(par2.getMaxU(), par2.getMinV()).endVertex();
        var7.pos(par0, par1, zLevel).tex(par2.getMinU(), par2.getMinV()).endVertex();
        var6.draw();
    }

    public static void drawModalRectWithCustomSizedTexture(
        float par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var8 = 1.0F / par6;
        float var9 = 1.0F / par7;
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        var11.begin(7, DefaultVertexFormats.POSITION_TEX);
        var11.pos(par0, par1 + par5, 0.0).tex(par2 * var8, (par3 + par5) * var9).endVertex();
        var11.pos(par0 + par4, par1 + par5, 0.0).tex((par2 + par4) * var8, (par3 + par5) * var9).endVertex();
        var11.pos(par0 + par4, par1, 0.0).tex((par2 + par4) * var8, par3 * var9).endVertex();
        var11.pos(par0, par1, 0.0).tex(par2 * var8, par3 * var9).endVertex();
        var10.draw();
    }

    public static void drawScaledCustomSizeModalRect(
        float par0,
        float par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8,
        float par9
    ) {
        float var10 = 1.0F / par8;
        float var11 = 1.0F / par9;
        Tessellator var12 = Tessellator.getInstance();
        WorldRenderer var13 = var12.getWorldRenderer();
        var13.begin(7, DefaultVertexFormats.POSITION_TEX);
        var13.pos(par0, par1 + par7, 0.0).tex(par2 * var10, (par3 + par5) * var11).endVertex();
        var13.pos(par0 + par6, par1 + par7, 0.0).tex((par2 + par4) * var10, (par3 + par5) * var11).endVertex();
        var13.pos(par0 + par6, par1, 0.0).tex((par2 + par4) * var10, par3 * var11).endVertex();
        var13.pos(par0, par1, 0.0).tex(par2 * var10, par3 * var11).endVertex();
        var12.draw();
    }
}
