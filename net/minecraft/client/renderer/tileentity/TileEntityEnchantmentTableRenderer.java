package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TileEntityEnchantmentTableRenderer extends TileEntitySpecialRenderer<TileEntityEnchantmentTable> {
    private static final ResourceLocation TEXTURE_BOOK = new ResourceLocation(
        "textures/entity/enchanting_table_book.png"
    );
    private ModelBook field_147541_c = new ModelBook();

    public void renderTileEntityAt(
        TileEntityEnchantmentTable par0, double par1, double par2, double par3, float par4, int par5
    ) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1 + 0.5F, (float)par3 + 0.75F, (float)par5 + 0.5F);
        float var10 = par0.tickCount + par4;
        GlStateManager.translate(0.0F, 0.1F + MathHelper.sin(var10 * 0.1F) * 0.01F, 0.0F);
        float var11 = par0.bookRotation - par0.bookRotationPrev;

        while (var11 >= (float) Math.PI) {
            var11 -= (float) (Math.PI * 2);
        }

        while (var11 < (float) -Math.PI) {
            var11 += (float) (Math.PI * 2);
        }

        float var12 = par0.bookRotationPrev + var11 * par4;
        GlStateManager.rotate(-var12 * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(80.0F, 0.0F, 0.0F, 1.0F);
        this.bindTexture(TEXTURE_BOOK);
        float var13 = par0.pageFlipPrev + (par0.pageFlip - par0.pageFlipPrev) * par4 + 0.25F;
        float var14 = par0.pageFlipPrev + (par0.pageFlip - par0.pageFlipPrev) * par4 + 0.75F;
        var13 = (var13 - MathHelper.truncateDoubleToInt(var13)) * 1.6F - 0.3F;
        var14 = (var14 - MathHelper.truncateDoubleToInt(var14)) * 1.6F - 0.3F;
        if (var13 < 0.0F) {
            var13 = 0.0F;
        }

        if (var14 < 0.0F) {
            var14 = 0.0F;
        }

        if (var13 > 1.0F) {
            var13 = 1.0F;
        }

        if (var14 > 1.0F) {
            var14 = 1.0F;
        }

        float var15 = par0.bookSpreadPrev + (par0.bookSpread - par0.bookSpreadPrev) * par4;
        GlStateManager.enableCull();
        this.field_147541_c.render((Entity)null, var10, var13, var14, var15, 0.0F, 0.0625F);
        GlStateManager.popMatrix();
    }
}
