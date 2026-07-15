package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityParticleEmitter extends EntityFX {
   private Entity attachedEntity;
   private int age;
   private int lifetime;
   private EnumParticleTypes particleTypes;

   public EntityParticleEmitter(World var1, Entity var2, EnumParticleTypes var3) {
      super(var1, var2.posX, var2.getEntityBoundingBox().minY + var2.height / 2.0F, var2.posZ, var2.motionX, var2.motionY, var2.motionZ);
      this.attachedEntity = var2;
      this.lifetime = 3;
      this.particleTypes = var3;
      this.onUpdate();
   }

   @Override
   public void renderParticle(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void onUpdate() {
      for (int var1 = 0; var1 < 16; var1++) {
         double var2 = this.rand.nextFloat() * 2.0F - 1.0F;
         double var4 = this.rand.nextFloat() * 2.0F - 1.0F;
         double var6 = this.rand.nextFloat() * 2.0F - 1.0F;
         if (var2 * var2 + var4 * var4 + var6 * var6 <= 1.0) {
            double var8 = this.attachedEntity.posX + var2 * this.attachedEntity.width / 4.0;
            double var10 = this.attachedEntity.getEntityBoundingBox().minY + this.attachedEntity.height / 2.0F + var4 * this.attachedEntity.height / 4.0;
            double var12 = this.attachedEntity.posZ + var6 * this.attachedEntity.width / 4.0;
            this.worldObj.spawnParticle(this.particleTypes, false, var8, var10, var12, var2, var4 + 0.2, var6);
         }
      }

      this.age++;
      if (this.age >= this.lifetime) {
         this.setDead();
      }
   }

   @Override
   public int getFXLayer() {
      return 3;
   }
}
