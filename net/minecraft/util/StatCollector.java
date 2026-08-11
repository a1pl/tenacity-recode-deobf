package net.minecraft.util;

public class StatCollector {
    private static StringTranslate localizedName = StringTranslate.getInstance();
    private static StringTranslate fallbackTranslator = new StringTranslate();

    public static String translateToLocal(String par0) {
        return localizedName.translateKey(par0);
    }

    public static String translateToLocalFormatted(String par0, Object... par1) {
        return localizedName.translateKeyFormat(par0, par1);
    }

    public static String translateToFallback(String par0) {
        return fallbackTranslator.translateKey(par0);
    }

    public static boolean canTranslate(String par0) {
        return localizedName.isKeyTranslated(par0);
    }

    public static long getLastTranslationUpdateTimeInMilliseconds() {
        return localizedName.getLastUpdateTimeInMilliseconds();
    }
}
