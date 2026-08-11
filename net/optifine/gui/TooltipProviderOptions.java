package net.optifine.gui;

import java.awt.Rectangle;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;
import net.optifine.Lang;

public class TooltipProviderOptions implements TooltipProvider {
    @Override
    public Rectangle getTooltipBounds(GuiScreen par0, int par1, int par2) {
        int var4 = par0.width / 2 - 150;
        int var5 = par0.height / 6 - 7;
        if (par2 <= var5 + 98) {
            var5 += 105;
        }

        int var6 = var4 + 150 + 150;
        int var7 = var5 + 84 + 10;
        return new Rectangle(var4, var5, var6 - var4, var7 - var5);
    }

    @Override
    public boolean isRenderBorder() {
        return false;
    }

    @Override
    public String[] getTooltipLines(GuiButton par0, int par1) {
        if (!(par0 instanceof IOptionControl)) {
            return null;
        }

        IOptionControl var3 = (IOptionControl)par0;
        GameSettings.Options var4 = var3.getOption();
        return getTooltipLines(var4.getEnumString());
    }

    public static String[] getTooltipLines(String par0) {
        ArrayList var1 = new ArrayList();

        for (int var2 = 0; var2 < 10; var2++) {
            String var3 = par0 + ".tooltip." + (var2 + 1);
            String var4 = Lang.get(var3, (String)null);
            if (var4 == null) {
                break;
            }

            var1.add(var4);
        }

        return var1.size() <= 0 ? null : var1.toArray(new String[var1.size()]);
    }
}
