package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;

public class RenderFireball extends Render<EntityFireball> {
    private float scale;

    public RenderFireball(RenderManager par0, float par1) {
        super(par0);
        this.scale = par1;
    }

    public void doRender(EntityFireball par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        this.bindEntityTexture(par0);
        GlStateManager.translate((float)par1, (float)par3, (float)par5);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(this.scale, this.scale, this.scale);
        TextureAtlasSprite var10 = Minecraft.getMinecraft()
            .getRenderItem()
            .getItemModelMesher()
            .getParticleIcon(Items.fire_charge);
        Tessellator var11 = Tessellator.getInstance();
        WorldRenderer var12 = var11.getWorldRenderer();
        float var13 = var10.getMinU();
        float var14 = var10.getMaxU();
        float var15 = var10.getMinV();
        float var16 = var10.getMaxV();
        float var17 = 1.0F;
        float var18 = 0.5F;
        float var19 = 0.25F;
        GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
        var12.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        var12.pos(-0.5, -0.25, 0.0).tex(var13, var16).normal(0.0F, 1.0F, 0.0F).endVertex();
        var12.pos(0.5, -0.25, 0.0).tex(var14, var16).normal(0.0F, 1.0F, 0.0F).endVertex();
        var12.pos(0.5, 0.75, 0.0).tex(var14, var15).normal(0.0F, 1.0F, 0.0F).endVertex();
        var12.pos(-0.5, 0.75, 0.0).tex(var13, var15).normal(0.0F, 1.0F, 0.0F).endVertex();
        var11.draw();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityFireball par0) {
        return TextureMap.locationBlocksTexture;
    }
}
