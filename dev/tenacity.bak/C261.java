package dev.tenacity;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class C261 {
    public static int[] enabledCaps = new int[32];

    public static void enableDepth() {
        GlStateManager.enableDepth();
        GlStateManager.depthMask(true);
    }

    public static void disableDepth() {
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
    }

    public static void enableCaps(int... par0) {
        for (int var4 : par0) {
            GL11.glEnable(var4);
        }

        enabledCaps = par0;
    }

    public static void disableCaps() {
        for (int var3 : enabledCaps) {
            GL11.glDisable(var3);
        }
    }

    public static void startBlend() {
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
    }

    public static void endBlend() {
        GlStateManager.disableBlend();
    }

    public static void setup2DRendering(boolean par0) {
        if (par0) {
            startBlend();
        }

        GlStateManager.disableTexture2D();
    }

    public static void setup2DRendering() {
        setup2DRendering(true);
    }

    public static void end2DRendering() {
        GlStateManager.enableTexture2D();
        endBlend();
    }

    public static void startRotate(float par0, float par1, float par2) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(par0, par1, 0.0F);
        GlStateManager.rotate(par2, 0.0F, 0.0F, -1.0F);
        GlStateManager.translate(-par0, -par1, 0.0F);
    }

    public static void endRotate() {
        GlStateManager.popMatrix();
    }
}
