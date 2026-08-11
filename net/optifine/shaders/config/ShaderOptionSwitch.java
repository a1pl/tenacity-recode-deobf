package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.util.StrUtils;

public class ShaderOptionSwitch extends ShaderOption {
    private static final Pattern PATTERN_DEFINE = Pattern.compile(
        "^\\s*(//)?\\s*#define\\s+([A-Za-z0-9_]+)\\s*(//.*)?$"
    );
    private static final Pattern PATTERN_IFDEF = Pattern.compile("^\\s*#if(n)?def\\s+([A-Za-z0-9_]+)(\\s*)?$");

    public ShaderOptionSwitch(String par0, String par1, String par2, String par3) {
        super(par0, par1, par2, new String[]{"false", "true"}, par2, par3);
    }

    @Override
    public String getSourceLine() {
        return isTrue(this.getValue())
            ? "#define " + this.getName() + " // Shader option ON"
            : "//#define " + this.getName() + " // Shader option OFF";
    }

    @Override
    public String getValueText(String par0) {
        String var2 = super.getValueText(par0);
        return var2 != par0 ? var2 : (isTrue(par0) ? Lang.getOn() : Lang.getOff());
    }

    @Override
    public String getValueColor(String par0) {
        return isTrue(par0) ? "§a" : "§c";
    }

    public static ShaderOption parseOption(String par0, String par1) {
        Matcher var2 = PATTERN_DEFINE.matcher(par0);
        if (!var2.matches()) {
            return null;
        } else {
            String var3 = var2.group(1);
            String var4 = var2.group(2);
            String var5 = var2.group(3);
            if (var4 != null && var4.length() > 0) {
                boolean var6 = Config.equals(var3, "//");
                boolean var7 = !var6;
                par1 = StrUtils.removePrefix(par1, "/shaders/");
                return new ShaderOptionSwitch(var4, var5, String.valueOf(var7), par1);
            } else {
                return null;
            }
        }
    }

    @Override
    public boolean matchesLine(String par0) {
        Matcher var2 = PATTERN_DEFINE.matcher(par0);
        if (!var2.matches()) {
            return false;
        }

        String var3 = var2.group(2);
        return var3.matches(this.getName());
    }

    @Override
    public boolean checkUsed() {
        return true;
    }

    @Override
    public boolean isUsedInLine(String par0) {
        Matcher var2 = PATTERN_IFDEF.matcher(par0);
        if (var2.matches()) {
            String var3 = var2.group(2);
            if (var3.equals(this.getName())) {
                return true;
            }
        }

        return false;
    }

    public static boolean isTrue(String par0) {
        return Boolean.valueOf(par0);
    }
}
