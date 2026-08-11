package net.minecraft.util;

import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

public class ObjectIntIdentityMap<T> implements IObjectIntIterable<T> {
    private final IdentityHashMap<T, Integer> identityMap = new IdentityHashMap<>(512);
    private final List<T> objectList = Lists.newArrayList();

    public void put(T par0, int par1) {
        this.identityMap.put((T)par0, par1);

        while (this.objectList.size() <= par1) {
            this.objectList.add(null);
        }

        this.objectList.set(par1, (T)par0);
    }

    public int get(T par0) {
        Integer var2 = this.identityMap.get(par0);
        return var2 == null ? -1 : var2;
    }

    public final T getByValue(int par0) {
        return par0 >= 0 && par0 < this.objectList.size() ? this.objectList.get(par0) : null;
    }

    @Override
    public Iterator<T> iterator() {
        return Iterators.filter(this.objectList.iterator(), Predicates.notNull());
    }
}
