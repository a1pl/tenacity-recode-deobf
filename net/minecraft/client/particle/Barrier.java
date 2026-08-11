package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class Barrier extends EntityFX {
    protected Barrier(World par0, double par1, double par2, double par3, Item par4) {
        super(par0, par1, par3, par3, 0.0, 0.0, 0.0);
        this.setParticleIcon(Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(par4));
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F;
        this.motionX = this.motionY = this.motionZ = 0.0;
        this.particleGravity = 0.0F;
        this.particleMaxAge = 80;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = this.particleIcon.getMinU();
        float var10 = this.particleIcon.getMaxU();
        float var11 = this.particleIcon.getMinV();
        float var12 = this.particleIcon.getMaxV();
        float var13 = 0.5F;
        float var14 = (float)(this.prevPosX + (this.posX - this.prevPosX) * par2 - interpPosX);
        float var15 = (float)(this.prevPosY + (this.posY - this.prevPosY) * par2 - interpPosY);
        float var16 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * par2 - interpPosZ);
        int var17 = this.getBrightnessForRender(par2);
        int var18 = var17 >> 16 & 65535;
        int var19 = var17 & 65535;
        par0.pos(var14 - par3 * 0.5F - par6 * 0.5F, var15 - par4 * 0.5F, var16 - par5 * 0.5F - par7 * 0.5F)
            .tex(var10, var12)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 - par3 * 0.5F + par6 * 0.5F, var15 + par4 * 0.5F, var16 - par5 * 0.5F + par7 * 0.5F)
            .tex(var10, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * 0.5F + par6 * 0.5F, var15 + par4 * 0.5F, var16 + par5 * 0.5F + par7 * 0.5F)
            .tex(var9, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * 0.5F - par6 * 0.5F, var15 - par4 * 0.5F, var16 + par5 * 0.5F - par7 * 0.5F)
            .tex(var9, var12)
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
            return new Barrier(par1, par2, par4, par6, Item.getItemFromBlock(Blocks.barrier));
        }
    }
}
