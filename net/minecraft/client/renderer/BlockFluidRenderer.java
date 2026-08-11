package net.minecraft.client.renderer;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.optifine.CustomColors;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

public class BlockFluidRenderer {
    private TextureAtlasSprite[] atlasSpritesLava = new TextureAtlasSprite[2];
    private TextureAtlasSprite[] atlasSpritesWater = new TextureAtlasSprite[2];

    public BlockFluidRenderer() {
        this.initAtlasSprites();
    }

    protected void initAtlasSprites() {
        TextureMap var1 = Minecraft.getMinecraft().getTextureMapBlocks();
        this.atlasSpritesLava[0] = var1.getAtlasSprite("minecraft:blocks/lava_still");
        this.atlasSpritesLava[1] = var1.getAtlasSprite("minecraft:blocks/lava_flow");
        this.atlasSpritesWater[0] = var1.getAtlasSprite("minecraft:blocks/water_still");
        this.atlasSpritesWater[1] = var1.getAtlasSprite("minecraft:blocks/water_flow");
    }

    public boolean renderFluid(IBlockAccess par0, IBlockState par1, BlockPos par2, WorldRenderer par3) {
        boolean var5;
        try {
            if (Config.isShaders()) {
                SVertexBuilder.pushEntity(par1, par2, par0, par3);
            }

            BlockLiquid var6 = (BlockLiquid)par1.getBlock();
            var6.setBlockBoundsBasedOnState(par0, par2);
            TextureAtlasSprite[] var7 = var6.getMaterial() == Material.lava
                ? this.atlasSpritesLava
                : this.atlasSpritesWater;
            RenderEnv var8 = par3.getRenderEnv(par1, par2);
            int var9 = CustomColors.getFluidColor(par0, par1, par2, var8);
            float var10 = (var9 >> 16 & 0xFF) / 255.0F;
            float var11 = (var9 >> 8 & 0xFF) / 255.0F;
            float var12 = (var9 & 0xFF) / 255.0F;
            boolean var13 = var6.shouldSideBeRendered(par0, par2.up(), EnumFacing.UP);
            boolean var14 = var6.shouldSideBeRendered(par0, par2.down(), EnumFacing.DOWN);
            boolean[] var15 = var8.getBorderFlags();
            var15[0] = var6.shouldSideBeRendered(par0, par2.north(), EnumFacing.NORTH);
            var15[1] = var6.shouldSideBeRendered(par0, par2.south(), EnumFacing.SOUTH);
            var15[2] = var6.shouldSideBeRendered(par0, par2.west(), EnumFacing.WEST);
            var15[3] = var6.shouldSideBeRendered(par0, par2.east(), EnumFacing.EAST);
            if (var13 || var14 || var15[0] || var15[1] || var15[2] || var15[3]) {
                var5 = false;
                float var16 = 0.5F;
                float var17 = 1.0F;
                float var18 = 0.8F;
                float var19 = 0.6F;
                Material var20 = var6.getMaterial();
                float var21 = this.getFluidHeight(par0, par2, var20);
                float var22 = this.getFluidHeight(par0, par2.south(), var20);
                float var23 = this.getFluidHeight(par0, par2.east().south(), var20);
                float var24 = this.getFluidHeight(par0, par2.east(), var20);
                double var25 = par2.getX();
                double var27 = par2.getY();
                double var29 = par2.getZ();
                float var31 = 0.001F;
                if (var13) {
                    var5 = true;
                    TextureAtlasSprite var32 = var7[0];
                    float var33 = (float)BlockLiquid.getFlowDirection(par0, par2, var20);
                    if (var33 > -999.0F) {
                        var32 = var7[1];
                    }

                    par3.setSprite(var32);
                    var21 -= var31;
                    var22 -= var31;
                    var23 -= var31;
                    var24 -= var31;
                    float var34;
                    float var35;
                    float var36;
                    float var37;
                    float var38;
                    float var39;
                    float var40;
                    float var41;
                    if (var33 < -999.0F) {
                        var34 = var32.getInterpolatedU(0.0);
                        var38 = var32.getInterpolatedV(0.0);
                        var35 = var34;
                        var39 = var32.getInterpolatedV(16.0);
                        var36 = var32.getInterpolatedU(16.0);
                        var40 = var39;
                        var37 = var36;
                        var41 = var38;
                    } else {
                        float var42 = MathHelper.sin(var33) * 0.25F;
                        float var43 = MathHelper.cos(var33) * 0.25F;
                        float var44 = 8.0F;
                        var34 = var32.getInterpolatedU(8.0F + (-var43 - var42) * 16.0F);
                        var38 = var32.getInterpolatedV(8.0F + (-var43 + var42) * 16.0F);
                        var35 = var32.getInterpolatedU(8.0F + (-var43 + var42) * 16.0F);
                        var39 = var32.getInterpolatedV(8.0F + (var43 + var42) * 16.0F);
                        var36 = var32.getInterpolatedU(8.0F + (var43 + var42) * 16.0F);
                        var40 = var32.getInterpolatedV(8.0F + (var43 - var42) * 16.0F);
                        var37 = var32.getInterpolatedU(8.0F + (var43 - var42) * 16.0F);
                        var41 = var32.getInterpolatedV(8.0F + (-var43 - var42) * 16.0F);
                    }

                    int var80 = var6.getMixedBrightnessForBlock(par0, par2);
                    int var81 = var80 >> 16 & 65535;
                    int var83 = var80 & 65535;
                    float var45 = var17 * var10;
                    float var46 = var17 * var11;
                    float var47 = var17 * var12;
                    par3.pos(var25 + 0.0, var27 + var21, var29 + 0.0)
                        .color(var45, var46, var47, 1.0F)
                        .tex(var34, var38)
                        .lightmap(var81, var83)
                        .endVertex();
                    par3.pos(var25 + 0.0, var27 + var22, var29 + 1.0)
                        .color(var45, var46, var47, 1.0F)
                        .tex(var35, var39)
                        .lightmap(var81, var83)
                        .endVertex();
                    par3.pos(var25 + 1.0, var27 + var23, var29 + 1.0)
                        .color(var45, var46, var47, 1.0F)
                        .tex(var36, var40)
                        .lightmap(var81, var83)
                        .endVertex();
                    par3.pos(var25 + 1.0, var27 + var24, var29 + 0.0)
                        .color(var45, var46, var47, 1.0F)
                        .tex(var37, var41)
                        .lightmap(var81, var83)
                        .endVertex();
                    if (var6.shouldRenderSides(par0, par2.up())) {
                        par3.pos(var25 + 0.0, var27 + var21, var29 + 0.0)
                            .color(var45, var46, var47, 1.0F)
                            .tex(var34, var38)
                            .lightmap(var81, var83)
                            .endVertex();
                        par3.pos(var25 + 1.0, var27 + var24, var29 + 0.0)
                            .color(var45, var46, var47, 1.0F)
                            .tex(var37, var41)
                            .lightmap(var81, var83)
                            .endVertex();
                        par3.pos(var25 + 1.0, var27 + var23, var29 + 1.0)
                            .color(var45, var46, var47, 1.0F)
                            .tex(var36, var40)
                            .lightmap(var81, var83)
                            .endVertex();
                        par3.pos(var25 + 0.0, var27 + var22, var29 + 1.0)
                            .color(var45, var46, var47, 1.0F)
                            .tex(var35, var39)
                            .lightmap(var81, var83)
                            .endVertex();
                    }
                }

                if (var14) {
                    par3.setSprite(var7[0]);
                    float var63 = var7[0].getMinU();
                    float var65 = var7[0].getMaxU();
                    float var67 = var7[0].getMinV();
                    float var69 = var7[0].getMaxV();
                    int var71 = var6.getMixedBrightnessForBlock(par0, par2.down());
                    int var73 = var71 >> 16 & 65535;
                    int var75 = var71 & 65535;
                    float var77 = FaceBakery.getFaceBrightness(EnumFacing.DOWN);
                    par3.pos(var25, var27, var29 + 1.0)
                        .color(var10 * var77, var11 * var77, var12 * var77, 1.0F)
                        .tex(var63, var69)
                        .lightmap(var73, var75)
                        .endVertex();
                    par3.pos(var25, var27, var29)
                        .color(var10 * var77, var11 * var77, var12 * var77, 1.0F)
                        .tex(var63, var67)
                        .lightmap(var73, var75)
                        .endVertex();
                    par3.pos(var25 + 1.0, var27, var29)
                        .color(var10 * var77, var11 * var77, var12 * var77, 1.0F)
                        .tex(var65, var67)
                        .lightmap(var73, var75)
                        .endVertex();
                    par3.pos(var25 + 1.0, var27, var29 + 1.0)
                        .color(var10 * var77, var11 * var77, var12 * var77, 1.0F)
                        .tex(var65, var69)
                        .lightmap(var73, var75)
                        .endVertex();
                    var5 = true;
                }

                for (int var64 = 0; var64 < 4; var64++) {
                    int var66 = 0;
                    int var68 = 0;
                    if (var64 == 0) {
                        var68--;
                    }

                    if (var64 == 1) {
                        var68++;
                    }

                    if (var64 == 2) {
                        var66--;
                    }

                    if (var64 == 3) {
                        var66++;
                    }

                    BlockPos var70 = par2.add(var66, 0, var68);
                    TextureAtlasSprite var72 = var7[1];
                    par3.setSprite(var72);
                    if (var15[var64]) {
                        float var74;
                        float var76;
                        double var78;
                        double var79;
                        double var82;
                        double var84;
                        if (var64 == 0) {
                            var74 = var21;
                            var76 = var24;
                            var78 = var25;
                            var82 = var25 + 1.0;
                            var79 = var29 + var31;
                            var84 = var29 + var31;
                        } else if (var64 == 1) {
                            var74 = var23;
                            var76 = var22;
                            var78 = var25 + 1.0;
                            var82 = var25;
                            var79 = var29 + 1.0 - var31;
                            var84 = var29 + 1.0 - var31;
                        } else if (var64 == 2) {
                            var74 = var22;
                            var76 = var21;
                            var78 = var25 + var31;
                            var82 = var25 + var31;
                            var79 = var29 + 1.0;
                            var84 = var29;
                        } else {
                            var74 = var24;
                            var76 = var23;
                            var78 = var25 + 1.0 - var31;
                            var82 = var25 + 1.0 - var31;
                            var79 = var29;
                            var84 = var29 + 1.0;
                        }

                        var5 = true;
                        float var85 = var72.getInterpolatedU(0.0);
                        float var48 = var72.getInterpolatedU(8.0);
                        float var49 = var72.getInterpolatedV((1.0F - var74) * 16.0F * 0.5F);
                        float var50 = var72.getInterpolatedV((1.0F - var76) * 16.0F * 0.5F);
                        float var51 = var72.getInterpolatedV(8.0);
                        int var52 = var6.getMixedBrightnessForBlock(par0, var70);
                        int var53 = var52 >> 16 & 65535;
                        int var54 = var52 & 65535;
                        float var55 = var64 < 2
                            ? FaceBakery.getFaceBrightness(EnumFacing.NORTH)
                            : FaceBakery.getFaceBrightness(EnumFacing.WEST);
                        float var56 = var17 * var55 * var10;
                        float var57 = var17 * var55 * var11;
                        float var58 = var17 * var55 * var12;
                        par3.pos(var78, var27 + var74, var79)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var85, var49)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var82, var27 + var76, var84)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var48, var50)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var82, var27 + 0.0, var84)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var48, var51)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var78, var27 + 0.0, var79)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var85, var51)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var78, var27 + 0.0, var79)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var85, var51)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var82, var27 + 0.0, var84)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var48, var51)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var82, var27 + var76, var84)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var48, var50)
                            .lightmap(var53, var54)
                            .endVertex();
                        par3.pos(var78, var27 + var74, var79)
                            .color(var56, var57, var58, 1.0F)
                            .tex(var85, var49)
                            .lightmap(var53, var54)
                            .endVertex();
                    }
                }

                par3.setSprite((TextureAtlasSprite)null);
                return var5;
            }

            var5 = false;
        } finally {
            if (Config.isShaders()) {
                SVertexBuilder.popEntity(par3);
            }
        }

        return var5;
    }

    private float getFluidHeight(IBlockAccess par0, BlockPos par1, Material par2) {
        int var4 = 0;
        float var5 = 0.0F;

        for (int var6 = 0; var6 < 4; var6++) {
            BlockPos var7 = par1.add(-(var6 & 1), 0, -(var6 >> 1 & 1));
            if (par0.getBlockState(var7.up()).getBlock().getMaterial() == par2) {
                return 1.0F;
            }

            IBlockState var8 = par0.getBlockState(var7);
            Material var9 = var8.getBlock().getMaterial();
            if (var9 != par2) {
                if (!var9.isSolid()) {
                    var5++;
                    var4++;
                }
            } else {
                int var10 = var8.getValue(BlockLiquid.LEVEL);
                if (var10 >= 8 || var10 == 0) {
                    var5 += BlockLiquid.getLiquidHeightPercent(var10) * 10.0F;
                    var4 += 10;
                }

                var5 += BlockLiquid.getLiquidHeightPercent(var10);
                var4++;
            }
        }

        return 1.0F - var5 / var4;
    }
}
