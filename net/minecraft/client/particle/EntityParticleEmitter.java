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

    public EntityParticleEmitter(World par0, Entity par1, EnumParticleTypes par2) {
        super(
            par0,
            par1.posX,
            par1.getEntityBoundingBox().minY + par1.height / 2.0F,
            par1.posZ,
            par1.motionX,
            par1.motionY,
            par1.motionZ
        );
        this.attachedEntity = par1;
        this.lifetime = 3;
        this.particleTypes = par2;
        this.onUpdate();
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
    }

    @Override
    public void onUpdate() {
        for (int var1 = 0; var1 < 16; var1++) {
            double var2 = this.rand.nextFloat() * 2.0F - 1.0F;
            double var4 = this.rand.nextFloat() * 2.0F - 1.0F;
            double var6 = this.rand.nextFloat() * 2.0F - 1.0F;
            if (var2 * var2 + var4 * var4 + var6 * var6 <= 1.0) {
                double var8 = this.attachedEntity.posX + var2 * this.attachedEntity.width / 4.0;
                double var10 = this.attachedEntity.getEntityBoundingBox().minY
                    + this.attachedEntity.height / 2.0F
                    + var4 * this.attachedEntity.height / 4.0;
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
