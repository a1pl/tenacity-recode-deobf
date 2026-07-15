package a.core.util;

import java.io.Serializable;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public abstract class C179<A, B> implements Serializable {
   public static <A, B> C179<A, B> of(A var0, B var1) {
      return C234.of((A)var0, (B)var1);
   }

   public static <A> C179<A, A> of(A var0) {
      return C234.of((A)var0, (A)var0);
   }

   public abstract A getFirst();

   public abstract B getSecond();

   public abstract <R> R apply(BiFunction<? super A, ? super B, ? extends R> var1);

   public abstract void use(BiConsumer<? super A, ? super B> var1);

   @Override
   public int hashCode() {
      return Objects.hash(this.getFirst(), this.getSecond());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof C179)) {
         return false;
      } else {
         C179 var2 = (C179)var1;
         return Objects.equals(this.getFirst(), var2.getFirst()) && Objects.equals(this.getSecond(), var2.getSecond());
      }
   }
}
