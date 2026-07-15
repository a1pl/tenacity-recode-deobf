package a.core.event;

public class C354 extends C121 {
   private float f2164;
   private float f2165;
   private float f2166;

   public float getStrafe() {
      return this.f2164;
   }

   public float getForward() {
      return this.f2165;
   }

   public float getFriction() {
      return this.f2166;
   }

   public void setStrafe(float var1) {
      this.f2164 = var1;
   }

   public void setForward(float var1) {
      this.f2165 = var1;
   }

   public void setFriction(float var1) {
      this.f2166 = var1;
   }

   public C354(float var1, float var2, float var3) {
      this.f2164 = var1;
      this.f2165 = var2;
      this.f2166 = var3;
   }
}
