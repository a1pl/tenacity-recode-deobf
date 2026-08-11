package net.optifine.util;

public class CounterInt {
    private int startValue;
    private int value;

    public CounterInt(int par0) {
        this.startValue = par0;
        this.value = par0;
    }

    public synchronized int nextValue() {
        return this.value++;
    }

    public synchronized void reset() {
        this.value = this.startValue;
    }

    public int getValue() {
        return this.value;
    }
}
