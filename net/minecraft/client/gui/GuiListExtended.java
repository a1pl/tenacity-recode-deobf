package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;

public abstract class GuiListExtended extends GuiSlot {
    public GuiListExtended(Minecraft par0, int par1, int par2, int par3, int par4, int par5) {
        super(par0, par1, par2, par3, par4, par5);
    }

    @Override
    protected void elementClicked(int par0, boolean par1, int par2, int par3) {
    }

    @Override
    protected boolean isSelected(int par0) {
        return false;
    }

    @Override
    protected void drawBackground() {
    }

    @Override
    protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
        this.getListEntry(par0)
            .drawEntry(
                par0,
                par1,
                par2,
                this.getListWidth(),
                par3,
                par4,
                par5,
                this.getSlotIndexFromScreenCoords(par4, par5) == par0
            );
    }

    @Override
    protected void func_178040_a(int par0, int par1, int par2) {
        this.getListEntry(par0).setSelected(par0, par1, par2);
    }

    public boolean mouseClicked(int par0, int par1, int par2) {
        if (this.isMouseYWithinSlotBounds(par1)) {
            int var4 = this.getSlotIndexFromScreenCoords(par0, par1);
            if (var4 >= 0) {
                int var5 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
                int var6 = this.top + 4 - this.getAmountScrolled() + var4 * this.slotHeight + this.headerPadding;
                int var7 = par0 - var5;
                int var8 = par1 - var6;
                if (this.getListEntry(var4).mousePressed(var4, par0, par1, par2, var7, var8)) {
                    this.setEnabled(false);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean mouseReleased(int par0, int par1, int par2) {
        for (int var4 = 0; var4 < this.getSize(); var4++) {
            int var5 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
            int var6 = this.top + 4 - this.getAmountScrolled() + var4 * this.slotHeight + this.headerPadding;
            int var7 = par0 - var5;
            int var8 = par1 - var6;
            this.getListEntry(var4).mouseReleased(var4, par0, par1, par2, var7, var8);
        }

        this.setEnabled(true);
        return false;
    }

    public abstract GuiListExtended.IGuiListEntry getListEntry(int par0);

    public interface IGuiListEntry {
        void setSelected(int par0, int par1, int par2);

        void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7);

        boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5);

        void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5);
    }
}
