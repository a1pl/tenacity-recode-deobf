package dev.tenacity;

import java.util.function.UnaryOperator;

public class C308<A, B, C> extends C190<A, B, C> {
    private A f1864;
    private B f1865;
    private C f1866;

    C308(A par0, B par1, C par2) {
        this.f1864 = (A)par0;
        this.f1865 = (B)par1;
        this.f1866 = (C)par2;
    }

    public static <A, B, C> C308<A, B, C> of(A par0, B par1, C par2) {
        return new C308<>((A)par0, (B)par1, (C)par2);
    }

    public static <A> C308<A, A, A> of(A par0) {
        return new C308<>((A)par0, (A)par0, (A)par0);
    }

    public C308<A, A, A> pairOfFirst() {
        return of(this.f1864);
    }

    public C308<B, B, B> pairOfSecond() {
        return of(this.f1865);
    }

    public C308<C, C, C> pairOfThird() {
        return of(this.f1866);
    }

    @Override
    public A getFirst() {
        return this.f1864;
    }

    @Override
    public B getSecond() {
        return this.f1865;
    }

    @Override
    public C getThird() {
        return this.f1866;
    }

    public void setFirst(A par0) {
        this.f1864 = (A)par0;
    }

    public void setSecond(B par0) {
        this.f1865 = (B)par0;
    }

    public void setThird(C par0) {
        this.f1866 = (C)par0;
    }

    @Override
    public <R> R apply(C190.TriFunction<? super A, ? super B, ? super C, ? extends R> par0) {
        return (R)par0.apply(this.f1864, this.f1865, this.f1866);
    }

    @Override
    public void use(C190.TriConsumer<? super A, ? super B, ? super C> par0) {
        par0.accept(this.f1864, this.f1865, this.f1866);
    }

    public void computeFirst(UnaryOperator<A> par0) {
        this.f1864 = par0.apply(this.f1864);
    }

    public void computeSecond(UnaryOperator<B> par0) {
        this.f1865 = par0.apply(this.f1865);
    }

    public void computeThird(UnaryOperator<C> par0) {
        this.f1866 = par0.apply(this.f1866);
    }
}
