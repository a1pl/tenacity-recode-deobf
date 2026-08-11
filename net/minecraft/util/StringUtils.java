package net.minecraft.util;

import java.util.regex.Pattern;

public class StringUtils {
    private static final Pattern patternControlCode = Pattern.compile("(?i)\\u00A7[\\dA-FK-OR]");
    private static final Pattern colorPatternCodes = Pattern.compile("(?i)\\u00A7[\\dA-F]");

    public static String ticksToElapsedTime(int par0) {
        int var1 = par0 / 20;
        int var2 = var1 / 60;
        var1 %= 60;
        return var1 < 10 ? var2 + ":0" + var1 : var2 + ":" + var1;
    }

    public static String stripControlCodes(String par0) {
        return patternControlCode.matcher(par0).replaceAll("");
    }

    public static String stripColorCodes(String par0) {
        return colorPatternCodes.matcher(par0).replaceAll("");
    }

    public static boolean isNullOrEmpty(String par0) {
        return org.apache.commons.lang3.StringUtils.isEmpty(par0);
    }
}
