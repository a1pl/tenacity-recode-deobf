package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.I18n;

public class GuiIngameMenu extends GuiScreen {
    private int field_146445_a;
    private int field_146444_f;

    @Override
    public void initGui() {
        this.field_146445_a = 0;
        this.buttonList.clear();
        byte var1 = -16;
        byte var2 = 98;
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + var1, I18n.format("menu.returnToMenu")));
        if (!this.mc2.isIntegratedServerRunning()) {
            this.buttonList.get(0).displayString = I18n.format("menu.disconnect");
        }

        this.buttonList
            .add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + var1, I18n.format("menu.returnToGame")));
        this.buttonList
            .add(
                new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + var1, 98, 20, I18n.format("menu.options"))
            );
        GuiButton var3;
        this.buttonList
            .add(
                var3 = new GuiButton(
                    7, this.width / 2 + 2, this.height / 4 + 96 + var1, 98, 20, I18n.format("menu.shareToLan")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    5, this.width / 2 - 100, this.height / 4 + 48 + var1, 98, 20, I18n.format("gui.achievements")
                )
            );
        this.buttonList
            .add(new GuiButton(6, this.width / 2 + 2, this.height / 4 + 48 + var1, 98, 20, I18n.format("gui.stats")));
        var3.enabled = this.mc2.isSingleplayer() && !this.mc2.getIntegratedServer().getPublic();
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        switch (par0.id) {
            case 0:
                this.mc2.displayGuiScreen(new GuiOptions(this, this.mc2.gameSettings));
                break;
            case 1:
                boolean var2 = this.mc2.isIntegratedServerRunning();
                par0.enabled = false;
                this.mc2.theWorld.sendQuittingDisconnectingPacket();
                this.mc2.loadWorld((WorldClient)null);
                if (var2) {
                    this.mc2.displayGuiScreen(new GuiMainMenu());
                } else {
                    this.mc2.displayGuiScreen(new GuiMultiplayer(new GuiMainMenu()));
                }
            case 2:
            case 3:
            default:
                break;
            case 4:
                this.mc2.displayGuiScreen((GuiScreen)null);
                this.mc2.setIngameFocus();
                break;
            case 5:
                this.mc2.displayGuiScreen(new GuiAchievements(this, this.mc2.thePlayer.getStatFileWriter()));
                break;
            case 6:
                this.mc2.displayGuiScreen(new GuiStats(this, this.mc2.thePlayer.getStatFileWriter()));
                break;
            case 7:
                this.mc2.displayGuiScreen(new GuiShareToLan(this));
        }
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.field_146444_f++;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("menu.game"), this.width / 2, 40, 16777215);
        super.drawScreen(par0, par1, par2);
    }
}
