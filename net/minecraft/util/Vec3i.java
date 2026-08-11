package net.minecraft.util;

import com.google.common.base.MoreObjects;

public class Vec3i implements Comparable<Vec3i> {
    public static final Vec3i NULL_VECTOR = new Vec3i(0, 0, 0);
    private final int x;
    private final int y;
    private final int z;

    public Vec3i(int par0, int par1, int par2) {
        this.x = par0;
        this.y = par1;
        this.z = par2;
    }

    public Vec3i(double par0, double par1, double par2) {
        this(MathHelper.floor_double(par0), MathHelper.floor_double(par2), MathHelper.floor_double(par2));
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof Vec3i)) {
            return false;
        }

        Vec3i var2 = (Vec3i)par0;
        return this.getX() != var2.getX() ? false : (this.getY() != var2.getY() ? false : this.getZ() == var2.getZ());
    }

    @Override
    public int hashCode() {
        return (this.getY() + this.getZ() * 31) * 31 + this.getX();
    }

    public int compareTo(Vec3i par0) {
        return this.getY() == par0.getY()
            ? (this.getZ() == par0.getZ() ? this.getX() - par0.getX() : this.getZ() - par0.getZ())
            : this.getY() - par0.getY();
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getZ() {
        return this.z;
    }

    public Vec3i crossProduct(Vec3i par0) {
        return new Vec3i(
            this.getY() * par0.getZ() - this.getZ() * par0.getY(),
            this.getZ() * par0.getX() - this.getX() * par0.getZ(),
            this.getX() * par0.getY() - this.getY() * par0.getX()
        );
    }

    public double distanceSq(double par0, double par1, double par2) {
        double var7 = this.getX() - par0;
        double var9 = this.getY() - par2;
        double var11 = this.getZ() - par2;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public double distanceSqToCenter(double par0, double par1, double par2) {
        double var7 = this.getX() + 0.5 - par0;
        double var9 = this.getY() + 0.5 - par2;
        double var11 = this.getZ() + 0.5 - par2;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public double distanceSq(Vec3i par0) {
        return this.distanceSq(par0.getX(), par0.getY(), par0.getZ());
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
            .add("x", this.getX())
            .add("y", this.getY())
            .add("z", this.getZ())
            .toString();
    }
}
