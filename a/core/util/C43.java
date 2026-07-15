package a.core.util;

public class C43 extends C148 {
   private final float f208;

   public C43(int var1, double var2, float var4) {
      super(var1, var2);
      this.f208 = var4;
   }

   public C43(int var1, double var2, float var4, C155 var5) {
      super(var1, var2, var5);
      this.f208 = var4;
   }

   @Override
   protected boolean correctOutput() {
      return true;
   }

   @Override
   protected double getEquation(double var1) {
      float var3 = this.f208 + 1.0F;
      return Math.max(0.0, 1.0 + var3 * Math.pow(var1 - 1.0, 3.0) + this.f208 * Math.pow(var1 - 1.0, 2.0));
   }
}
