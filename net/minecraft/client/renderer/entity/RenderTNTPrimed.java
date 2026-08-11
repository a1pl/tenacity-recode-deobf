package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderTNTPrimed extends Render<EntityTNTPrimed> {
    public RenderTNTPrimed(RenderManager par0) {
        super(par0);
        this.shadowSize = 0.5F;
    }

    public void doRender(EntityTNTPrimed par0, double par1, double par2, double par3, float par4, float par5) {
        BlockRendererDispatcher var10 = Minecraft.getMinecraft().getBlockRendererDispatcher();
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3 + 0.5F, (float)par5);
        if (par0.fuse - par5 + 1.0F < 10.0F) {
            float var11 = 1.0F - (par0.fuse - par5 + 1.0F) / 10.0F;
            var11 = MathHelper.clamp_float(var11, 0.0F, 1.0F);
            var11 *= var11;
            var11 *= var11;
            float var12 = 1.0F + var11 * 0.3F;
            GlStateManager.scale(var12, var12, var12);
        }

        float var16 = (1.0F - (par0.fuse - par5 + 1.0F) / 100.0F) * 0.8F;
        this.bindEntityTexture(par0);
        GlStateManager.translate(-0.5F, -0.5F, 0.5F);
        var10.renderBlockBrightness(Blocks.tnt.getDefaultState(), par0.getBrightness(par5));
        GlStateManager.translate(0.0F, 0.0F, 1.0F);
        if (par0.fuse / 5 % 2 == 0) {
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 772);
            GlStateManager.color(1.0F, 1.0F, 1.0F, var16);
            GlStateManager.doPolygonOffset(-3.0F, -3.0F);
            GlStateManager.enablePolygonOffset();
            var10.renderBlockBrightness(Blocks.tnt.getDefaultState(), 1.0F);
            GlStateManager.doPolygonOffset(0.0F, 0.0F);
            GlStateManager.disablePolygonOffset();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
        }

        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityTNTPrimed par0) {
        return TextureMap.locationBlocksTexture;
    }
}
