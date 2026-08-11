package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityLiving;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;

public abstract class RenderLiving<T extends EntityLiving> extends RendererLivingEntity<T> {
    public RenderLiving(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
    }

    protected boolean canRenderName(T par0) {
        return super.canRenderName((T)par0)
            && (
                par0.getAlwaysRenderNameTagForRender()
                    || par0.hasCustomName() && par0 == this.renderManager.pointedEntity
            );
    }

    public boolean shouldRender(T par0, ICamera par1, double par2, double par3, double par4) {
        if (super.shouldRender((T)par0, par1, par2, par4, par4)) {
            return true;
        } else if (par0.getLeashed() && par0.getLeashedToEntity() != null) {
            Entity var9 = par0.getLeashedToEntity();
            return par1.isBoundingBoxInFrustum(var9.getEntityBoundingBox());
        } else {
            return false;
        }
    }

    public void doRender(T par0, double par1, double par2, double par3, float par4, float par5) {
        super.doRender((T)par0, par1, par3, (double)par5, par4, par5);
        this.renderLeash((T)par0, par1, par3, (double)par5, par4, par5);
    }

    public void setLightmap(T par0, float par1) {
        int var3 = par0.getBrightnessForRender(par1);
        int var4 = var3 % 65536;
        int var5 = var3 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var4 / 1.0F, var5 / 1.0F);
    }

    private double interpolateValue(double par0, double par1, double par2) {
        return par0 + (par2 - par0) * par2;
    }

    protected void renderLeash(T par0, double par1, double par2, double par3, float par4, float par5) {
        if (!Config.isShaders() || !Shaders.isShadowPass) {
            Entity var10 = par0.getLeashedToEntity();
            if (var10 != null) {
                par3 -= (1.6 - par0.height) * 0.5;
                Tessellator var11 = Tessellator.getInstance();
                WorldRenderer var12 = var11.getWorldRenderer();
                double var13 = this.interpolateValue(var10.prevRotationYaw, var10.rotationYaw, par5 * 0.5F)
                    * (float) (Math.PI / 180.0);
                double var15 = this.interpolateValue(var10.prevRotationPitch, var10.rotationPitch, par5 * 0.5F)
                    * (float) (Math.PI / 180.0);
                double var17 = Math.cos(var13);
                double var19 = Math.sin(var13);
                double var21 = Math.sin(var15);
                if (var10 instanceof EntityHanging) {
                    var17 = 0.0;
                    var19 = 0.0;
                    var21 = -1.0;
                }

                double var23 = Math.cos(var15);
                double var25 = this.interpolateValue(var10.prevPosX, var10.posX, par5)
                    - var17 * 0.7
                    - var19 * 0.5 * var23;
                double var27 = this.interpolateValue(
                        var10.prevPosY + var10.getEyeHeight() * 0.7, var10.posY + var10.getEyeHeight() * 0.7, par5
                    )
                    - var21 * 0.5
                    - 0.25;
                double var29 = this.interpolateValue(var10.prevPosZ, var10.posZ, par5)
                    - var19 * 0.7
                    + var17 * 0.5 * var23;
                double var31 = this.interpolateValue(par0.prevRenderYawOffset, par0.renderYawOffset, par5)
                        * (float) (Math.PI / 180.0)
                    + (Math.PI / 2);
                var17 = Math.cos(var31) * par0.width * 0.4;
                var19 = Math.sin(var31) * par0.width * 0.4;
                double var33 = this.interpolateValue(par0.prevPosX, par0.posX, par5) + var17;
                double var35 = this.interpolateValue(par0.prevPosY, par0.posY, par5);
                double var37 = this.interpolateValue(par0.prevPosZ, par0.posZ, par5) + var19;
                par1 += var17;
                par5 += var19;
                double var39 = (float)(var25 - var33);
                double var41 = (float)(var27 - var35);
                double var43 = (float)(var29 - var37);
                GlStateManager.disableTexture2D();
                GlStateManager.disableLighting();
                GlStateManager.disableCull();
                if (Config.isShaders()) {
                    Shaders.beginLeash();
                }

                byte var45 = 24;
                double var46 = 0.025;
                var12.begin(5, DefaultVertexFormats.POSITION_COLOR);

                for (int var48 = 0; var48 <= 24; var48++) {
                    float var49 = 0.5F;
                    float var50 = 0.4F;
                    float var51 = 0.3F;
                    if (var48 % 2 == 0) {
                        var49 *= 0.7F;
                        var50 *= 0.7F;
                        var51 *= 0.7F;
                    }

                    float var52 = var48 / 24.0F;
                    var12.pos(
                            par1 + var39 * var52 + 0.0,
                            par3 + var41 * (var52 * var52 + var52) * 0.5 + ((24.0F - var48) / 18.0F + 0.125F),
                            par5 + var43 * var52
                        )
                        .color(var49, var50, var51, 1.0F)
                        .endVertex();
                    var12.pos(
                            par1 + var39 * var52 + 0.025,
                            par3 + var41 * (var52 * var52 + var52) * 0.5 + ((24.0F - var48) / 18.0F + 0.125F) + 0.025,
                            par5 + var43 * var52
                        )
                        .color(var49, var50, var51, 1.0F)
                        .endVertex();
                }

                var11.draw();
                var12.begin(5, DefaultVertexFormats.POSITION_COLOR);

                for (int var58 = 0; var58 <= 24; var58++) {
                    float var59 = 0.5F;
                    float var60 = 0.4F;
                    float var61 = 0.3F;
                    if (var58 % 2 == 0) {
                        var59 *= 0.7F;
                        var60 *= 0.7F;
                        var61 *= 0.7F;
                    }

                    float var62 = var58 / 24.0F;
                    var12.pos(
                            par1 + var39 * var62 + 0.0,
                            par3 + var41 * (var62 * var62 + var62) * 0.5 + ((24.0F - var58) / 18.0F + 0.125F) + 0.025,
                            par5 + var43 * var62
                        )
                        .color(var59, var60, var61, 1.0F)
                        .endVertex();
                    var12.pos(
                            par1 + var39 * var62 + 0.025,
                            par3 + var41 * (var62 * var62 + var62) * 0.5 + ((24.0F - var58) / 18.0F + 0.125F),
                            par5 + var43 * var62 + 0.025
                        )
                        .color(var59, var60, var61, 1.0F)
                        .endVertex();
                }

                var11.draw();
                if (Config.isShaders()) {
                    Shaders.endLeash();
                }

                GlStateManager.enableLighting();
                GlStateManager.enableTexture2D();
                GlStateManager.enableCull();
            }
        }
    }
}
