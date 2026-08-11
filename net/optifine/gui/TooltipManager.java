package net.optifine.gui;

import java.awt.Rectangle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.IFontRenderer;

public class TooltipManager {
    private GuiScreen guiScreen;
    private TooltipProvider tooltipProvider;
    private int lastMouseX = 0;
    private int lastMouseY = 0;
    private long mouseStillTime = 0L;

    public TooltipManager(GuiScreen par0, TooltipProvider par1) {
        this.guiScreen = par0;
        this.tooltipProvider = par1;
    }

    public void drawTooltips(int par0, int par1, List par2) {
        if (Math.abs(par0 - this.lastMouseX) <= 5 && Math.abs(par1 - this.lastMouseY) <= 5) {
            short var4 = 700;
            if (System.currentTimeMillis() >= this.mouseStillTime + var4) {
                GuiButton var5 = GuiScreenOF.getSelectedButton(par0, par1, par2);
                if (var5 != null) {
                    Rectangle var6 = this.tooltipProvider.getTooltipBounds(this.guiScreen, par0, par1);
                    String[] var7 = this.tooltipProvider.getTooltipLines(var5, var6.width);
                    if (var7 != null) {
                        if (var7.length > 8) {
                            var7 = Arrays.copyOf(var7, 8);
                            var7[var7.length - 1] = var7[var7.length - 1] + " ...";
                        }

                        if (this.tooltipProvider.isRenderBorder()) {
                            int var8 = -528449408;
                            this.drawRectBorder(var6.x, var6.y, var6.x + var6.width, var6.y + var6.height, var8);
                        }

                        Gui.drawRect(var6.x, var6.y, var6.x + var6.width, var6.y + var6.height, -536870912);

                        for (int var12 = 0; var12 < var7.length; var12++) {
                            String var9 = var7[var12];
                            int var10 = 14540253;
                            if (var9.endsWith("!")) {
                                var10 = 16719904;
                            }

                            IFontRenderer var11 = Minecraft.getMinecraft().fontRendererObj;
                            var11.drawStringWithShadow(var9, var6.x + 5, var6.y + 5 + var12 * 11, var10);
                        }
                    }
                }
            }
        } else {
            this.lastMouseX = par0;
            this.lastMouseY = par1;
            this.mouseStillTime = System.currentTimeMillis();
        }
    }

    private void drawRectBorder(int par0, int par1, int par2, int par3, int par4) {
        Gui.drawRect(par0, par1 - 1, par2, par1, par4);
        Gui.drawRect(par0, par3, par2, par3 + 1, par4);
        Gui.drawRect(par0 - 1, par1, par0, par3, par4);
        Gui.drawRect(par2, par1, par2 + 1, par3, par4);
    }
}
