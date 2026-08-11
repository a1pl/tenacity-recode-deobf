package net.minecraft.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;

public class RegistryNamespaced<K, V> extends RegistrySimple<K, V> implements IObjectIntIterable<V> {
    protected final ObjectIntIdentityMap<V> underlyingIntegerMap = new ObjectIntIdentityMap<>();
    protected final Map<V, K> inverseObjectRegistry = ((BiMap)this.registryObjects).inverse();

    public void register(int par0, K par1, V par2) {
        this.underlyingIntegerMap.put((V)par2, par0);
        this.putObject((K)par1, (V)par2);
    }

    @Override
    protected Map<K, V> createUnderlyingMap() {
        return HashBiMap.create();
    }

    @Override
    public V getObject(K par0) {
        return super.getObject((K)par0);
    }

    public K getNameForObject(V par0) {
        return this.inverseObjectRegistry.get(par0);
    }

    @Override
    public boolean containsKey(K par0) {
        return super.containsKey((K)par0);
    }

    public int getIDForObject(V par0) {
        return this.underlyingIntegerMap.get((V)par0);
    }

    public V getObjectById(int par0) {
        return this.underlyingIntegerMap.getByValue(par0);
    }

    @Override
    public Iterator<V> iterator() {
        return this.underlyingIntegerMap.iterator();
    }
}
