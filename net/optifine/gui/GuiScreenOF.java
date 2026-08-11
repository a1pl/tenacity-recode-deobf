package net.optifine.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;

public class GuiScreenOF extends GuiScreen {
    protected void actionPerformedRightClick(GuiButton par0) throws IOException {
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        if (par2 == 1) {
            GuiButton var4 = getSelectedButton(par0, par1, this.buttonList);
            if (var4 != null && var4.enabled) {
                var4.playPressSound(this.mc2.getSoundHandler());
                this.actionPerformedRightClick(var4);
            }
        }
    }

    public static GuiButton getSelectedButton(int par0, int par1, List<GuiButton> par2) {
        for (int var3 = 0; var3 < par2.size(); var3++) {
            GuiButton var4 = (GuiButton)par2.get(var3);
            if (var4.visible) {
                int var5 = GuiVideoSettings.getButtonWidth(var4);
                int var6 = GuiVideoSettings.getButtonHeight(var4);
                if (par0 >= var4.xPosition
                    && par1 >= var4.yPosition
                    && par0 < var4.xPosition + var5
                    && par1 < var4.yPosition + var6) {
                    return var4;
                }
            }
        }

        return null;
    }
}
