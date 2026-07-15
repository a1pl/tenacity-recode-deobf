package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderArrow extends Render<EntityArrow> {
   private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");

   public RenderArrow(RenderManager var1) {
      super(var1);
   }

   public void doRender(EntityArrow var1, double var2, double var4, double var6, float var8, float var9) {
      this.bindEntityTexture(var1);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
      GlStateManager.rotate(var1.prevRotationYaw + (var1.rotationYaw - var1.prevRotationYaw) * var9 - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var9, 0.0F, 0.0F, 1.0F);
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      GlStateManager.enableRescaleNormal();
      float var22 = var1.arrowShake - var9;
      if (var22 > 0.0F) {
         float var23 = -MathHelper.sin(var22 * 3.0F) * var22;
         GlStateManager.rotate(var23, 0.0F, 0.0F, 1.0F);
      }

      GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(0.05625F, 0.05625F, 0.05625F);
      GlStateManager.translate(-4.0F, 0.0F, 0.0F);
      GL11.glNormal3f(0.05625F, 0.0F, 0.0F);
      var11.begin(7, DefaultVertexFormats.POSITION_TEX);
      var11.pos(-7.0, -2.0, -2.0).tex(0.0, 0.15625).endVertex();
      var11.pos(-7.0, -2.0, 2.0).tex(0.15625, 0.15625).endVertex();
      var11.pos(-7.0, 2.0, 2.0).tex(0.15625, 0.3125).endVertex();
      var11.pos(-7.0, 2.0, -2.0).tex(0.0, 0.3125).endVertex();
      var10.draw();
      GL11.glNormal3f(-0.05625F, 0.0F, 0.0F);
      var11.begin(7, DefaultVertexFormats.POSITION_TEX);
      var11.pos(-7.0, 2.0, -2.0).tex(0.0, 0.15625).endVertex();
      var11.pos(-7.0, 2.0, 2.0).tex(0.15625, 0.15625).endVertex();
      var11.pos(-7.0, -2.0, 2.0).tex(0.15625, 0.3125).endVertex();
      var11.pos(-7.0, -2.0, -2.0).tex(0.0, 0.3125).endVertex();
      var10.draw();

      for (int var24 = 0; var24 < 4; var24++) {
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glNormal3f(0.0F, 0.0F, 0.05625F);
         var11.begin(7, DefaultVertexFormats.POSITION_TEX);
         var11.pos(-8.0, -2.0, 0.0).tex(0.0, 0.0).endVertex();
         var11.pos(8.0, -2.0, 0.0).tex(0.5, 0.0).endVertex();
         var11.pos(8.0, 2.0, 0.0).tex(0.5, 0.15625).endVertex();
         var11.pos(-8.0, 2.0, 0.0).tex(0.0, 0.15625).endVertex();
         var10.draw();
      }

      GlStateManager.disableRescaleNormal();
      GlStateManager.popMatrix();
      super.doRender(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation getEntityTexture(EntityArrow var1) {
      return arrowTextures;
   }
}
