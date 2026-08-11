package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class C478 implements C389 {
    private static final C452 f3125 = new C452("gradientMask");
    private static final C452 f3126 = new C452("gradient");

    public static void drawGradient(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Color par7, Color par8
    ) {
        ScaledResolution var9 = C335.getScaledResolution();
        C335.setAlphaLimit(0.0F);
        C335.resetColor();
        C261.startBlend();
        f3126.init();

        try {
            f3126.setUniformf(
                "location",
                par0 * var9.getScaleFactor(),
                Minecraft.getMinecraft().displayHeight - par3 * var9.getScaleFactor() - par1 * var9.getScaleFactor()
            );
            f3126.setUniformf("rectSize", par2 * var9.getScaleFactor(), par3 * var9.getScaleFactor());
            f3126.setUniformf("color1", par5.getRed() / 255.0F, par5.getGreen() / 255.0F, par5.getBlue() / 255.0F, par4);
            f3126.setUniformf("color2", par6.getRed() / 255.0F, par6.getGreen() / 255.0F, par6.getBlue() / 255.0F, par4);
            f3126.setUniformf("color3", par7.getRed() / 255.0F, par7.getGreen() / 255.0F, par7.getBlue() / 255.0F, par4);
            f3126.setUniformf("color4", par8.getRed() / 255.0F, par8.getGreen() / 255.0F, par8.getBlue() / 255.0F, par4);
            C452.drawQuads(par0, par1, par2, par3);
        } finally {
            f3126.unload();
            C261.endBlend();
        }
    }

    public static void drawGradient(
        float par0, float par1, float par2, float par3, Color par4, Color par5, Color par6, Color par7
    ) {
        ScaledResolution var8 = C335.getScaledResolution();
        C335.resetColor();
        C261.startBlend();
        f3126.init();

        try {
            f3126.setUniformf(
                "location",
                par0 * var8.getScaleFactor(),
                Minecraft.getMinecraft().displayHeight - par3 * var8.getScaleFactor() - par1 * var8.getScaleFactor()
            );
            f3126.setUniformf("rectSize", par2 * var8.getScaleFactor(), par3 * var8.getScaleFactor());
            f3126.setUniformf(
                "color1",
                par4.getRed() / 255.0F,
                par4.getGreen() / 255.0F,
                par4.getBlue() / 255.0F,
                par4.getAlpha() / 255.0F
            );
            f3126.setUniformf(
                "color2",
                par5.getRed() / 255.0F,
                par5.getGreen() / 255.0F,
                par5.getBlue() / 255.0F,
                par5.getAlpha() / 255.0F
            );
            f3126.setUniformf(
                "color3",
                par6.getRed() / 255.0F,
                par6.getGreen() / 255.0F,
                par6.getBlue() / 255.0F,
                par6.getAlpha() / 255.0F
            );
            f3126.setUniformf(
                "color4",
                par7.getRed() / 255.0F,
                par7.getGreen() / 255.0F,
                par7.getBlue() / 255.0F,
                par7.getAlpha() / 255.0F
            );
            C452.drawQuads(par0, par1, par2, par3);
        } finally {
            f3126.unload();
            C261.endBlend();
        }
    }

    public static void drawGradientLR(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        drawGradient(par0, par1, par2, par3, par4, par5, par5, par6, par6);
    }

    public static void drawGradientTB(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        drawGradient(par0, par1, par2, par3, par4, par6, par5, par6, par5);
    }

    public static void applyGradientHorizontal(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Runnable par7
    ) {
        applyGradient(par0, par1, par2, par3, par4, par5, par5, par6, par6, par7);
    }

    public static void applyGradientVertical(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Runnable par7
    ) {
        applyGradient(par0, par1, par2, par3, par4, par6, par5, par6, par5, par7);
    }

    public static void applyGradientCornerRL(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Runnable par7
    ) {
        Color var8 = C132.interpolateColorC(par6, par5, 0.5F);
        applyGradient(par0, par1, par2, par3, par4, par5, var8, var8, par6, par7);
    }

    public static void applyGradientCornerLR(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Runnable par7
    ) {
        Color var8 = C132.interpolateColorC(par5, par6, 0.5F);
        applyGradient(par0, par1, par2, par3, par4, var8, par6, par5, var8, par7);
    }

    public static void applyGradient(
        float par0,
        float par1,
        float par2,
        float par3,
        float par4,
        Color par5,
        Color par6,
        Color par7,
        Color par8,
        Runnable par9
    ) {
        C335.resetColor();
        C261.startBlend();
        f3125.init();

        try {
            ScaledResolution var10 = C335.getScaledResolution();
            f3125.setUniformf(
                "location",
                par0 * var10.getScaleFactor(),
                Minecraft.getMinecraft().displayHeight - par3 * var10.getScaleFactor() - par1 * var10.getScaleFactor()
            );
            f3125.setUniformf("rectSize", par2 * var10.getScaleFactor(), par3 * var10.getScaleFactor());
            f3125.setUniformf("alpha", par4);
            f3125.setUniformi("tex", 0);
            f3125.setUniformf("color1", par5.getRed() / 255.0F, par5.getGreen() / 255.0F, par5.getBlue() / 255.0F);
            f3125.setUniformf("color2", par6.getRed() / 255.0F, par6.getGreen() / 255.0F, par6.getBlue() / 255.0F);
            f3125.setUniformf("color3", par7.getRed() / 255.0F, par7.getGreen() / 255.0F, par7.getBlue() / 255.0F);
            f3125.setUniformf("color4", par8.getRed() / 255.0F, par8.getGreen() / 255.0F, par8.getBlue() / 255.0F);
            par9.run();
        } finally {
            f3125.unload();
            C261.endBlend();
        }
    }
}
