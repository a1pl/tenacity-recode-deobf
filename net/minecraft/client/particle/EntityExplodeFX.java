package net.minecraft.client.particle;

import net.minecraft.world.World;

public class EntityExplodeFX extends EntityFX {
    protected EntityExplodeFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.motionX = par4 + (Math.random() * 2.0 - 1.0) * 0.05F;
        this.motionY = par5 + (Math.random() * 2.0 - 1.0) * 0.05F;
        this.motionZ = par6 + (Math.random() * 2.0 - 1.0) * 0.05F;
        this.particleRed = this.particleGreen = this.particleBlue = this.rand.nextFloat() * 0.3F + 0.7F;
        this.particleScale = this.rand.nextFloat() * this.rand.nextFloat() * 6.0F + 1.0F;
        this.particleMaxAge = (int)(16.0 / (this.rand.nextFloat() * 0.8 + 0.2)) + 2;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }

        this.setParticleTextureIndex(7 - this.particleAge * 8 / this.particleMaxAge);
        this.motionY += 0.004;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.9F;
        this.motionY *= 0.9F;
        this.motionZ *= 0.9F;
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
            return new EntityExplodeFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
