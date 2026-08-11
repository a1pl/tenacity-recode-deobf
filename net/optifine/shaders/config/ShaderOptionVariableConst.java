package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.util.StrUtils;

public class ShaderOptionVariableConst extends ShaderOptionVariable {
    private String type = null;
    private static final Pattern PATTERN_CONST = Pattern.compile(
        "^\\s*const\\s*(float|int)\\s*([A-Za-z0-9_]+)\\s*=\\s*(-?[0-9\\.]+f?F?)\\s*;\\s*(//.*)?$"
    );

    public ShaderOptionVariableConst(String par0, String par1, String par2, String par3, String[] par4, String par5) {
        super(par0, par2, par3, par4, par5);
        this.type = par1;
    }

    @Override
    public String getSourceLine() {
        return "const "
            + this.type
            + " "
            + this.getName()
            + " = "
            + this.getValue()
            + "; // Shader option "
            + this.getValue();
    }

    @Override
    public boolean matchesLine(String par0) {
        Matcher var2 = PATTERN_CONST.matcher(par0);
        if (!var2.matches()) {
            return false;
        }

        String var3 = var2.group(2);
        return var3.matches(this.getName());
    }

    public static ShaderOption parseOption(String par0, String par1) {
        Matcher var2 = PATTERN_CONST.matcher(par0);
        if (!var2.matches()) {
            return null;
        }

        String var3 = var2.group(1);
        String var4 = var2.group(2);
        String var5 = var2.group(3);
        String var6 = var2.group(4);
        String var7 = StrUtils.getSegment(var6, "[", "]");
        if (var7 != null && var7.length() > 0) {
            var6 = var6.replace(var7, "").trim();
        }

        String[] var8 = parseValues(var5, var7);
        if (var4 != null && var4.length() > 0) {
            par1 = StrUtils.removePrefix(par1, "/shaders/");
            return new ShaderOptionVariableConst(var4, var3, var6, var5, var8, par1);
        } else {
            return null;
        }
    }
}
