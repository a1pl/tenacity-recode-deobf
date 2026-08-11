package net.optifine.util;

import java.util.HashMap;
import java.util.Map;

public class TimedEvent {
    private static Map<String, Long> mapEventTimes = new HashMap<>();

    public static boolean isActive(String par0, long par1) {
        synchronized (mapEventTimes) {
            long var4 = System.currentTimeMillis();
            Long var6 = mapEventTimes.get(par0);
            if (var6 == null) {
                var6 = new Long(var4);
                mapEventTimes.put(par0, var6);
            }

            long var7 = var6;
            if (var4 < var7 + par1) {
                return false;
            }

            mapEventTimes.put(par0, new Long(var4));
            return true;
        }
    }
}
