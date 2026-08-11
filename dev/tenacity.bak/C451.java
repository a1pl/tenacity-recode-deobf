package dev.tenacity;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class C451<A> extends C64<A> {
    private A f2834;

    C451(A par0) {
        this.f2834 = (A)par0;
    }

    public static <A> C451<A> of(A par0) {
        return new C451<>((A)par0);
    }

    @Override
    public A get() {
        return this.f2834;
    }

    public void set(A par0) {
        this.f2834 = (A)par0;
    }

    @Override
    public <R> R apply(Function<? super A, ? extends R> par0) {
        return (R)par0.apply(this.f2834);
    }

    @Override
    public void use(Consumer<? super A> par0) {
        par0.accept(this.f2834);
    }

    public void compute(UnaryOperator<A> par0) {
        this.f2834 = par0.apply(this.f2834);
    }
}
