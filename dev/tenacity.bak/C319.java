package dev.tenacity;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class C319 implements C389 {
    private static final C452 f1967 = new C452("Tenacity/Shaders/gaussian.frag");
    private static Framebuffer f1968 = new Framebuffer(1, 1, false);

    private static void m2019(float par0, float par1, float par2) {
        f1967.setUniformi("textureIn", 0);
        f1967.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
        f1967.setUniformf("direction", par0, par1);
        f1967.setUniformf("radius", par2);
        FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

        for (int var4 = 0; var4 <= par2; var4++) {
            var3.put(C42.calculateGaussianValue(var4, par2 / 2.0F));
        }

        ((Buffer)var3).rewind();
        GL20.glUniform1(f1967.getUniform("weights"), var3);
    }

    public static void startBlur() {
        C417.initStencilToWrite();
    }

    public static void endBlur(float par0, float par1) {
        C417.readStencilBuffer(1);
        f1968 = C335.createFrameBuffer(f1968);
        f1968.framebufferClear();
        f1968.bindFramebuffer(false);
        f1967.init();

        try {
            m2019(par1, 0.0F, par0);
            C335.bindTexture(mc.getFramebuffer().framebufferTexture);
            C452.drawQuads();
            f1968.unbindFramebuffer();
        } finally {
            f1967.unload();
        }

        mc.getFramebuffer().bindFramebuffer(false);
        f1967.init();

        try {
            m2019(0.0F, par1, par0);
            C335.bindTexture(f1968.framebufferTexture);
            C452.drawQuads();
        } finally {
            f1967.unload();
        }

        C417.uninitStencilBuffer();
        C335.resetColor();
        GlStateManager.bindTexture(0);
    }
}
