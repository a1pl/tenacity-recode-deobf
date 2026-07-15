package net.minecraft.client.renderer.entity.layers;

import a.modules.impl.render.C366;
import a.core.util.C428;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class LayerHeldItem implements LayerRenderer<EntityLivingBase> {
   private final RendererLivingEntity<?> livingEntityRenderer;

   public LayerHeldItem(RendererLivingEntity<?> var1) {
      this.livingEntityRenderer = var1;
   }

   @Override
   public void doRenderLayer(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ItemStack var9 = var1.getHeldItem();
      if (var9 != null) {
         GlStateManager.pushMatrix();
         if (var1 instanceof EntityPlayer && C366.enabled) {
            if (C366.model.is("Rabbit")) {
               GlStateManager.translate(-0.25, 0.35, -0.25);
               GlStateManager.scale(0.75F, 0.75F, 0.75F);
            } else {
               GlStateManager.translate(-0.25, 0.35, -0.25);
               GlStateManager.rotate(-10.0F, 0.0F, -1.0F, 0.0F);
               GlStateManager.rotate(40.0F, -1.0F, 0.0F, 0.0F);
               GlStateManager.scale(0.75F, 0.75F, 0.75F);
            }
         } else if (this.livingEntityRenderer.getMainModel().isChild) {
            float var10 = C428.fixedAlexArms ? 0.75F : 0.5F;
            GlStateManager.translate(0.0F, C428.fixedAlexArms ? 0.75F : 0.625F, 0.0F);
            if (!C428.fixedAlexArms) {
               GlStateManager.rotate(-20.0F, -1.0F, 0.0F, 0.0F);
            }

            GlStateManager.scale(var10, var10, var10);
         }

         ((ModelBiped)this.livingEntityRenderer.getMainModel()).postRenderArm(0.0625F);
         GlStateManager.translate(-0.0625F, 0.4375F, 0.0625F);
         if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).fishEntity != null) {
            var9 = new ItemStack(Items.fishing_rod, 0);
         }

         Item var12 = var9.getItem();
         Minecraft var11 = Minecraft.getMinecraft();
         if (var12 instanceof ItemBlock && Block.getBlockFromItem(var12).getRenderType() == 2) {
            GlStateManager.translate(0.0F, 0.1875F, -0.3125F);
            GlStateManager.rotate(20.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.scale(-0.375F, -0.375F, 0.375F);
         }

         if (var1.isSneaking()) {
            GlStateManager.translate(0.0F, 0.203125F, 0.0F);
         }

         var11.getItemRenderer().renderItem(var1, var9, ItemCameraTransforms.TransformType.THIRD_PERSON);
         GlStateManager.popMatrix();
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }
}
