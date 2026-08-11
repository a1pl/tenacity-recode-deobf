package net.minecraft.util;

public class IntegerCache {
    private static final Integer[] CACHE = new Integer[65535];

    public static Integer getInteger(int par0) {
        return par0 >= 0 && par0 < CACHE.length ? CACHE[par0] : new Integer(par0);
    }

    static {
        int var0 = 0;

        for (int var1 = CACHE.length; var0 < var1; var0++) {
            CACHE[var0] = var0;
        }
    }
}
