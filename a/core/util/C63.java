package a.core.util;

import java.io.Serializable;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class C63<A> implements Serializable {
   public static <A> C63<A> of(A var0) {
      return C143.of((A)var0);
   }

   public abstract A get();

   public abstract <R> R apply(Function<? super A, ? extends R> var1);

   public abstract void use(Consumer<? super A> var1);

   @Override
   public int hashCode() {
      return Objects.hash(this.get());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof C63) {
         C63 var2 = (C63)var1;
         return Objects.equals(this.get(), var2.get());
      } else {
         return false;
      }
   }
}
