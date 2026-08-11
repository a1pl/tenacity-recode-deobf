package net.optifine.shaders.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderParser {
    public static Pattern PATTERN_UNIFORM = Pattern.compile("\\s*uniform\\s+\\w+\\s+(\\w+).*");
    public static Pattern PATTERN_ATTRIBUTE = Pattern.compile("\\s*attribute\\s+\\w+\\s+(\\w+).*");
    public static Pattern PATTERN_CONST_INT = Pattern.compile("\\s*const\\s+int\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
    public static Pattern PATTERN_CONST_FLOAT = Pattern.compile(
        "\\s*const\\s+float\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*"
    );
    public static Pattern PATTERN_CONST_VEC4 = Pattern.compile("\\s*const\\s+vec4\\s+(\\w+)\\s*=\\s*(.+)\\s*;.*");
    public static Pattern PATTERN_CONST_BOOL = Pattern.compile("\\s*const\\s+bool\\s+(\\w+)\\s*=\\s*(\\w+)\\s*;.*");
    public static Pattern PATTERN_PROPERTY = Pattern.compile("\\s*(/\\*|//)?\\s*([A-Z]+):\\s*(\\w+)\\s*(\\*/.*|\\s*)");
    public static Pattern PATTERN_EXTENSION = Pattern.compile("\\s*#\\s*extension\\s+(\\w+)\\s*:\\s*(\\w+).*");
    public static Pattern PATTERN_DEFERRED_FSH = Pattern.compile(".*deferred[0-9]*\\.fsh");
    public static Pattern PATTERN_COMPOSITE_FSH = Pattern.compile(".*composite[0-9]*\\.fsh");
    public static Pattern PATTERN_FINAL_FSH = Pattern.compile(".*final\\.fsh");
    public static Pattern PATTERN_DRAW_BUFFERS = Pattern.compile("[0-7N]*");

    public static ShaderLine parseLine(String par0) {
        Matcher var1 = PATTERN_UNIFORM.matcher(par0);
        if (var1.matches()) {
            return new ShaderLine(1, var1.group(1), "", par0);
        }

        Matcher var2 = PATTERN_ATTRIBUTE.matcher(par0);
        if (var2.matches()) {
            return new ShaderLine(2, var2.group(1), "", par0);
        }

        Matcher var3 = PATTERN_PROPERTY.matcher(par0);
        if (var3.matches()) {
            return new ShaderLine(6, var3.group(2), var3.group(3), par0);
        }

        Matcher var4 = PATTERN_CONST_INT.matcher(par0);
        if (var4.matches()) {
            return new ShaderLine(3, var4.group(1), var4.group(2), par0);
        }

        Matcher var5 = PATTERN_CONST_FLOAT.matcher(par0);
        if (var5.matches()) {
            return new ShaderLine(4, var5.group(1), var5.group(2), par0);
        }

        Matcher var6 = PATTERN_CONST_BOOL.matcher(par0);
        if (var6.matches()) {
            return new ShaderLine(5, var6.group(1), var6.group(2), par0);
        }

        Matcher var7 = PATTERN_EXTENSION.matcher(par0);
        if (var7.matches()) {
            return new ShaderLine(7, var7.group(1), var7.group(2), par0);
        }

        Matcher var8 = PATTERN_CONST_VEC4.matcher(par0);
        return var8.matches() ? new ShaderLine(8, var8.group(1), var8.group(2), par0) : null;
    }

    public static int getIndex(String par0, String par1, int par2, int par3) {
        if (par0.length() != par1.length() + 1) {
            return -1;
        }

        if (!par0.startsWith(par1)) {
            return -1;
        }

        int var4 = par0.charAt(par1.length()) - '0';
        return var4 >= par2 && var4 <= par3 ? var4 : -1;
    }

    public static int getShadowDepthIndex(String par0) {
        return par0.equals("shadow") ? 0 : (par0.equals("watershadow") ? 1 : getIndex(par0, "shadowtex", 0, 1));
    }

    public static int getShadowColorIndex(String par0) {
        return par0.equals("shadowcolor") ? 0 : getIndex(par0, "shadowcolor", 0, 1);
    }

    public static int getDepthIndex(String par0) {
        return getIndex(par0, "depthtex", 0, 2);
    }

    public static int getColorIndex(String par0) {
        int var1 = getIndex(par0, "gaux", 1, 4);
        return var1 > 0 ? var1 + 3 : getIndex(par0, "colortex", 4, 7);
    }

    public static boolean isDeferred(String par0) {
        return PATTERN_DEFERRED_FSH.matcher(par0).matches();
    }

    public static boolean isComposite(String par0) {
        return PATTERN_COMPOSITE_FSH.matcher(par0).matches();
    }

    public static boolean isFinal(String par0) {
        return PATTERN_FINAL_FSH.matcher(par0).matches();
    }

    public static boolean isValidDrawBuffers(String par0) {
        return PATTERN_DRAW_BUFFERS.matcher(par0).matches();
    }
}
