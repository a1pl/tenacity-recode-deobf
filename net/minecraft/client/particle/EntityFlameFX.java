package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFlameFX extends EntityFX {
    private float flameScale;

    protected EntityFlameFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.motionX = this.motionX * 0.01F + par4;
        this.motionY = this.motionY * 0.01F + par5;
        this.motionZ = this.motionZ * 0.01F + par6;
        this.posX = this.posX + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F;
        this.posY = this.posY + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F;
        this.posZ = this.posZ + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F;
        this.flameScale = this.particleScale;
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F;
        this.particleMaxAge = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
        this.noClip = true;
        this.setParticleTextureIndex(48);
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge;
        this.particleScale = this.flameScale * (1.0F - var9 * var9 * 0.5F);
        super.renderParticle(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    @Override
    public int getBrightnessForRender(float par0) {
        float var2 = (this.particleAge + par0) / this.particleMaxAge;
        var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
        int var3 = super.getBrightnessForRender(par0);
        int var4 = var3 & 0xFF;
        int var5 = var3 >> 16 & 0xFF;
        var4 += (int)(var2 * 15.0F * 16.0F);
        if (var4 > 240) {
            var4 = 240;
        }

        return var4 | var5 << 16;
    }

    @Override
    public float getBrightness(float par0) {
        float var2 = (this.particleAge + par0) / this.particleMaxAge;
        var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
        float var3 = super.getBrightness(par0);
        return var3 * var2 + (1.0F - var2);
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
        this.motionX *= 0.96F;
        this.motionY *= 0.96F;
        this.motionZ *= 0.96F;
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
            return new EntityFlameFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
