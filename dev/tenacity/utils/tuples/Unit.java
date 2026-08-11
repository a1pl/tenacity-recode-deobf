package dev.tenacity.utils.tuples;

import dev.tenacity.utils.tuples.immutable.ImmutableUnit;
import java.io.Serializable;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class Unit<A> implements Serializable {
    public static <A> Unit<A> of(A par0) {
        return ImmutableUnit.of((A)par0);
    }

    public abstract A get();

    public abstract <R> R apply(Function<? super A, ? extends R> par0);

    public abstract void use(Consumer<? super A> par0);

    @Override
    public int hashCode() {
        return Objects.hash(this.get());
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 instanceof Unit) {
            Unit var2 = (Unit)par0;
            return Objects.equals(this.get(), var2.get());
        } else {
            return false;
        }
    }
}
