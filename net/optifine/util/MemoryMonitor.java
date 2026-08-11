package net.optifine.util;

public class MemoryMonitor {
    private static long startTimeMs = System.currentTimeMillis();
    private static long startMemory = getMemoryUsed();
    private static long lastTimeMs = startTimeMs;
    private static long lastMemory = startMemory;
    private static boolean gcEvent = false;
    private static int memBytesSec = 0;
    private static long MB = 1048576L;

    public static void update() {
        long var0 = System.currentTimeMillis();
        long var2 = getMemoryUsed();
        gcEvent = var2 < lastMemory;
        if (gcEvent) {
            long var4 = lastTimeMs - startTimeMs;
            long var6 = lastMemory - startMemory;
            double var8 = var4 / 1000.0;
            int var10 = (int)(var6 / var8);
            if (var10 > 0) {
                memBytesSec = var10;
            }

            startTimeMs = var0;
            startMemory = var2;
        }

        lastTimeMs = var0;
        lastMemory = var2;
    }

    private static long getMemoryUsed() {
        Runtime var0 = Runtime.getRuntime();
        return var0.totalMemory() - var0.freeMemory();
    }

    public static long getStartTimeMs() {
        return startTimeMs;
    }

    public static long getStartMemoryMb() {
        return startMemory / MB;
    }

    public static boolean isGcEvent() {
        return gcEvent;
    }

    public static long getAllocationRateMb() {
        return memBytesSec / MB;
    }
}
