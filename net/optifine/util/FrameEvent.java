package net.optifine.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class FrameEvent {
    private static Map<String, Integer> mapEventFrames = new HashMap<>();

    public static boolean isActive(String par0, int par1) {
        synchronized (mapEventFrames) {
            int var3 = Minecraft.getMinecraft().entityRenderer.frameCount;
            Integer var4 = mapEventFrames.get(par0);
            if (var4 == null) {
                var4 = new Integer(var3);
                mapEventFrames.put(par0, var4);
            }

            int var5 = var4;
            if (var3 > var5 && var3 < var5 + par1) {
                return false;
            }

            mapEventFrames.put(par0, new Integer(var3));
            return true;
        }
    }
}
