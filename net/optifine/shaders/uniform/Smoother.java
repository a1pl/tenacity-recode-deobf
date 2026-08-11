package net.optifine.shaders.uniform;

import java.util.HashMap;
import java.util.Map;
import net.optifine.util.CounterInt;
import net.optifine.util.SmoothFloat;

public class Smoother {
    private static Map<Integer, SmoothFloat> mapSmoothValues = new HashMap<>();
    private static CounterInt counterIds = new CounterInt(1);

    public static float getSmoothValue(int par0, float par1, float par2, float par3) {
        synchronized (mapSmoothValues) {
            Integer var5 = par0;
            SmoothFloat var6 = mapSmoothValues.get(var5);
            if (var6 == null) {
                var6 = new SmoothFloat(par1, par2, par3);
                mapSmoothValues.put(var5, var6);
            }

            return var6.getSmoothValue(par1, par2, par3);
        }
    }

    public static int getNextId() {
        synchronized (counterIds) {
            return counterIds.nextValue();
        }
    }

    public static void resetValues() {
        synchronized (mapSmoothValues) {
            mapSmoothValues.clear();
        }
    }
}
