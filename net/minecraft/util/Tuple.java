package net.minecraft.util;

public class Tuple<A, B> {
    private A a;
    private B b;

    public Tuple(A par0, B par1) {
        this.a = (A)par0;
        this.b = (B)par1;
    }

    public A getFirst() {
        return this.a;
    }

    public B getSecond() {
        return this.b;
    }
}
