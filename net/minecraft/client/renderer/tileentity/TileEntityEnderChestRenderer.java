package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.ResourceLocation;

public class TileEntityEnderChestRenderer extends TileEntitySpecialRenderer<TileEntityEnderChest> {
    private static final ResourceLocation ENDER_CHEST_TEXTURE = new ResourceLocation("textures/entity/chest/ender.png");
    private ModelChest field_147521_c = new ModelChest();

    public void renderTileEntityAt(
        TileEntityEnderChest par0, double par1, double par2, double par3, float par4, int par5
    ) {
        int var10 = 0;
        if (par0.hasWorldObj()) {
            var10 = par0.getBlockMetadata();
        }

        if (par5 >= 0) {
            this.bindTexture(DESTROY_STAGES[par5]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0F, 4.0F, 1.0F);
            GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.matrixMode(5888);
        } else {
            this.bindTexture(ENDER_CHEST_TEXTURE);
        }

        GlStateManager.pushMatrix();
        GlStateManager.enableRescaleNormal();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.translate((float)par1, (float)par3 + 1.0F, (float)par5 + 1.0F);
        GlStateManager.scale(1.0F, -1.0F, -1.0F);
        GlStateManager.translate(0.5F, 0.5F, 0.5F);
        short var11 = 0;
        if (var10 == 2) {
            var11 = 180;
        }

        if (var10 == 3) {
            var11 = 0;
        }

        if (var10 == 4) {
            var11 = 90;
        }

        if (var10 == 5) {
            var11 = -90;
        }

        GlStateManager.rotate(var11, 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(-0.5F, -0.5F, -0.5F);
        float var12 = par0.prevLidAngle + (par0.lidAngle - par0.prevLidAngle) * par4;
        var12 = 1.0F - var12;
        var12 = 1.0F - var12 * var12 * var12;
        this.field_147521_c.chestLid.rotateAngleX = -(var12 * (float) Math.PI / 2.0F);
        this.field_147521_c.renderAll();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        if (par5 >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }
}
