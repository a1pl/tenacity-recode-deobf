package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityHeartFX extends EntityFX {
    float particleScaleOverTime;

    protected EntityHeartFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        this(par0, par1, par3, par5, par4, par5, par6, 2.0F);
    }

    protected EntityHeartFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6, float par7
    ) {
        super(par0, par1, par3, par5, 0.0, 0.0, 0.0);
        this.motionX *= 0.01F;
        this.motionY *= 0.01F;
        this.motionZ *= 0.01F;
        this.motionY += 0.1;
        this.particleScale *= 0.75F;
        this.particleScale *= par7;
        this.particleScaleOverTime = this.particleScale;
        this.particleMaxAge = 16;
        this.noClip = false;
        this.setParticleTextureIndex(80);
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge * 32.0F;
        var9 = MathHelper.clamp_float(var9, 0.0F, 1.0F);
        this.particleScale = this.particleScaleOverTime * var9;
        super.renderParticle(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }

        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        if (this.posY == this.prevPosY) {
            this.motionX *= 1.1;
            this.motionZ *= 1.1;
        }

        this.motionX *= 0.86F;
        this.motionY *= 0.86F;
        this.motionZ *= 0.86F;
        if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
        }
    }

    public static class AngryVillagerFactory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(
            int par0,
            World par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            double par7,
            int... par8
        ) {
            EntityHeartFX var16 = new EntityHeartFX(par1, par2, par4 + 0.5, par6, (double)par8, par6, par7);
            var16.setParticleTextureIndex(81);
            var16.setRBGColorF(1.0F, 1.0F, 1.0F);
            return var16;
        }
    }

    public static class Factory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(
            int par0,
            World par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            double par7,
            int... par8
        ) {
            return new EntityHeartFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
