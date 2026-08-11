package net.minecraft.client.renderer.entity;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class RenderFallingBlock extends Render<EntityFallingBlock> {
    public RenderFallingBlock(RenderManager par0) {
        super(par0);
        this.shadowSize = 0.5F;
    }

    public void doRender(EntityFallingBlock par0, double par1, double par2, double par3, float par4, float par5) {
        if (par0.getBlock() != null) {
            this.bindTexture(TextureMap.locationBlocksTexture);
            IBlockState var10 = par0.getBlock();
            Block var11 = var10.getBlock();
            BlockPos var12 = new BlockPos(par0);
            World var13 = par0.getWorldObj();
            if (var10 != var13.getBlockState(var12) && var11.getRenderType() != -1 && var11.getRenderType() == 3) {
                GlStateManager.pushMatrix();
                GlStateManager.translate((float)par1, (float)par3, (float)par5);
                GlStateManager.disableLighting();
                Tessellator var14 = Tessellator.getInstance();
                WorldRenderer var15 = var14.getWorldRenderer();
                var15.begin(7, DefaultVertexFormats.BLOCK);
                int var16 = var12.getX();
                int var17 = var12.getY();
                int var18 = var12.getZ();
                var15.setTranslation(-var16 - 0.5F, -var17, -var18 - 0.5F);
                BlockRendererDispatcher var19 = Minecraft.getMinecraft().getBlockRendererDispatcher();
                IBakedModel var20 = var19.getModelFromBlockState(var10, var13, (BlockPos)null);
                var19.getBlockModelRenderer().renderModel(var13, var20, var10, var12, var15, false);
                var15.setTranslation(0.0, 0.0, 0.0);
                var14.draw();
                GlStateManager.enableLighting();
                GlStateManager.popMatrix();
                super.doRender(par0, par1, par3, (double)par5, par4, par5);
            }
        }
    }

    protected ResourceLocation getEntityTexture(EntityFallingBlock par0) {
        return TextureMap.locationBlocksTexture;
    }
}
