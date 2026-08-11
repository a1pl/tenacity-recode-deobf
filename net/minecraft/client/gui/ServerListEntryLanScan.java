package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;

public class ServerListEntryLanScan implements GuiListExtended.IGuiListEntry {
    private final Minecraft mc = Minecraft.getMinecraft();

    @Override
    public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
        int var9 = par2 + par4 / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2;
        this.mc
            .fontRendererObj
            .drawString(
                I18n.format("lanServer.scanning"),
                this.mc.currentScreen.width / 2
                    - this.mc.fontRendererObj.getStringWidth(I18n.format("lanServer.scanning")) / 2.0F,
                var9,
                16777215
            );
        String var10;
        switch ((int)(Minecraft.getSystemTime() / 300L % 4L)) {
            case 0:
            default:
                var10 = "O o o";
                break;
            case 1:
            case 3:
                var10 = "o O o";
                break;
            case 2:
                var10 = "o o O";
        }

        this.mc
            .fontRendererObj
            .drawString(
                var10,
                this.mc.currentScreen.width / 2 - this.mc.fontRendererObj.getStringWidth(var10) / 2.0F,
                var9 + this.mc.fontRendererObj.FONT_HEIGHT,
                8421504
            );
    }

    @Override
    public void setSelected(int par0, int par1, int par2) {
    }

    @Override
    public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
        return false;
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
    }
}
