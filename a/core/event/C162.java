package a.core.event;

import net.minecraft.entity.EntityLivingBase;

public class C162 extends C121.StateEvent {
   private final EntityLivingBase f916;
   private final Runnable f917;
   private final Runnable f918;

   public C162(EntityLivingBase var1, Runnable var2, Runnable var3) {
      this.f916 = var1;
      this.f917 = var2;
      this.f918 = var3;
   }

   public EntityLivingBase getEntity() {
      return this.f916;
   }

   public void drawModel() {
      this.f917.run();
   }

   public void drawLayers() {
      this.f918.run();
   }
}
