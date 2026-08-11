package dev.tenacity.utils.client.addons.mobends.util;


import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.event.impl.CancellableEvent;
public class SmoothVector3f extends CancellableEvent {
    private double f1139;
    private double f1140;
    private double f1141;

    public SmoothVector3f(double par0, double par1, double par2) {
        this.f1139 = par0;
        this.f1140 = par2;
        this.f1141 = par2;
    }

    public double getX() {
        return this.f1139;
    }

    public void setX(double par0) {
        this.f1139 = par0;
    }

    public double getY() {
        return this.f1140;
    }

    public void setY(double par0) {
        this.f1140 = par0;
    }

    public double getZ() {
        return this.f1141;
    }

    public void setZ(double par0) {
        this.f1141 = par0;
    }

    public void setSpeed(double par0) {
        MovementUtils.setSpeed(this, par0);
    }
}
