package dev.tenacity.event.impl;

public interface Cancellable {
    boolean isCancelled();
    void setCancelled(boolean state);
}
