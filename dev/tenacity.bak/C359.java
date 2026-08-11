package dev.tenacity;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class C359<A, B> extends C179<A, B> {
    private A f2238;
    private B f2239;

    C359(A par0, B par1) {
        this.f2238 = (A)par0;
        this.f2239 = (B)par1;
    }

    public static <A, B> C359<A, B> of(A par0, B par1) {
        return new C359<>((A)par0, (B)par1);
    }

    public static <A> C359<A, A> of(A par0) {
        return new C359<>((A)par0, (A)par0);
    }

    public C359<A, A> pairOfFirst() {
        return of(this.f2238);
    }

    public C359<B, B> pairOfSecond() {
        return of(this.f2239);
    }

    @Override
    public A getFirst() {
        return this.f2238;
    }

    @Override
    public B getSecond() {
        return this.f2239;
    }

    public void setFirst(A par0) {
        this.f2238 = (A)par0;
    }

    public void setSecond(B par0) {
        this.f2239 = (B)par0;
    }

    @Override
    public <R> R apply(BiFunction<? super A, ? super B, ? extends R> par0) {
        return (R)par0.apply(this.f2238, this.f2239);
    }

    @Override
    public void use(BiConsumer<? super A, ? super B> par0) {
        par0.accept(this.f2238, this.f2239);
    }

    public void computeFirst(UnaryOperator<A> par0) {
        this.f2238 = par0.apply(this.f2238);
    }

    public void computeSecond(UnaryOperator<B> par0) {
        this.f2239 = par0.apply(this.f2239);
    }
}
