package dev.tenacity;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class C292 implements C389 {
    public static C452 gaussianBloom = new C452("Tenacity/Shaders/bloom.frag");
    public static Framebuffer framebuffer = new Framebuffer(1, 1, false);

    public static void renderBlur(int par0, int par1, int par2) {
        framebuffer = C335.createFrameBuffer(framebuffer);
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.0F);
        GlStateManager.enableBlend();
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

        for (int var4 = 0; var4 <= par1; var4++) {
            var3.put(C42.calculateGaussianValue(var4, par1));
        }

        ((Buffer)var3).rewind();
        C335.setAlphaLimit(0.0F);
        framebuffer.framebufferClear();
        framebuffer.bindFramebuffer(true);
        gaussianBloom.init();

        try {
            setupUniforms(par1, par2, 0, var3);
            C335.bindTexture(par0);
            C452.drawQuads();
            framebuffer.unbindFramebuffer();
        } finally {
            gaussianBloom.unload();
        }

        mc.getFramebuffer().bindFramebuffer(true);
        gaussianBloom.init();

        try {
            setupUniforms(par1, 0, par2, var3);
            GL13.glActiveTexture(34000);
            C335.bindTexture(par0);
            GL13.glActiveTexture(33984);
            C335.bindTexture(framebuffer.framebufferTexture);
            C452.drawQuads();
        } finally {
            gaussianBloom.unload();
        }

        GlStateManager.alphaFunc(516, 0.1F);
        GlStateManager.enableAlpha();
        GlStateManager.bindTexture(0);
    }

    public static void setupUniforms(int par0, int par1, int par2, FloatBuffer par3) {
        gaussianBloom.setUniformi("inTexture", 0);
        gaussianBloom.setUniformi("textureToCheck", 16);
        gaussianBloom.setUniformf("radius", par0);
        gaussianBloom.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
        gaussianBloom.setUniformf("direction", par1, par2);
        GL20.glUniform1(gaussianBloom.getUniform("weights"), par3);
    }
}
