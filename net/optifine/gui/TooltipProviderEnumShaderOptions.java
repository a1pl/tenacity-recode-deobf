package net.optifine.gui;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.optifine.shaders.config.EnumShaderOption;
import net.optifine.shaders.gui.GuiButtonDownloadShaders;
import net.optifine.shaders.gui.GuiButtonEnumShaderOption;

public class TooltipProviderEnumShaderOptions implements TooltipProvider {
    @Override
    public Rectangle getTooltipBounds(GuiScreen par0, int par1, int par2) {
        int var4 = par0.width - 450;
        byte var5 = 35;
        if (var4 < 10) {
            var4 = 10;
        }

        if (par2 <= var5 + 94) {
            var5 += 100;
        }

        int var6 = var4 + 150 + 150;
        int var7 = var5 + 84 + 10;
        return new Rectangle(var4, var5, var6 - var4, var7 - var5);
    }

    @Override
    public boolean isRenderBorder() {
        return true;
    }

    @Override
    public String[] getTooltipLines(GuiButton par0, int par1) {
        if (par0 instanceof GuiButtonDownloadShaders) {
            return TooltipProviderOptions.getTooltipLines("of.options.shaders.DOWNLOAD");
        }

        if (!(par0 instanceof GuiButtonEnumShaderOption)) {
            return null;
        }

        GuiButtonEnumShaderOption var3 = (GuiButtonEnumShaderOption)par0;
        EnumShaderOption var4 = var3.getEnumShaderOption();
        return this.getTooltipLines(var4);
    }

    private String[] getTooltipLines(EnumShaderOption par0) {
        return TooltipProviderOptions.getTooltipLines(par0.getResourceKey());
    }
}
