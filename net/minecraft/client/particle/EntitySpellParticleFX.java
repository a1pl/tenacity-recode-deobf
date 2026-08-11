package net.minecraft.client.particle;

import java.util.Random;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySpellParticleFX extends EntityFX {
    private static final Random RANDOM = new Random();
    private int baseSpellTextureIndex = 128;

    protected EntitySpellParticleFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6
    ) {
        super(par0, par1, par3, par5, 0.5 - RANDOM.nextDouble(), par5, 0.5 - RANDOM.nextDouble());
        this.motionY *= 0.2F;
        if (par4 == 0.0 && par6 == 0.0) {
            this.motionX *= 0.1F;
            this.motionZ *= 0.1F;
        }

        this.particleScale *= 0.75F;
        this.particleMaxAge = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        this.noClip = false;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleAge + par2) / this.particleMaxAge * 32.0F;
        var9 = MathHelper.clamp_float(var9, 0.0F, 1.0F);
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

        this.setParticleTextureIndex(this.baseSpellTextureIndex + (7 - this.particleAge * 8 / this.particleMaxAge));
        this.motionY += 0.004;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        if (this.posY == this.prevPosY) {
            this.motionX *= 1.1;
            this.motionZ *= 1.1;
        }

        this.motionX *= 0.96F;
        this.motionY *= 0.96F;
        this.motionZ *= 0.96F;
        if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
        }
    }

    public void setBaseSpellTextureIndex(int par0) {
        this.baseSpellTextureIndex = par0;
    }

    public static class AmbientMobFactory implements IParticleFactory {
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
            EntitySpellParticleFX var16 = new EntitySpellParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setAlphaF(0.15F);
            var16.setRBGColorF((float)par8, (float)par6, (float)par7);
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
            return new EntitySpellParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }

    public static class InstantFactory implements IParticleFactory {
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
            EntitySpellParticleFX var16 = new EntitySpellParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setBaseSpellTextureIndex(144);
            return var16;
        }
    }

    public static class MobFactory implements IParticleFactory {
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
            EntitySpellParticleFX var16 = new EntitySpellParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setRBGColorF((float)par8, (float)par6, (float)par7);
            return var16;
        }
    }

    public static class WitchFactory implements IParticleFactory {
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
            EntitySpellParticleFX var16 = new EntitySpellParticleFX(par1, par2, par4, par6, (double)par8, par6, par7);
            var16.setBaseSpellTextureIndex(144);
            float var17 = par1.rand.nextFloat() * 0.5F + 0.35F;
            var16.setRBGColorF(1.0F * var17, 0.0F * var17, 1.0F * var17);
            return var16;
        }
    }
}
