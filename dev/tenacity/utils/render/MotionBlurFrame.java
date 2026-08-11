package dev.tenacity.utils.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class MotionBlurFrame {
    private final Minecraft f2612 = Minecraft.getMinecraft();
    private Framebuffer f2613;
    private Framebuffer f2614;

    public void render(float par0) {
        if (OpenGlHelper.isFramebufferEnabled()) {
            int var2 = this.f2612.getFramebuffer().framebufferWidth;
            int var3 = this.f2612.getFramebuffer().framebufferHeight;
            this.f2613 = m2709(this.f2613, var2, var3);
            this.f2614 = m2709(this.f2614, var2, var3);
            GlStateManager.matrixMode(5889);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.ortho(0.0, var2, var3, 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(5888);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0F, 0.0F, -2000.0F);
            this.f2614.framebufferClear();
            this.f2614.bindFramebuffer(true);
            OpenGlHelper.glBlendFunc(770, 771, 1, 1);
            GlStateManager.disableLighting();
            GlStateManager.disableFog();
            GlStateManager.disableBlend();
            this.f2612.getFramebuffer().bindFramebufferTexture();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            m2710(var2, var3, 0.0F, 1.0F);
            GlStateManager.enableBlend();
            this.f2613.bindFramebufferTexture();
            GlStateManager.color(1.0F, 1.0F, 1.0F, par0);
            m2710(var2, var3, 1.0F, 0.0F);
            this.f2612.getFramebuffer().bindFramebuffer(true);
            this.f2614.bindFramebufferTexture();
            GlStateManager.color(1.0F, 1.0F, 1.0F, par0 + 1.0F);
            OpenGlHelper.glBlendFunc(770, 771, 1, 771);
            m2710(var2, var3, 0.0F, 1.0F);
            Framebuffer var4 = this.f2613;
            this.f2613 = this.f2614;
            this.f2614 = var4;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5889);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    public void cleanup() {
        if (this.f2613 != null) {
            this.f2613.deleteFramebuffer();
        }

        if (this.f2614 != null) {
            this.f2614.deleteFramebuffer();
        }

        this.f2613 = null;
        this.f2614 = null;
    }

    private static Framebuffer m2709(Framebuffer par0, int par1, int par2) {
        if (par0 == null) {
            par0 = new Framebuffer(par1, par2, true);
            par0.setFramebufferFilter(9728);
        } else if (par0.framebufferWidth != par1 || par0.framebufferHeight != par2) {
            par0.createBindFramebuffer(par1, par2);
            par0.setFramebufferFilter(9728);
        }

        return par0;
    }

    private static void m2710(float par0, float par1, float par2, float par3) {
        GlStateManager.enableTexture2D();
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        var5.begin(7, DefaultVertexFormats.POSITION_TEX);
        var5.pos(0.0, par1, 0.0).tex(0.0, par3).endVertex();
        var5.pos(par0, par1, 0.0).tex(1.0, par3).endVertex();
        var5.pos(par0, 0.0, 0.0).tex(1.0, par2).endVertex();
        var5.pos(0.0, 0.0, 0.0).tex(0.0, par2).endVertex();
        var4.draw();
    }
}
