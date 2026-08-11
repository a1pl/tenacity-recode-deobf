package net.minecraftforge.common.property;

public interface IUnlistedProperty<V> {
    String getName();

    boolean isValid(V par0);

    Class<V> getType();

    String valueToString(V par0);
}
