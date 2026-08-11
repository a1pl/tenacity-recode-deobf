package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
public class PlayerSendMessageEvent extends CancellableEvent {
    private final String f2210;

    public PlayerSendMessageEvent(String par0) {
        this.f2210 = par0;
    }

    public String getMessage() {
        return this.f2210;
    }
}
