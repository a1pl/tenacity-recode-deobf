package net.minecraft.client.shader;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.JsonException;
import org.lwjglx.util.vector.Matrix4f;

public class Shader {
    private final ShaderManager manager;
    public final Framebuffer framebufferIn;
    public final Framebuffer framebufferOut;
    private final List<Object> listAuxFramebuffers = Lists.newArrayList();
    private final List<String> listAuxNames = Lists.newArrayList();
    private final List<Integer> listAuxWidths = Lists.newArrayList();
    private final List<Integer> listAuxHeights = Lists.newArrayList();
    private Matrix4f projectionMatrix;

    public Shader(IResourceManager par0, String par1, Framebuffer par2, Framebuffer par3) throws JsonException, IOException {
        this.manager = new ShaderManager(par0, par1);
        this.framebufferIn = par2;
        this.framebufferOut = par3;
    }

    public void deleteShader() {
        this.manager.deleteShader();
    }

    public void addAuxFramebuffer(String par0, Object par1, int par2, int par3) {
        this.listAuxNames.add(this.listAuxNames.size(), par0);
        this.listAuxFramebuffers.add(this.listAuxFramebuffers.size(), par1);
        this.listAuxWidths.add(this.listAuxWidths.size(), par2);
        this.listAuxHeights.add(this.listAuxHeights.size(), par3);
    }

    private void preLoadShader() {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableBlend();
        GlStateManager.disableDepth();
        GlStateManager.disableAlpha();
        GlStateManager.disableFog();
        GlStateManager.disableLighting();
        GlStateManager.disableColorMaterial();
        GlStateManager.enableTexture2D();
        GlStateManager.bindTexture(0);
    }

    public void setProjectionMatrix(Matrix4f par0) {
        this.projectionMatrix = par0;
    }

    public void loadShader(float par0) {
        this.preLoadShader();
        this.framebufferIn.unbindFramebuffer();
        float var2 = this.framebufferOut.framebufferTextureWidth;
        float var3 = this.framebufferOut.framebufferTextureHeight;
        GlStateManager.viewport(0, 0, (int)var2, (int)var3);
        this.manager.addSamplerTexture("DiffuseSampler", this.framebufferIn);

        for (int var4 = 0; var4 < this.listAuxFramebuffers.size(); var4++) {
            this.manager.addSamplerTexture(this.listAuxNames.get(var4), this.listAuxFramebuffers.get(var4));
            this.manager
                .getShaderUniformOrDefault("AuxSize" + var4)
                .set(this.listAuxWidths.get(var4).intValue(), this.listAuxHeights.get(var4).intValue());
        }

        this.manager.getShaderUniformOrDefault("ProjMat").set(this.projectionMatrix);
        this.manager
            .getShaderUniformOrDefault("InSize")
            .set(this.framebufferIn.framebufferTextureWidth, this.framebufferIn.framebufferTextureHeight);
        this.manager.getShaderUniformOrDefault("OutSize").set(var2, var3);
        this.manager.getShaderUniformOrDefault("Time").set(par0);
        Minecraft var9 = Minecraft.getMinecraft();
        this.manager.getShaderUniformOrDefault("ScreenSize").set(var9.displayWidth, var9.displayHeight);
        this.manager.useShader();
        this.framebufferOut.framebufferClear();
        this.framebufferOut.bindFramebuffer(false);
        GlStateManager.depthMask(false);
        GlStateManager.colorMask(true, true, true, true);
        Tessellator var5 = Tessellator.getInstance();
        WorldRenderer var6 = var5.getWorldRenderer();
        var6.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var6.pos(0.0, var3, 500.0).color(255, 255, 255, 255).endVertex();
        var6.pos(var2, var3, 500.0).color(255, 255, 255, 255).endVertex();
        var6.pos(var2, 0.0, 500.0).color(255, 255, 255, 255).endVertex();
        var6.pos(0.0, 0.0, 500.0).color(255, 255, 255, 255).endVertex();
        var5.draw();
        GlStateManager.depthMask(true);
        GlStateManager.colorMask(true, true, true, true);
        this.manager.endShader();
        this.framebufferOut.unbindFramebuffer();
        this.framebufferIn.unbindFramebufferTexture();

        for (Object var8 : this.listAuxFramebuffers) {
            if (var8 instanceof Framebuffer) {
                ((Framebuffer)var8).unbindFramebufferTexture();
            }
        }
    }

    public ShaderManager getShaderManager() {
        return this.manager;
    }
}
