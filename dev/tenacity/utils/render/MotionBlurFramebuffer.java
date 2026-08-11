package dev.tenacity.utils.render;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

final class MotionBlurFramebuffer {
    final int width;
    final int height;
    final int framebufferObject;
    final int framebufferTexture;
    final int depthTexture;

    MotionBlurFramebuffer(int par0, int par1) {
        this.width = par0;
        this.height = par1;
        this.framebufferObject = OpenGlHelper.glGenFramebuffers();
        this.framebufferTexture = TextureUtil.glGenTextures();
        this.depthTexture = TextureUtil.glGenTextures();
        OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.framebufferObject);
        this.m2496(this.framebufferTexture, 32856, 6408, 5121);
        OpenGlHelper.glFramebufferTexture2D(
            OpenGlHelper.GL_FRAMEBUFFER, OpenGlHelper.GL_COLOR_ATTACHMENT0, 3553, this.framebufferTexture, 0
        );
        this.m2496(this.depthTexture, 6402, 6402, 5121);
        OpenGlHelper.glFramebufferTexture2D(
            OpenGlHelper.GL_FRAMEBUFFER, OpenGlHelper.GL_DEPTH_ATTACHMENT, 3553, this.depthTexture, 0
        );
        this.m2497();
        this.clear();
    }

    private void m2496(int par0, int par1, int par2, int par3) {
        GlStateManager.bindTexture(par0);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10496);
        GL11.glTexParameteri(3553, 10243, 10496);
        GL11.glTexImage2D(3553, 0, par1, this.width, this.height, 0, par2, par3, (ByteBuffer)null);
    }

    void bind() {
        OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.framebufferObject);
        GlStateManager.viewport(0, 0, this.width, this.height);
    }

    void clear() {
        GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.clearDepth(1.0);
        GlStateManager.clear(16640);
    }

    void render() {
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.matrixMode(5889);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        GlStateManager.ortho(0.0, this.width, this.height, 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        GlStateManager.translate(0.0F, 0.0F, -2000.0F);
        GlStateManager.viewport(0, 0, this.width, this.height);
        GlStateManager.enableTexture2D();
        GlStateManager.disableLighting();
        GlStateManager.disableAlpha();
        GlStateManager.disableBlend();
        GlStateManager.bindTexture(this.framebufferTexture);
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        var2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var2.pos(0.0, this.height, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
        var2.pos(this.width, this.height, 0.0).tex(1.0, 0.0).color(255, 255, 255, 255).endVertex();
        var2.pos(this.width, 0.0, 0.0).tex(1.0, 1.0).color(255, 255, 255, 255).endVertex();
        var2.pos(0.0, 0.0, 0.0).tex(0.0, 1.0).color(255, 255, 255, 255).endVertex();
        var1.draw();
        GlStateManager.bindTexture(0);
        GlStateManager.enableAlpha();
        GlStateManager.enableDepth();
        GlStateManager.depthMask(true);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.popMatrix();
        GlStateManager.matrixMode(5889);
        GlStateManager.popMatrix();
        GlStateManager.matrixMode(5888);
    }

    void delete() {
        if (OpenGlHelper.framebufferSupported) {
            TextureUtil.deleteTexture(this.framebufferTexture);
            TextureUtil.deleteTexture(this.depthTexture);
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, 0);
            OpenGlHelper.glDeleteFramebuffers(this.framebufferObject);
        }
    }

    private void m2497() {
        int var1 = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.GL_FRAMEBUFFER);
        if (var1 != OpenGlHelper.GL_FRAMEBUFFER_COMPLETE) {
            this.delete();
            throw new IllegalStateException("Motion blur framebuffer is incomplete: " + var1);
        }
    }
}
