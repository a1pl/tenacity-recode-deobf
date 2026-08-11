package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
public class StrafeEvent extends CancellableEvent {
    private float f2222;
    private float f2223;
    private float f2224;

    public float getStrafe() {
        return this.f2222;
    }

    public float getForward() {
        return this.f2223;
    }

    public float getFriction() {
        return this.f2224;
    }

    public void setStrafe(float par0) {
        this.f2222 = par0;
    }

    public void setForward(float par0) {
        this.f2223 = par0;
    }

    public void setFriction(float par0) {
        this.f2224 = par0;
    }

    public StrafeEvent(float par0, float par1, float par2) {
        this.f2222 = par0;
        this.f2223 = par1;
        this.f2224 = par2;
    }
}
