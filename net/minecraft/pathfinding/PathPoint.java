package net.minecraft.pathfinding;

import net.minecraft.util.MathHelper;

public class PathPoint {
    public final int xCoord;
    public final int yCoord;
    public final int zCoord;
    private final int hash;
    int index = -1;
    float totalPathDistance;
    float distanceToNext;
    float distanceToTarget;
    PathPoint previous;
    public boolean visited;

    public PathPoint(int par0, int par1, int par2) {
        this.xCoord = par0;
        this.yCoord = par1;
        this.zCoord = par2;
        this.hash = makeHash(par0, par1, par2);
    }

    public static int makeHash(int par0, int par1, int par2) {
        return par1 & 0xFF
            | (par0 & 32767) << 8
            | (par2 & 32767) << 24
            | (par0 < 0 ? Integer.MIN_VALUE : 0)
            | (par2 < 0 ? 32768 : 0);
    }

    public float distanceTo(PathPoint par0) {
        float var2 = par0.xCoord - this.xCoord;
        float var3 = par0.yCoord - this.yCoord;
        float var4 = par0.zCoord - this.zCoord;
        return MathHelper.sqrt_float(var2 * var2 + var3 * var3 + var4 * var4);
    }

    public float distanceToSquared(PathPoint par0) {
        float var2 = par0.xCoord - this.xCoord;
        float var3 = par0.yCoord - this.yCoord;
        float var4 = par0.zCoord - this.zCoord;
        return var2 * var2 + var3 * var3 + var4 * var4;
    }

    @Override
    public boolean equals(Object par0) {
        if (!(par0 instanceof PathPoint)) {
            return false;
        }

        PathPoint var2 = (PathPoint)par0;
        return this.hash == var2.hash
            && this.xCoord == var2.xCoord
            && this.yCoord == var2.yCoord
            && this.zCoord == var2.zCoord;
    }

    @Override
    public int hashCode() {
        return this.hash;
    }

    public boolean isAssigned() {
        return this.index >= 0;
    }

    @Override
    public String toString() {
        return this.xCoord + ", " + this.yCoord + ", " + this.zCoord;
    }
}
