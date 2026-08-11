package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
public class ClickEvent extends CancellableEvent {
    boolean fake;

    public ClickEvent(boolean par0) {
        this.fake = par0;
    }

    public boolean isFake() {
        return this.fake;
    }
}
