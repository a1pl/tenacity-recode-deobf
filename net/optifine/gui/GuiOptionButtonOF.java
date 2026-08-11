package net.optifine.gui;

import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionButtonOF extends GuiOptionButton implements IOptionControl {
    private GameSettings.Options option = null;

    public GuiOptionButtonOF(int par0, int par1, int par2, GameSettings.Options par3, String par4) {
        super(par0, par1, par2, par3, par4);
        this.option = par3;
    }

    @Override
    public GameSettings.Options getOption() {
        return this.option;
    }
}
