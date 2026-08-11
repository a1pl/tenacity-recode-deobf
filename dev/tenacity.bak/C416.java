package dev.tenacity;

public class C416 extends C121.StateEvent {
    private double f2618;
    private double f2619;
    private double f2620;
    private float f2621;
    private float f2622;
    private boolean f2623;

    public C416(double par0, double par1, double par2, boolean par3) {
        this.f2618 = par0;
        this.f2619 = par2;
        this.f2620 = par21;
        this.f2623 = par3;
    }

    public double getX() {
        return this.f2618;
    }

    public void setX(double par0) {
        this.f2618 = par0;
    }

    public double getY() {
        return this.f2619;
    }

    public void setY(double par0) {
        this.f2619 = par0;
    }

    public double getZ() {
        return this.f2620;
    }

    public void setZ(double par0) {
        this.f2620 = par0;
    }

    public boolean isOnGround() {
        return this.f2623;
    }

    public void setOnGround(boolean par0) {
        this.f2623 = par0;
    }
}
