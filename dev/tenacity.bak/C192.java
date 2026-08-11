package dev.tenacity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C192 implements C389 {
    public static C452 kawaseDown = new C452("kawaseDown");
    public static C452 kawaseUp = new C452("kawaseUp");
    public static Framebuffer framebuffer = new Framebuffer(1, 1, false);
    private static int f1131;
    private static final List<Framebuffer> f1132 = new ArrayList<>();

    public static void setupUniforms(float par0) {
        kawaseDown.setUniformf("offset", par0, par0);
        kawaseUp.setUniformf("offset", par0, par0);
    }

    private static void m970(float par0) {
        try {
            for (Framebuffer var2 : f1132) {
                try {
                    var2.deleteFramebuffer();
                } catch (Throwable var7) {
                }
            }
        } finally {
            f1132.clear();
        }

        f1132.add(framebuffer = C335.createFrameBuffer(null));

        for (int var9 = 1; var9 <= par0; var9++) {
            Framebuffer var10 = new Framebuffer(
                (int)(mc.displayWidth / Math.pow(2.0, var9)), (int)(mc.displayHeight / Math.pow(2.0, var9)), false
            );
            var10.setFramebufferFilter(9729);
            GlStateManager.bindTexture(var10.framebufferTexture);
            GL11.glTexParameteri(3553, 10242, 33648);
            GL11.glTexParameteri(3553, 10243, 33648);
            GlStateManager.bindTexture(0);
            f1132.add(var10);
        }
    }

    public static void renderBlur(int par0, int par1, int par2) {
        if (f1131 != par1
            || framebuffer.framebufferWidth != mc.displayWidth
            || framebuffer.framebufferHeight != mc.displayHeight) {
            m970(par1);
            f1131 = par1;
        }

        m971(f1132.get(1), mc.getFramebuffer().framebufferTexture, kawaseDown, par2);

        for (int var3 = 1; var3 < par1; var3++) {
            m971(f1132.get(var3 + 1), f1132.get(var3).framebufferTexture, kawaseDown, par2);
        }

        for (int var7 = par1; var7 > 1; var7--) {
            m971(f1132.get(var7 - 1), f1132.get(var7).framebufferTexture, kawaseUp, par2);
        }

        Framebuffer var8 = f1132.get(0);
        var8.framebufferClear();
        var8.bindFramebuffer(false);
        kawaseUp.init();

        try {
            kawaseUp.setUniformf("offset", par2, par2);
            kawaseUp.setUniformi("inTexture", 0);
            kawaseUp.setUniformi("check", 1);
            kawaseUp.setUniformi("textureToCheck", 16);
            kawaseUp.setUniformf("halfpixel", 1.0F / var8.framebufferWidth, 1.0F / var8.framebufferHeight);
            kawaseUp.setUniformf("iResolution", var8.framebufferWidth, var8.framebufferHeight);
            GL13.glActiveTexture(34000);
            C335.bindTexture(par0);
            GL13.glActiveTexture(33984);
            C335.bindTexture(f1132.get(1).framebufferTexture);
            C452.drawQuads();
        } finally {
            kawaseUp.unload();
        }

        mc.getFramebuffer().bindFramebuffer(true);
        C335.bindTexture(f1132.get(0).framebufferTexture);
        C335.setAlphaLimit(0.0F);
        C261.startBlend();
        C452.drawQuads();
        GlStateManager.bindTexture(0);
    }

    private static void m971(Framebuffer par0, int par1, C452 par2, float par3) {
        par0.framebufferClear();
        par0.bindFramebuffer(false);
        par2.init();

        try {
            C335.bindTexture(par1);
            par2.setUniformf("offset", par3, par3);
            par2.setUniformi("inTexture", 0);
            par2.setUniformi("check", 0);
            par2.setUniformf("halfpixel", 1.0F / par0.framebufferWidth, 1.0F / par0.framebufferHeight);
            par2.setUniformf("iResolution", par0.framebufferWidth, par0.framebufferHeight);
            C452.drawQuads();
        } finally {
            par2.unload();
        }
    }
}
