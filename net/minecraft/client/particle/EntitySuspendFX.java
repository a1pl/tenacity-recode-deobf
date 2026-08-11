package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntitySuspendFX extends EntityFX {
    protected EntitySuspendFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3 - 0.125, par5, par4, par5, par6);
        this.particleRed = 0.4F;
        this.particleGreen = 0.4F;
        this.particleBlue = 0.7F;
        this.setParticleTextureIndex(0);
        this.setSize(0.01F, 0.01F);
        this.particleScale = this.particleScale * (this.rand.nextFloat() * 0.6F + 0.2F);
        this.motionX = par4 * 0.0;
        this.motionY = par5 * 0.0;
        this.motionZ = par6 * 0.0;
        this.particleMaxAge = (int)(16.0 / (Math.random() * 0.8 + 0.2));
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        if (this.worldObj.getBlockState(new BlockPos(this)).getBlock().getMaterial() != Material.water) {
            this.setDead();
        }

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
            return new EntitySuspendFX(par1, par2, par4, par6, (double)par8, par6, par7);
        }
    }
}
