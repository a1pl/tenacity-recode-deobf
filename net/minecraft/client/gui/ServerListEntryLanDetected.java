package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.LanServerDetector;
import net.minecraft.client.resources.I18n;

public class ServerListEntryLanDetected implements GuiListExtended.IGuiListEntry {
    private final GuiMultiplayer field_148292_c;
    protected final Minecraft mc;
    protected final LanServerDetector.LanServer field_148291_b;
    private long field_148290_d = 0L;

    protected ServerListEntryLanDetected(GuiMultiplayer par0, LanServerDetector.LanServer par1) {
        this.field_148292_c = par0;
        this.field_148291_b = par1;
        this.mc = Minecraft.getMinecraft();
    }

    @Override
    public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
        this.mc.fontRendererObj.drawString(I18n.format("lanServer.title"), par1 + 32 + 3, par2 + 1, 16777215);
        this.mc.fontRendererObj.drawString(this.field_148291_b.getServerMotd(), par1 + 32 + 3, par2 + 12, 8421504);
        if (this.mc.gameSettings.hideServerAddress) {
            this.mc
                .fontRendererObj
                .drawString(I18n.format("selectServer.hiddenAddress"), par1 + 32 + 3, par2 + 12 + 11, 3158064);
        } else {
            this.mc
                .fontRendererObj
                .drawString(this.field_148291_b.getServerIpPort(), par1 + 32 + 3, par2 + 12 + 11, 3158064);
        }
    }

    @Override
    public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
        this.field_148292_c.selectServer(par0);
        if (Minecraft.getSystemTime() - this.field_148290_d < 250L) {
            this.field_148292_c.connectToSelected();
        }

        this.field_148290_d = Minecraft.getSystemTime();
        return false;
    }

    @Override
    public void setSelected(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
    }

    public LanServerDetector.LanServer getLanServer() {
        return this.field_148291_b;
    }
}
