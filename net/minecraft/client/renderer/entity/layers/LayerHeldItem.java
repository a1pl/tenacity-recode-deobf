package net.minecraft.client.renderer.entity.layers;

import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.utils.misc.Fixes;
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

    public LayerHeldItem(RendererLivingEntity<?> par0) {
        this.livingEntityRenderer = par0;
    }

    @Override
    public void doRenderLayer(
        EntityLivingBase par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        ItemStack var9 = par0.getHeldItem();
        if (var9 != null) {
            GlStateManager.pushMatrix();
            if (par0 instanceof EntityPlayer && CustomModel.enabled) {
                if (CustomModel.model.is("Rabbit")) {
                    float var13 = 0.75F;
                    GlStateManager.translate(-0.25, 0.35, -0.25);
                    GlStateManager.scale(var13, var13, var13);
                } else {
                    float var14 = 0.75F;
                    GlStateManager.translate(-0.25, 0.35, -0.25);
                    GlStateManager.rotate(-10.0F, 0.0F, -1.0F, 0.0F);
                    GlStateManager.rotate(40.0F, -1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(var14, var14, var14);
                }
            } else if (this.livingEntityRenderer.getMainModel().isChild) {
                float var10 = Fixes.fixedAlexArms ? 0.75F : 0.5F;
                GlStateManager.translate(0.0F, Fixes.fixedAlexArms ? 0.75F : 0.625F, 0.0F);
                if (!Fixes.fixedAlexArms) {
                    GlStateManager.rotate(-20.0F, -1.0F, 0.0F, 0.0F);
                }

                GlStateManager.scale(var10, var10, var10);
            }

            ((ModelBiped)this.livingEntityRenderer.getMainModel()).postRenderArm(0.0625F);
            GlStateManager.translate(-0.0625F, 0.4375F, 0.0625F);
            if (par0 instanceof EntityPlayer && ((EntityPlayer)par0).fishEntity != null) {
                var9 = new ItemStack(Items.fishing_rod, 0);
            }

            Item var15 = var9.getItem();
            Minecraft var11 = Minecraft.getMinecraft();
            if (var15 instanceof ItemBlock && Block.getBlockFromItem(var15).getRenderType() == 2) {
                GlStateManager.translate(0.0F, 0.1875F, -0.3125F);
                GlStateManager.rotate(20.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
                float var12 = 0.375F;
                GlStateManager.scale(-var12, -var12, var12);
            }

            if (par0.isSneaking()) {
                GlStateManager.translate(0.0F, 0.203125F, 0.0F);
            }

            var11.getItemRenderer().renderItem(par0, var9, ItemCameraTransforms.TransformType.THIRD_PERSON);
            GlStateManager.popMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
