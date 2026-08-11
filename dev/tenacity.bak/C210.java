package dev.tenacity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;

public final class C210 {
    private static final ResourceLocation f1259 = new ResourceLocation("shaders/post/phosphor_motion_blur.json");
    private final Minecraft f1260 = Minecraft.getMinecraft();
    private ShaderGroup f1261;
    private float f1262 = Float.NaN;
    private boolean f1263;

    public void ensureLoaded(float par0) {
        if (this.f1260.theWorld != null && OpenGlHelper.shadersSupported && !this.f1263) {
            if (this.f1261 == null) {
                try {
                    this.f1261 = new ShaderGroup(
                        this.f1260.getTextureManager(),
                        this.f1260.getResourceManager(),
                        this.f1260.getFramebuffer(),
                        f1259
                    );
                    this.f1261.createBindFramebuffers(this.f1260.displayWidth, this.f1260.displayHeight);
                } catch (Exception var5) {
                    this.f1263 = true;
                    C361.LOGGER.error("[MotionBlur] Failed to load Phosphor Blur shader", var5);
                    return;
                }
            }

            if (Float.compare(this.f1262, par0) != 0) {
                this.f1262 = par0;

                for (Shader var3 : this.f1261.getListShaders()) {
                    ShaderUniform var4 = var3.getShaderManager().getShaderUniform("Weight");
                    if (var4 != null) {
                        var4.set(this.f1262);
                    }
                }
            }
        }
    }

    public void render(float par0) {
        if (this.isActive()) {
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            this.f1261.loadShaderGroup(par0);
            GlStateManager.popMatrix();
        }
    }

    public void resize(int par0, int par1) {
        if (this.f1261 != null) {
            this.f1261.createBindFramebuffers(par0, par1);
        }
    }

    public boolean isActive() {
        return this.f1261 != null && OpenGlHelper.shadersSupported;
    }

    public ShaderGroup getShaderGroup() {
        return this.f1261;
    }

    public void cleanup() {
        if (this.f1261 != null) {
            this.f1261.deleteShaderGroup();
        }

        this.f1261 = null;
        this.f1262 = Float.NaN;
        this.f1263 = false;
    }
}
