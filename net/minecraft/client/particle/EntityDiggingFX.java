package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityDiggingFX extends EntityFX {
    private IBlockState sourceState;
    private BlockPos sourcePos;

    protected EntityDiggingFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6, IBlockState par7
    ) {
        super(par0, par1, par3, par5, (double)par7, par5, par6);
        this.sourceState = par7;
        this.setParticleIcon(
            Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(par7)
        );
        this.particleGravity = par7.getBlock().blockParticleGravity;
        this.particleRed = this.particleGreen = this.particleBlue = 0.6F;
        this.particleScale /= 2.0F;
    }

    public EntityDiggingFX setBlockPos(BlockPos par0) {
        this.sourcePos = par0;
        if (this.sourceState.getBlock() == Blocks.grass) {
            return this;
        }

        int var2 = this.sourceState.getBlock().colorMultiplier(this.worldObj, par0);
        this.particleRed *= (var2 >> 16 & 0xFF) / 255.0F;
        this.particleGreen *= (var2 >> 8 & 0xFF) / 255.0F;
        this.particleBlue *= (var2 & 0xFF) / 255.0F;
        return this;
    }

    public EntityDiggingFX func_174845_l() {
        this.sourcePos = new BlockPos(this.posX, this.posY, this.posZ);
        Block var1 = this.sourceState.getBlock();
        if (var1 == Blocks.grass) {
            return this;
        }

        int var2 = var1.getRenderColor(this.sourceState);
        this.particleRed *= (var2 >> 16 & 0xFF) / 255.0F;
        this.particleGreen *= (var2 >> 8 & 0xFF) / 255.0F;
        this.particleBlue *= (var2 & 0xFF) / 255.0F;
        return this;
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

    @Override
    public int getBrightnessForRender(float par0) {
        int var2 = super.getBrightnessForRender(par0);
        int var3 = 0;
        if (this.worldObj.isBlockLoaded(this.sourcePos)) {
            var3 = this.worldObj.getCombinedLight(this.sourcePos, 0);
        }

        return var2 == 0 ? var3 : var2;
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
            return new EntityDiggingFX(par1, par2, par4, par6, (double)par8, par6, par7, Block.getStateById(par8[0]))
                .func_174845_l();
        }
    }
}
