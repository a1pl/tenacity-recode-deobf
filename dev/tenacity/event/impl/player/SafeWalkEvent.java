package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
public class SafeWalkEvent extends CancellableEvent {
    private boolean f1466;

    public boolean isSafe() {
        return this.f1466;
    }

    public void setSafe(boolean par0) {
        this.f1466 = par0;
    }
}
