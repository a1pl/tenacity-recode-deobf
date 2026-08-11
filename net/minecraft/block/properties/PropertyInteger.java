package net.minecraft.block.properties;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;

public class PropertyInteger extends PropertyHelper<Integer> {
    private final ImmutableSet<Integer> allowedValues;

    protected PropertyInteger(String par0, int par1, int par2) {
        super(par0, Integer.class);
        if (par1 < 0) {
            throw new IllegalArgumentException("Min value of " + par0 + " must be 0 or greater");
        }

        if (par2 <= par1) {
            throw new IllegalArgumentException("Max value of " + par0 + " must be greater than min (" + par1 + ")");
        }

        HashSet var4 = Sets.newHashSet();

        for (int var5 = par1; var5 <= par2; var5++) {
            var4.add(var5);
        }

        this.allowedValues = ImmutableSet.copyOf(var4);
    }

    @Override
    public Collection<Integer> getAllowedValues() {
        return this.allowedValues;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (par0 == null || this.getClass() != par0.getClass()) {
            return false;
        }

        if (!super.equals(par0)) {
            return false;
        }

        PropertyInteger var2 = (PropertyInteger)par0;
        return this.allowedValues.equals(var2.allowedValues);
    }

    @Override
    public int hashCode() {
        int var1 = super.hashCode();
        return 31 * var1 + this.allowedValues.hashCode();
    }

    public static PropertyInteger create(String par0, int par1, int par2) {
        return new PropertyInteger(par0, par1, par2);
    }

    public String getName(Integer par0) {
        return par0.toString();
    }
}
