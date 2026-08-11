package dev.tenacity.utils.tuples;

import dev.tenacity.utils.tuples.immutable.ImmutableTriplet;
import java.io.Serializable;
import java.util.Objects;

public abstract class Triplet<A, B, C> implements Serializable {
    public static <A, B, C> Triplet<A, B, C> of(A par0, B par1, C par2) {
        return ImmutableTriplet.of((A)par0, (B)par1, (C)par2);
    }

    public static <A> Triplet<A, A, A> of(A par0) {
        return ImmutableTriplet.of((A)par0, (A)par0, (A)par0);
    }

    public abstract A getFirst();

    public abstract B getSecond();

    public abstract C getThird();

    public abstract <R> R apply(Triplet.TriFunction<? super A, ? super B, ? super C, ? extends R> par0);

    public abstract void use(Triplet.TriConsumer<? super A, ? super B, ? super C> par0);

    @Override
    public int hashCode() {
        return Objects.hash(this.getFirst(), this.getSecond(), this.getThird());
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof Triplet)) {
            return false;
        }

        Triplet var2 = (Triplet)par0;
        return Objects.equals(this.getFirst(), var2.getFirst())
            && Objects.equals(this.getSecond(), var2.getSecond())
            && Objects.equals(this.getThird(), var2.getThird());
    }

    public interface TriConsumer<T, U, V> {
        void accept(T par0, U par1, V par2);
    }

    public interface TriFunction<T, U, V, R> {
        R apply(T par0, U par1, V par2);
    }
}
