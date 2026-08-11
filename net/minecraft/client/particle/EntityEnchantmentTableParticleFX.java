package net.minecraft.client.particle;

import net.minecraft.world.World;

public class EntityEnchantmentTableParticleFX extends EntityFX {
    private float field_70565_a;
    private double coordX;
    private double coordY;
    private double coordZ;

    protected EntityEnchantmentTableParticleFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6
    ) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.motionX = par4;
        this.motionY = par5;
        this.motionZ = par6;
        this.coordX = par1;
        this.coordY = par3;
        this.coordZ = par5;
        this.posX = this.prevPosX = par1 + par4;
        this.posY = this.prevPosY = par3 + par5;
        this.posZ = this.prevPosZ = par5 + par6;
        float var14 = this.rand.nextFloat() * 0.6F + 0.4F;
        this.field_70565_a = this.particleScale = this.rand.nextFloat() * 0.5F + 0.2F;
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F * var14;
        this.particleGreen *= 0.9F;
        this.particleRed *= 0.9F;
        this.particleMaxAge = (int)(Math.random() * 10.0) + 30;
        this.noClip = true;
        this.setParticleTextureIndex((int)(Math.random() * 26.0 + 1.0 + 224.0));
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
        var3 *= var3;
        var3 *= var3;
        return var2 * (1.0F - var3) + var3;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        float var1 = (float)this.particleAge / this.particleMaxAge;
        var1 = 1.0F - var1;
        float var2 = 1.0F - var1;
        var2 *= var2;
        var2 *= var2;
        this.posX = this.coordX + this.motionX * var1;
        this.posY = this.coordY + this.motionY * var1 - var2 * 1.2F;
        this.posZ = this.coordZ + this.motionZ * var1;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
    }

    public static class EnchantmentTable implements IParticleFactory {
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
            return new EntityEnchantmentTableParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
