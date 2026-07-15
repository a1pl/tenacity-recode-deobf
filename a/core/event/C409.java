package a.core.event;

import java.util.function.BiConsumer;

public class C409 extends C121 {
   private final BiConsumer<Float, Float> f2545;
   private final Runnable f2546;
   private final float f2547;
   private final float f2548;

   public float getSwingProgress() {
      return this.f2547;
   }

   public float getEquipProgress() {
      return this.f2548;
   }

   public void transformFirstPersonItem(float var1, float var2) {
      this.f2545.accept(var1, var2);
   }

   public void doBlockTransformations() {
      this.f2546.run();
   }

   public C409(BiConsumer<Float, Float> var1, Runnable var2, float var3, float var4) {
      this.f2545 = var1;
      this.f2546 = var2;
      this.f2547 = var3;
      this.f2548 = var4;
   }
}
