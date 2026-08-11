package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPistonExtension;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class TileEntityPistonRenderer extends TileEntitySpecialRenderer<TileEntityPiston> {
    private final BlockRendererDispatcher blockRenderer = Minecraft.getMinecraft().getBlockRendererDispatcher();

    public void renderTileEntityAt(TileEntityPiston par0, double par1, double par2, double par3, float par4, int par5) {
        BlockPos var10 = par0.getPos();
        IBlockState var11 = par0.getPistonState();
        Block var12 = var11.getBlock();
        if (var12.getMaterial() != Material.air && par0.getProgress(par4) < 1.0F) {
            Tessellator var13 = Tessellator.getInstance();
            WorldRenderer var14 = var13.getWorldRenderer();
            this.bindTexture(TextureMap.locationBlocksTexture);
            RenderHelper.disableStandardItemLighting();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.enableBlend();
            GlStateManager.disableCull();
            if (Minecraft.isAmbientOcclusionEnabled()) {
                GlStateManager.shadeModel(7425);
            } else {
                GlStateManager.shadeModel(7424);
            }

            var14.begin(7, DefaultVertexFormats.BLOCK);
            var14.setTranslation(
                (float)par1 - var10.getX() + par0.getOffsetX(par4),
                (float)par3 - var10.getY() + par0.getOffsetY(par4),
                (float)par5 - var10.getZ() + par0.getOffsetZ(par4)
            );
            World var15 = this.getWorld();
            if (var12 == Blocks.piston_head && par0.getProgress(par4) < 0.5F) {
                var11 = var11.withProperty(BlockPistonExtension.SHORT, true);
                this.blockRenderer
                    .getBlockModelRenderer()
                    .renderModel(
                        var15,
                        this.blockRenderer.getModelFromBlockState(var11, var15, var10),
                        var11,
                        var10,
                        var14,
                        true
                    );
            } else if (par0.shouldPistonHeadBeRendered() && !par0.isExtending()) {
                BlockPistonExtension.EnumPistonType var16 = var12 == Blocks.sticky_piston
                    ? BlockPistonExtension.EnumPistonType.STICKY
                    : BlockPistonExtension.EnumPistonType.DEFAULT;
                IBlockState var17 = Blocks.piston_head
                    .getDefaultState()
                    .withProperty(BlockPistonExtension.TYPE, var16)
                    .withProperty(BlockPistonExtension.FACING, var11.getValue(BlockPistonBase.FACING));
                var17 = var17.withProperty(BlockPistonExtension.SHORT, par0.getProgress(par4) >= 0.5F);
                this.blockRenderer
                    .getBlockModelRenderer()
                    .renderModel(
                        var15,
                        this.blockRenderer.getModelFromBlockState(var17, var15, var10),
                        var17,
                        var10,
                        var14,
                        true
                    );
                var14.setTranslation((float)par1 - var10.getX(), (float)par3 - var10.getY(), (float)par5 - var10.getZ());
                var11.withProperty(BlockPistonBase.EXTENDED, true);
                this.blockRenderer
                    .getBlockModelRenderer()
                    .renderModel(
                        var15,
                        this.blockRenderer.getModelFromBlockState(var11, var15, var10),
                        var11,
                        var10,
                        var14,
                        true
                    );
            } else {
                this.blockRenderer
                    .getBlockModelRenderer()
                    .renderModel(
                        var15,
                        this.blockRenderer.getModelFromBlockState(var11, var15, var10),
                        var11,
                        var10,
                        var14,
                        false
                    );
            }

            var14.setTranslation(0.0, 0.0, 0.0);
            var13.draw();
            RenderHelper.enableStandardItemLighting();
        }
    }
}
