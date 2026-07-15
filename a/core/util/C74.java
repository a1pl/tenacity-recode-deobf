package a.core.util;

public class C74 extends C148 {
   public C74(int var1, double var2) {
      super(var1, var2);
   }

   public C74(int var1, double var2, C155 var4) {
      super(var1, var2, var4);
   }

   @Override
   protected double getEquation(double var1) {
      return var1 < 0.5 ? 2.0 * Math.pow(var1, 2.0) : 1.0 - Math.pow(-2.0 * var1 + 2.0, 2.0) / 2.0;
   }
}
