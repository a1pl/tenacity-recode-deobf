package a.core.util;

public final class C453<A, B, C> extends C189<A, B, C> {
   private final A f2853;
   private final B f2854;
   private final C f2855;

   C453(A var1, B var2, C var3) {
      this.f2853 = (A)var1;
      this.f2854 = (B)var2;
      this.f2855 = (C)var3;
   }

   public static <A, B, C> C453<A, B, C> of(A var0, B var1, C var2) {
      return new C453<>((A)var0, (B)var1, (C)var2);
   }

   public C189<A, A, A> pairOfFirst() {
      return C189.of(this.f2853);
   }

   public C189<B, B, B> pairOfSecond() {
      return C189.of(this.f2854);
   }

   public C189<C, C, C> pairOfThird() {
      return C189.of(this.f2855);
   }

   @Override
   public A getFirst() {
      return this.f2853;
   }

   @Override
   public B getSecond() {
      return this.f2854;
   }

   @Override
   public C getThird() {
      return this.f2855;
   }

   @Override
   public <R> R apply(C189.TriFunction<? super A, ? super B, ? super C, ? extends R> var1) {
      return (R)var1.apply(this.f2853, this.f2854, this.f2855);
   }

   @Override
   public void use(C189.TriConsumer<? super A, ? super B, ? super C> var1) {
      var1.accept(this.f2853, this.f2854, this.f2855);
   }
}
