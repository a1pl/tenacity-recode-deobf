package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.optifine.gui.GuiButtonOF;
import net.optifine.gui.GuiScreenCapeOF;

public class GuiCustomizeSkin extends GuiScreen {
    private final GuiScreen parentScreen;
    private String title;

    public GuiCustomizeSkin(GuiScreen par0) {
        this.parentScreen = par0;
    }

    @Override
    public void initGui() {
        int var1 = 0;
        this.title = I18n.format("options.skinCustomisation.title");

        for (EnumPlayerModelParts var5 : EnumPlayerModelParts.values()) {
            this.buttonList
                .add(
                    new GuiCustomizeSkin.ButtonPart(
                        var5.getPartId(),
                        this.width / 2 - 155 + var1 % 2 * 160,
                        this.height / 6 + 24 * (var1 >> 1),
                        150,
                        20,
                        var5
                    )
                );
            var1++;
        }

        if (var1 % 2 == 1) {
            var1++;
        }

        this.buttonList
            .add(
                new GuiButtonOF(
                    210,
                    this.width / 2 - 100,
                    this.height / 6 + 24 * (var1 >> 1),
                    I18n.format("of.options.skinCustomisation.ofCape")
                )
            );
        var1 += 2;
        this.buttonList
            .add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 210) {
                this.mc2.displayGuiScreen(new GuiScreenCapeOF(this));
            }

            if (par0.id == 200) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(this.parentScreen);
            } else if (par0 instanceof GuiCustomizeSkin.ButtonPart) {
                EnumPlayerModelParts var2 = ((GuiCustomizeSkin.ButtonPart)par0).playerModelParts;
                this.mc2.gameSettings.switchModelPartEnabled(var2);
                par0.displayString = this.func_175358_a(var2);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 20, 16777215);
        super.drawScreen(par0, par1, par2);
    }

    private String func_175358_a(EnumPlayerModelParts par0) {
        String var2;
        if (this.mc2.gameSettings.getModelParts().contains(par0)) {
            var2 = I18n.format("options.on");
        } else {
            var2 = I18n.format("options.off");
        }

        return par0.func_179326_d().getFormattedText() + ": " + var2;
    }

    class ButtonPart extends GuiButton {
        private final EnumPlayerModelParts playerModelParts;

        private ButtonPart(int par1, int par2, int par3, int par4, int par5, EnumPlayerModelParts par6) {
            super(par1, par2, par3, par4, par5, GuiCustomizeSkin.this.func_175358_a(par6));
            this.playerModelParts = par6;
        }
    }
}
