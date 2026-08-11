package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;

public class RenderFish extends Render<EntityFishHook> {
    private static final ResourceLocation FISH_PARTICLES = new ResourceLocation("textures/particle/particles.png");

    public RenderFish(RenderManager par0) {
        super(par0);
    }

    public void doRender(EntityFishHook par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3, (float)par5);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(0.5F, 0.5F, 0.5F);
        this.bindEntityTexture(par0);
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        boolean var12 = true;
        byte var13 = 2;
        float var14 = 0.0625F;
        float var15 = 0.125F;
        float var16 = 0.125F;
        float var17 = 0.1875F;
        float var18 = 1.0F;
        float var19 = 0.5F;
        float var20 = 0.5F;
        GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
        var11.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        var11.pos(-0.5, -0.5, 0.0).tex(0.0625, 0.1875).normal(0.0F, 1.0F, 0.0F).endVertex();
        var11.pos(0.5, -0.5, 0.0).tex(0.125, 0.1875).normal(0.0F, 1.0F, 0.0F).endVertex();
        var11.pos(0.5, 0.5, 0.0).tex(0.125, 0.125).normal(0.0F, 1.0F, 0.0F).endVertex();
        var11.pos(-0.5, 0.5, 0.0).tex(0.0625, 0.125).normal(0.0F, 1.0F, 0.0F).endVertex();
        var10.draw();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        if (par0.angler != null) {
            float var21 = par0.angler.getSwingProgress(par5);
            float var22 = MathHelper.sin(MathHelper.sqrt_float(var21) * (float) Math.PI);
            Vec3 var23 = new Vec3(-0.36, 0.03, 0.35);
            var23 = var23.rotatePitch(
                -(par0.angler.prevRotationPitch + (par0.angler.rotationPitch - par0.angler.prevRotationPitch) * par5)
                    * (float) Math.PI
                    / 180.0F
            );
            var23 = var23.rotateYaw(
                -(par0.angler.prevRotationYaw + (par0.angler.rotationYaw - par0.angler.prevRotationYaw) * par5)
                    * (float) Math.PI
                    / 180.0F
            );
            var23 = var23.rotateYaw(var22 * 0.5F);
            var23 = var23.rotatePitch(-var22 * 0.7F);
            double var24 = par0.angler.prevPosX + (par0.angler.posX - par0.angler.prevPosX) * par5 + var23.xCoord;
            double var26 = par0.angler.prevPosY + (par0.angler.posY - par0.angler.prevPosY) * par5 + var23.yCoord;
            double var28 = par0.angler.prevPosZ + (par0.angler.posZ - par0.angler.prevPosZ) * par5 + var23.zCoord;
            double var30 = par0.angler.getEyeHeight();
            if (this.renderManager.options != null && this.renderManager.options.thirdPersonView > 0
                || par0.angler != Minecraft.getMinecraft().thePlayer) {
                float var32 = (
                        par0.angler.prevRenderYawOffset
                            + (par0.angler.renderYawOffset - par0.angler.prevRenderYawOffset) * par5
                    )
                    * (float) Math.PI
                    / 180.0F;
                double var33 = MathHelper.sin(var32);
                double var35 = MathHelper.cos(var32);
                double var37 = 0.35;
                double var39 = 0.8;
                var24 = par0.angler.prevPosX
                    + (par0.angler.posX - par0.angler.prevPosX) * par5
                    - var35 * 0.35
                    - var33 * 0.8;
                var26 = par0.angler.prevPosY + var30 + (par0.angler.posY - par0.angler.prevPosY) * par5 - 0.45;
                var28 = par0.angler.prevPosZ
                    + (par0.angler.posZ - par0.angler.prevPosZ) * par5
                    - var33 * 0.35
                    + var35 * 0.8;
                var30 = par0.angler.isSneaking() ? -0.1875 : 0.0;
            }

            double var51 = par0.prevPosX + (par0.posX - par0.prevPosX) * par5;
            double var34 = par0.prevPosY + (par0.posY - par0.prevPosY) * par5 + 0.25;
            double var36 = par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par5;
            double var38 = (float)(var24 - var51);
            double var40 = (float)(var26 - var34) + var30;
            double var42 = (float)(var28 - var36);
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            var11.begin(3, DefaultVertexFormats.POSITION_COLOR);
            byte var44 = 16;

            for (int var45 = 0; var45 <= 16; var45++) {
                float var46 = var45 / 16.0F;
                var11.pos(
                        par1 + var38 * var46, par3 + var40 * (var46 * var46 + var46) * 0.5 + 0.25, par5 + var42 * var46
                    )
                    .color(0, 0, 0, 255)
                    .endVertex();
            }

            var10.draw();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
            super.doRender(par0, par1, par3, (double)par5, par4, par5);
        }
    }

    protected ResourceLocation getEntityTexture(EntityFishHook par0) {
        return FISH_PARTICLES;
    }
}
