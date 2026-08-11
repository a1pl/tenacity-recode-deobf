package net.minecraft.block.properties;

import com.google.common.base.MoreObjects;

public abstract class PropertyHelper<T extends Comparable<T>> implements IProperty<T> {
    private final Class<T> valueClass;
    private final String name;

    protected PropertyHelper(String par0, Class<T> par1) {
        this.valueClass = par1;
        this.name = par0;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Class<T> getValueClass() {
        return this.valueClass;
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
            .add("name", this.name)
            .add("clazz", this.valueClass)
            .add("values", this.getAllowedValues())
            .toString();
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 != null && this.getClass() == par0.getClass()) {
            PropertyHelper var2 = (PropertyHelper)par0;
            return this.valueClass.equals(var2.valueClass) && this.name.equals(var2.name);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.valueClass.hashCode() + this.name.hashCode();
    }
}
