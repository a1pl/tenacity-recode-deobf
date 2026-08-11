package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.resources.I18n;
import org.lwjglx.input.Keyboard;

public class GuiScreenServerList extends GuiScreen {
    private final GuiScreen field_146303_a;
    private final ServerData field_146301_f;
    private GuiTextField field_146302_g;

    public GuiScreenServerList(GuiScreen par0, ServerData par1) {
        this.field_146303_a = par0;
        this.field_146301_f = par1;
    }

    @Override
    public void updateScreen() {
        this.field_146302_g.updateCursorCounter();
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        this.buttonList
            .add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 12, I18n.format("selectServer.select")));
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.format("gui.cancel")));
        this.field_146302_g = new GuiTextField(2, this.fontRendererObj, this.width / 2 - 100, 116, 200, 20);
        this.field_146302_g.setMaxStringLength(128);
        this.field_146302_g.setFocused(true);
        this.field_146302_g.setText(this.mc2.gameSettings.lastServer);
        this.buttonList.get(0).enabled = this.field_146302_g.getText().length() > 0
            && this.field_146302_g.getText().split(":").length > 0;
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        this.mc2.gameSettings.lastServer = this.field_146302_g.getText();
        this.mc2.gameSettings.saveOptions();
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 1) {
                this.field_146303_dev.tenacity.confirmClicked(false, 0);
            } else if (par0.id == 0) {
                this.field_146301_f.serverIP = this.field_146302_g.getText();
                this.field_146303_dev.tenacity.confirmClicked(true, 0);
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (this.field_146302_g.textboxKeyTyped(par0, par1)) {
            this.buttonList.get(0).enabled = this.field_146302_g.getText().length() > 0
                && this.field_146302_g.getText().split(":").length > 0;
        } else if (par1 == 28 || par1 == 156) {
            this.actionPerformed(this.buttonList.get(0));
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.field_146302_g.mouseClicked(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("selectServer.direct"), this.width / 2, 20, 16777215);
        this.drawString(this.fontRendererObj, I18n.format("addServer.enterIp"), this.width / 2 - 100, 100, 10526880);
        this.field_146302_g.drawTextBox();
        super.drawScreen(par0, par1, par2);
    }
}
