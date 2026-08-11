package dev.tenacity;

public class C108 extends C121.StateEvent {
    private double f651;
    private double f652;
    private double f653;
    private float f654;
    private float f655;
    private boolean f656;

    public C108(double par0, double par1, double par2, float par3, float par4, boolean par5) {
        this.f651 = par0;
        this.f652 = par2;
        this.f653 = (double)par4;
        this.f654 = par3;
        this.f655 = par41;
        this.f656 = par5;
    }

    public double getX() {
        return this.f651;
    }

    public void setX(double par0) {
        this.f651 = par0;
    }

    public double getY() {
        return this.f652;
    }

    public void setY(double par0) {
        this.f652 = par0;
    }

    public double getZ() {
        return this.f653;
    }

    public void setZ(double par0) {
        this.f653 = par0;
    }

    public float getYaw() {
        return this.f654;
    }

    public void setYaw(float par0) {
        this.f654 = par0;
    }

    public float getPitch() {
        return this.f655;
    }

    public void setPitch(float par0) {
        this.f655 = par0;
    }

    public boolean isOnGround() {
        return this.f656;
    }

    public void setOnGround(boolean par0) {
        this.f656 = par0;
    }

    public void setRotations(float par0, float par1) {
        this.f654 = par0;
        this.f655 = par1;
    }
}
