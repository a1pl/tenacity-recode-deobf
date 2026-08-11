package dev.tenacity;

public final class C456<A, B, C> extends C190<A, B, C> {
    private final A f2902;
    private final B f2903;
    private final C f2904;

    C456(A par0, B par1, C par2) {
        this.f2902 = (A)par0;
        this.f2903 = (B)par1;
        this.f2904 = (C)par2;
    }

    public static <A, B, C> C456<A, B, C> of(A par0, B par1, C par2) {
        return new C456<>((A)par0, (B)par1, (C)par2);
    }

    public C190<A, A, A> pairOfFirst() {
        return C190.of(this.f2902);
    }

    public C190<B, B, B> pairOfSecond() {
        return C190.of(this.f2903);
    }

    public C190<C, C, C> pairOfThird() {
        return C190.of(this.f2904);
    }

    @Override
    public A getFirst() {
        return this.f2902;
    }

    @Override
    public B getSecond() {
        return this.f2903;
    }

    @Override
    public C getThird() {
        return this.f2904;
    }

    @Override
    public <R> R apply(C190.TriFunction<? super A, ? super B, ? super C, ? extends R> par0) {
        return (R)par0.apply(this.f2902, this.f2903, this.f2904);
    }

    @Override
    public void use(C190.TriConsumer<? super A, ? super B, ? super C> par0) {
        par0.accept(this.f2902, this.f2903, this.f2904);
    }
}
