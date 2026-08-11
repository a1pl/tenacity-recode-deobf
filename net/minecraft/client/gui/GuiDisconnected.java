package net.minecraft.client.gui;

import dev.tenacity.ui.altmanager.helpers.Alt;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.Client;
import dev.tenacity.module.impl.display.Statistics;
import dev.tenacity.module.impl.display.NotificationsMod;
import dev.tenacity.utils.server.ban.BanUtils;
import dev.tenacity.ui.mainmenu.CustomMainMenu;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;

public class GuiDisconnected extends GuiScreen {
    private final String reason;
    private final IChatComponent message;
    private List<String> multilineMessage;
    private final GuiScreen parentScreen;
    private int field_175353_i;

    public GuiDisconnected(GuiScreen par0, String par1, IChatComponent par2) {
        this.parentScreen = par0;
        this.reason = I18n.format(par1);
        this.message = par2;
        Alt var4 = Client.INSTANCE.getAltManager().currentSessionAlt;
        if (var4 != null) {
            BanUtils.processDisconnect(var4, par2);
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.multilineMessage = this.fontRendererObj
            .listFormattedStringToWidth(this.message.getFormattedText(), this.width - 50);
        this.field_175353_i = this.multilineMessage.size() * this.fontRendererObj.FONT_HEIGHT;
        this.buttonList
            .add(
                new GuiButton(
                    0,
                    this.width / 2 - 100,
                    this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT,
                    I18n.format("gui.toMenu")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    1,
                    this.width / 2 - 100,
                    this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT + 25,
                    99,
                    20,
                    "Alt Manager"
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    2,
                    this.width / 2 + 1,
                    this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT + 25,
                    99,
                    20,
                    "Reconnect"
                )
            );
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 0) {
            this.mc2.displayGuiScreen(this.parentScreen);
        } else if (par0.id == 1) {
            this.mc2.displayGuiScreen(Client.INSTANCE.getAltManager());
        } else if (par0.id == 2 && ServerUtils.lastServer != null) {
            this.mc2.displayGuiScreen(new GuiConnecting(new GuiMultiplayer(new CustomMainMenu()), this.mc2, ServerUtils.lastServer));
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(
            this.fontRendererObj,
            this.reason,
            this.width / 2,
            this.height / 2 - this.field_175353_i / 2 - this.fontRendererObj.FONT_HEIGHT * 2,
            11184810
        );
        int var4 = this.height / 2 - this.field_175353_i / 2;
        if (this.multilineMessage != null) {
            for (String var6 : this.multilineMessage) {
                this.drawCenteredString(this.fontRendererObj, var6, this.width / 2, var4, 16777215);
                var4 += this.fontRendererObj.FONT_HEIGHT;
            }
        }

        byte var9 = 60;
        if (this.mc2.getSession() != null && this.mc2.getSession().getUsername() != null) {
            this.drawCenteredString(
                this.fontRendererObj,
                "Username: §7" + this.mc2.getSession().getUsername(),
                this.width / 2,
                var4 + var9,
                -1842205
            );
            var9 += 10;
        }

        String var10 = ServerUtils.lastServer != null && ServerUtils.lastServer.serverIP != null ? ServerUtils.lastServer.serverIP : null;
        if (var10 != null) {
            this.drawCenteredString(this.fontRendererObj, "Server: §7" + var10, this.width / 2, var4 + var9, -1842205);
            var9 += 10;
        }

        if (Statistics.getTimeDiff() > 2000L) {
            int[] var7 = Statistics.getPlayTime();
            String var8 = var7[2] + "s";
            if (var7[1] > 0) {
                var8 = var7[1] + "m " + var8;
            }

            if (var7[0] > 0) {
                var8 = var7[0] + "h " + var8;
            }

            this.drawCenteredString(this.fontRendererObj, "Play time: §7" + var8, this.width / 2, var4 + var9, -1842205);
        }

        Client.INSTANCE.getModuleCollection().getModule(NotificationsMod.class).render();
        super.drawScreen(par0, par1, par2);
    }
}
