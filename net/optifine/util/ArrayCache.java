package net.optifine.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;

public class ArrayCache {
    private Class elementClass = null;
    private int maxCacheSize = 0;
    private ArrayDeque cache = new ArrayDeque();

    public ArrayCache(Class par0, int par1) {
        this.elementClass = par0;
        this.maxCacheSize = par1;
    }

    public synchronized Object allocate(int par0) {
        Object var2 = this.cache.pollLast();
        if (var2 == null || Array.getLength(var2) < par0) {
            var2 = Array.newInstance(this.elementClass, par0);
        }

        return var2;
    }

    public synchronized void free(Object par0) {
        if (par0 != null) {
            Class var2 = par0.getClass();
            if (var2.getComponentType() != this.elementClass) {
                throw new IllegalArgumentException("Wrong component type");
            }

            if (this.cache.size() < this.maxCacheSize) {
                this.cache.add(par0);
            }
        }
    }
}
