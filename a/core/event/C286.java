package a.core.event;

import net.minecraft.entity.EntityLivingBase;

public class C286 extends C121 {
   private final EntityLivingBase f1700;

   public EntityLivingBase getTargetEntity() {
      return this.f1700;
   }

   public C286(EntityLivingBase var1) {
      this.f1700 = var1;
   }
}
