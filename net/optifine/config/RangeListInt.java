package net.optifine.config;

import net.minecraft.src.Config;

public class RangeListInt {
    private RangeInt[] ranges = new RangeInt[0];

    public RangeListInt() {
    }

    public RangeListInt(RangeInt par0) {
        this.addRange(par0);
    }

    public void addRange(RangeInt par0) {
        this.ranges = (RangeInt[])Config.addObjectToArray(this.ranges, par0);
    }

    public boolean isInRange(int par0) {
        for (int var2 = 0; var2 < this.ranges.length; var2++) {
            RangeInt var3 = this.ranges[var2];
            if (var3.isInRange(par0)) {
                return true;
            }
        }

        return false;
    }

    public int getCountRanges() {
        return this.ranges.length;
    }

    public RangeInt getRange(int par0) {
        return this.ranges[par0];
    }

    @Override
    public String toString() {
        StringBuffer var1 = new StringBuffer();
        var1.append("[");

        for (int var2 = 0; var2 < this.ranges.length; var2++) {
            RangeInt var3 = this.ranges[var2];
            if (var2 > 0) {
                var1.append(", ");
            }

            var1.append(var3.toString());
        }

        var1.append("]");
        return var1.toString();
    }
}
