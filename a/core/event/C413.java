package a.core.event;

public class C413 extends C121.StateEvent {
   private double f2570;
   private double f2571;
   private double f2572;
   private float f2573;
   private float f2574;
   private boolean f2575;

   public C413(double var1, double var3, double var5, boolean var7) {
      this.f2570 = var1;
      this.f2571 = var3;
      this.f2572 = var5;
      this.f2575 = var7;
   }

   public double getX() {
      return this.f2570;
   }

   public void setX(double var1) {
      this.f2570 = var1;
   }

   public double getY() {
      return this.f2571;
   }

   public void setY(double var1) {
      this.f2571 = var1;
   }

   public double getZ() {
      return this.f2572;
   }

   public void setZ(double var1) {
      this.f2572 = var1;
   }

   public boolean isOnGround() {
      return this.f2575;
   }

   public void setOnGround(boolean var1) {
      this.f2575 = var1;
   }
}
