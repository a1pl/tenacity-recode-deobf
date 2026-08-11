package dev.tenacity.module.impl.render;


import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;

public class ColorSaturation extends Module {
    private static final ResourceLocation f1345 = new ResourceLocation("shaders/post/color_convolve.json");
    private static ColorSaturation f1346;
    private final NumberSetting f1347 = new NumberSetting("Saturation", 1.0, 5.0, -1.0, 0.1);
    private ShaderGroup f1348;

    public ColorSaturation() {
        super("ColorSaturation", Category.RENDER, "Adjusts the saturation of the game");
        f1346 = this;
        this.addSettings(this.f1347);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.m1123();
    }

    @Override
    public void onDisable() {
        this.m1125();
        super.onDisable();
    }

    public static boolean isShaderActive() {
        return f1346 != null && f1346.enabled && f1346.f1348 != null && OpenGlHelper.shadersSupported;
    }

    public static ShaderGroup getShaderGroup() {
        return isShaderActive() ? f1346.f1348 : null;
    }

    public static void render(float par0) {
        if (f1346 != null && f1346.enabled && f1346.m1123()) {
            f1346.m1124();
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            f1346.f1348.loadShaderGroup(par0);
            GlStateManager.popMatrix();
        }
    }

    public static void resize(int par0, int par1) {
        if (isShaderActive()) {
            f1346.f1348.createBindFramebuffers(par0, par1);
        }
    }

    public static void reloadShader() {
        if (f1346 != null) {
            f1346.m1125();
        }
    }

    private boolean m1123() {
        if (this.f1348 != null) {
            return true;
        }

        if (mc.theWorld != null && OpenGlHelper.shadersSupported) {
            try {
                this.f1348 = new ShaderGroup(
                    mc.getTextureManager(), mc.getResourceManager(), mc.getFramebuffer(), f1345
                );
                this.f1348.createBindFramebuffers(mc.displayWidth, mc.displayHeight);
                this.m1124();
                return true;
            } catch (IOException | RuntimeException var2) {
                Client.LOGGER.error("[ColorSaturation] Failed to load saturation shader", var2);
                this.m1125();
                return false;
            }
        } else {
            return false;
        }
    }

    private void m1124() {
        for (Shader var2 : this.f1348.getListShaders()) {
            ShaderUniform var3 = var2.getShaderManager().getShaderUniform("Saturation");
            if (var3 != null) {
                var3.set(this.f1347.getValue().floatValue());
            }
        }
    }

    private void m1125() {
        if (this.f1348 != null) {
            this.f1348.deleteShaderGroup();
            this.f1348 = null;
        }
    }
}
