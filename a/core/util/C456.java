package a.core.util;

public class C456 {
   private float f2904;
   private float f2905;
   private C148 f2906 = new C474(0, 0.0, C155.BACKWARDS);

   public void animate(float var1, int var2) {
      this.f2904 = this.f2905 - this.f2906.getOutput().floatValue();
      this.f2905 = var1;
      if (this.f2904 != this.f2905 - var1) {
         this.f2906 = new C474(var2, this.f2905 - this.f2904, C155.BACKWARDS);
      }
   }

   public boolean isDone() {
      return this.f2904 == this.f2905 || this.f2906.isDone();
   }

   public float getOutput() {
      this.f2904 = this.f2905 - this.f2906.getOutput().floatValue();
      return this.f2904;
   }

   public C148 getAnimation() {
      return this.f2906;
   }
}
