package net.minecraft.client.gui;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.util.EnumChatFormatting;

public abstract class GuiResourcePackList extends GuiListExtended {
    protected final Minecraft mc;
    protected final List<ResourcePackListEntry> field_148204_l;

    public GuiResourcePackList(Minecraft par0, int par1, int par2, List<ResourcePackListEntry> par3) {
        super(par0, par1, par2, 32, par2 - 55 + 4, 36);
        this.mc = par0;
        this.field_148204_l = par3;
        this.field_148163_i = false;
        this.setHasListHeader(true, (int)(par0.fontRendererObj.FONT_HEIGHT * 1.5F));
    }

    @Override
    protected void drawListHeader(int par0, int par1, Tessellator par2) {
        String var4 = EnumChatFormatting.UNDERLINE + "" + EnumChatFormatting.BOLD + this.getListHeader();
        this.mc
            .fontRendererObj
            .drawString(
                var4,
                par0 + this.width / 2 - this.mc.fontRendererObj.getStringWidth(var4) / 2.0F,
                Math.min(this.top + 3, par1),
                16777215
            );
    }

    protected abstract String getListHeader();

    public List<ResourcePackListEntry> getList() {
        return this.field_148204_l;
    }

    @Override
    protected int getSize() {
        return this.getList().size();
    }

    public ResourcePackListEntry getListEntry(int par0) {
        return this.getList().get(par0);
    }

    @Override
    public int getListWidth() {
        return this.width;
    }

    @Override
    protected int getScrollBarX() {
        return this.right - 6;
    }
}
