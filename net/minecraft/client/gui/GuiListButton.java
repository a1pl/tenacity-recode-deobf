package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;

public class GuiListButton extends GuiButton {
    private boolean field_175216_o;
    private String localizationStr;
    private final GuiPageButtonList.GuiResponder guiResponder;

    public GuiListButton(GuiPageButtonList.GuiResponder par0, int par1, int par2, int par3, String par4, boolean par5) {
        super(par1, par2, par3, 150, 20, "");
        this.localizationStr = par4;
        this.field_175216_o = par5;
        this.displayString = this.buildDisplayString();
        this.guiResponder = par0;
    }

    private String buildDisplayString() {
        return I18n.format(this.localizationStr)
            + ": "
            + (this.field_175216_o ? I18n.format("gui.yes") : I18n.format("gui.no"));
    }

    public void func_175212_b(boolean par0) {
        this.field_175216_o = par0;
        this.displayString = this.buildDisplayString();
        this.guiResponder.func_175321_a(this.id, par0);
    }

    @Override
    public boolean mousePressed(Minecraft par0, int par1, int par2) {
        if (super.mousePressed(par0, par1, par2)) {
            this.field_175216_o = !this.field_175216_o;
            this.displayString = this.buildDisplayString();
            this.guiResponder.func_175321_a(this.id, this.field_175216_o);
            return true;
        } else {
            return false;
        }
    }
}
