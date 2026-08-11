package dev.tenacity.event.impl.game;


import dev.tenacity.event.impl.CancellableEvent;
public class RenderTickEvent extends CancellableEvent.StateEvent {
    private final float f535;

    public RenderTickEvent(float par0) {
        this.f535 = par0;
    }

    public float getTicks() {
        return this.f535;
    }
}
