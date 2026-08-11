package dev.tenacity;

public interface C282 {
    void onEvent(C121 par0);

    default int priorityFor(Class<? extends C121> par0) {
        return 0;
    }

    default boolean receivesCancelled(Class<? extends C121> par0) {
        return true;
    }
}
