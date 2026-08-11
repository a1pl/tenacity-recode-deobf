package net.minecraft.client.particle;

import net.minecraft.world.World;

public class EntitySplashFX extends EntityRainFX {
    protected EntitySplashFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5);
        this.particleGravity = 0.04F;
        this.nextTextureIndexX();
        if (par5 == 0.0 && (par4 != 0.0 || par6 != 0.0)) {
            this.motionX = par4;
            this.motionY = par5 + 0.1;
            this.motionZ = par6;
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
            return new EntitySplashFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
