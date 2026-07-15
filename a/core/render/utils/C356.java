package a.core.render.utils;

public class C356 {
   private float f2174;
   private float f2175;
   private float f2176;
   private float f2177;
   private float f2178;
   private float f2179;
   private boolean f2180;

   public C356(float var1, float var2) {
      this.f2176 = var1;
      this.f2177 = var2;
      this.f2174 = var1;
      this.f2175 = var2;
   }

   public final void onDraw(int var1, int var2) {
      if (this.f2180) {
         this.f2174 = var1 - this.f2178;
         this.f2175 = var2 - this.f2179;
      }
   }

   public final void onClick(int var1, int var2, int var3, boolean var4) {
      if (var3 == 0 && var4) {
         this.f2180 = true;
         this.f2178 = (int)(var1 - this.f2174);
         this.f2179 = (int)(var2 - this.f2175);
      }
   }

   public final void onRelease(int var1) {
      if (var1 == 0) {
         this.f2180 = false;
      }
   }

   public float getX() {
      return this.f2174;
   }

   public float getY() {
      return this.f2175;
   }

   public float getInitialX() {
      return this.f2176;
   }

   public float getInitialY() {
      return this.f2177;
   }

   public float getStartX() {
      return this.f2178;
   }

   public float getStartY() {
      return this.f2179;
   }

   public boolean isDragging() {
      return this.f2180;
   }

   public void setX(float var1) {
      this.f2174 = var1;
   }

   public void setY(float var1) {
      this.f2175 = var1;
   }

   public void setInitialX(float var1) {
      this.f2176 = var1;
   }

   public void setInitialY(float var1) {
      this.f2177 = var1;
   }

   public void setStartX(float var1) {
      this.f2178 = var1;
   }

   public void setStartY(float var1) {
      this.f2179 = var1;
   }

   public void setDragging(boolean var1) {
      this.f2180 = var1;
   }
}
