package dev.tenacity.event.impl;

public class CancellableEvent implements Event, Cancellable {
    private boolean f1530;

    public void cancel() {
        this.f1530 = true;
    }

    public boolean isCancelled() {
        return this.f1530;
    }

    public void setCancelled(boolean state) {
        this.f1530 = state;
    }

    public static class StateEvent extends CancellableEvent {
        private boolean f712 = true;

        public boolean isPre() {
            return this.f712;
        }

        public boolean isPost() {
            return !this.f712;
        }

        public void setPost() {
            this.f712 = false;
        }
    }
}
