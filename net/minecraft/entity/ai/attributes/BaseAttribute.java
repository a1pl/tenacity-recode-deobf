package net.minecraft.entity.ai.attributes;

public abstract class BaseAttribute implements IAttribute {
    private final IAttribute field_180373_a;
    private final String unlocalizedName;
    private final double defaultValue;
    private boolean shouldWatch;

    protected BaseAttribute(IAttribute par0, String par1, double par2) {
        this.field_180373_a = par0;
        this.unlocalizedName = par1;
        this.defaultValue = par2;
        if (par1 == null) {
            throw new IllegalArgumentException("Name cannot be null!");
        }
    }

    @Override
    public String getAttributeUnlocalizedName() {
        return this.unlocalizedName;
    }

    @Override
    public double getDefaultValue() {
        return this.defaultValue;
    }

    @Override
    public boolean getShouldWatch() {
        return this.shouldWatch;
    }

    public BaseAttribute setShouldWatch(boolean par0) {
        this.shouldWatch = par0;
        return this;
    }

    @Override
    public IAttribute func_180372_d() {
        return this.field_180373_a;
    }

    @Override
    public int hashCode() {
        return this.unlocalizedName.hashCode();
    }

    @Override
    public boolean equals(Object par0) {
        return par0 instanceof IAttribute
            && this.unlocalizedName.equals(((IAttribute)par0).getAttributeUnlocalizedName());
    }
}
