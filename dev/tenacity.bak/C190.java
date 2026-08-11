package dev.tenacity;

import java.io.Serializable;
import java.util.Objects;

public abstract class C190<A, B, C> implements Serializable {
    public static <A, B, C> C190<A, B, C> of(A par0, B par1, C par2) {
        return C456.of((A)par0, (B)par1, (C)par2);
    }

    public static <A> C190<A, A, A> of(A par0) {
        return C456.of((A)par0, (A)par0, (A)par0);
    }

    public abstract A getFirst();

    public abstract B getSecond();

    public abstract C getThird();

    public abstract <R> R apply(C190.TriFunction<? super A, ? super B, ? super C, ? extends R> par0);

    public abstract void use(C190.TriConsumer<? super A, ? super B, ? super C> par0);

    @Override
    public int hashCode() {
        return Objects.hash(this.getFirst(), this.getSecond(), this.getThird());
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof C190)) {
            return false;
        }

        C190 var2 = (C190)par0;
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
