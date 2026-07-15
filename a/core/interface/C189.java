package a.core.interface;

import java.io.Serializable;
import java.util.Objects;

public abstract class C189<A, B, C> implements Serializable {
   public static <A, B, C> C189<A, B, C> of(A var0, B var1, C var2) {
      return C453.of((A)var0, (B)var1, (C)var2);
   }

   public static <A> C189<A, A, A> of(A var0) {
      return C453.of((A)var0, (A)var0, (A)var0);
   }

   public abstract A getFirst();

   public abstract B getSecond();

   public abstract C getThird();

   public abstract <R> R apply(C189.TriFunction<? super A, ? super B, ? super C, ? extends R> var1);

   public abstract void use(C189.TriConsumer<? super A, ? super B, ? super C> var1);

   @Override
   public int hashCode() {
      return Objects.hash(this.getFirst(), this.getSecond(), this.getThird());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof C189)) {
         return false;
      } else {
         C189 var2 = (C189)var1;
         return Objects.equals(this.getFirst(), var2.getFirst())
            && Objects.equals(this.getSecond(), var2.getSecond())
            && Objects.equals(this.getThird(), var2.getThird());
      }
   }

   public interface TriConsumer<T, U, V> {
      void accept(T var1, U var2, V var3);
   }

   public interface TriFunction<T, U, V, R> {
      R apply(T var1, U var2, V var3);
   }
}
