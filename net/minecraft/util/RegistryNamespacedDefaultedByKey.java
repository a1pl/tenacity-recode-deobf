package net.minecraft.util;

import org.apache.commons.lang3.Validate;

public class RegistryNamespacedDefaultedByKey<K, V> extends RegistryNamespaced<K, V> {
    private final K defaultValueKey;
    private V defaultValue;

    public RegistryNamespacedDefaultedByKey(K par0) {
        this.defaultValueKey = (K)par0;
    }

    @Override
    public void register(int par0, K par1, V par2) {
        if (this.defaultValueKey.equals(par1)) {
            this.defaultValue = (V)par2;
        }

        super.register(par0, (K)par1, (V)par2);
    }

    public void validateKey() {
        Validate.notNull(this.defaultValueKey);
    }

    @Override
    public V getObject(K par0) {
        Object var2 = super.getObject((K)par0);
        return (V)(var2 == null ? this.defaultValue : var2);
    }

    @Override
    public V getObjectById(int par0) {
        Object var2 = super.getObjectById(par0);
        return (V)(var2 == null ? this.defaultValue : var2);
    }
}
