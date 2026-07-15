package a.core.render.colors;

public abstract class C66 implements C292 {
   private float f346;
   private float f347;
   private float f348;
   private float f349;

   @Override
   public void drawScreen(int var1, int var2) {
      C438.drawRound(this.f346, this.f347, this.f348, this.f349, 5.0F, C132.tripleColor(27));
   }

   public float getX() {
      return this.f346;
   }

   public float getY() {
      return this.f347;
   }

   public float getWidth() {
      return this.f348;
   }

   public float getHeight() {
      return this.f349;
   }

   public void setX(float var1) {
      this.f346 = var1;
   }

   public void setY(float var1) {
      this.f347 = var1;
   }

   public void setWidth(float var1) {
      this.f348 = var1;
   }

   public void setHeight(float var1) {
      this.f349 = var1;
   }
}
