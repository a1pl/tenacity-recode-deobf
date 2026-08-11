package dev.tenacity.event.impl.player;


import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.event.impl.CancellableEvent;
public class MotionEvent extends CancellableEvent {
    private final Location f2639;

    public MotionEvent(Location par0) {
        this.f2639 = par0;
    }

    public Location getMotionEvent() {
        return this.f2639;
    }
}
