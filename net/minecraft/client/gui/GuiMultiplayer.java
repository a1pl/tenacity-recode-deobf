package net.minecraft.client.gui;

import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.ui.GuiMaterialScreen;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.LanServerDetector;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.resources.I18n;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;

public class GuiMultiplayer extends GuiScreen implements GuiYesNoCallback {
    private static final Logger logger = LogManager.getLogger();
    private final OldServerPinger oldServerPinger = new OldServerPinger();
    private final GuiScreen parentScreen;
    private ServerSelectionList serverListSelector;
    private ServerList savedServerList;
    private GuiButton btnEditServer;
    private GuiButton btnSelectServer;
    private GuiButton btnDeleteServer;
    private boolean deletingServer;
    private boolean addingServer;
    private boolean editingServer;
    private boolean directConnect;
    private String hoveringText;
    private ServerData selectedServer;
    private LanServerDetector.LanServerList lanServerList;
    private LanServerDetector.ThreadLanServerFind lanServerDetector;
    private boolean initialized;

    public GuiMultiplayer(GuiScreen par0) {
        this.parentScreen = par0;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        if (!this.initialized) {
            this.initialized = true;
            this.savedServerList = new ServerList(this.mc2);
            this.savedServerList.loadServerList();
            this.lanServerList = new LanServerDetector.LanServerList();

            try {
                this.lanServerDetector = new LanServerDetector.ThreadLanServerFind(this.lanServerList);
                this.lanServerDetector.start();
            } catch (Exception var2) {
                logger.warn("Unable to start LAN server detection: " + var2.getMessage());
            }

            this.serverListSelector = new ServerSelectionList(
                this, this.mc2, this.width, this.height, 32, this.height - 64, 36
            );
            this.serverListSelector.func_148195_a(this.savedServerList);
        } else {
            this.serverListSelector.setDimensions(this.width, this.height, 32, this.height - 64);
        }

        this.createButtons();
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.serverListSelector.handleMouseInput();
    }

    public void createButtons() {
        this.buttonList
            .add(
                this.btnEditServer = new GuiButton(
                    7, this.width / 2 - 154, this.height - 28, 70, 20, I18n.format("selectServer.edit")
                )
            );
        this.buttonList
            .add(
                this.btnDeleteServer = new GuiButton(
                    2, this.width / 2 - 74, this.height - 28, 70, 20, I18n.format("selectServer.delete")
                )
            );
        this.buttonList
            .add(
                this.btnSelectServer = new GuiButton(
                    1, this.width / 2 - 154, this.height - 52, 100, 20, I18n.format("selectServer.select")
                )
            );
        this.buttonList
            .add(new GuiButton(4, this.width / 2 - 50, this.height - 52, 100, 20, I18n.format("selectServer.direct")));
        this.buttonList
            .add(new GuiButton(3, this.width / 2 + 4 + 50, this.height - 52, 100, 20, I18n.format("selectServer.add")));
        this.buttonList
            .add(new GuiButton(8, this.width / 2 + 4, this.height - 28, 70, 20, I18n.format("selectServer.refresh")));
        this.buttonList
            .add(new GuiButton(0, this.width / 2 + 4 + 76, this.height - 28, 75, 20, I18n.format("gui.cancel")));
        this.buttonList.add(new GuiButton(1337, this.width - 104, 5, 100, 20, "Protocol Switcher"));
        this.selectServer(this.serverListSelector.func_148193_k());
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (this.lanServerList.getWasUpdated()) {
            List var1 = this.lanServerList.getLanServers();
            this.lanServerList.setWasNotUpdated();
            this.serverListSelector.func_148194_a(var1);
        }

        this.oldServerPinger.pingPendingNetworks();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        if (this.lanServerDetector != null) {
            this.lanServerDetector.interrupt();
            this.lanServerDetector = null;
        }

        this.oldServerPinger.clearPendingNetworks();
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            GuiListExtended.IGuiListEntry var2 = this.serverListSelector.func_148193_k() < 0
                ? null
                : this.serverListSelector.getListEntry(this.serverListSelector.func_148193_k());
            if (par0.id == 2 && var2 instanceof ServerListEntryNormal) {
                String var9 = ((ServerListEntryNormal)var2).getServerData().serverName;
                if (var9 != null) {
                    this.deletingServer = true;
                    String var4 = I18n.format("selectServer.deleteQuestion");
                    String var5 = "'" + var9 + "' " + I18n.format("selectServer.deleteWarning");
                    String var6 = I18n.format("selectServer.deleteButton");
                    String var7 = I18n.format("gui.cancel");
                    GuiYesNo var8 = new GuiYesNo(this, var4, var5, var6, var7, this.serverListSelector.func_148193_k());
                    this.mc2.displayGuiScreen(var8);
                }
            } else if (par0.id == 1) {
                this.connectToSelected();
            } else if (par0.id == 4) {
                this.directConnect = true;
                this.mc2
                    .displayGuiScreen(
                        new GuiScreenServerList(
                            this,
                            this.selectedServer = new ServerData(I18n.format("selectServer.defaultName"), "", false)
                        )
                    );
            } else if (par0.id == 3) {
                this.addingServer = true;
                this.mc2
                    .displayGuiScreen(
                        new GuiScreenAddServer(
                            this,
                            this.selectedServer = new ServerData(I18n.format("selectServer.defaultName"), "", false)
                        )
                    );
            } else if (par0.id == 7 && var2 instanceof ServerListEntryNormal) {
                this.editingServer = true;
                ServerData var3 = ((ServerListEntryNormal)var2).getServerData();
                this.selectedServer = new ServerData(var3.serverName, var3.serverIP, false);
                this.selectedServer.copyFrom(var3);
                this.mc2.displayGuiScreen(new GuiScreenAddServer(this, this.selectedServer));
            } else if (par0.id == 0) {
                this.mc2.displayGuiScreen(this.parentScreen);
            } else if (par0.id == 8) {
                this.refreshServerList();
            } else if (par0.id == 1337) {
                this.mc2.displayGuiScreen(new GuiMaterialScreen(this));
            }
        }
    }

    private void refreshServerList() {
        this.mc2.displayGuiScreen(new GuiMultiplayer(this.parentScreen));
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        GuiListExtended.IGuiListEntry var3 = this.serverListSelector.func_148193_k() < 0
            ? null
            : this.serverListSelector.getListEntry(this.serverListSelector.func_148193_k());
        if (this.deletingServer) {
            this.deletingServer = false;
            if (par0 && var3 instanceof ServerListEntryNormal) {
                this.savedServerList.removeServerData(this.serverListSelector.func_148193_k());
                this.savedServerList.saveServerList();
                this.serverListSelector.setSelectedSlotIndex(-1);
                this.serverListSelector.func_148195_a(this.savedServerList);
            }

            this.mc2.displayGuiScreen(this);
        } else if (this.directConnect) {
            this.directConnect = false;
            if (par0) {
                this.connectToServer(this.selectedServer);
            } else {
                this.mc2.displayGuiScreen(this);
            }
        } else if (this.addingServer) {
            this.addingServer = false;
            if (par0) {
                this.savedServerList.addServerData(this.selectedServer);
                this.savedServerList.saveServerList();
                this.serverListSelector.setSelectedSlotIndex(-1);
                this.serverListSelector.func_148195_a(this.savedServerList);
            }

            this.mc2.displayGuiScreen(this);
        } else if (this.editingServer) {
            this.editingServer = false;
            if (par0 && var3 instanceof ServerListEntryNormal) {
                ServerData var4 = ((ServerListEntryNormal)var3).getServerData();
                var4.serverName = this.selectedServer.serverName;
                var4.serverIP = this.selectedServer.serverIP;
                var4.copyFrom(this.selectedServer);
                this.savedServerList.saveServerList();
                this.serverListSelector.func_148195_a(this.savedServerList);
            }

            this.mc2.displayGuiScreen(this);
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        int var3 = this.serverListSelector.func_148193_k();
        GuiListExtended.IGuiListEntry var4 = var3 < 0 ? null : this.serverListSelector.getListEntry(var3);
        if (par1 == 63) {
            this.refreshServerList();
        } else if (var3 >= 0) {
            if (par1 == 200) {
                if (isShiftKeyDown()) {
                    if (var3 > 0 && var4 instanceof ServerListEntryNormal) {
                        this.savedServerList.swapServers(var3, var3 - 1);
                        this.selectServer(this.serverListSelector.func_148193_k() - 1);
                        this.serverListSelector.scrollBy(-this.serverListSelector.getSlotHeight());
                        this.serverListSelector.func_148195_a(this.savedServerList);
                    }
                } else if (var3 > 0) {
                    this.selectServer(this.serverListSelector.func_148193_k() - 1);
                    this.serverListSelector.scrollBy(-this.serverListSelector.getSlotHeight());
                    if (this.serverListSelector.getListEntry(this.serverListSelector.func_148193_k()) instanceof ServerListEntryLanScan
                        )
                     {
                        if (this.serverListSelector.func_148193_k() > 0) {
                            this.selectServer(this.serverListSelector.getSize() - 1);
                            this.serverListSelector.scrollBy(-this.serverListSelector.getSlotHeight());
                        } else {
                            this.selectServer(-1);
                        }
                    }
                } else {
                    this.selectServer(-1);
                }
            } else if (par1 == 208) {
                if (isShiftKeyDown()) {
                    if (var3 < this.savedServerList.countServers() - 1) {
                        this.savedServerList.swapServers(var3, var3 + 1);
                        this.selectServer(var3 + 1);
                        this.serverListSelector.scrollBy(this.serverListSelector.getSlotHeight());
                        this.serverListSelector.func_148195_a(this.savedServerList);
                    }
                } else if (var3 < this.serverListSelector.getSize()) {
                    this.selectServer(this.serverListSelector.func_148193_k() + 1);
                    this.serverListSelector.scrollBy(this.serverListSelector.getSlotHeight());
                    if (this.serverListSelector.getListEntry(this.serverListSelector.func_148193_k()) instanceof ServerListEntryLanScan
                        )
                     {
                        if (this.serverListSelector.func_148193_k() < this.serverListSelector.getSize() - 1) {
                            this.selectServer(this.serverListSelector.getSize() + 1);
                            this.serverListSelector.scrollBy(this.serverListSelector.getSlotHeight());
                        } else {
                            this.selectServer(-1);
                        }
                    }
                } else {
                    this.selectServer(-1);
                }
            } else if (par1 != 28 && par1 != 156) {
                super.keyTyped(par0, par1);
            } else {
                this.actionPerformed(this.buttonList.get(2));
            }
        } else {
            super.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.hoveringText = null;
        this.drawDefaultBackground();
        this.serverListSelector.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, I18n.format("multiplayer.title"), this.width / 2, 20, 16777215);
        super.drawScreen(par0, par1, par2);
        if (this.hoveringText != null) {
            this.drawHoveringText(Lists.newArrayList(Splitter.on("\n").split(this.hoveringText)), par0, par1);
        }
    }

    public void connectToSelected() {
        GuiListExtended.IGuiListEntry var1 = this.serverListSelector.func_148193_k() < 0
            ? null
            : this.serverListSelector.getListEntry(this.serverListSelector.func_148193_k());
        if (var1 instanceof ServerListEntryNormal) {
            this.connectToServer(((ServerListEntryNormal)var1).getServerData());
        } else if (var1 instanceof ServerListEntryLanDetected) {
            LanServerDetector.LanServer var2 = ((ServerListEntryLanDetected)var1).getLanServer();
            this.connectToServer(new ServerData(var2.getServerMotd(), var2.getServerIpPort(), true));
        }
    }

    private void connectToServer(ServerData par0) {
        this.mc2.displayGuiScreen(new GuiConnecting(this, this.mc2, par0));
        ServerUtils.lastServer = par0;
    }

    public void selectServer(int par0) {
        this.serverListSelector.setSelectedSlotIndex(par0);
        GuiListExtended.IGuiListEntry var2 = par0 < 0 ? null : this.serverListSelector.getListEntry(par0);
        this.btnSelectServer.enabled = false;
        this.btnEditServer.enabled = false;
        this.btnDeleteServer.enabled = false;
        if (var2 != null && !(var2 instanceof ServerListEntryLanScan)) {
            this.btnSelectServer.enabled = true;
            if (var2 instanceof ServerListEntryNormal) {
                this.btnEditServer.enabled = true;
                this.btnDeleteServer.enabled = true;
            }
        }
    }

    public OldServerPinger getOldServerPinger() {
        return this.oldServerPinger;
    }

    public void setHoveringText(String par0) {
        this.hoveringText = par0;
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.serverListSelector.mouseClicked(par0, par1, par2);
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        super.mouseReleased(par0, par1, par2);
        this.serverListSelector.mouseReleased(par0, par1, par2);
    }

    public ServerList getServerList() {
        return this.savedServerList;
    }

    public boolean func_175392_a(ServerListEntryNormal par0, int par1) {
        return par1 > 0;
    }

    public boolean func_175394_b(ServerListEntryNormal par0, int par1) {
        return par1 < this.savedServerList.countServers() - 1;
    }

    public void func_175391_a(ServerListEntryNormal par0, int par1, boolean par2) {
        int var4 = par2 ? 0 : par1 - 1;
        this.savedServerList.swapServers(par1, var4);
        if (this.serverListSelector.func_148193_k() == par1) {
            this.selectServer(var4);
        }

        this.serverListSelector.func_148195_a(this.savedServerList);
    }

    public void func_175393_b(ServerListEntryNormal par0, int par1, boolean par2) {
        int var4 = par2 ? this.savedServerList.countServers() - 1 : par1 + 1;
        this.savedServerList.swapServers(par1, var4);
        if (this.serverListSelector.func_148193_k() == par1) {
            this.selectServer(var4);
        }

        this.serverListSelector.func_148195_a(this.savedServerList);
    }
}
