package dev.tenacity.event.impl.render;


import dev.tenacity.event.impl.CancellableEvent;
public class Render3DEvent extends CancellableEvent {
    private float f2289;

    public Render3DEvent(float par0) {
        this.f2289 = par0;
    }

    public float getTicks() {
        return this.f2289;
    }

    public void setTicks(float par0) {
        this.f2289 = par0;
    }
}
