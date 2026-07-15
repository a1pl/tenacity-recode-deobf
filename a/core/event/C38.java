package a.core.event;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class C38 extends C121 {
   private final EntityLivingBase f198;
   private final DamageSource f199;

   public EntityLivingBase getEntity() {
      return this.f198;
   }

   public DamageSource getSource() {
      return this.f199;
   }

   public C38(EntityLivingBase var1, DamageSource var2) {
      this.f198 = var1;
      this.f199 = var2;
   }
}
