package dev.tenacity;

import java.util.function.Consumer;
import java.util.function.Function;

public final class C143<A> extends C64<A> {
    private final A f858;

    C143(A par0) {
        this.f858 = (A)par0;
    }

    public static <A> C143<A> of(A par0) {
        return new C143<>((A)par0);
    }

    @Override
    public A get() {
        return this.f858;
    }

    @Override
    public <R> R apply(Function<? super A, ? extends R> par0) {
        return (R)par0.apply(this.f858);
    }

    @Override
    public void use(Consumer<? super A> par0) {
        par0.accept(this.f858);
    }
}
