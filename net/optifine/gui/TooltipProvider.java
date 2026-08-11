package net.optifine.gui;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public interface TooltipProvider {
    Rectangle getTooltipBounds(GuiScreen par0, int par1, int par2);

    String[] getTooltipLines(GuiButton par0, int par1);

    boolean isRenderBorder();
}
