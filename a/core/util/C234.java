package a.core.util;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public final class C234<A, B> extends C179<A, B> {
   private final A f1334;
   private final B f1335;

   C234(A var1, B var2) {
      this.f1334 = (A)var1;
      this.f1335 = (B)var2;
   }

   public static <A, B> C234<A, B> of(A var0, B var1) {
      return new C234<>((A)var0, (B)var1);
   }

   public C179<A, A> pairOfFirst() {
      return C179.of(this.f1334);
   }

   public C179<B, B> pairOfSecond() {
      return C179.of(this.f1335);
   }

   @Override
   public A getFirst() {
      return this.f1334;
   }

   @Override
   public B getSecond() {
      return this.f1335;
   }

   @Override
   public <R> R apply(BiFunction<? super A, ? super B, ? extends R> var1) {
      return (R)var1.apply(this.f1334, this.f1335);
   }

   @Override
   public void use(BiConsumer<? super A, ? super B> var1) {
      var1.accept(this.f1334, this.f1335);
   }
}
