package dev.tenacity;

public class C121 {
    private boolean f1530;

    public void cancel() {
        this.f1530 = true;
    }

    public boolean isCancelled() {
        return this.f1530;
    }

    public static class StateEvent extends C121 {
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
