package a.core.event;

public class C194 extends C121 {
   private double f1100;
   private double f1101;
   private double f1102;

   public C194(double var1, double var3, double var5) {
      this.f1100 = var1;
      this.f1101 = var3;
      this.f1102 = var5;
   }

   public double getX() {
      return this.f1100;
   }

   public void setX(double var1) {
      this.f1100 = var1;
   }

   public double getY() {
      return this.f1101;
   }

   public void setY(double var1) {
      this.f1101 = var1;
   }

   public double getZ() {
      return this.f1102;
   }

   public void setZ(double var1) {
      this.f1102 = var1;
   }

   public void setSpeed(double var1) {
      C287.setSpeed(this, var1);
   }
}
