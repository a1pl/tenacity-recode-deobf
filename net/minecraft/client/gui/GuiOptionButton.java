package net.minecraft.client.gui;

import net.minecraft.client.settings.GameSettings;

public class GuiOptionButton extends GuiButton {
    private final GameSettings.Options enumOptions;

    public GuiOptionButton(int par0, int par1, int par2, String par3) {
        this(par0, par1, par2, (GameSettings.Options)null, par3);
    }

    public GuiOptionButton(int par0, int par1, int par2, int par3, int par4, String par5) {
        super(par0, par1, par2, par3, par4, par5);
        this.enumOptions = null;
    }

    public GuiOptionButton(int par0, int par1, int par2, GameSettings.Options par3, String par4) {
        super(par0, par1, par2, 150, 20, par4);
        this.enumOptions = par3;
    }

    public GameSettings.Options returnEnumOptions() {
        return this.enumOptions;
    }
}
