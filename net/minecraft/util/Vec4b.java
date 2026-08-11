package net.minecraft.util;

public class Vec4b {
    private byte field_176117_a;
    private byte field_176115_b;
    private byte field_176116_c;
    private byte field_176114_d;

    public Vec4b(byte par0, byte par1, byte par2, byte par3) {
        this.field_176117_a = par0;
        this.field_176115_b = par1;
        this.field_176116_c = par2;
        this.field_176114_d = par3;
    }

    public Vec4b(Vec4b par0) {
        this.field_176117_a = par0.field_176117_a;
        this.field_176115_b = par0.field_176115_b;
        this.field_176116_c = par0.field_176116_c;
        this.field_176114_d = par0.field_176114_d;
    }

    public byte func_176110_a() {
        return this.field_176117_a;
    }

    public byte func_176112_b() {
        return this.field_176115_b;
    }

    public byte func_176113_c() {
        return this.field_176116_c;
    }

    public byte func_176111_d() {
        return this.field_176114_d;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof Vec4b)) {
            return false;
        }

        Vec4b var2 = (Vec4b)par0;
        return this.field_176117_a != var2.field_176117_a
            ? false
            : (
                this.field_176114_d != var2.field_176114_d
                    ? false
                    : (this.field_176115_b != var2.field_176115_b ? false : this.field_176116_c == var2.field_176116_c)
            );
    }

    @Override
    public int hashCode() {
        int var1 = this.field_176117_a;
        var1 = 31 * var1 + this.field_176115_b;
        var1 = 31 * var1 + this.field_176116_c;
        return 31 * var1 + this.field_176114_d;
    }
}
