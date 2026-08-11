package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityCrit2FX extends EntityFX {
    float field_174839_a;

    protected EntityCrit2FX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        this(par0, par1, par3, par5, par4, par5, par6, 1.0F);
    }

    protected EntityCrit2FX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6, float par7
    ) {
        super(par0, par1, par3, par5, 0.0, 0.0, 0.0);
        this.motionX *= 0.1F;
        this.motionY *= 0.1F;
        this.motionZ *= 0.1F;
        this.motionX += par7 * 0.4;
        this.motionY += par5 * 0.4;
        this.motionZ += par6 * 0.4;
        this.particleRed = this.particleGreen = this.particleBlue = (float)(Math.random() * 0.3F + 0.6F);
        this.particleScale *= 0.75F;
        this.particleScale *= par7;
        this.field_174839_a = this.particleScale;
        this.particleMaxAge = (int)(6.0 / (Math.random() * 0.8 + 0.6));
        this.particleMaxAge = (int)(this.particleMaxAge * par7);
        this.noClip = false;
        this.setParticleTextureIndex(65);
        this.onUpdate();
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge * 32.0F;
        var9 = MathHelper.clamp_float(var9, 0.0F, 1.0F);
        this.particleScale = this.field_174839_a * var9;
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
        this.particleGreen = (float)(this.particleGreen * 0.96);
        this.particleBlue = (float)(this.particleBlue * 0.9);
        this.motionX *= 0.7F;
        this.motionY *= 0.7F;
        this.motionZ *= 0.7F;
        this.motionY -= 0.02F;
        if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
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
            return new EntityCrit2FX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }

    public static class MagicFactory implements IParticleFactory {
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
            EntityCrit2FX var16 = new EntityCrit2FX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setRBGColorF(var16.getRedColorF() * 0.3F, var16.getGreenColorF() * 0.8F, var16.getBlueColorF());
            var16.nextTextureIndexX();
            return var16;
        }
    }
}
