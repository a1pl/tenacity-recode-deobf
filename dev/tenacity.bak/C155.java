package dev.tenacity;

public enum C155 {
    FORWARDS,
    BACKWARDS;

    public C155 opposite() {
        return this == FORWARDS ? BACKWARDS : FORWARDS;
    }

    public boolean forwards() {
        return this == FORWARDS;
    }

    public boolean backwards() {
        return this == BACKWARDS;
    }
}
