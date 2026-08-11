package net.minecraft.util;

public class RegistryDefaulted<K, V> extends RegistrySimple<K, V> {
    private final V defaultObject;

    public RegistryDefaulted(V par0) {
        this.defaultObject = (V)par0;
    }

    @Override
    public V getObject(K par0) {
        Object var2 = super.getObject((K)par0);
        return (V)(var2 == null ? this.defaultObject : var2);
    }
}
