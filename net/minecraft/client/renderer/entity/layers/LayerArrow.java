package net.minecraft.client.renderer.entity.layers;

import java.util.Random;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;

public class LayerArrow implements LayerRenderer<EntityLivingBase> {
    private final RendererLivingEntity field_177168_a;

    public LayerArrow(RendererLivingEntity par0) {
        this.field_177168_a = par0;
    }

    @Override
    public void doRenderLayer(
        EntityLivingBase par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        int var9 = par0.getArrowCountInEntity();
        if (var9 > 0) {
            EntityArrow var10 = new EntityArrow(par0.worldObj, par0.posX, par0.posY, par0.posZ);
            Random var11 = new Random(par0.getEntityId());
            RenderHelper.disableStandardItemLighting();

            for (int var12 = 0; var12 < var9; var12++) {
                GlStateManager.pushMatrix();
                ModelRenderer var13 = this.field_177168_dev.tenacity.getMainModel().getRandomModelBox(var11);
                ModelBox var14 = var13.cubeList.get(var11.nextInt(var13.cubeList.size()));
                var13.postRender(0.0625F);
                float var15 = var11.nextFloat();
                float var16 = var11.nextFloat();
                float var17 = var11.nextFloat();
                float var18 = (var14.posX1 + (var14.posX2 - var14.posX1) * var15) / 16.0F;
                float var19 = (var14.posY1 + (var14.posY2 - var14.posY1) * var16) / 16.0F;
                float var20 = (var14.posZ1 + (var14.posZ2 - var14.posZ1) * var17) / 16.0F;
                GlStateManager.translate(var18, var19, var20);
                var15 = var15 * 2.0F - 1.0F;
                var16 = var16 * 2.0F - 1.0F;
                var17 = var17 * 2.0F - 1.0F;
                var15 *= -1.0F;
                var16 *= -1.0F;
                var17 *= -1.0F;
                float var21 = MathHelper.sqrt_float(var15 * var15 + var17 * var17);
                var10.prevRotationYaw = var10.rotationYaw = (float)(Math.atan2(var15, var17) * 180.0 / Math.PI);
                var10.prevRotationPitch = var10.rotationPitch = (float)(Math.atan2(var16, var21) * 180.0 / Math.PI);
                double var22 = 0.0;
                double var24 = 0.0;
                double var26 = 0.0;
                this.field_177168_dev.tenacity.getRenderManager().renderEntityWithPosYaw(var10, var22, var24, var26, 0.0F, par3);
                GlStateManager.popMatrix();
            }

            RenderHelper.enableStandardItemLighting();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
