package a.core.util;

import java.util.function.Consumer;
import java.util.function.Function;

public final class C143<A> extends C63<A> {
   private final A f824;

   C143(A var1) {
      this.f824 = (A)var1;
   }

   public static <A> C143<A> of(A var0) {
      return new C143<>((A)var0);
   }

   @Override
   public A get() {
      return this.f824;
   }

   @Override
   public <R> R apply(Function<? super A, ? extends R> var1) {
      return (R)var1.apply(this.f824);
   }

   @Override
   public void use(Consumer<? super A> var1) {
      var1.accept(this.f824);
   }
}
