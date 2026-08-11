package dev.tenacity;


import dev.tenacity.event.impl.CancellableEvent;
public interface C282 {
    void onEvent(CancellableEvent par0);

    default int priorityFor(Class<? extends CancellableEvent> par0) {
        return 0;
    }

    default boolean receivesCancelled(Class<? extends CancellableEvent> par0) {
        return true;
    }
}
