package net.minecraft.client.renderer.entity;

import dev.tenacity.module.impl.mods.EntityCulling;
import dev.tenacity.module.impl.mods.ItemPhysics;
import dev.tenacity.Client;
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

    public RenderEntityItem(RenderManager par0, RenderItem par1) {
        super(par0);
        this.itemRenderer = par1;
        this.shadowSize = 0.15F;
        this.shadowOpaque = 0.75F;
    }

    private int func_177077_a(EntityItem par0, double par1, double par2, double par3, float par4, IBakedModel par5) {
        Minecraft var10 = Minecraft.getMinecraft();
        boolean var11 = Client.INSTANCE.isEnabled(ItemPhysics.class);
        ItemStack var12 = par0.getEntityItem();
        Item var13 = var12.getItem();
        if (var13 == null) {
            return 0;
        }

        boolean var14 = par5.isGui3d();
        int var15 = this.func_177078_a(var12);
        float var16 = 0.25F;
        float var17 = var11 ? -0.13F : MathHelper.sin((par0.getAge() + par4) / 10.0F + par0.hoverStart) * 0.1F + 0.1F;
        float var18 = par5.getItemCameraTransforms().getTransform(ItemCameraTransforms.TransformType.GROUND).scale.y;
        GlStateManager.translate((float)par1, (float)par3 + var17 + 0.25F * var18, (float)par5);
        if (var14 || this.renderManager.options != null) {
            float var19 = ((par0.getAge() + par4) / 20.0F + par0.hoverStart) * (180.0F / (float)Math.PI);
            if (var11) {
                if (par0.onGround) {
                    double var20 = (par0.posX + par0.motionX * var10.timer.renderPartialTicks) * 200.0
                        + (par0.posZ + par0.motionZ * var10.timer.renderPartialTicks) * 200.0;
                    GlStateManager.rotate((float)var20, 0.0F, 1.0F, 0.0F);
                    if (var13 instanceof ItemBlock && ((ItemBlock)var13).getBlock() instanceof BlockTrapDoor) {
                        GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
                    } else if (!(var13 instanceof ItemBlock)
                        || ((ItemBlock)var13).getBlock().isPassable(var10.theWorld, var10.thePlayer.getPosition())) {
                        GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                    }
                } else {
                    double var27 = (par0.posX + par0.motionX * var10.timer.renderPartialTicks) * 200.0;
                    double var22 = (par0.posY + par0.motionY * var10.timer.renderPartialTicks) * 200.0;
                    double var24 = (par0.posZ + par0.motionZ * var10.timer.renderPartialTicks) * 200.0;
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

    private int func_177078_a(ItemStack par0) {
        byte var2 = 1;
        if (par0.stackSize > 48) {
            var2 = 5;
        } else if (par0.stackSize > 32) {
            var2 = 4;
        } else if (par0.stackSize > 16) {
            var2 = 3;
        } else if (par0.stackSize > 1) {
            var2 = 2;
        }

        return var2;
    }

    public void doRender(EntityItem par0, double par1, double par2, double par3, float par4, float par5) {
        if (!EntityCulling.renderItem(par0)) {
            ItemStack var10 = par0.getEntityItem();
            this.field_177079_e.setSeed(187L);
            boolean var11 = false;
            if (this.bindEntityTexture(par0)) {
                this.renderManager.renderEngine.getTexture(this.getEntityTexture(par0)).setBlurMipmap(false, false);
                var11 = true;
            }

            GlStateManager.enableRescaleNormal();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.pushMatrix();
            IBakedModel var12 = this.itemRenderer.getItemModelMesher().getItemModel(var10);
            int var13 = this.func_177077_a(par0, par1, par3, (double)par5, par5, var12);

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
            this.bindEntityTexture(par0);
            if (var11) {
                this.renderManager.renderEngine.getTexture(this.getEntityTexture(par0)).restoreLastBlurMipmap();
            }

            super.doRender(par0, par1, par3, (double)par5, par4, par5);
        }
    }

    protected ResourceLocation getEntityTexture(EntityItem par0) {
        return TextureMap.locationBlocksTexture;
    }
}
