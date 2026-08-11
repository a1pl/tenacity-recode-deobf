package dev.tenacity.event.impl.game;


import dev.tenacity.event.impl.CancellableEvent;
public class KeyPressEvent extends CancellableEvent {
    private final int f1978;

    public KeyPressEvent(int par0) {
        this.f1978 = par0;
    }

    public int getKey() {
        return this.f1978;
    }
}
