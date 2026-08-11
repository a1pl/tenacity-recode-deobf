package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.optifine.shaders.config.ShaderOption;

public class GuiButtonShaderOption extends GuiButton {
    private ShaderOption shaderOption = null;

    public GuiButtonShaderOption(int par0, int par1, int par2, int par3, int par4, ShaderOption par5, String par6) {
        super(par0, par1, par2, par3, par4, par6);
        this.shaderOption = par5;
    }

    public ShaderOption getShaderOption() {
        return this.shaderOption;
    }

    public void valueChanged() {
    }

    public boolean isSwitchable() {
        return true;
    }
}
