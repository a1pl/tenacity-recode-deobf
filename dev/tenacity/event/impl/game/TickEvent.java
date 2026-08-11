package dev.tenacity.event.impl.game;


import dev.tenacity.event.impl.CancellableEvent;
public class TickEvent extends CancellableEvent.StateEvent {
    private final int f1979;

    public TickEvent(int par0) {
        this.f1979 = par0;
    }

    public int getTicks() {
        return this.f1979;
    }
}
