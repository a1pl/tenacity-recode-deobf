package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class C441 {
    public static C452 roundedShader = new C452("roundedRect");
    public static C452 roundedOutlineShader = new C452("roundRectOutline");
    private static final C452 f2771 = new C452("roundRectTexture");
    private static final C452 f2772 = new C452("roundedRectGradient");

    public static void drawRound(float par0, float par1, float par2, float par3, float par4, Color par5) {
        drawRound(par0, par1, par2, par3, par4, false, par5);
    }

    public static void drawGradientHorizontal(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        drawGradientRound(par0, par1, par2, par3, par4, par5, par5, par6, par6);
    }

    public static void drawGradientVertical(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        drawGradientRound(par0, par1, par2, par3, par4, par6, par5, par6, par5);
    }

    public static void drawGradientCornerLR(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        Color var7 = C132.interpolateColorC(par5, par6, 0.5F);
        drawGradientRound(par0, par1, par2, par3, par4, var7, par5, par6, var7);
    }

    public static void drawGradientCornerRL(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        Color var7 = C132.interpolateColorC(par6, par5, 0.5F);
        drawGradientRound(par0, par1, par2, par3, par4, par5, var7, var7, par6);
    }

    public static void drawGradientRound(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Color par7, Color par8
    ) {
        C335.setAlphaLimit(0.0F);
        C335.resetColor();
        C261.startBlend();
        f2772.init();

        try {
            m2798(par0, par1, par2, par3, par4, f2772);
            f2772.setUniformf(
                "color1",
                par6.getRed() / 255.0F,
                par6.getGreen() / 255.0F,
                par6.getBlue() / 255.0F,
                par6.getAlpha() / 255.0F
            );
            f2772.setUniformf(
                "color2",
                par5.getRed() / 255.0F,
                par5.getGreen() / 255.0F,
                par5.getBlue() / 255.0F,
                par5.getAlpha() / 255.0F
            );
            f2772.setUniformf(
                "color3",
                par8.getRed() / 255.0F,
                par8.getGreen() / 255.0F,
                par8.getBlue() / 255.0F,
                par8.getAlpha() / 255.0F
            );
            f2772.setUniformf(
                "color4",
                par7.getRed() / 255.0F,
                par7.getGreen() / 255.0F,
                par7.getBlue() / 255.0F,
                par7.getAlpha() / 255.0F
            );
            C452.drawQuads(par0 - 1.0F, par1 - 1.0F, par2 + 2.0F, par3 + 2.0F);
        } finally {
            f2772.unload();
            C261.endBlend();
        }
    }

    public static void drawRound(float par0, float par1, float par2, float par3, float par4, boolean par5, Color par6) {
        C335.resetColor();
        C261.startBlend();
        GL11.glBlendFunc(770, 771);
        C335.setAlphaLimit(0.0F);
        roundedShader.init();

        try {
            m2798(par0, par1, par2, par3, par4, roundedShader);
            roundedShader.setUniformi("blur", par5 ? 1 : 0);
            roundedShader.setUniformf(
                "color",
                par6.getRed() / 255.0F,
                par6.getGreen() / 255.0F,
                par6.getBlue() / 255.0F,
                par6.getAlpha() / 255.0F
            );
            C452.drawQuads(par0 - 1.0F, par1 - 1.0F, par2 + 2.0F, par3 + 2.0F);
        } finally {
            roundedShader.unload();
            C261.endBlend();
        }
    }

    public static void drawRoundOutline(
        float par0, float par1, float par2, float par3, float par4, float par5, Color par6, Color par7
    ) {
        C335.resetColor();
        C261.startBlend();
        GL11.glBlendFunc(770, 771);
        C335.setAlphaLimit(0.0F);
        roundedOutlineShader.init();

        try {
            ScaledResolution var8 = C335.getScaledResolution();
            m2798(par0, par1, par2, par3, par4, roundedOutlineShader);
            roundedOutlineShader.setUniformf("outlineThickness", par5 * var8.getScaleFactor());
            roundedOutlineShader.setUniformf(
                "color",
                par6.getRed() / 255.0F,
                par6.getGreen() / 255.0F,
                par6.getBlue() / 255.0F,
                par6.getAlpha() / 255.0F
            );
            roundedOutlineShader.setUniformf(
                "outlineColor",
                par7.getRed() / 255.0F,
                par7.getGreen() / 255.0F,
                par7.getBlue() / 255.0F,
                par7.getAlpha() / 255.0F
            );
            C452.drawQuads(
                par0 - (2.0F + par5), par1 - (2.0F + par5), par2 + (4.0F + par5 * 2.0F), par3 + (4.0F + par5 * 2.0F)
            );
        } finally {
            roundedOutlineShader.unload();
            C261.endBlend();
        }
    }

    public static void drawRoundTextured(float par0, float par1, float par2, float par3, float par4, float par5) {
        C335.resetColor();
        C335.setAlphaLimit(0.0F);
        C261.startBlend();
        f2771.init();

        try {
            f2771.setUniformi("textureIn", 0);
            m2798(par0, par1, par2, par3, par4, f2771);
            f2771.setUniformf("alpha", par5);
            C452.drawQuads(par0 - 1.0F, par1 - 1.0F, par2 + 2.0F, par3 + 2.0F);
        } finally {
            f2771.unload();
            C261.endBlend();
        }
    }

    private static void m2798(float par0, float par1, float par2, float par3, float par4, C452 par5) {
        ScaledResolution var6 = C335.getScaledResolution();
        par5.setUniformf(
            "location",
            par0 * var6.getScaleFactor(),
            Minecraft.getMinecraft().displayHeight - par3 * var6.getScaleFactor() - par1 * var6.getScaleFactor()
        );
        par5.setUniformf("rectSize", par2 * var6.getScaleFactor(), par3 * var6.getScaleFactor());
        par5.setUniformf("radius", par4 * var6.getScaleFactor());
    }
}
