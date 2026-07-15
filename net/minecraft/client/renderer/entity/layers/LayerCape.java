package net.minecraft.client.renderer.entity.layers;

import a.modules.impl.render.C296;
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

   public LayerCape(RenderPlayer var1) {
      this.playerRenderer = var1;
   }

   public void doRenderLayer(AbstractClientPlayer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.hasPlayerInfo()
         && !var1.isInvisible()
         && var1.isWearing(EnumPlayerModelParts.CAPE)
         && !this.renderClientCape(var1, var4)
         && var1.getLocationCape() != null) {
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.playerRenderer.bindTexture(var1.getLocationCape());
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, 0.0F, 0.125F);
         double var9 = var1.prevChasingPosX + (var1.chasingPosX - var1.prevChasingPosX) * var4 - (var1.prevPosX + (var1.posX - var1.prevPosX) * var4);
         double var11 = var1.prevChasingPosY + (var1.chasingPosY - var1.prevChasingPosY) * var4 - (var1.prevPosY + (var1.posY - var1.prevPosY) * var4);
         double var13 = var1.prevChasingPosZ + (var1.chasingPosZ - var1.prevChasingPosZ) * var4 - (var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var4);
         float var15 = MathHelper.wrapAngleTo180_float(var1.prevRenderYawOffset);
         float var16 = var15 + (MathHelper.wrapAngleTo180_float(var1.renderYawOffset) - var15) * var4;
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

         float var24 = var1.prevCameraYaw + (var1.cameraYaw - var1.prevCameraYaw) * var4;
         var21 += MathHelper.sin((var1.prevDistanceWalkedModified + (var1.distanceWalkedModified - var1.prevDistanceWalkedModified) * var4) * 6.0F)
            * 32.0F
            * var24;
         if (var1.isSneaking()) {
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

   private boolean renderClientCape(AbstractClientPlayer var1, float var2) {
      Session var3 = Minecraft.getMinecraft().getSession();
      if (C296.hudCustomization.getSetting("Render Cape").isEnabled() && var3 != null && var1.getName().equals(var3.getUsername())) {
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.playerRenderer.bindTexture(this.cape);
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, 0.0F, 0.125F);
         double var4 = var1.prevChasingPosX + (var1.chasingPosX - var1.prevChasingPosX) * var2 - (var1.prevPosX + (var1.posX - var1.prevPosX) * var2);
         double var6 = var1.prevChasingPosY + (var1.chasingPosY - var1.prevChasingPosY) * var2 - (var1.prevPosY + (var1.posY - var1.prevPosY) * var2);
         double var8 = var1.prevChasingPosZ + (var1.chasingPosZ - var1.prevChasingPosZ) * var2 - (var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var2);
         float var10 = MathHelper.wrapAngleTo180_float(var1.prevRenderYawOffset);
         float var11 = var10 + (MathHelper.wrapAngleTo180_float(var1.renderYawOffset) - var10) * var2;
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

         float var19 = var1.prevCameraYaw + (var1.cameraYaw - var1.prevCameraYaw) * var2;
         var16 += MathHelper.sin((var1.prevDistanceWalkedModified + (var1.distanceWalkedModified - var1.prevDistanceWalkedModified) * var2) * 6.0F)
            * 32.0F
            * var19;
         if (var1.isSneaking()) {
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
