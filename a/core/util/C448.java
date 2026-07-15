package a.core.util;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class C448<A> extends C63<A> {
   private A f2786;

   C448(A var1) {
      this.f2786 = (A)var1;
   }

   public static <A> C448<A> of(A var0) {
      return new C448<>((A)var0);
   }

   @Override
   public A get() {
      return this.f2786;
   }

   public void set(A var1) {
      this.f2786 = (A)var1;
   }

   @Override
   public <R> R apply(Function<? super A, ? extends R> var1) {
      return (R)var1.apply(this.f2786);
   }

   @Override
   public void use(Consumer<? super A> var1) {
      var1.accept(this.f2786);
   }

   public void compute(UnaryOperator<A> var1) {
      this.f2786 = var1.apply(this.f2786);
   }
}
