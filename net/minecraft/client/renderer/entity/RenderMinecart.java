package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelMinecart;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;

public class RenderMinecart<T extends EntityMinecart> extends Render<T> {
    private static final ResourceLocation minecartTextures = new ResourceLocation("textures/entity/minecart.png");
    protected ModelBase modelMinecart = new ModelMinecart();

    public RenderMinecart(RenderManager par0) {
        super(par0);
        this.shadowSize = 0.5F;
    }

    public void doRender(T par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        this.bindEntityTexture((T)par0);
        long var10 = par0.getEntityId() * 493286711L;
        var10 = var10 * var10 * 4392167121L + var10 * 98761L;
        float var12 = (((float)(var10 >> 16 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
        float var13 = (((float)(var10 >> 20 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
        float var14 = (((float)(var10 >> 24 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
        GlStateManager.translate(var12, var13, var14);
        double var15 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par5;
        double var17 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par5;
        double var19 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par5;
        double var21 = 0.3F;
        Vec3 var23 = par0.func_70489_a(var15, var17, var19);
        float var24 = par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par5;
        if (var23 != null) {
            Vec3 var25 = par0.func_70495_a(var15, var17, var19, var21);
            Vec3 var26 = par0.func_70495_a(var15, var17, var19, -var21);
            if (var25 == null) {
                var25 = var23;
            }

            if (var26 == null) {
                var26 = var23;
            }

            par1 += var23.xCoord - var15;
            par3 += (var25.yCoord + var26.yCoord) / 2.0 - var17;
            par5 += var23.zCoord - var19;
            Vec3 var27 = var26.addVector(-var25.xCoord, -var25.yCoord, -var25.zCoord);
            if (var27.lengthVector() != 0.0) {
                var27 = var27.normalize();
                par4 = (float)(Math.atan2(var27.zCoord, var27.xCoord) * 180.0 / Math.PI);
                var24 = (float)(Math.atan(var27.yCoord) * 73.0);
            }
        }

        GlStateManager.translate((float)par1, (float)par3 + 0.375F, (float)par5);
        GlStateManager.rotate(180.0F - par4, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-var24, 0.0F, 0.0F, 1.0F);
        float var31 = par0.getRollingAmplitude() - par5;
        float var32 = par0.getDamage() - par5;
        if (var32 < 0.0F) {
            var32 = 0.0F;
        }

        if (var31 > 0.0F) {
            GlStateManager.rotate(
                MathHelper.sin(var31) * var31 * var32 / 10.0F * par0.getRollingDirection(), 1.0F, 0.0F, 0.0F
            );
        }

        int var34 = par0.getDisplayTileOffset();
        IBlockState var28 = par0.getDisplayTile();
        if (var28.getBlock().getRenderType() != -1) {
            GlStateManager.pushMatrix();
            this.bindTexture(TextureMap.locationBlocksTexture);
            float var29 = 0.75F;
            GlStateManager.scale(var29, var29, var29);
            GlStateManager.translate(-0.5F, (var34 - 8) / 16.0F, 0.5F);
            this.func_180560_a((T)par0, par5, var28);
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.bindEntityTexture((T)par0);
        }

        GlStateManager.scale(-1.0F, -1.0F, 1.0F);
        this.modelMinecart.render(par0, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
        GlStateManager.popMatrix();
        super.doRender((T)par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(T par0) {
        return minecartTextures;
    }

    protected void func_180560_a(T par0, float par1, IBlockState par2) {
        GlStateManager.pushMatrix();
        Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(par2, par0.getBrightness(par1));
        GlStateManager.popMatrix();
    }
}
