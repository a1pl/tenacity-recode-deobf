package net.minecraft.client.renderer.entity;

import a.modules.impl.render.C10;
import a.core.util.C348;
import a.modules.impl.render.C359;
import java.util.Random;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderEntityItem extends Render<EntityItem> {
   private final RenderItem itemRenderer;
   private final Random field_177079_e = new Random();

   public RenderEntityItem(RenderManager var1, RenderItem var2) {
      super(var1);
      this.itemRenderer = var2;
      this.shadowSize = 0.15F;
      this.shadowOpaque = 0.75F;
   }

   private int func_177077_a(EntityItem var1, double var2, double var4, double var6, float var8, IBakedModel var9) {
      Minecraft var10 = Minecraft.getMinecraft();
      boolean var11 = C359.INSTANCE.isEnabled(C348.class);
      ItemStack var12 = var1.getEntityItem();
      Item var13 = var12.getItem();
      if (var13 == null) {
         return 0;
      } else {
         boolean var14 = var9.isGui3d();
         int var15 = this.func_177078_a(var12);
         float var17 = var11 ? -0.13F : MathHelper.sin((var1.getAge() + var8) / 10.0F + var1.hoverStart) * 0.1F + 0.1F;
         float var18 = var9.getItemCameraTransforms().getTransform(ItemCameraTransforms.TransformType.GROUND).scale.y;
         GlStateManager.translate((float)var2, (float)var4 + var17 + 0.25F * var18, (float)var6);
         if (var14 || this.renderManager.options != null) {
            float var19 = ((var1.getAge() + var8) / 20.0F + var1.hoverStart) * (180.0F / (float)Math.PI);
            if (var11) {
               if (var1.onGround) {
                  double var20 = (var1.posX + var1.motionX * var10.timer.renderPartialTicks) * 200.0
                     + (var1.posZ + var1.motionZ * var10.timer.renderPartialTicks) * 200.0;
                  GlStateManager.rotate((float)var20, 0.0F, 1.0F, 0.0F);
                  if (var13 instanceof ItemBlock && ((ItemBlock)var13).getBlock() instanceof BlockTrapDoor) {
                     GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
                  } else if (!(var13 instanceof ItemBlock) || ((ItemBlock)var13).getBlock().isPassable(var10.theWorld, var10.thePlayer.getPosition())) {
                     GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                  }
               } else {
                  double var27 = (var1.posX + var1.motionX * var10.timer.renderPartialTicks) * 200.0;
                  double var22 = (var1.posY + var1.motionY * var10.timer.renderPartialTicks) * 200.0;
                  double var24 = (var1.posZ + var1.motionZ * var10.timer.renderPartialTicks) * 200.0;
                  GlStateManager.rotate((float)var27, 1.0F, 0.0F, 0.0F);
                  GlStateManager.rotate((float)var22, 0.0F, 1.0F, 0.0F);
                  GlStateManager.rotate((float)var24, 0.0F, 0.0F, 1.0F);
               }
            } else {
               GlStateManager.rotate(var19, 0.0F, 1.0F, 0.0F);
            }
         }

         if (!var14) {
            float var26 = -0.0F * (var15 - 1) * 0.5F;
            float var28 = -0.0F * (var15 - 1) * 0.5F;
            float var21 = -0.046875F * (var15 - 1) * 0.5F;
            GlStateManager.translate(var26, var28, var21);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         return var15;
      }
   }

   private int func_177078_a(ItemStack var1) {
      byte var2 = 1;
      if (var1.stackSize > 48) {
         var2 = 5;
      } else if (var1.stackSize > 32) {
         var2 = 4;
      } else if (var1.stackSize > 16) {
         var2 = 3;
      } else if (var1.stackSize > 1) {
         var2 = 2;
      }

      return var2;
   }

   public void doRender(EntityItem var1, double var2, double var4, double var6, float var8, float var9) {
      if (!C10.renderItem(var1)) {
         ItemStack var10 = var1.getEntityItem();
         this.field_177079_e.setSeed(187L);
         boolean var11 = false;
         if (this.bindEntityTexture(var1)) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(var1)).setBlurMipmap(false, false);
            var11 = true;
         }

         GlStateManager.enableRescaleNormal();
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.pushMatrix();
         IBakedModel var12 = this.itemRenderer.getItemModelMesher().getItemModel(var10);
         int var13 = this.func_177077_a(var1, var2, var4, var6, var9, var12);

         for (int var14 = 0; var14 < var13; var14++) {
            if (var12.isGui3d()) {
               GlStateManager.pushMatrix();
               if (var14 > 0) {
                  float var15 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var16 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var17 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  GlStateManager.translate(var15, var16, var17);
               }

               GlStateManager.scale(0.5F, 0.5F, 0.5F);
               var12.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
               this.itemRenderer.renderItem(var10, var12);
               GlStateManager.popMatrix();
            } else {
               GlStateManager.pushMatrix();
               var12.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
               this.itemRenderer.renderItem(var10, var12);
               GlStateManager.popMatrix();
               float var18 = var12.getItemCameraTransforms().ground.scale.x;
               float var19 = var12.getItemCameraTransforms().ground.scale.y;
               float var20 = var12.getItemCameraTransforms().ground.scale.z;
               GlStateManager.translate(0.0F * var18, 0.0F * var19, 0.046875F * var20);
            }
         }

         GlStateManager.popMatrix();
         GlStateManager.disableRescaleNormal();
         GlStateManager.disableBlend();
         this.bindEntityTexture(var1);
         if (var11) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(var1)).restoreLastBlurMipmap();
         }

         super.doRender(var1, var2, var4, var6, var8, var9);
      }
   }

   protected ResourceLocation getEntityTexture(EntityItem var1) {
      return TextureMap.locationBlocksTexture;
   }
}
