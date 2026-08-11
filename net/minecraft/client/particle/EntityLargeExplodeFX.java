package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityLargeExplodeFX extends EntityFX {
    private static final ResourceLocation EXPLOSION_TEXTURE = new ResourceLocation("textures/entity/explosion.png");
    private static final VertexFormat field_181549_az = new VertexFormat()
        .addElement(DefaultVertexFormats.POSITION_3F)
        .addElement(DefaultVertexFormats.TEX_2F)
        .addElement(DefaultVertexFormats.COLOR_4UB)
        .addElement(DefaultVertexFormats.TEX_2S)
        .addElement(DefaultVertexFormats.NORMAL_3B)
        .addElement(DefaultVertexFormats.PADDING_1B);
    private int field_70581_a;
    private int field_70584_aq;
    private TextureManager theRenderEngine;
    private float field_70582_as;

    protected EntityLargeExplodeFX(
        TextureManager par0, World par1, double par2, double par3, double par4, double par5, double par6, double par7
    ) {
        super(par1, par2, par4, par6, 0.0, 0.0, 0.0);
        this.theRenderEngine = par0;
        this.field_70584_aq = 6 + this.rand.nextInt(4);
        this.particleRed = this.particleGreen = this.particleBlue = this.rand.nextFloat() * 0.6F + 0.4F;
        this.field_70582_as = 1.0F - (float)par5 * 0.5F;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        int var9 = (int)((this.field_70581_a + par2) * 15.0F / this.field_70584_aq);
        if (var9 <= 15) {
            this.theRenderEngine.bindTexture(EXPLOSION_TEXTURE);
            float var10 = var9 % 4 / 4.0F;
            float var11 = var10 + 0.24975F;
            float var12 = var9 / 4 / 4.0F;
            float var13 = var12 + 0.24975F;
            float var14 = 2.0F * this.field_70582_as;
            float var15 = (float)(this.prevPosX + (this.posX - this.prevPosX) * par2 - interpPosX);
            float var16 = (float)(this.prevPosY + (this.posY - this.prevPosY) * par2 - interpPosY);
            float var17 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * par2 - interpPosZ);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableLighting();
            RenderHelper.disableStandardItemLighting();
            par0.begin(7, field_181549_az);
            par0.pos(var15 - par3 * var14 - par6 * var14, var16 - par4 * var14, var17 - par5 * var14 - par7 * var14)
                .tex(var11, var13)
                .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
                .lightmap(0, 240)
                .normal(0.0F, 1.0F, 0.0F)
                .endVertex();
            par0.pos(var15 - par3 * var14 + par6 * var14, var16 + par4 * var14, var17 - par5 * var14 + par7 * var14)
                .tex(var11, var12)
                .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
                .lightmap(0, 240)
                .normal(0.0F, 1.0F, 0.0F)
                .endVertex();
            par0.pos(var15 + par3 * var14 + par6 * var14, var16 + par4 * var14, var17 + par5 * var14 + par7 * var14)
                .tex(var10, var12)
                .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
                .lightmap(0, 240)
                .normal(0.0F, 1.0F, 0.0F)
                .endVertex();
            par0.pos(var15 + par3 * var14 - par6 * var14, var16 - par4 * var14, var17 + par5 * var14 - par7 * var14)
                .tex(var10, var13)
                .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
                .lightmap(0, 240)
                .normal(0.0F, 1.0F, 0.0F)
                .endVertex();
            Tessellator.getInstance().draw();
            GlStateManager.enableLighting();
        }
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return 61680;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.field_70581_a++;
        if (this.field_70581_a == this.field_70584_aq) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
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
            return new EntityLargeExplodeFX(
                Minecraft.getMinecraft().getTextureManager(), par1, par2, par4, par6, (double)par8, par6, par7
            );
        }
    }
}
