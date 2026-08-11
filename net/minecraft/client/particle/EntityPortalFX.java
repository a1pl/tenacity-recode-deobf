package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityPortalFX extends EntityFX {
    private float portalParticleScale;
    private double portalPosX;
    private double portalPosY;
    private double portalPosZ;

    protected EntityPortalFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.motionX = par4;
        this.motionY = par5;
        this.motionZ = par6;
        this.portalPosX = this.posX = par1;
        this.portalPosY = this.posY = par3;
        this.portalPosZ = this.posZ = par5;
        float var14 = this.rand.nextFloat() * 0.6F + 0.4F;
        this.portalParticleScale = this.particleScale = this.rand.nextFloat() * 0.2F + 0.5F;
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F * var14;
        this.particleGreen *= 0.3F;
        this.particleRed *= 0.9F;
        this.particleMaxAge = (int)(Math.random() * 10.0) + 40;
        this.noClip = true;
        this.setParticleTextureIndex((int)(Math.random() * 8.0));
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge;
        var9 = 1.0F - var9;
        var9 *= var9;
        var9 = 1.0F - var9;
        this.particleScale = this.portalParticleScale * var9;
        super.renderParticle(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    @Override
    public int getBrightnessForRender(float par0) {
        int var2 = super.getBrightnessForRender(par0);
        float var3 = (float)this.particleAge / this.particleMaxAge;
        var3 *= var3;
        var3 *= var3;
        int var4 = var2 & 0xFF;
        int var5 = var2 >> 16 & 0xFF;
        var5 += (int)(var3 * 15.0F * 16.0F);
        if (var5 > 240) {
            var5 = 240;
        }

        return var4 | var5 << 16;
    }

    @Override
    public float getBrightness(float par0) {
        float var2 = super.getBrightness(par0);
        float var3 = (float)this.particleAge / this.particleMaxAge;
        var3 = var3 * var3 * var3 * var3;
        return var2 * (1.0F - var3) + var3;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        float var1 = (float)this.particleAge / this.particleMaxAge;
        var1 = -var1 + var1 * var1 * 2.0F;
        var1 = 1.0F - var1;
        this.posX = this.portalPosX + this.motionX * var1;
        this.posY = this.portalPosY + this.motionY * var1 + (1.0F - var1);
        this.posZ = this.portalPosZ + this.motionZ * var1;
        if (this.particleAge++ >= this.particleMaxAge) {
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
            return new EntityPortalFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
