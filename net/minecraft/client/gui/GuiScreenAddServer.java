package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import java.io.IOException;
import java.net.IDN;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.resources.I18n;
import org.lwjglx.input.Keyboard;

public class GuiScreenAddServer extends GuiScreen {
    private final GuiScreen parentScreen;
    private final ServerData serverData;
    private GuiTextField serverIPField;
    private GuiTextField serverNameField;
    private GuiButton serverResourcePacks;
    private Predicate<String> field_181032_r = new Predicate<String>() {
        public boolean apply(String par0) {
            if (par0.length() == 0) {
                return true;
            }

            String[] var2 = par0.split(":");
            if (var2.length == 0) {
                return true;
            }

            try {
                String var3 = IDN.toASCII(var2[0]);
                return true;
            } catch (IllegalArgumentException var4) {
                return false;
            }
        }
    };

    public GuiScreenAddServer(GuiScreen par0, ServerData par1) {
        this.parentScreen = par0;
        this.serverData = par1;
    }

    @Override
    public void updateScreen() {
        this.serverNameField.updateCursorCounter();
        this.serverIPField.updateCursorCounter();
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        this.buttonList
            .add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 18, I18n.format("addServer.add")));
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 18, I18n.format("gui.cancel")));
        this.buttonList
            .add(
                this.serverResourcePacks = new GuiButton(
                    2,
                    this.width / 2 - 100,
                    this.height / 4 + 72,
                    I18n.format("addServer.resourcePack")
                        + ": "
                        + this.serverData.getResourceMode().getMotd().getFormattedText()
                )
            );
        this.serverNameField = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 100, 66, 200, 20);
        this.serverNameField.setFocused(true);
        this.serverNameField.setText(this.serverData.serverName);
        this.serverIPField = new GuiTextField(1, this.fontRendererObj, this.width / 2 - 100, 106, 200, 20);
        this.serverIPField.setMaxStringLength(128);
        this.serverIPField.setText(this.serverData.serverIP);
        this.serverIPField.setValidator(this.field_181032_r);
        this.buttonList.get(0).enabled = this.serverIPField.getText().length() > 0
            && this.serverIPField.getText().split(":").length > 0
            && this.serverNameField.getText().length() > 0;
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 2) {
                this.serverData
                    .setResourceMode(
                        ServerData.ServerResourceMode.values()[(this.serverData.getResourceMode().ordinal() + 1)
                            % ServerData.ServerResourceMode.values().length]
                    );
                this.serverResourcePacks.displayString = I18n.format("addServer.resourcePack")
                    + ": "
                    + this.serverData.getResourceMode().getMotd().getFormattedText();
            } else if (par0.id == 1) {
                this.parentScreen.confirmClicked(false, 0);
            } else if (par0.id == 0) {
                this.serverData.serverName = this.serverNameField.getText();
                this.serverData.serverIP = this.serverIPField.getText();
                this.parentScreen.confirmClicked(true, 0);
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        this.serverNameField.textboxKeyTyped(par0, par1);
        this.serverIPField.textboxKeyTyped(par0, par1);
        if (par1 == 15) {
            this.serverNameField.setFocused(!this.serverNameField.isFocused());
            this.serverIPField.setFocused(!this.serverIPField.isFocused());
        }

        if (par1 == 28 || par1 == 156) {
            this.actionPerformed(this.buttonList.get(0));
        }

        this.buttonList.get(0).enabled = this.serverIPField.getText().length() > 0
            && this.serverIPField.getText().split(":").length > 0
            && this.serverNameField.getText().length() > 0;
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.serverIPField.mouseClicked(par0, par1, par2);
        this.serverNameField.mouseClicked(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("addServer.title"), this.width / 2, 17, 16777215);
        this.drawString(this.fontRendererObj, I18n.format("addServer.enterName"), this.width / 2 - 100, 53, 10526880);
        this.drawString(this.fontRendererObj, I18n.format("addServer.enterIp"), this.width / 2 - 100, 94, 10526880);
        this.serverNameField.drawTextBox();
        this.serverIPField.drawTextBox();
        super.drawScreen(par0, par1, par2);
    }
}
