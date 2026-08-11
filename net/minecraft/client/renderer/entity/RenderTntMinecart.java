package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;

public class RenderTntMinecart extends RenderMinecart<EntityMinecartTNT> {
    public RenderTntMinecart(RenderManager par0) {
        super(par0);
    }

    protected void func_180560_a(EntityMinecartTNT par0, float par1, IBlockState par2) {
        int var4 = par0.getFuseTicks();
        if (var4 > -1 && var4 - par1 + 1.0F < 10.0F) {
            float var5 = 1.0F - (var4 - par1 + 1.0F) / 10.0F;
            var5 = MathHelper.clamp_float(var5, 0.0F, 1.0F);
            var5 *= var5;
            var5 *= var5;
            float var6 = 1.0F + var5 * 0.3F;
            GlStateManager.scale(var6, var6, var6);
        }

        super.func_180560_a(par0, par1, par2);
        if (var4 > -1 && var4 / 5 % 2 == 0) {
            BlockRendererDispatcher var10 = Minecraft.getMinecraft().getBlockRendererDispatcher();
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 772);
            GlStateManager.color(1.0F, 1.0F, 1.0F, (1.0F - (var4 - par1 + 1.0F) / 100.0F) * 0.8F);
            GlStateManager.pushMatrix();
            var10.renderBlockBrightness(Blocks.tnt.getDefaultState(), 1.0F);
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
        }
    }
}
