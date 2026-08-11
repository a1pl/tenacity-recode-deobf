package net.optifine.util;

import net.minecraft.src.Config;

public class CompoundKey {
    private Object[] keys;
    private int hashcode = 0;

    public CompoundKey(Object[] par0) {
        this.keys = (Object[])par0.clone();
    }

    public CompoundKey(Object par0, Object par1) {
        this(new Object[]{par0, par1});
    }

    public CompoundKey(Object par0, Object par1, Object par2) {
        this(new Object[]{par0, par1, par2});
    }

    @Override
    public int hashCode() {
        if (this.hashcode == 0) {
            this.hashcode = 7;

            for (int var1 = 0; var1 < this.keys.length; var1++) {
                Object var2 = this.keys[var1];
                if (var2 != null) {
                    this.hashcode = 31 * this.hashcode + var2.hashCode();
                }
            }
        }

        return this.hashcode;
    }

    @Override
    public boolean equals(Object par0) {
        if (par0 == null) {
            return false;
        }

        if (par0 == this) {
            return true;
        }

        if (!(par0 instanceof CompoundKey)) {
            return false;
        }

        CompoundKey var2 = (CompoundKey)par0;
        Object[] var3 = var2.getKeys();
        if (var3.length != this.keys.length) {
            return false;
        }

        for (int var4 = 0; var4 < this.keys.length; var4++) {
            if (!compareKeys(this.keys[var4], var3[var4])) {
                return false;
            }
        }

        return true;
    }

    private static boolean compareKeys(Object par0, Object par1) {
        return par0 == par1 ? true : (par0 == null ? false : (par1 == null ? false : par0.equals(par1)));
    }

    private Object[] getKeys() {
        return this.keys;
    }

    public Object[] getKeysCopy() {
        return (Object[])this.keys.clone();
    }

    @Override
    public String toString() {
        return "[" + Config.arrayToString(this.keys) + "]";
    }
}
