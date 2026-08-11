package net.optifine.config;

public class RangeInt {
    private int min;
    private int max;

    public RangeInt(int par0, int par1) {
        this.min = Math.min(par0, par1);
        this.max = Math.max(par0, par1);
    }

    public boolean isInRange(int par0) {
        return par0 < this.min ? false : par0 <= this.max;
    }

    public int getMin() {
        return this.min;
    }

    public int getMax() {
        return this.max;
    }

    @Override
    public String toString() {
        return "min: " + this.min + ", max: " + this.max;
    }
}
