package net.minecraft.client.resources;

import java.util.Map;

public class I18n {
    private static Locale i18nLocale;

    static void setLocale(Locale par0) {
        i18nLocale = par0;
    }

    public static String format(String par0, Object... par1) {
        return i18nLocale.formatMessage(par0, par1);
    }

    public static Map getLocaleProperties() {
        return i18nLocale.properties;
    }
}
