package net.minecraft.client.gui;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;

public class GuiResourcePackAvailable extends GuiResourcePackList {
    public GuiResourcePackAvailable(Minecraft par0, int par1, int par2, List<ResourcePackListEntry> par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    protected String getListHeader() {
        return I18n.format("resourcePack.available.title");
    }
}
