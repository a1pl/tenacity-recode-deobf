package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.optifine.util.IteratorCache;

public class ClassInheritanceMultiMap<T> extends AbstractSet<T> {
    private static final Set<Class<?>> field_181158_a = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private final Map<Class<?>, List<T>> map = Maps.newHashMap();
    private final Set<Class<?>> knownKeys = Sets.newIdentityHashSet();
    private final Class<T> baseClass;
    private final List<T> values = Lists.newArrayList();
    public boolean empty;

    public ClassInheritanceMultiMap(Class<T> par0) {
        this.baseClass = par0;
        this.knownKeys.add(par0);
        this.map.put(par0, this.values);

        for (Class var3 : field_181158_a) {
            this.createLookup(var3);
        }

        this.empty = this.values.size() == 0;
    }

    protected void createLookup(Class<?> par0) {
        field_181158_dev.tenacity.add(par0);
        int var2 = this.values.size();

        for (int var3 = 0; var3 < var2; var3++) {
            Object var4 = this.values.get(var3);
            if (par0.isAssignableFrom(var4.getClass())) {
                this.addForClass((T)var4, par0);
            }
        }

        this.knownKeys.add(par0);
    }

    protected Class<?> initializeClassLookup(Class<?> par0) {
        if (this.baseClass.isAssignableFrom(par0)) {
            if (!this.knownKeys.contains(par0)) {
                this.createLookup(par0);
            }

            return par0;
        } else {
            throw new IllegalArgumentException("Don't know how to search for " + par0);
        }
    }

    @Override
    public boolean add(T par0) {
        for (Class var3 : this.knownKeys) {
            if (var3.isAssignableFrom(par0.getClass())) {
                this.addForClass((T)par0, var3);
            }
        }

        this.empty = this.values.size() == 0;
        return true;
    }

    private void addForClass(T par0, Class<?> par1) {
        List var3 = this.map.get(par1);
        if (var3 == null) {
            this.map.put(par1, Lists.newArrayList(new Object[]{par0}));
        } else {
            var3.add(par0);
        }

        this.empty = this.values.size() == 0;
    }

    @Override
    public boolean remove(Object par0) {
        Object var2 = par0;
        boolean var3 = false;

        for (Class var5 : this.knownKeys) {
            if (var5.isAssignableFrom(var2.getClass())) {
                List var6 = this.map.get(var5);
                if (var6 != null && var6.remove(var2)) {
                    var3 = true;
                }
            }
        }

        this.empty = this.values.size() == 0;
        return var3;
    }

    @Override
    public boolean contains(Object par0) {
        return Iterators.contains(this.getByClass(par0.getClass()).iterator(), par0);
    }

    public <S> Iterable<S> getByClass(Class<S> par0) {
        return new Iterable<S>() {
            @Override
            public Iterator<S> iterator() {
                List var1 = ClassInheritanceMultiMap.this.map
                    .get(ClassInheritanceMultiMap.this.initializeClassLookup(par0));
                if (var1 == null) {
                    return Collections.emptyIterator();
                }

                Iterator var2 = var1.iterator();
                return Iterators.filter(var2, par0);
            }
        };
    }

    @Override
    public Iterator<T> iterator() {
        return this.values.isEmpty() ? Collections.emptyIterator() : IteratorCache.getReadOnly(this.values);
    }

    @Override
    public int size() {
        return this.values.size();
    }

    @Override
    public boolean isEmpty() {
        return this.empty;
    }
}
