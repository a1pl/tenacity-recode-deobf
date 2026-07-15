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

   public RenderFish(RenderManager var1) {
      super(var1);
   }

   public void doRender(EntityFishHook var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
      GlStateManager.enableRescaleNormal();
      GlStateManager.scale(0.5F, 0.5F, 0.5F);
      this.bindEntityTexture(var1);
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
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
      if (var1.angler != null) {
         float var21 = var1.angler.getSwingProgress(var9);
         float var22 = MathHelper.sin(MathHelper.sqrt_float(var21) * (float) Math.PI);
         Vec3 var23 = new Vec3(-0.36, 0.03, 0.35);
         var23 = var23.rotatePitch(
            -(var1.angler.prevRotationPitch + (var1.angler.rotationPitch - var1.angler.prevRotationPitch) * var9) * (float) Math.PI / 180.0F
         );
         var23 = var23.rotateYaw(-(var1.angler.prevRotationYaw + (var1.angler.rotationYaw - var1.angler.prevRotationYaw) * var9) * (float) Math.PI / 180.0F);
         var23 = var23.rotateYaw(var22 * 0.5F);
         var23 = var23.rotatePitch(-var22 * 0.7F);
         double var24 = var1.angler.prevPosX + (var1.angler.posX - var1.angler.prevPosX) * var9 + var23.xCoord;
         double var26 = var1.angler.prevPosY + (var1.angler.posY - var1.angler.prevPosY) * var9 + var23.yCoord;
         double var28 = var1.angler.prevPosZ + (var1.angler.posZ - var1.angler.prevPosZ) * var9 + var23.zCoord;
         double var30 = var1.angler.getEyeHeight();
         if (this.renderManager.options != null && this.renderManager.options.thirdPersonView > 0 || var1.angler != Minecraft.getMinecraft().thePlayer) {
            float var32 = (var1.angler.prevRenderYawOffset + (var1.angler.renderYawOffset - var1.angler.prevRenderYawOffset) * var9) * (float) Math.PI / 180.0F;
            double var33 = MathHelper.sin(var32);
            double var35 = MathHelper.cos(var32);
            var24 = var1.angler.prevPosX + (var1.angler.posX - var1.angler.prevPosX) * var9 - var35 * 0.35 - var33 * 0.8;
            var26 = var1.angler.prevPosY + var30 + (var1.angler.posY - var1.angler.prevPosY) * var9 - 0.45;
            var28 = var1.angler.prevPosZ + (var1.angler.posZ - var1.angler.prevPosZ) * var9 - var33 * 0.35 + var35 * 0.8;
            var30 = var1.angler.isSneaking() ? -0.1875 : 0.0;
         }

         double var51 = var1.prevPosX + (var1.posX - var1.prevPosX) * var9;
         double var34 = var1.prevPosY + (var1.posY - var1.prevPosY) * var9 + 0.25;
         double var36 = var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var9;
         double var38 = (float)(var24 - var51);
         double var40 = (float)(var26 - var34) + var30;
         double var42 = (float)(var28 - var36);
         GlStateManager.disableTexture2D();
         GlStateManager.disableLighting();
         var11.begin(3, DefaultVertexFormats.POSITION_COLOR);

         for (int var45 = 0; var45 <= 16; var45++) {
            float var46 = var45 / 16.0F;
            var11.pos(var2 + var38 * var46, var4 + var40 * (var46 * var46 + var46) * 0.5 + 0.25, var6 + var42 * var46).color(0, 0, 0, 255).endVertex();
         }

         var10.draw();
         GlStateManager.enableLighting();
         GlStateManager.enableTexture2D();
         super.doRender(var1, var2, var4, var6, var8, var9);
      }
   }

   protected ResourceLocation getEntityTexture(EntityFishHook var1) {
      return FISH_PARTICLES;
   }
}
