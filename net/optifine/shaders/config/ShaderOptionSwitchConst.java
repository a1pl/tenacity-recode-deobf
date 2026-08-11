package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.util.StrUtils;

public class ShaderOptionSwitchConst extends ShaderOptionSwitch {
    private static final Pattern PATTERN_CONST = Pattern.compile(
        "^\\s*const\\s*bool\\s*([A-Za-z0-9_]+)\\s*=\\s*(true|false)\\s*;\\s*(//.*)?$"
    );

    public ShaderOptionSwitchConst(String par0, String par1, String par2, String par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public String getSourceLine() {
        return "const bool " + this.getName() + " = " + this.getValue() + "; // Shader option " + this.getValue();
    }

    public static ShaderOption parseOption(String par0, String par1) {
        Matcher var2 = PATTERN_CONST.matcher(par0);
        if (!var2.matches()) {
            return null;
        } else {
            String var3 = var2.group(1);
            String var4 = var2.group(2);
            String var5 = var2.group(3);
            if (var3 != null && var3.length() > 0) {
                par1 = StrUtils.removePrefix(par1, "/shaders/");
                ShaderOptionSwitchConst var6 = new ShaderOptionSwitchConst(var3, var5, var4, par1);
                var6.setVisible(false);
                return var6;
            } else {
                return null;
            }
        }
    }

    @Override
    public boolean matchesLine(String par0) {
        Matcher var2 = PATTERN_CONST.matcher(par0);
        if (!var2.matches()) {
            return false;
        }

        String var3 = var2.group(1);
        return var3.matches(this.getName());
    }

    @Override
    public boolean checkUsed() {
        return false;
    }
}
