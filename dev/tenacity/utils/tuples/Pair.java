package dev.tenacity.utils.tuples;

import dev.tenacity.utils.tuples.immutable.ImmutablePair;
import java.io.Serializable;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public abstract class Pair<A, B> implements Serializable {
    public static <A, B> Pair<A, B> of(A par0, B par1) {
        return ImmutablePair.of((A)par0, (B)par1);
    }

    public static <A> Pair<A, A> of(A par0) {
        return ImmutablePair.of((A)par0, (A)par0);
    }

    public abstract A getFirst();

    public abstract B getSecond();

    public abstract <R> R apply(BiFunction<? super A, ? super B, ? extends R> par0);

    public abstract void use(BiConsumer<? super A, ? super B> par0);

    @Override
    public int hashCode() {
        return Objects.hash(this.getFirst(), this.getSecond());
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof Pair)) {
            return false;
        }

        Pair var2 = (Pair)par0;
        return Objects.equals(this.getFirst(), var2.getFirst()) && Objects.equals(this.getSecond(), var2.getSecond());
    }
}
