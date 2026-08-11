package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityBreakingFX extends EntityFX {
    protected EntityBreakingFX(World par0, double par1, double par2, double par3, Item par4) {
        this(par0, par1, par3, par3, par4, 0);
    }

    protected EntityBreakingFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6, Item par7, int par8
    ) {
        this(par0, par1, par3, par5, par7, par8);
        this.motionX *= 0.1F;
        this.motionY *= 0.1F;
        this.motionZ *= 0.1F;
        this.motionX += par7;
        this.motionY += par5;
        this.motionZ += par6;
    }

    protected EntityBreakingFX(World par0, double par1, double par2, double par3, Item par4, int par5) {
        super(par0, par1, par3, (double)par5, 0.0, 0.0, 0.0);
        this.setParticleIcon(Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(par4, par5));
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F;
        this.particleGravity = Blocks.snow.blockParticleGravity;
        this.particleScale /= 2.0F;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.particleTextureIndexX + this.particleTextureJitterX / 4.0F) / 16.0F;
        float var10 = var9 + 0.015609375F;
        float var11 = (this.particleTextureIndexY + this.particleTextureJitterY / 4.0F) / 16.0F;
        float var12 = var11 + 0.015609375F;
        float var13 = 0.1F * this.particleScale;
        if (this.particleIcon != null) {
            var9 = this.particleIcon.getInterpolatedU(this.particleTextureJitterX / 4.0F * 16.0F);
            var10 = this.particleIcon.getInterpolatedU((this.particleTextureJitterX + 1.0F) / 4.0F * 16.0F);
            var11 = this.particleIcon.getInterpolatedV(this.particleTextureJitterY / 4.0F * 16.0F);
            var12 = this.particleIcon.getInterpolatedV((this.particleTextureJitterY + 1.0F) / 4.0F * 16.0F);
        }

        float var14 = (float)(this.prevPosX + (this.posX - this.prevPosX) * par2 - interpPosX);
        float var15 = (float)(this.prevPosY + (this.posY - this.prevPosY) * par2 - interpPosY);
        float var16 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * par2 - interpPosZ);
        int var17 = this.getBrightnessForRender(par2);
        int var18 = var17 >> 16 & 65535;
        int var19 = var17 & 65535;
        par0.pos(var14 - par3 * var13 - par6 * var13, var15 - par4 * var13, var16 - par5 * var13 - par7 * var13)
            .tex(var9, var12)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 - par3 * var13 + par6 * var13, var15 + par4 * var13, var16 - par5 * var13 + par7 * var13)
            .tex(var9, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * var13 + par6 * var13, var15 + par4 * var13, var16 + par5 * var13 + par7 * var13)
            .tex(var10, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * var13 - par6 * var13, var15 - par4 * var13, var16 + par5 * var13 - par7 * var13)
            .tex(var10, var12)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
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
            int var16 = par8.length > 1 ? par8[1] : 0;
            return new EntityBreakingFX(
                par1, par2, par4, par6, (double)par8, par6, par7, Item.getItemById(par8[0]), var16
            );
        }
    }

    public static class SlimeFactory implements IParticleFactory {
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
            return new EntityBreakingFX(par1, par2, par4, par6, Items.slime_ball);
        }
    }

    public static class SnowballFactory implements IParticleFactory {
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
            return new EntityBreakingFX(par1, par2, par4, par6, Items.snowball);
        }
    }
}
