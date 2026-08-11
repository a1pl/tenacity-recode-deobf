package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.config.EnumShaderOption;

public class GuiButtonEnumShaderOption extends GuiButton {
    private EnumShaderOption enumShaderOption = null;

    public GuiButtonEnumShaderOption(EnumShaderOption par0, int par1, int par2, int par3, int par4) {
        super(par0.ordinal(), par1, par2, par3, par4, getButtonText(par0));
        this.enumShaderOption = par0;
    }

    public EnumShaderOption getEnumShaderOption() {
        return this.enumShaderOption;
    }

    private static String getButtonText(EnumShaderOption par0) {
        String var1 = I18n.format(par0.getResourceKey()) + ": ";
        switch (par0) {
            case ANTIALIASING:
                return var1 + GuiShaders.toStringAa(Shaders.configAntialiasingLevel);
            case NORMAL_MAP:
                return var1 + GuiShaders.toStringOnOff(Shaders.configNormalMap);
            case SPECULAR_MAP:
                return var1 + GuiShaders.toStringOnOff(Shaders.configSpecularMap);
            case RENDER_RES_MUL:
                return var1 + GuiShaders.toStringQuality(Shaders.configRenderResMul);
            case SHADOW_RES_MUL:
                return var1 + GuiShaders.toStringQuality(Shaders.configShadowResMul);
            case HAND_DEPTH_MUL:
                return var1 + GuiShaders.toStringHandDepth(Shaders.configHandDepthMul);
            case CLOUD_SHADOW:
                return var1 + GuiShaders.toStringOnOff(Shaders.configCloudShadow);
            case OLD_HAND_LIGHT:
                return var1 + Shaders.configOldHandLight.getUserValue();
            case OLD_LIGHTING:
                return var1 + Shaders.configOldLighting.getUserValue();
            case SHADOW_CLIP_FRUSTRUM:
                return var1 + GuiShaders.toStringOnOff(Shaders.configShadowClipFrustrum);
            case TWEAK_BLOCK_DAMAGE:
                return var1 + GuiShaders.toStringOnOff(Shaders.configTweakBlockDamage);
            default:
                return var1 + Shaders.getEnumShaderOption(par0);
        }
    }

    public void updateButtonText() {
        this.displayString = getButtonText(this.enumShaderOption);
    }
}
