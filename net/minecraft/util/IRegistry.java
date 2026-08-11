package net.minecraft.util;

public interface IRegistry<K, V> extends Iterable<V> {
    V getObject(K par0);

    void putObject(K par0, V par1);
}
