package net.optifine.gui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.gui.GuiButtonShaderOption;
import net.optifine.util.StrUtils;

public class TooltipProviderShaderOptions extends TooltipProviderOptions {
    @Override
    public String[] getTooltipLines(GuiButton par0, int par1) {
        if (!(par0 instanceof GuiButtonShaderOption)) {
            return null;
        }

        GuiButtonShaderOption var3 = (GuiButtonShaderOption)par0;
        ShaderOption var4 = var3.getShaderOption();
        return this.makeTooltipLines(var4, par1);
    }

    private String[] makeTooltipLines(ShaderOption par0, int par1) {
        String var3 = par0.getNameText();
        String var4 = Config.normalize(par0.getDescriptionText()).trim();
        String[] var5 = this.splitDescription(var4);
        GameSettings var6 = Config.getGameSettings();
        String var7 = null;
        if (!var3.equals(par0.getName()) && var6.advancedItemTooltips) {
            var7 = "§8" + Lang.get("of.general.id") + ": " + par0.getName();
        }

        String var8 = null;
        if (par0.getPaths() != null && var6.advancedItemTooltips) {
            var8 = "§8" + Lang.get("of.general.from") + ": " + Config.arrayToString(par0.getPaths());
        }

        String var9 = null;
        if (par0.getValueDefault() != null && var6.advancedItemTooltips) {
            String var10 = par0.isEnabled()
                ? par0.getValueText(par0.getValueDefault())
                : Lang.get("of.general.ambiguous");
            var9 = "§8" + Lang.getDefault() + ": " + var10;
        }

        ArrayList var12 = new ArrayList();
        var12.add(var3);
        var12.addAll(Arrays.asList(var5));
        if (var7 != null) {
            var12.add(var7);
        }

        if (var8 != null) {
            var12.add(var8);
        }

        if (var9 != null) {
            var12.add(var9);
        }

        return this.makeTooltipLines(par1, var12);
    }

    private String[] splitDescription(String par0) {
        if (par0.length() <= 0) {
            return new String[0];
        }

        par0 = StrUtils.removePrefix(par0, "//");
        String[] var2 = par0.split("\\. ");

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = "- " + var2[var3].trim();
            var2[var3] = StrUtils.removeSuffix(var2[var3], ".");
        }

        return var2;
    }

    private String[] makeTooltipLines(int par0, List<String> par1) {
        IFontRenderer var3 = Config.getMinecraft().fontRendererObj;
        ArrayList var4 = new ArrayList();

        for (int var5 = 0; var5 < par1.size(); var5++) {
            String var6 = (String)par1.get(var5);
            if (var6 != null && var6.length() > 0) {
                for (String var8 : var3.listFormattedStringToWidth(var6, par0)) {
                    var4.add(var8);
                }
            }
        }

        return var4.toArray(new String[var4.size()]);
    }
}
