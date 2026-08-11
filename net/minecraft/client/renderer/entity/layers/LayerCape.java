package net.minecraft.client.renderer.entity.layers;

import dev.tenacity.module.impl.display.HUDMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;

public class LayerCape implements LayerRenderer<AbstractClientPlayer> {
    private final RenderPlayer playerRenderer;
    private final ResourceLocation cape = new ResourceLocation("Tenacity/Capes/c1.png");

    public LayerCape(RenderPlayer par0) {
        this.playerRenderer = par0;
    }

    public void doRenderLayer(
        AbstractClientPlayer par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (par0.hasPlayerInfo()
            && !par0.isInvisible()
            && par0.isWearing(EnumPlayerModelParts.CAPE)
            && !this.renderClientCape(par0, par3)
            && par0.getLocationCape() != null) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.playerRenderer.bindTexture(par0.getLocationCape());
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, 0.0F, 0.125F);
            double var9 = par0.prevChasingPosX
                + (par0.chasingPosX - par0.prevChasingPosX) * par3
                - (par0.prevPosX + (par0.posX - par0.prevPosX) * par3);
            double var11 = par0.prevChasingPosY
                + (par0.chasingPosY - par0.prevChasingPosY) * par3
                - (par0.prevPosY + (par0.posY - par0.prevPosY) * par3);
            double var13 = par0.prevChasingPosZ
                + (par0.chasingPosZ - par0.prevChasingPosZ) * par3
                - (par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par3);
            float var15 = MathHelper.wrapAngleTo180_float(par0.prevRenderYawOffset);
            float var16 = var15 + (MathHelper.wrapAngleTo180_float(par0.renderYawOffset) - var15) * par3;
            double var17 = MathHelper.sin(var16 * (float) Math.PI / 180.0F);
            double var19 = -MathHelper.cos(var16 * (float) Math.PI / 180.0F);
            float var21 = (float)var11 * 10.0F;
            var21 = MathHelper.clamp_float(var21, -6.0F, 32.0F);
            float var22 = (float)(var9 * var17 + var13 * var19) * 100.0F;
            float var23 = (float)(var9 * var19 - var13 * var17) * 100.0F;
            if (var22 < 0.0F) {
                var22 = 0.0F;
            }

            if (var22 > 165.0F) {
                var22 = 165.0F;
            }

            if (var21 < -5.0F) {
                var21 = -5.0F;
            }

            float var24 = par0.prevCameraYaw + (par0.cameraYaw - par0.prevCameraYaw) * par3;
            var21 += MathHelper.sin(
                    (
                            par0.prevDistanceWalkedModified
                                + (par0.distanceWalkedModified - par0.prevDistanceWalkedModified) * par3
                        )
                        * 6.0F
                )
                * 32.0F
                * var24;
            if (par0.isSneaking()) {
                var21 += 25.0F;
                GlStateManager.translate(0.0F, 0.142F, -0.0178F);
            }

            GlStateManager.rotate(6.0F + var22 / 2.0F + var21, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(var23 / 2.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(-var23 / 2.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            this.playerRenderer.getMainModel().renderCape(0.0625F);
            GlStateManager.popMatrix();
        }
    }

    private boolean renderClientCape(AbstractClientPlayer par0, float par1) {
        Session var3 = Minecraft.getMinecraft().getSession();
        if (HUDMod.hudCustomization.getSetting("Render Cape").isEnabled()
            && var3 != null
            && par0.getName().equals(var3.getUsername())) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.playerRenderer.bindTexture(this.cape);
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, 0.0F, 0.125F);
            double var4 = par0.prevChasingPosX
                + (par0.chasingPosX - par0.prevChasingPosX) * par1
                - (par0.prevPosX + (par0.posX - par0.prevPosX) * par1);
            double var6 = par0.prevChasingPosY
                + (par0.chasingPosY - par0.prevChasingPosY) * par1
                - (par0.prevPosY + (par0.posY - par0.prevPosY) * par1);
            double var8 = par0.prevChasingPosZ
                + (par0.chasingPosZ - par0.prevChasingPosZ) * par1
                - (par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par1);
            float var10 = MathHelper.wrapAngleTo180_float(par0.prevRenderYawOffset);
            float var11 = var10 + (MathHelper.wrapAngleTo180_float(par0.renderYawOffset) - var10) * par1;
            double var12 = MathHelper.sin(var11 * (float) Math.PI / 180.0F);
            double var14 = -MathHelper.cos(var11 * (float) Math.PI / 180.0F);
            float var16 = (float)var6 * 10.0F;
            var16 = MathHelper.clamp_float(var16, -6.0F, 32.0F);
            float var17 = (float)(var4 * var12 + var8 * var14) * 100.0F;
            float var18 = (float)(var4 * var14 - var8 * var12) * 100.0F;
            if (var17 < 0.0F) {
                var17 = 0.0F;
            }

            if (var17 > 165.0F) {
                var17 = 165.0F;
            }

            if (var16 < -5.0F) {
                var16 = -5.0F;
            }

            float var19 = par0.prevCameraYaw + (par0.cameraYaw - par0.prevCameraYaw) * par1;
            var16 += MathHelper.sin(
                    (
                            par0.prevDistanceWalkedModified
                                + (par0.distanceWalkedModified - par0.prevDistanceWalkedModified) * par1
                        )
                        * 6.0F
                )
                * 32.0F
                * var19;
            if (par0.isSneaking()) {
                var16 += 25.0F;
                GlStateManager.translate(0.0F, 0.142F, -0.0178F);
            }

            GlStateManager.rotate(6.0F + var17 / 2.0F + var16, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(var18 / 2.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(-var18 / 2.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            this.playerRenderer.getMainModel().renderCape(0.0625F);
            GlStateManager.popMatrix();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
