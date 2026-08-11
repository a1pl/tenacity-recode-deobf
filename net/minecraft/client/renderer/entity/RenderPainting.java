package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderPainting extends Render<EntityPainting> {
    private static final ResourceLocation KRISTOFFER_PAINTING_TEXTURE = new ResourceLocation(
        "textures/painting/paintings_kristoffer_zetterstrand.png"
    );

    public RenderPainting(RenderManager par0) {
        super(par0);
    }

    public void doRender(EntityPainting par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(par1, par3, (double)par5);
        GlStateManager.rotate(180.0F - par4, 0.0F, 1.0F, 0.0F);
        GlStateManager.enableRescaleNormal();
        this.bindEntityTexture(par0);
        EntityPainting.EnumArt var10 = par0.art;
        float var11 = 0.0625F;
        GlStateManager.scale(var11, var11, var11);
        this.renderPainting(par0, var10.sizeX, var10.sizeY, var10.offsetX, var10.offsetY);
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityPainting par0) {
        return KRISTOFFER_PAINTING_TEXTURE;
    }

    private void renderPainting(EntityPainting par0, int par1, int par2, int par3, int par4) {
        float var6 = -par1 / 2.0F;
        float var7 = -par2 / 2.0F;
        float var8 = 0.5F;
        float var9 = 0.75F;
        float var10 = 0.8125F;
        float var11 = 0.0F;
        float var12 = 0.0625F;
        float var13 = 0.75F;
        float var14 = 0.8125F;
        float var15 = 0.001953125F;
        float var16 = 0.001953125F;
        float var17 = 0.7519531F;
        float var18 = 0.7519531F;
        float var19 = 0.0F;
        float var20 = 0.0625F;

        for (int var21 = 0; var21 < par1 / 16; var21++) {
            for (int var22 = 0; var22 < par2 / 16; var22++) {
                float var23 = var6 + (var21 + 1) * 16;
                float var24 = var6 + var21 * 16;
                float var25 = var7 + (var22 + 1) * 16;
                float var26 = var7 + var22 * 16;
                this.setLightmap(par0, (var23 + var24) / 2.0F, (var25 + var26) / 2.0F);
                float var27 = (par3 + par1 - var21 * 16) / 256.0F;
                float var28 = (par3 + par1 - (var21 + 1) * 16) / 256.0F;
                float var29 = (par4 + par2 - var22 * 16) / 256.0F;
                float var30 = (par4 + par2 - (var22 + 1) * 16) / 256.0F;
                Tessellator var31 = Tessellator.getInstance();
                WorldRenderer var32 = var31.getWorldRenderer();
                var32.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
                var32.pos(var23, var26, -var8).tex(var28, var29).normal(0.0F, 0.0F, -1.0F).endVertex();
                var32.pos(var24, var26, -var8).tex(var27, var29).normal(0.0F, 0.0F, -1.0F).endVertex();
                var32.pos(var24, var25, -var8).tex(var27, var30).normal(0.0F, 0.0F, -1.0F).endVertex();
                var32.pos(var23, var25, -var8).tex(var28, var30).normal(0.0F, 0.0F, -1.0F).endVertex();
                var32.pos(var23, var25, var8).tex(var9, var11).normal(0.0F, 0.0F, 1.0F).endVertex();
                var32.pos(var24, var25, var8).tex(var10, var11).normal(0.0F, 0.0F, 1.0F).endVertex();
                var32.pos(var24, var26, var8).tex(var10, var12).normal(0.0F, 0.0F, 1.0F).endVertex();
                var32.pos(var23, var26, var8).tex(var9, var12).normal(0.0F, 0.0F, 1.0F).endVertex();
                var32.pos(var23, var25, -var8).tex(var13, var15).normal(0.0F, 1.0F, 0.0F).endVertex();
                var32.pos(var24, var25, -var8).tex(var14, var15).normal(0.0F, 1.0F, 0.0F).endVertex();
                var32.pos(var24, var25, var8).tex(var14, var16).normal(0.0F, 1.0F, 0.0F).endVertex();
                var32.pos(var23, var25, var8).tex(var13, var16).normal(0.0F, 1.0F, 0.0F).endVertex();
                var32.pos(var23, var26, var8).tex(var13, var15).normal(0.0F, -1.0F, 0.0F).endVertex();
                var32.pos(var24, var26, var8).tex(var14, var15).normal(0.0F, -1.0F, 0.0F).endVertex();
                var32.pos(var24, var26, -var8).tex(var14, var16).normal(0.0F, -1.0F, 0.0F).endVertex();
                var32.pos(var23, var26, -var8).tex(var13, var16).normal(0.0F, -1.0F, 0.0F).endVertex();
                var32.pos(var23, var25, var8).tex(var18, var19).normal(-1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var23, var26, var8).tex(var18, var20).normal(-1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var23, var26, -var8).tex(var17, var20).normal(-1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var23, var25, -var8).tex(var17, var19).normal(-1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var24, var25, -var8).tex(var18, var19).normal(1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var24, var26, -var8).tex(var18, var20).normal(1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var24, var26, var8).tex(var17, var20).normal(1.0F, 0.0F, 0.0F).endVertex();
                var32.pos(var24, var25, var8).tex(var17, var19).normal(1.0F, 0.0F, 0.0F).endVertex();
                var31.draw();
            }
        }
    }

    private void setLightmap(EntityPainting par0, float par1, float par2) {
        int var4 = MathHelper.floor_double(par0.posX);
        int var5 = MathHelper.floor_double(par0.posY + par2 / 16.0F);
        int var6 = MathHelper.floor_double(par0.posZ);
        EnumFacing var7 = par0.facingDirection;
        if (var7 == EnumFacing.NORTH) {
            var4 = MathHelper.floor_double(par0.posX + par1 / 16.0F);
        }

        if (var7 == EnumFacing.WEST) {
            var6 = MathHelper.floor_double(par0.posZ - par1 / 16.0F);
        }

        if (var7 == EnumFacing.SOUTH) {
            var4 = MathHelper.floor_double(par0.posX - par1 / 16.0F);
        }

        if (var7 == EnumFacing.EAST) {
            var6 = MathHelper.floor_double(par0.posZ + par1 / 16.0F);
        }

        int var8 = this.renderManager.worldObj.getCombinedLight(new BlockPos(var4, var5, var6), 0);
        int var9 = var8 % 65536;
        int var10 = var8 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var9, var10);
        GlStateManager.color(1.0F, 1.0F, 1.0F);
    }
}
