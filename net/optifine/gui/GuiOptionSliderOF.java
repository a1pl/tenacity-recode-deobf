package net.optifine.gui;

import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionSliderOF extends GuiOptionSlider implements IOptionControl {
    private GameSettings.Options option = null;

    public GuiOptionSliderOF(int par0, int par1, int par2, GameSettings.Options par3) {
        super(par0, par1, par2, par3);
        this.option = par3;
    }

    @Override
    public GameSettings.Options getOption() {
        return this.option;
    }
}
