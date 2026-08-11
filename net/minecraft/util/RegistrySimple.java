package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RegistrySimple<K, V> implements IRegistry<K, V> {
    private static final Logger logger = LogManager.getLogger();
    protected final Map<K, V> registryObjects = this.createUnderlyingMap();

    protected Map<K, V> createUnderlyingMap() {
        return Maps.newHashMap();
    }

    @Override
    public V getObject(K par0) {
        return this.registryObjects.get(par0);
    }

    @Override
    public void putObject(K par0, V par1) {
        Validate.notNull(par0);
        Validate.notNull(par1);
        if (this.registryObjects.containsKey(par0)) {
            logger.debug("Adding duplicate key '" + par0 + "' to registry");
        }

        this.registryObjects.put((K)par0, (V)par1);
    }

    public Set<K> getKeys() {
        return Collections.unmodifiableSet(this.registryObjects.keySet());
    }

    public boolean containsKey(K par0) {
        return this.registryObjects.containsKey(par0);
    }

    @Override
    public Iterator<V> iterator() {
        return this.registryObjects.values().iterator();
    }
}
