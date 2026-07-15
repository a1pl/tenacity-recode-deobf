package a.core.util;

public class C279 extends C148 {
   float easeAmount;
   float smooth;
   boolean reallyElastic;

   public C279(int var1, double var2, float var4, float var5, boolean var6) {
      super(var1, var2);
      this.easeAmount = var4;
      this.smooth = var5;
      this.reallyElastic = var6;
   }

   public C279(int var1, double var2, float var4, float var5, boolean var6, C155 var7) {
      super(var1, var2, var7);
      this.easeAmount = var4;
      this.smooth = var5;
      this.reallyElastic = var6;
   }

   @Override
   protected double getEquation(double var1) {
      var1 = Math.pow(var1, this.smooth);
      double var3 = this.easeAmount * 0.1F;
      return Math.pow(2.0, -10.0 * (this.reallyElastic ? Math.sqrt(var1) : var1)) * Math.sin((var1 - var3 / 4.0) * ((Math.PI * 2) / var3)) + 1.0;
   }
}
