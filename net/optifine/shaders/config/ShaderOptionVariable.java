package net.optifine.shaders.config;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;
import net.optifine.util.StrUtils;

public class ShaderOptionVariable extends ShaderOption {
    private static final Pattern PATTERN_VARIABLE = Pattern.compile(
        "^\\s*#define\\s+(\\w+)\\s+(-?[0-9\\.Ff]+|\\w+)\\s*(//.*)?$"
    );

    public ShaderOptionVariable(String par0, String par1, String par2, String[] par3, String par4) {
        super(par0, par1, par2, par3, par2, par4);
        this.setVisible(this.getValues().length > 1);
    }

    @Override
    public String getSourceLine() {
        return "#define " + this.getName() + " " + this.getValue() + " // Shader option " + this.getValue();
    }

    @Override
    public String getValueText(String par0) {
        String var2 = Shaders.translate("prefix." + this.getName(), "");
        String var3 = super.getValueText(par0);
        String var4 = Shaders.translate("suffix." + this.getName(), "");
        return var2 + var3 + var4;
    }

    @Override
    public String getValueColor(String par0) {
        String var2 = par0.toLowerCase();
        return !var2.equals("false") && !var2.equals("off") ? "§a" : "§c";
    }

    @Override
    public boolean matchesLine(String par0) {
        Matcher var2 = PATTERN_VARIABLE.matcher(par0);
        if (!var2.matches()) {
            return false;
        }

        String var3 = var2.group(1);
        return var3.matches(this.getName());
    }

    public static ShaderOption parseOption(String par0, String par1) {
        Matcher var2 = PATTERN_VARIABLE.matcher(par0);
        if (!var2.matches()) {
            return null;
        }

        String var3 = var2.group(1);
        String var4 = var2.group(2);
        String var5 = var2.group(3);
        String var6 = StrUtils.getSegment(var5, "[", "]");
        if (var6 != null && var6.length() > 0) {
            var5 = var5.replace(var6, "").trim();
        }

        String[] var7 = parseValues(var4, var6);
        if (var3 != null && var3.length() > 0) {
            par1 = StrUtils.removePrefix(par1, "/shaders/");
            return new ShaderOptionVariable(var3, var5, var4, var7, par1);
        } else {
            return null;
        }
    }

    public static String[] parseValues(String par0, String par1) {
        String[] var2 = new String[]{par0};
        if (par1 == null) {
            return var2;
        }

        par1 = par1.trim();
        par1 = StrUtils.removePrefix(par1, "[");
        par1 = StrUtils.removeSuffix(par1, "]");
        par1 = par1.trim();
        if (par1.length() <= 0) {
            return var2;
        }

        String[] var3 = Config.tokenize(par1, " ");
        if (var3.length <= 0) {
            return var2;
        }

        if (!Arrays.asList(var3).contains(par0)) {
            var3 = (String[])Config.addObjectToArray(var3, par0, 0);
        }

        return var3;
    }
}
