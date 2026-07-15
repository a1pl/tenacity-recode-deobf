package a.core.util;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class C357<A, B> extends C179<A, B> {
   private A f2181;
   private B f2182;

   C357(A var1, B var2) {
      this.f2181 = (A)var1;
      this.f2182 = (B)var2;
   }

   public static <A, B> C357<A, B> of(A var0, B var1) {
      return new C357<>((A)var0, (B)var1);
   }

   public static <A> C357<A, A> of(A var0) {
      return new C357<>((A)var0, (A)var0);
   }

   public C357<A, A> pairOfFirst() {
      return of(this.f2181);
   }

   public C357<B, B> pairOfSecond() {
      return of(this.f2182);
   }

   @Override
   public A getFirst() {
      return this.f2181;
   }

   @Override
   public B getSecond() {
      return this.f2182;
   }

   public void setFirst(A var1) {
      this.f2181 = (A)var1;
   }

   public void setSecond(B var1) {
      this.f2182 = (B)var1;
   }

   @Override
   public <R> R apply(BiFunction<? super A, ? super B, ? extends R> var1) {
      return (R)var1.apply(this.f2181, this.f2182);
   }

   @Override
   public void use(BiConsumer<? super A, ? super B> var1) {
      var1.accept(this.f2181, this.f2182);
   }

   public void computeFirst(UnaryOperator<A> var1) {
      this.f2181 = var1.apply(this.f2181);
   }

   public void computeSecond(UnaryOperator<B> var1) {
      this.f2182 = var1.apply(this.f2182);
   }
}
