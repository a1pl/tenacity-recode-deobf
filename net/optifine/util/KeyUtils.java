package net.optifine.util;

import java.util.Arrays;
import java.util.HashSet;
import net.minecraft.client.settings.KeyBinding;

public class KeyUtils {
    public static void fixKeyConflicts(KeyBinding[] par0, KeyBinding[] par1) {
        HashSet var2 = new HashSet();

        for (int var3 = 0; var3 < par1.length; var3++) {
            KeyBinding var4 = par1[var3];
            var2.add(var4.getKeyCode());
        }

        HashSet var7 = new HashSet<>(Arrays.asList(par0));
        var7.removeAll(Arrays.asList(par1));

        for (KeyBinding var5 : var7) {
            Integer var6 = var5.getKeyCode();
            if (var2.contains(var6)) {
                var5.setKeyCode(0);
            }
        }
    }
}
