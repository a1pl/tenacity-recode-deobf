package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityLavaFX extends EntityFX {
    private float lavaParticleScale;

    protected EntityLavaFX(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3, 0.0, 0.0, 0.0);
        this.motionX *= 0.8F;
        this.motionY *= 0.8F;
        this.motionZ *= 0.8F;
        this.motionY = this.rand.nextFloat() * 0.4F + 0.05F;
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F;
        this.particleScale = this.particleScale * (this.rand.nextFloat() * 2.0F + 0.2F);
        this.lavaParticleScale = this.particleScale;
        this.particleMaxAge = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        this.noClip = false;
        this.setParticleTextureIndex(49);
    }

    @Override
    public int getBrightnessForRender(float par0) {
        float var2 = (this.particleAge + par0) / this.particleMaxAge;
        var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
        int var3 = super.getBrightnessForRender(par0);
        short var4 = 240;
        int var5 = var3 >> 16 & 0xFF;
        return var4 | var5 << 16;
    }

    @Override
    public float getBrightness(float par0) {
        return 1.0F;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge;
        this.particleScale = this.lavaParticleScale * (1.0F - var9 * var9);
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

        float var1 = (float)this.particleAge / this.particleMaxAge;
        if (this.rand.nextFloat() > var1) {
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.SMOKE_NORMAL,
                    this.posX,
                    this.posY,
                    this.posZ,
                    this.motionX,
                    this.motionY,
                    this.motionZ
                );
        }

        this.motionY -= 0.03;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.999F;
        this.motionY *= 0.999F;
        this.motionZ *= 0.999F;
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
            return new EntityLavaFX(par1, par2, par4, par6);
        }
    }
}
