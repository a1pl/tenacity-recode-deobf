package a.core.util;

public class C15 extends C148 {
   public C15(int var1, double var2) {
      super(var1, var2);
   }

   public C15(int var1, double var2, C155 var4) {
      super(var1, var2, var4);
   }

   @Override
   protected boolean correctOutput() {
      return true;
   }

   @Override
   protected double getEquation(double var1) {
      return Math.sin(var1 * (Math.PI / 2));
   }
}
