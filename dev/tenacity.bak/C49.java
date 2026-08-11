package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C49 implements C389 {
    private static int f265;
    private static ResourceLocation f266;
    private static Framebuffer f267;
    static ResourceLocation image = new ResourceLocation("Tenacity/splashscreen.png");
    private static int f268;
    private static C148 f269;
    private static C148 f270;
    private static C148 f271;
    private static C148 f272;
    private static C148 f273;

    public static void continueCount() {
        continueCount(true);
    }

    public static void continueCount(boolean par0) {
        m191();
        if (par0) {
            f268++;
        }
    }

    private static void m191() {
        ScaledResolution var0 = new ScaledResolution(Minecraft.getMinecraft());
        int var1 = var0.getScaleFactor();
        f267 = C335.createFrameBuffer(f267);
        f267.framebufferClear();
        f267.bindFramebuffer(true);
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
        C335.resetColor();
        GL11.glEnable(3042);
        C335.setAlphaLimit(0.0F);
        C215 var2 = tenacityBoldFont80;
        if (f268 > 3) {
            f268 = 0;
        }

        StringBuilder var3 = new StringBuilder();

        for (int var4 = 0; var4 < f268; var4++) {
            var3.append(".");
        }

        var2.drawCenteredString(
            "Authenticating" + var3, var0.getScaledWidth() / 2.0F, var2.getMiddleOfBox(var0.getScaledHeight()), -1
        );
        f267.unbindFramebuffer();
        f267.framebufferRender(var0.getScaledWidth() * var1, var0.getScaledHeight() * var1);
        C335.setAlphaLimit(1.0F);
        Minecraft.getMinecraft().updateDisplay();
    }

    private static void m192(float par0, float par1) {
        Gui.drawRect2(0.0, 0.0, par0, par1, Color.BLACK.getRGB());
        if (f269 == null) {
            f269 = new C326(600, 1.0);
            f270 = new C326(600, 1.0);
        }

        drawSplashBackground(par0, par1, 1.0F);
        C215 var2 = tenacityBoldFont80;
        StringBuilder var3 = new StringBuilder();

        for (int var4 = 0; var4 < f268; var4++) {
            var3.append(".");
        }

        var2.drawCenteredString(
            "Authenticating" + var3,
            par0 / 2.0F,
            var2.getMiddleOfBox(par1),
            C132.applyOpacity(-1, 1.0F - f269.getOutput().floatValue())
        );
        float var15 = f272 != null && f272.getDirection().backwards() ? 1.0F - f272.getOutput().floatValue() : 0.0F;
        float var5 = var2.getMiddleOfBox(par1) - 40.0F - 48.0F * var15;
        var2.drawCenteredString("Tenacity", par0 / 2.0F, var5, C132.applyOpacity(-1, f270.getOutput().floatValue()));
        if (f270.isDone() && f271 == null) {
            f271 = new C44(500, 1.0, 2.0F);
        }

        if (f271 != null) {
            float var6 = tenacityFont32.getStringWidth("5.12.6") / 2.0F;
            float var7 = par0 / 2.0F + var2.getStringWidth("Tenacity") / 2.0F - var6;
            float var8 = tenacityFont32.getMiddleOfBox(par1) - 57.0F - 48.0F * var15;
            C335.scaleStart(var7 + var6, var8 + tenacityFont32.getHeight() / 2.0F, f271.getOutput().floatValue());
            tenacityFont32.drawSmoothString("5.12.6", var7, var8, C132.applyOpacity(-1, f271.getOutput().floatValue()));
            C335.scaleEnd();
        }

        if (f272 == null) {
            if (f270.isDone()) {
                f272 = new C326(250, 1.0);
                f273 = new C326(1800, 1.0);
            }
        } else {
            float var16 = var2.getStringWidth("Tenacity") + 10.0F;
            float var17 = 5.0F;
            float var18 = par0 / 2.0F - var16 / 2.0F;
            float var9 = par1 / 2.0F - var17 / 2.0F;
            float var10 = f272.getOutput().floatValue();
            C441.drawRound(
                var18, par1 / 2.0F - var17 / 2.0F, var16, var17, var17 / 2.0F - 0.25F, C132.tripleColor(50, var10)
            );
            float var11 = f273.getOutput().floatValue();
            Color var12 = C132.interpolateColorC(
                C361.INSTANCE.getClientColor(), C361.INSTANCE.getAlternateClientColor(), var11
            );
            Color var13 = C132.interpolateColorC(
                C361.INSTANCE.getAlternateClientColor(), C361.INSTANCE.getClientColor(), var11
            );
            C441.drawGradientHorizontal(
                var18,
                var9,
                var16 * var11,
                var17,
                var17 / 2.0F - 0.25F,
                C132.applyOpacity(var12, var10),
                C132.applyOpacity(var13, var10)
            );
            float var14 = f273.getDirection().forwards() ? f273.getOutput().floatValue() : 1.0F;
            tenacityFont18.drawCenteredString(
                "by xootw and dotory", par0 / 2.0F, var5 + 42.0F, C132.applyOpacity(-1, var14)
            );
            if (f272.finished(C155.FORWARDS) && f273.finished(C155.FORWARDS)) {
                f272.changeDirection();
            }
        }
    }

    public static void drawScreen() {
        ScaledResolution var0 = new ScaledResolution(Minecraft.getMinecraft());
        int var1 = var0.getScaleFactor();
        f267 = C335.createFrameBuffer(f267);

        while (f272 == null || !f272.finished(C155.BACKWARDS)) {
            f267.framebufferClear();
            f267.bindFramebuffer(true);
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
            m192(var0.getScaledWidth(), var0.getScaledHeight());
            f267.unbindFramebuffer();
            f267.framebufferRender(var0.getScaledWidth() * var1, var0.getScaledHeight() * var1);
            C335.setAlphaLimit(1.0F);
            Minecraft.getMinecraft().updateDisplay();
        }
    }

    public static void drawSplashBackground(float par0, float par1, float par2) {
        C335.resetColor();
        GlStateManager.color(1.0F, 1.0F, 1.0F, par2);
        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/splashscreen.png"));
        Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 0.0F, 0.0F, par0, par1, par0, par1);
    }
}
