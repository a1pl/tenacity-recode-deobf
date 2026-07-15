package a.core.event;

import net.minecraft.client.gui.ScaledResolution;

public class C435 extends C121 {
   public ScaledResolution sr;
   private float f2707;
   private float f2708;

   public C435(float var1, float var2) {
      this.f2707 = var1;
      this.f2708 = var2;
   }

   public C435(ScaledResolution var1) {
      this.sr = var1;
   }

   public float getHeight() {
      return this.f2708;
   }

   public void setHeight(float var1) {
      this.f2708 = var1;
   }

   public float getWidth() {
      return this.f2707;
   }

   public void setWidth(float var1) {
      this.f2707 = var1;
   }
}
