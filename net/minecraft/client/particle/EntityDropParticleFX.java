package net.minecraft.client.particle;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityDropParticleFX extends EntityFX {
    private Material materialType;
    private int bobTimer;

    protected EntityDropParticleFX(World par0, double par1, double par2, double par3, Material par4) {
        super(par0, par1, par3, par3, 0.0, 0.0, 0.0);
        this.motionX = this.motionY = this.motionZ = 0.0;
        if (par4 == Material.water) {
            this.particleRed = 0.0F;
            this.particleGreen = 0.0F;
            this.particleBlue = 1.0F;
        } else {
            this.particleRed = 1.0F;
            this.particleGreen = 0.0F;
            this.particleBlue = 0.0F;
        }

        this.setParticleTextureIndex(113);
        this.setSize(0.01F, 0.01F);
        this.particleGravity = 0.06F;
        this.materialType = par4;
        this.bobTimer = 40;
        this.particleMaxAge = (int)(64.0 / (Math.random() * 0.8 + 0.2));
        this.motionX = this.motionY = this.motionZ = 0.0;
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return this.materialType == Material.water ? super.getBrightnessForRender(par0) : 257;
    }

    @Override
    public float getBrightness(float par0) {
        return this.materialType == Material.water ? super.getBrightness(par0) : 1.0F;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.materialType == Material.water) {
            this.particleRed = 0.2F;
            this.particleGreen = 0.3F;
            this.particleBlue = 1.0F;
        } else {
            this.particleRed = 1.0F;
            this.particleGreen = 16.0F / (40 - this.bobTimer + 16);
            this.particleBlue = 4.0F / (40 - this.bobTimer + 8);
        }

        this.motionY = this.motionY - this.particleGravity;
        if (this.bobTimer-- > 0) {
            this.motionX *= 0.02;
            this.motionY *= 0.02;
            this.motionZ *= 0.02;
            this.setParticleTextureIndex(113);
        } else {
            this.setParticleTextureIndex(112);
        }

        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.98F;
        this.motionY *= 0.98F;
        this.motionZ *= 0.98F;
        if (this.particleMaxAge-- <= 0) {
            this.setDead();
        }

        if (this.onGround) {
            if (this.materialType == Material.water) {
                this.setDead();
                this.worldObj
                    .spawnParticle(EnumParticleTypes.WATER_SPLASH, this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0);
            } else {
                this.setParticleTextureIndex(114);
            }

            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
        }

        BlockPos var1 = new BlockPos(this);
        IBlockState var2 = this.worldObj.getBlockState(var1);
        Material var3 = var2.getBlock().getMaterial();
        if (var3.isLiquid() || var3.isSolid()) {
            double var4 = 0.0;
            if (var2.getBlock() instanceof BlockLiquid) {
                var4 = BlockLiquid.getLiquidHeightPercent(var2.getValue(BlockLiquid.LEVEL));
            }

            double var6 = MathHelper.floor_double(this.posY) + 1 - var4;
            if (this.posY < var6) {
                this.setDead();
            }
        }
    }

    public static class LavaFactory implements IParticleFactory {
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
            return new EntityDropParticleFX(par1, par2, par4, par6, Material.lava);
        }
    }

    public static class WaterFactory implements IParticleFactory {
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
            return new EntityDropParticleFX(par1, par2, par4, par6, Material.water);
        }
    }
}
