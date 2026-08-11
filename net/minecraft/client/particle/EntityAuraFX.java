package net.minecraft.client.particle;

import net.minecraft.world.World;

public class EntityAuraFX extends EntityFX {
    protected EntityAuraFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        float var14 = this.rand.nextFloat() * 0.1F + 0.2F;
        this.particleRed = var14;
        this.particleGreen = var14;
        this.particleBlue = var14;
        this.setParticleTextureIndex(0);
        this.setSize(0.02F, 0.02F);
        this.particleScale = this.particleScale * (this.rand.nextFloat() * 0.6F + 0.5F);
        this.motionX *= 0.02F;
        this.motionY *= 0.02F;
        this.motionZ *= 0.02F;
        this.particleMaxAge = (int)(20.0 / (Math.random() * 0.8 + 0.2));
        this.noClip = true;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.99;
        this.motionY *= 0.99;
        this.motionZ *= 0.99;
        if (this.particleMaxAge-- <= 0) {
            this.setDead();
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
            return new EntityAuraFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }

    public static class HappyVillagerFactory implements IParticleFactory {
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
            EntityAuraFX var16 = new EntityAuraFX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setParticleTextureIndex(82);
            var16.setRBGColorF(1.0F, 1.0F, 1.0F);
            return var16;
        }
    }
}
