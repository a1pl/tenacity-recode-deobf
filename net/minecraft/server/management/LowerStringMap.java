package net.minecraft.server.management;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class LowerStringMap<V> implements Map<String, V> {
    private final Map<String, V> internalMap = Maps.newLinkedHashMap();

    @Override
    public int size() {
        return this.internalMap.size();
    }

    @Override
    public boolean isEmpty() {
        return this.internalMap.isEmpty();
    }

    @Override
    public boolean containsKey(Object par0) {
        return this.internalMap.containsKey(par0.toString().toLowerCase());
    }

    @Override
    public boolean containsValue(Object par0) {
        return this.internalMap.containsKey(par0);
    }

    @Override
    public V get(Object par0) {
        return this.internalMap.get(par0.toString().toLowerCase());
    }

    public V put(String par0, V par1) {
        return this.internalMap.put(par0.toLowerCase(), (V)par1);
    }

    @Override
    public V remove(Object par0) {
        return this.internalMap.remove(par0.toString().toLowerCase());
    }

    @Override
    public void putAll(Map<? extends String, ? extends V> par0) {
        for (Entry var3 : par0.entrySet()) {
            this.put((String)var3.getKey(), (V)var3.getValue());
        }
    }

    @Override
    public void clear() {
        this.internalMap.clear();
    }

    @Override
    public Set<String> keySet() {
        return this.internalMap.keySet();
    }

    @Override
    public Collection<V> values() {
        return this.internalMap.values();
    }

    @Override
    public Set<Entry<String, V>> entrySet() {
        return this.internalMap.entrySet();
    }
}
