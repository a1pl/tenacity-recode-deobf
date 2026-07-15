package a.core.util;

import org.lwjgl.input.Mouse;

public class C431 {
   private float f2635 = Float.MAX_VALUE;
   private float f2636 = 0.0F;
   private float f2637 = 0.0F;
   private float f2638;
   private C148 f2639 = new C474(0, 0.0, C155.BACKWARDS);

   public void onScroll(int var1) {
      this.f2638 = this.f2637 - this.f2639.getOutput().floatValue();
      this.f2637 = this.f2637 + Mouse.getDWheel() / 4.0F;
      this.f2637 = Math.max(Math.min(this.f2636, this.f2637), -this.f2635);
      this.f2639 = new C474(var1, this.f2637 - this.f2638, C155.BACKWARDS);
   }

   public boolean isScrollAnimationDone() {
      return this.f2639.isDone();
   }

   public float getScroll() {
      this.f2638 = this.f2637 - this.f2639.getOutput().floatValue();
      return this.f2638;
   }

   public float getMaxScroll() {
      return this.f2635;
   }

   public float getMinScroll() {
      return this.f2636;
   }

   public float getRawScroll() {
      return this.f2637;
   }

   public void setMaxScroll(float var1) {
      this.f2635 = var1;
   }

   public void setMinScroll(float var1) {
      this.f2636 = var1;
   }

   public void setRawScroll(float var1) {
      this.f2637 = var1;
   }

   public C148 getScrollAnimation() {
      return this.f2639;
   }
}
