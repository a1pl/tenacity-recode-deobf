package a.core.event;

import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;

public class C374 extends C121.StateEvent {
   private final EntityLivingBase f2275;
   private final RendererLivingEntity<?> f2276;
   private final float f2277;
   private final double f2278;
   private final double f2279;
   private final double f2280;

   public EntityLivingBase getEntity() {
      return this.f2275;
   }

   public RendererLivingEntity<?> getRenderer() {
      return this.f2276;
   }

   public float getPartialTicks() {
      return this.f2277;
   }

   public double getX() {
      return this.f2278;
   }

   public double getY() {
      return this.f2279;
   }

   public double getZ() {
      return this.f2280;
   }

   public C374(EntityLivingBase var1, RendererLivingEntity<?> var2, float var3, double var4, double var6, double var8) {
      this.f2275 = var1;
      this.f2276 = var2;
      this.f2277 = var3;
      this.f2278 = var4;
      this.f2279 = var6;
      this.f2280 = var8;
   }
}
