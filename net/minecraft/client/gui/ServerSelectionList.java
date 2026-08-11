package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.LanServerDetector;

public class ServerSelectionList extends GuiListExtended {
    private final GuiMultiplayer owner;
    private final List<ServerListEntryNormal> serverListInternet = Lists.newArrayList();
    private final List<ServerListEntryLanDetected> serverListLan = Lists.newArrayList();
    private final GuiListExtended.IGuiListEntry lanScanEntry = new ServerListEntryLanScan();
    private int selectedSlotIndex = -1;

    public ServerSelectionList(GuiMultiplayer par0, Minecraft par1, int par2, int par3, int par4, int par5, int par6) {
        super(par1, par2, par3, par4, par5, par6);
        this.owner = par0;
    }

    @Override
    public GuiListExtended.IGuiListEntry getListEntry(int par0) {
        if (par0 < this.serverListInternet.size()) {
            return this.serverListInternet.get(par0);
        }

        par0 -= this.serverListInternet.size();
        return par0 == 0 ? this.lanScanEntry : this.serverListLan.get(--par0);
    }

    @Override
    protected int getSize() {
        return this.serverListInternet.size() + 1 + this.serverListLan.size();
    }

    public void setSelectedSlotIndex(int par0) {
        this.selectedSlotIndex = par0;
    }

    @Override
    protected boolean isSelected(int par0) {
        return par0 == this.selectedSlotIndex;
    }

    public int func_148193_k() {
        return this.selectedSlotIndex;
    }

    public void func_148195_a(ServerList par0) {
        this.serverListInternet.clear();

        for (int var2 = 0; var2 < par0.countServers(); var2++) {
            this.serverListInternet.add(new ServerListEntryNormal(this.owner, par0.getServerData(var2)));
        }
    }

    public void func_148194_a(List<LanServerDetector.LanServer> par0) {
        this.serverListLan.clear();

        for (LanServerDetector.LanServer var3 : par0) {
            this.serverListLan.add(new ServerListEntryLanDetected(this.owner, var3));
        }
    }

    @Override
    protected int getScrollBarX() {
        return super.getScrollBarX() + 30;
    }

    @Override
    public int getListWidth() {
        return super.getListWidth() + 85;
    }
}
