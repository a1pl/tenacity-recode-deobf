package dev.tenacity;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public final class C236<A, B> extends C179<A, B> {
    private final A f1385;
    private final B f1386;

    C236(A par0, B par1) {
        this.f1385 = (A)par0;
        this.f1386 = (B)par1;
    }

    public static <A, B> C236<A, B> of(A par0, B par1) {
        return new C236<>((A)par0, (B)par1);
    }

    public C179<A, A> pairOfFirst() {
        return C179.of(this.f1385);
    }

    public C179<B, B> pairOfSecond() {
        return C179.of(this.f1386);
    }

    @Override
    public A getFirst() {
        return this.f1385;
    }

    @Override
    public B getSecond() {
        return this.f1386;
    }

    @Override
    public <R> R apply(BiFunction<? super A, ? super B, ? extends R> par0) {
        return (R)par0.apply(this.f1385, this.f1386);
    }

    @Override
    public void use(BiConsumer<? super A, ? super B> par0) {
        par0.accept(this.f1385, this.f1386);
    }
}
