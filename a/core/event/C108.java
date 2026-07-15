package a.core.event;

public class C108 extends C121.StateEvent {
   private double f622;
   private double f623;
   private double f624;
   private float f625;
   private float f626;
   private boolean f627;

   public C108(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      this.f622 = var1;
      this.f623 = var3;
      this.f624 = var5;
      this.f625 = var7;
      this.f626 = var8;
      this.f627 = var9;
   }

   public double getX() {
      return this.f622;
   }

   public void setX(double var1) {
      this.f622 = var1;
   }

   public double getY() {
      return this.f623;
   }

   public void setY(double var1) {
      this.f623 = var1;
   }

   public double getZ() {
      return this.f624;
   }

   public void setZ(double var1) {
      this.f624 = var1;
   }

   public float getYaw() {
      return this.f625;
   }

   public void setYaw(float var1) {
      this.f625 = var1;
   }

   public float getPitch() {
      return this.f626;
   }

   public void setPitch(float var1) {
      this.f626 = var1;
   }

   public boolean isOnGround() {
      return this.f627;
   }

   public void setOnGround(boolean var1) {
      this.f627 = var1;
   }

   public void setRotations(float var1, float var2) {
      this.f625 = var1;
      this.f626 = var2;
   }
}
