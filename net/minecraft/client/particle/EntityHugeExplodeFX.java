package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityHugeExplodeFX extends EntityFX {
    private int timeSinceStart;
    private int maximumTime = 8;

    protected EntityHugeExplodeFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6
    ) {
        super(par0, par1, par3, par5, 0.0, 0.0, 0.0);
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
    }

    @Override
    public void onUpdate() {
        for (int var1 = 0; var1 < 6; var1++) {
            double var2 = this.posX + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            double var4 = this.posY + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            double var6 = this.posZ + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.EXPLOSION_LARGE,
                    var2,
                    var4,
                    var6,
                    (float)this.timeSinceStart / this.maximumTime,
                    0.0,
                    0.0
                );
        }

        this.timeSinceStart++;
        if (this.timeSinceStart == this.maximumTime) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 1;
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
            return new EntityHugeExplodeFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
