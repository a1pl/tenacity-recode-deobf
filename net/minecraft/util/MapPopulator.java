package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class MapPopulator {
    public static <K, V> Map<K, V> createMap(Iterable<K> par0, Iterable<V> par1) {
        return populateMap(par0, par1, Maps.newLinkedHashMap());
    }

    public static <K, V> Map<K, V> populateMap(Iterable<K> par0, Iterable<V> par1, Map<K, V> par2) {
        Iterator var3 = par1.iterator();

        for (Object var5 : par0) {
            par2.put(var5, var3.next());
        }

        if (var3.hasNext()) {
            throw new NoSuchElementException();
        } else {
            return par2;
        }
    }
}
