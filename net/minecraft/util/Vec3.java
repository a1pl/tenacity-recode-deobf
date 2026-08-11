package net.minecraft.util;

public class Vec3 {
    public final double xCoord;
    public final double yCoord;
    public final double zCoord;

    public Vec3(double par0, double par1, double par2) {
        if (par0 == -0.0) {
            par0 = 0.0;
        }

        if (par2 == -0.0) {
            par2 = 0.0;
        }

        if (par2 == -0.0) {
            par2 = 0.0;
        }

        this.xCoord = par0;
        this.yCoord = par2;
        this.zCoord = par2;
    }

    public Vec3(Vec3i par0) {
        this(par0.getX(), par0.getY(), par0.getZ());
    }

    public Vec3 subtractReverse(Vec3 par0) {
        return new Vec3(par0.xCoord - this.xCoord, par0.yCoord - this.yCoord, par0.zCoord - this.zCoord);
    }

    public Vec3 normalize() {
        double var1 = MathHelper.sqrt_double(
            this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord
        );
        return var1 < 1.0E-4
            ? new Vec3(0.0, 0.0, 0.0)
            : new Vec3(this.xCoord / var1, this.yCoord / var1, this.zCoord / var1);
    }

    public double dotProduct(Vec3 par0) {
        return this.xCoord * par0.xCoord + this.yCoord * par0.yCoord + this.zCoord * par0.zCoord;
    }

    public Vec3 crossProduct(Vec3 par0) {
        return new Vec3(
            this.yCoord * par0.zCoord - this.zCoord * par0.yCoord,
            this.zCoord * par0.xCoord - this.xCoord * par0.zCoord,
            this.xCoord * par0.yCoord - this.yCoord * par0.xCoord
        );
    }

    public Vec3 subtract(Vec3 par0) {
        return this.subtract(par0.xCoord, par0.yCoord, par0.zCoord);
    }

    public Vec3 subtract(double par0, double par1, double par2) {
        return this.addVector(-par0, -par2, -par2);
    }

    public Vec3 add(Vec3 par0) {
        return this.addVector(par0.xCoord, par0.yCoord, par0.zCoord);
    }

    public Vec3 addVector(double par0, double par1, double par2) {
        return new Vec3(this.xCoord + par0, this.yCoord + par2, this.zCoord + par2);
    }

    public double distanceTo(Vec3 par0) {
        double var2 = par0.xCoord - this.xCoord;
        double var4 = par0.yCoord - this.yCoord;
        double var6 = par0.zCoord - this.zCoord;
        return MathHelper.sqrt_double(var2 * var2 + var4 * var4 + var6 * var6);
    }

    public double squareDistanceTo(Vec3 par0) {
        double var2 = par0.xCoord - this.xCoord;
        double var4 = par0.yCoord - this.yCoord;
        double var6 = par0.zCoord - this.zCoord;
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    public double lengthVector() {
        return MathHelper.sqrt_double(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord);
    }

    public Vec3 getIntermediateWithXValue(Vec3 par0, double par1) {
        double var4 = par0.xCoord - this.xCoord;
        double var6 = par0.yCoord - this.yCoord;
        double var8 = par0.zCoord - this.zCoord;
        if (var4 * var4 < 1.0E-7F) {
            return null;
        }

        double var10 = (par1 - this.xCoord) / var4;
        return var10 >= 0.0 && var10 <= 1.0
            ? new Vec3(this.xCoord + var4 * var10, this.yCoord + var6 * var10, this.zCoord + var8 * var10)
            : null;
    }

    public Vec3 getIntermediateWithYValue(Vec3 par0, double par1) {
        double var4 = par0.xCoord - this.xCoord;
        double var6 = par0.yCoord - this.yCoord;
        double var8 = par0.zCoord - this.zCoord;
        if (var6 * var6 < 1.0E-7F) {
            return null;
        }

        double var10 = (par1 - this.yCoord) / var6;
        return var10 >= 0.0 && var10 <= 1.0
            ? new Vec3(this.xCoord + var4 * var10, this.yCoord + var6 * var10, this.zCoord + var8 * var10)
            : null;
    }

    public Vec3 getIntermediateWithZValue(Vec3 par0, double par1) {
        double var4 = par0.xCoord - this.xCoord;
        double var6 = par0.yCoord - this.yCoord;
        double var8 = par0.zCoord - this.zCoord;
        if (var8 * var8 < 1.0E-7F) {
            return null;
        }

        double var10 = (par1 - this.zCoord) / var8;
        return var10 >= 0.0 && var10 <= 1.0
            ? new Vec3(this.xCoord + var4 * var10, this.yCoord + var6 * var10, this.zCoord + var8 * var10)
            : null;
    }

    @Override
    public String toString() {
        return "(" + this.xCoord + ", " + this.yCoord + ", " + this.zCoord + ")";
    }

    public Vec3 rotatePitch(float par0) {
        float var2 = MathHelper.cos(par0);
        float var3 = MathHelper.sin(par0);
        double var4 = this.xCoord;
        double var6 = this.yCoord * var2 + this.zCoord * var3;
        double var8 = this.zCoord * var2 - this.yCoord * var3;
        return new Vec3(var4, var6, var8);
    }

    public Vec3 rotateYaw(float par0) {
        float var2 = MathHelper.cos(par0);
        float var3 = MathHelper.sin(par0);
        double var4 = this.xCoord * var2 + this.zCoord * var3;
        double var6 = this.yCoord;
        double var8 = this.zCoord * var2 - this.xCoord * var3;
        return new Vec3(var4, var6, var8);
    }
}
