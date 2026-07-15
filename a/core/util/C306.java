package a.core.util;

import java.util.function.UnaryOperator;

public class C306<A, B, C> extends C189<A, B, C> {
   private A f1805;
   private B f1806;
   private C f1807;

   C306(A var1, B var2, C var3) {
      this.f1805 = (A)var1;
      this.f1806 = (B)var2;
      this.f1807 = (C)var3;
   }

   public static <A, B, C> C306<A, B, C> of(A var0, B var1, C var2) {
      return new C306<>((A)var0, (B)var1, (C)var2);
   }

   public static <A> C306<A, A, A> of(A var0) {
      return new C306<>((A)var0, (A)var0, (A)var0);
   }

   public C306<A, A, A> pairOfFirst() {
      return of(this.f1805);
   }

   public C306<B, B, B> pairOfSecond() {
      return of(this.f1806);
   }

   public C306<C, C, C> pairOfThird() {
      return of(this.f1807);
   }

   @Override
   public A getFirst() {
      return this.f1805;
   }

   @Override
   public B getSecond() {
      return this.f1806;
   }

   @Override
   public C getThird() {
      return this.f1807;
   }

   public void setFirst(A var1) {
      this.f1805 = (A)var1;
   }

   public void setSecond(B var1) {
      this.f1806 = (B)var1;
   }

   public void setThird(C var1) {
      this.f1807 = (C)var1;
   }

   @Override
   public <R> R apply(C189.TriFunction<? super A, ? super B, ? super C, ? extends R> var1) {
      return (R)var1.apply(this.f1805, this.f1806, this.f1807);
   }

   @Override
   public void use(C189.TriConsumer<? super A, ? super B, ? super C> var1) {
      var1.accept(this.f1805, this.f1806, this.f1807);
   }

   public void computeFirst(UnaryOperator<A> var1) {
      this.f1805 = var1.apply(this.f1805);
   }

   public void computeSecond(UnaryOperator<B> var1) {
      this.f1806 = var1.apply(this.f1806);
   }

   public void computeThird(UnaryOperator<C> var1) {
      this.f1807 = var1.apply(this.f1807);
   }
}
