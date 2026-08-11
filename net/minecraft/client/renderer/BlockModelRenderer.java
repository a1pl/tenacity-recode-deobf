package net.minecraft.client.renderer;

import dev.tenacity.module.impl.render.XRay;
import dev.tenacity.module.impl.movement.Flight;
import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.optifine.BetterSnow;
import net.optifine.CustomColors;
import net.optifine.model.BlockModelCustomizer;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import net.optifine.shaders.Shaders;

public class BlockModelRenderer {
    private static float aoLightValueOpaque = 0.2F;
    private static boolean separateAoLightValue = false;
    private static final EnumWorldBlockLayer[] OVERLAY_LAYERS = new EnumWorldBlockLayer[]{
        EnumWorldBlockLayer.CUTOUT, EnumWorldBlockLayer.CUTOUT_MIPPED, EnumWorldBlockLayer.TRANSLUCENT
    };

    public boolean renderModel(IBlockAccess par0, IBakedModel par1, IBlockState par2, BlockPos par3, WorldRenderer par4) {
        Block var6 = par2.getBlock();
        var6.setBlockBoundsBasedOnState(par0, par3);
        return this.renderModel(par0, par1, par2, par3, par4, true);
    }

    public boolean renderModel(
        IBlockAccess par0, IBakedModel par1, IBlockState par2, BlockPos par3, WorldRenderer par4, boolean par5
    ) {
        boolean var7 = Minecraft.isAmbientOcclusionEnabled()
            && par2.getBlock().getLightValue() == 0
            && par1.isAmbientOcclusion();

        try {
            if (Config.isShaders()) {
                SVertexBuilder.pushEntity(par2, par3, par0, par4);
            }

            RenderEnv var8 = par4.getRenderEnv(par2, par3);
            par1 = BlockModelCustomizer.getRenderModel(par1, par2, var8);
            Minecraft var13 = Minecraft.getMinecraft();
            if (Flight.hiddenBlocks.contains(par3)) {
                return false;
            }

            if (Flight.hiddenBlocks.contains(par3.add(0, 1, 0))) {
                var7 = false;
            }

            boolean var14;
            if (XRay.enabled) {
                if (XRay.isWhitelisted(par2.getBlock())
                    && (!XRay.bypass.isEnabled() || XRay.checkedOres.contains(par3))) {
                    par5 = false;
                }

                var14 = this.renderModelSmooth(par0, par1, par2, par3, par4, par5);
            } else {
                var14 = var7
                    ? this.renderModelSmooth(par0, par1, par2, par3, par4, par5)
                    : this.renderModelFlat(par0, par1, par2, par3, par4, par5);
            }

            if (Config.isShaders()) {
                SVertexBuilder.popEntity(par4);
            }

            return var14;
        } catch (Throwable var11) {
            CrashReport var9 = CrashReport.makeCrashReport(var11, "Tesselating block model");
            CrashReportCategory var10 = var9.makeCategory("Block model being tesselated");
            CrashReportCategory.addBlockInfo(var10, par3, par2);
            var10.addCrashSection("Using AO", var7);
            throw new ReportedException(var9);
        }
    }

    public boolean renderModelAmbientOcclusion(
        IBlockAccess par0, IBakedModel par1, Block par2, BlockPos par3, WorldRenderer par4, boolean par5
    ) {
        IBlockState var7 = par0.getBlockState(par3);
        return this.renderModelSmooth(par0, par1, var7, par3, par4, par5);
    }

    private boolean renderModelSmooth(
        IBlockAccess par0, IBakedModel par1, IBlockState par2, BlockPos par3, WorldRenderer par4, boolean par5
    ) {
        boolean var7 = false;
        Block var8 = par2.getBlock();
        RenderEnv var9 = par4.getRenderEnv(par2, par3);
        EnumWorldBlockLayer var10 = par4.getBlockLayer();

        for (EnumFacing var14 : EnumFacing.VALUES) {
            List var15 = par1.getFaceQuads(var14);
            if (!var15.isEmpty()) {
                BlockPos var16 = par3.offset(var14);
                if (!par5 || var8.shouldSideBeRendered(par0, var16, var14)) {
                    var15 = BlockModelCustomizer.getRenderQuads(var15, par0, par2, par3, var14, var10, 0L, var9);
                    this.renderQuadsSmooth(par0, par2, par3, par4, var15, var9);
                    var7 = true;
                }
            }
        }

        List var17 = par1.getGeneralQuads();
        if (var17.size() > 0) {
            var17 = BlockModelCustomizer.getRenderQuads(var17, par0, par2, par3, (EnumFacing)null, var10, 0L, var9);
            this.renderQuadsSmooth(par0, par2, par3, par4, var17, var9);
            var7 = true;
        }

        return var7;
    }

    public boolean renderModelStandard(
        IBlockAccess par0, IBakedModel par1, Block par2, BlockPos par3, WorldRenderer par4, boolean par5
    ) {
        IBlockState var7 = par0.getBlockState(par3);
        return this.renderModelFlat(par0, par1, var7, par3, par4, par5);
    }

    public boolean renderModelFlat(
        IBlockAccess par0, IBakedModel par1, IBlockState par2, BlockPos par3, WorldRenderer par4, boolean par5
    ) {
        boolean var7 = false;
        Block var8 = par2.getBlock();
        RenderEnv var9 = par4.getRenderEnv(par2, par3);
        EnumWorldBlockLayer var10 = par4.getBlockLayer();

        for (EnumFacing var14 : EnumFacing.VALUES) {
            List var15 = par1.getFaceQuads(var14);
            if (!var15.isEmpty()) {
                BlockPos var16 = par3.offset(var14);
                if (!par5 || var8.shouldSideBeRendered(par0, var16, var14)) {
                    int var17 = var8.getMixedBrightnessForBlock(par0, var16);
                    var15 = BlockModelCustomizer.getRenderQuads(var15, par0, par2, par3, var14, var10, 0L, var9);
                    this.renderQuadsFlat(par0, par2, par3, var14, var17, false, par4, var15, var9);
                    var7 = true;
                }
            }
        }

        List var18 = par1.getGeneralQuads();
        if (var18.size() > 0) {
            var18 = BlockModelCustomizer.getRenderQuads(var18, par0, par2, par3, (EnumFacing)null, var10, 0L, var9);
            this.renderQuadsFlat(par0, par2, par3, (EnumFacing)null, -1, true, par4, var18, var9);
            var7 = true;
        }

        return var7;
    }

    private void renderQuadsSmooth(
        IBlockAccess par0, IBlockState par1, BlockPos par2, WorldRenderer par3, List<BakedQuad> par4, RenderEnv par5
    ) {
        Block var7 = par1.getBlock();
        float[] var8 = par5.getQuadBounds();
        BitSet var9 = par5.getBoundsFlags();
        BlockModelRenderer.AmbientOcclusionFace var10 = par5.getAoFace();
        double var11 = par2.getX();
        double var13 = par2.getY();
        double var15 = par2.getZ();
        Block.EnumOffsetType var17 = var7.getOffsetType();
        if (var17 != Block.EnumOffsetType.NONE) {
            long var18 = MathHelper.getPositionRandom(par2);
            var11 += ((float)(var18 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
            var15 += ((float)(var18 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
            if (var17 == Block.EnumOffsetType.XYZ) {
                var13 += ((float)(var18 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
            }
        }

        for (BakedQuad var19 : par4) {
            this.fillQuadBounds(var7, var19.getVertexData(), var19.getFace(), var8, var9);
            var10.updateVertexBrightness(par0, var7, par2, var19.getFace(), var8, var9);
            if (var19.getSprite().isEmissive) {
                var10.setMaxBlockLight();
            }

            if (par3.isMultiTexture()) {
                par3.addVertexData(var19.getVertexDataSingle());
            } else {
                par3.addVertexData(var19.getVertexData());
            }

            par3.putSprite(var19.getSprite());
            par3.putBrightness4(
                var10.vertexBrightness[0],
                var10.vertexBrightness[1],
                var10.vertexBrightness[2],
                var10.vertexBrightness[3]
            );
            int var20 = CustomColors.getColorMultiplier(var19, par1, par0, par2, par5);
            if (!var19.hasTintIndex() && var20 == -1) {
                if (separateAoLightValue) {
                    par3.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[0], 4);
                    par3.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[1], 3);
                    par3.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[2], 2);
                    par3.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[3], 1);
                } else {
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[0],
                        var10.vertexColorMultiplier[0],
                        var10.vertexColorMultiplier[0],
                        4
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[1],
                        var10.vertexColorMultiplier[1],
                        var10.vertexColorMultiplier[1],
                        3
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[2],
                        var10.vertexColorMultiplier[2],
                        var10.vertexColorMultiplier[2],
                        2
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[3],
                        var10.vertexColorMultiplier[3],
                        var10.vertexColorMultiplier[3],
                        1
                    );
                }
            } else {
                int var21;
                if (var20 != -1) {
                    var21 = var20;
                } else {
                    var21 = var7.colorMultiplier(par0, par2, var19.getTintIndex());
                }

                if (EntityRenderer.anaglyphEnable) {
                    var21 = TextureUtil.anaglyphColor(var21);
                }

                float var22 = (var21 >> 16 & 0xFF) / 255.0F;
                float var23 = (var21 >> 8 & 0xFF) / 255.0F;
                float var24 = (var21 & 0xFF) / 255.0F;
                if (separateAoLightValue) {
                    par3.putColorMultiplierRgba(var22, var23, var24, var10.vertexColorMultiplier[0], 4);
                    par3.putColorMultiplierRgba(var22, var23, var24, var10.vertexColorMultiplier[1], 3);
                    par3.putColorMultiplierRgba(var22, var23, var24, var10.vertexColorMultiplier[2], 2);
                    par3.putColorMultiplierRgba(var22, var23, var24, var10.vertexColorMultiplier[3], 1);
                } else {
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[0] * var22,
                        var10.vertexColorMultiplier[0] * var23,
                        var10.vertexColorMultiplier[0] * var24,
                        4
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[1] * var22,
                        var10.vertexColorMultiplier[1] * var23,
                        var10.vertexColorMultiplier[1] * var24,
                        3
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[2] * var22,
                        var10.vertexColorMultiplier[2] * var23,
                        var10.vertexColorMultiplier[2] * var24,
                        2
                    );
                    par3.putColorMultiplier(
                        var10.vertexColorMultiplier[3] * var22,
                        var10.vertexColorMultiplier[3] * var23,
                        var10.vertexColorMultiplier[3] * var24,
                        1
                    );
                }
            }

            par3.putPosition(var11, var13, var15);
        }
    }

    private void fillQuadBounds(Block par0, int[] par1, EnumFacing par2, float[] par3, BitSet par4) {
        float var6 = 32.0F;
        float var7 = 32.0F;
        float var8 = 32.0F;
        float var9 = -32.0F;
        float var10 = -32.0F;
        float var11 = -32.0F;
        int var12 = par1.length / 4;

        for (int var13 = 0; var13 < 4; var13++) {
            float var14 = Float.intBitsToFloat(par1[var13 * var12]);
            float var15 = Float.intBitsToFloat(par1[var13 * var12 + 1]);
            float var16 = Float.intBitsToFloat(par1[var13 * var12 + 2]);
            var6 = Math.min(var6, var14);
            var7 = Math.min(var7, var15);
            var8 = Math.min(var8, var16);
            var9 = Math.max(var9, var14);
            var10 = Math.max(var10, var15);
            var11 = Math.max(var11, var16);
        }

        if (par3 != null) {
            par3[EnumFacing.WEST.getIndex()] = var6;
            par3[EnumFacing.EAST.getIndex()] = var9;
            par3[EnumFacing.DOWN.getIndex()] = var7;
            par3[EnumFacing.UP.getIndex()] = var10;
            par3[EnumFacing.NORTH.getIndex()] = var8;
            par3[EnumFacing.SOUTH.getIndex()] = var11;
            int var17 = EnumFacing.VALUES.length;
            par3[EnumFacing.WEST.getIndex() + var17] = 1.0F - var6;
            par3[EnumFacing.EAST.getIndex() + var17] = 1.0F - var9;
            par3[EnumFacing.DOWN.getIndex() + var17] = 1.0F - var7;
            par3[EnumFacing.UP.getIndex() + var17] = 1.0F - var10;
            par3[EnumFacing.NORTH.getIndex() + var17] = 1.0F - var8;
            par3[EnumFacing.SOUTH.getIndex() + var17] = 1.0F - var11;
        }

        float var18 = 1.0E-4F;
        float var19 = 0.9999F;
        switch (par2) {
            case DOWN:
                par4.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
                par4.set(0, (var7 < 1.0E-4F || par0.isFullCube()) && var7 == var10);
                break;
            case UP:
                par4.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
                par4.set(0, (var10 > 0.9999F || par0.isFullCube()) && var7 == var10);
                break;
            case NORTH:
                par4.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
                par4.set(0, (var8 < 1.0E-4F || par0.isFullCube()) && var8 == var11);
                break;
            case SOUTH:
                par4.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
                par4.set(0, (var11 > 0.9999F || par0.isFullCube()) && var8 == var11);
                break;
            case WEST:
                par4.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
                par4.set(0, (var6 < 1.0E-4F || par0.isFullCube()) && var6 == var9);
                break;
            case EAST:
                par4.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
                par4.set(0, (var9 > 0.9999F || par0.isFullCube()) && var6 == var9);
        }
    }

    private void renderQuadsFlat(
        IBlockAccess par0,
        IBlockState par1,
        BlockPos par2,
        EnumFacing par3,
        int par4,
        boolean par5,
        WorldRenderer par6,
        List<BakedQuad> par7,
        RenderEnv par8
    ) {
        Block var10 = par1.getBlock();
        BitSet var11 = par8.getBoundsFlags();
        double var12 = par2.getX();
        double var14 = par2.getY();
        double var16 = par2.getZ();
        Block.EnumOffsetType var18 = var10.getOffsetType();
        if (var18 != Block.EnumOffsetType.NONE) {
            int var19 = par2.getX();
            int var20 = par2.getZ();
            long var21 = var19 * 3129871 ^ var20 * 116129781L;
            var21 = var21 * var21 * 42317861L + var21 * 11L;
            var12 += ((float)(var21 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
            var16 += ((float)(var21 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
            if (var18 == Block.EnumOffsetType.XYZ) {
                var14 += ((float)(var21 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
            }
        }

        for (BakedQuad var27 : par7) {
            if (par5) {
                this.fillQuadBounds(var10, var27.getVertexData(), var27.getFace(), (float[])null, var11);
                par4 = var11.get(0)
                    ? var10.getMixedBrightnessForBlock(par0, par2.offset(var27.getFace()))
                    : var10.getMixedBrightnessForBlock(par0, par2);
            }

            if (var27.getSprite().isEmissive) {
                par4 |= 240;
            }

            if (par6.isMultiTexture()) {
                par6.addVertexData(var27.getVertexDataSingle());
            } else {
                par6.addVertexData(var27.getVertexData());
            }

            par6.putSprite(var27.getSprite());
            if (Flight.hiddenBlocks.contains(par2.add(-0.5, 0.5, 0.5))) {
                par4 = 1;
            }

            par6.putBrightness4(par4, par4, par4, par4);
            int var29 = CustomColors.getColorMultiplier(var27, par1, par0, par2, par8);
            if (var27.hasTintIndex() || var29 != -1) {
                int var22;
                if (var29 != -1) {
                    var22 = var29;
                } else {
                    var22 = var10.colorMultiplier(par0, par2, var27.getTintIndex());
                }

                if (EntityRenderer.anaglyphEnable) {
                    var22 = TextureUtil.anaglyphColor(var22);
                }

                float var23 = (var22 >> 16 & 0xFF) / 255.0F;
                float var24 = (var22 >> 8 & 0xFF) / 255.0F;
                float var25 = (var22 & 0xFF) / 255.0F;
                par6.putColorMultiplier(var23, var24, var25, 4);
                par6.putColorMultiplier(var23, var24, var25, 3);
                par6.putColorMultiplier(var23, var24, var25, 2);
                par6.putColorMultiplier(var23, var24, var25, 1);
            }

            par6.putPosition(var12, var14, var16);
        }
    }

    public void renderModelBrightnessColor(IBakedModel par0, float par1, float par2, float par3, float par4) {
        for (EnumFacing var9 : EnumFacing.VALUES) {
            this.renderModelBrightnessColorQuads(par1, par2, par3, par4, par0.getFaceQuads(var9));
        }

        this.renderModelBrightnessColorQuads(par1, par2, par3, par4, par0.getGeneralQuads());
    }

    public void renderModelBrightness(IBakedModel par0, IBlockState par1, float par2, boolean par3) {
        Block var5 = par1.getBlock();
        var5.setBlockBoundsForItemRender();
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        int var6 = var5.getRenderColor(var5.getStateForEntityRender(par1));
        if (EntityRenderer.anaglyphEnable) {
            var6 = TextureUtil.anaglyphColor(var6);
        }

        float var7 = (var6 >> 16 & 0xFF) / 255.0F;
        float var8 = (var6 >> 8 & 0xFF) / 255.0F;
        float var9 = (var6 & 0xFF) / 255.0F;
        if (!par3) {
            GlStateManager.color(par2, par2, par2, 1.0F);
        }

        this.renderModelBrightnessColor(par0, par2, var7, var8, var9);
    }

    private void renderModelBrightnessColorQuads(float par0, float par1, float par2, float par3, List<BakedQuad> par4) {
        Tessellator var6 = Tessellator.getInstance();
        WorldRenderer var7 = var6.getWorldRenderer();

        for (BakedQuad var9 : par4) {
            var7.begin(7, DefaultVertexFormats.ITEM);
            var7.addVertexData(var9.getVertexData());
            var7.putSprite(var9.getSprite());
            if (var9.hasTintIndex()) {
                var7.putColorRGB_F4(par1 * par0, par2 * par0, par3 * par0);
            } else {
                var7.putColorRGB_F4(par0, par0, par0);
            }

            Vec3i var10 = var9.getFace().getDirectionVec();
            var7.putNormal(var10.getX(), var10.getY(), var10.getZ());
            var6.draw();
        }
    }

    public static float fixAoLightValue(float par0) {
        return par0 == 0.2F ? aoLightValueOpaque : par0;
    }

    public static void updateAoLightValue() {
        aoLightValueOpaque = 1.0F - Config.getAmbientOcclusionLevel() * 0.8F;
        separateAoLightValue = Config.isShaders() && Shaders.isSeparateAo();
    }

    private void renderOverlayModels(
        IBlockAccess par0,
        IBakedModel par1,
        IBlockState par2,
        BlockPos par3,
        WorldRenderer par4,
        boolean par5,
        long par6,
        RenderEnv par7,
        boolean par8
    ) {
        if (par8.isOverlaysRendered()) {
            for (int var11 = 0; var11 < OVERLAY_LAYERS.length; var11++) {
                EnumWorldBlockLayer var12 = OVERLAY_LAYERS[var11];
                ListQuadsOverlay var13 = par8.getListQuadsOverlay(var12);
                if (var13.size() > 0) {
                    RegionRenderCacheBuilder var14 = par8.getRegionRenderCacheBuilder();
                    if (var14 != null) {
                        WorldRenderer var15 = var14.getWorldRendererByLayer(var12);
                        if (!var15.isDrawing()) {
                            var15.begin(7, DefaultVertexFormats.BLOCK);
                            var15.setTranslation(par4.getXOffset(), par4.getYOffset(), par4.getZOffset());
                        }

                        for (int var16 = 0; var16 < var13.size(); var16++) {
                            BakedQuad var17 = var13.getQuad(var16);
                            List var18 = var13.getListQuadsSingle(var17);
                            IBlockState var19 = var13.getBlockState(var16);
                            if (var17.getQuadEmissive() != null) {
                                var13.addQuad(var17.getQuadEmissive(), var19);
                            }

                            par8.reset(var19, par3);
                            if (par8) {
                                this.renderQuadsSmooth(par0, var19, par3, var15, var18, par8);
                            } else {
                                int var20 = var19.getBlock()
                                    .getMixedBrightnessForBlock(par0, par3.offset(var17.getFace()));
                                this.renderQuadsFlat(
                                    par0, var19, par3, var17.getFace(), var20, false, var15, var18, par8
                                );
                            }
                        }
                    }

                    var13.clear();
                }
            }
        }

        if (Config.isBetterSnow() && !par8.isBreakingAnimation() && BetterSnow.shouldRender(par0, par2, par3)) {
            IBakedModel var21 = BetterSnow.getModelSnowLayer();
            IBlockState var22 = BetterSnow.getStateSnowLayer();
            this.renderModel(par0, var21, var22, par3, par4, par5);
        }
    }

    public static class AmbientOcclusionFace {
        private final float[] vertexColorMultiplier = new float[4];
        private final int[] vertexBrightness = new int[4];

        public AmbientOcclusionFace() {
            this((BlockModelRenderer)null);
        }

        public AmbientOcclusionFace(BlockModelRenderer par0) {
        }

        public void setMaxBlockLight() {
            short var1 = 240;
            this.vertexBrightness[0] = this.vertexBrightness[0] | var1;
            this.vertexBrightness[1] = this.vertexBrightness[1] | var1;
            this.vertexBrightness[2] = this.vertexBrightness[2] | var1;
            this.vertexBrightness[3] = this.vertexBrightness[3] | var1;
            this.vertexColorMultiplier[0] = 1.0F;
            this.vertexColorMultiplier[1] = 1.0F;
            this.vertexColorMultiplier[2] = 1.0F;
            this.vertexColorMultiplier[3] = 1.0F;
        }

        public void updateVertexBrightness(
            IBlockAccess par0, Block par1, BlockPos par2, EnumFacing par3, float[] par4, BitSet par5
        ) {
            BlockPos var7 = par5.get(0) ? par2.offset(par3) : par2;
            BlockModelRenderer.EnumNeighborInfo var8 = BlockModelRenderer.EnumNeighborInfo.getNeighbourInfo(par3);
            BlockPos var9 = var7.offset(var8.field_178276_g[0]);
            BlockPos var10 = var7.offset(var8.field_178276_g[1]);
            BlockPos var11 = var7.offset(var8.field_178276_g[2]);
            BlockPos var12 = var7.offset(var8.field_178276_g[3]);
            int var13 = par1.getMixedBrightnessForBlock(par0, var9);
            int var14 = par1.getMixedBrightnessForBlock(par0, var10);
            int var15 = par1.getMixedBrightnessForBlock(par0, var11);
            int var16 = par1.getMixedBrightnessForBlock(par0, var12);
            float var17 = BlockModelRenderer.fixAoLightValue(
                par0.getBlockState(var9).getBlock().getAmbientOcclusionLightValue()
            );
            float var18 = BlockModelRenderer.fixAoLightValue(
                par0.getBlockState(var10).getBlock().getAmbientOcclusionLightValue()
            );
            float var19 = BlockModelRenderer.fixAoLightValue(
                par0.getBlockState(var11).getBlock().getAmbientOcclusionLightValue()
            );
            float var20 = BlockModelRenderer.fixAoLightValue(
                par0.getBlockState(var12).getBlock().getAmbientOcclusionLightValue()
            );
            boolean var21 = par0.getBlockState(var9.offset(par3)).getBlock().isTranslucent();
            boolean var22 = par0.getBlockState(var10.offset(par3)).getBlock().isTranslucent();
            boolean var23 = par0.getBlockState(var11.offset(par3)).getBlock().isTranslucent();
            boolean var24 = par0.getBlockState(var12.offset(par3)).getBlock().isTranslucent();
            float var25;
            int var26;
            if (!var23 && !var21) {
                var25 = var17;
                var26 = var13;
            } else {
                BlockPos var27 = var9.offset(var8.field_178276_g[2]);
                var25 = BlockModelRenderer.fixAoLightValue(
                    par0.getBlockState(var27).getBlock().getAmbientOcclusionLightValue()
                );
                var26 = par1.getMixedBrightnessForBlock(par0, var27);
            }

            float var28;
            int var60;
            if (!var24 && !var21) {
                var28 = var17;
                var60 = var13;
            } else {
                BlockPos var29 = var9.offset(var8.field_178276_g[3]);
                var28 = BlockModelRenderer.fixAoLightValue(
                    par0.getBlockState(var29).getBlock().getAmbientOcclusionLightValue()
                );
                var60 = par1.getMixedBrightnessForBlock(par0, var29);
            }

            float var30;
            int var61;
            if (!var23 && !var22) {
                var30 = var18;
                var61 = var14;
            } else {
                BlockPos var31 = var10.offset(var8.field_178276_g[2]);
                var30 = BlockModelRenderer.fixAoLightValue(
                    par0.getBlockState(var31).getBlock().getAmbientOcclusionLightValue()
                );
                var61 = par1.getMixedBrightnessForBlock(par0, var31);
            }

            float var32;
            int var62;
            if (!var24 && !var22) {
                var32 = var18;
                var62 = var14;
            } else {
                BlockPos var33 = var10.offset(var8.field_178276_g[3]);
                var32 = BlockModelRenderer.fixAoLightValue(
                    par0.getBlockState(var33).getBlock().getAmbientOcclusionLightValue()
                );
                var62 = par1.getMixedBrightnessForBlock(par0, var33);
            }

            int var63 = par1.getMixedBrightnessForBlock(par0, par2);
            if (par5.get(0) || !par0.getBlockState(par2.offset(par3)).getBlock().isOpaqueCube()) {
                var63 = par1.getMixedBrightnessForBlock(par0, par2.offset(par3));
            }

            float var34 = par5.get(0)
                ? par0.getBlockState(var7).getBlock().getAmbientOcclusionLightValue()
                : par0.getBlockState(par2).getBlock().getAmbientOcclusionLightValue();
            var34 = BlockModelRenderer.fixAoLightValue(var34);
            BlockModelRenderer.VertexTranslations var35 = BlockModelRenderer.VertexTranslations.getVertexTranslations(
                par3
            );
            if (par5.get(1) && var8.field_178289_i) {
                float var65 = (var20 + var17 + var28 + var34) * 0.25F;
                float var66 = (var19 + var17 + var25 + var34) * 0.25F;
                float var67 = (var19 + var18 + var30 + var34) * 0.25F;
                float var68 = (var20 + var18 + var32 + var34) * 0.25F;
                float var40 = par4[var8.field_178286_j[0].field_178229_m] * par4[var8.field_178286_j[1].field_178229_m];
                float var41 = par4[var8.field_178286_j[2].field_178229_m] * par4[var8.field_178286_j[3].field_178229_m];
                float var42 = par4[var8.field_178286_j[4].field_178229_m] * par4[var8.field_178286_j[5].field_178229_m];
                float var43 = par4[var8.field_178286_j[6].field_178229_m] * par4[var8.field_178286_j[7].field_178229_m];
                float var44 = par4[var8.field_178287_k[0].field_178229_m] * par4[var8.field_178287_k[1].field_178229_m];
                float var45 = par4[var8.field_178287_k[2].field_178229_m] * par4[var8.field_178287_k[3].field_178229_m];
                float var46 = par4[var8.field_178287_k[4].field_178229_m] * par4[var8.field_178287_k[5].field_178229_m];
                float var47 = par4[var8.field_178287_k[6].field_178229_m] * par4[var8.field_178287_k[7].field_178229_m];
                float var48 = par4[var8.field_178284_l[0].field_178229_m] * par4[var8.field_178284_l[1].field_178229_m];
                float var49 = par4[var8.field_178284_l[2].field_178229_m] * par4[var8.field_178284_l[3].field_178229_m];
                float var50 = par4[var8.field_178284_l[4].field_178229_m] * par4[var8.field_178284_l[5].field_178229_m];
                float var51 = par4[var8.field_178284_l[6].field_178229_m] * par4[var8.field_178284_l[7].field_178229_m];
                float var52 = par4[var8.field_178285_m[0].field_178229_m] * par4[var8.field_178285_m[1].field_178229_m];
                float var53 = par4[var8.field_178285_m[2].field_178229_m] * par4[var8.field_178285_m[3].field_178229_m];
                float var54 = par4[var8.field_178285_m[4].field_178229_m] * par4[var8.field_178285_m[5].field_178229_m];
                float var55 = par4[var8.field_178285_m[6].field_178229_m] * par4[var8.field_178285_m[7].field_178229_m];
                this.vertexColorMultiplier[var35.field_178191_g] = var65 * var40
                    + var66 * var41
                    + var67 * var42
                    + var68 * var43;
                this.vertexColorMultiplier[var35.field_178200_h] = var65 * var44
                    + var66 * var45
                    + var67 * var46
                    + var68 * var47;
                this.vertexColorMultiplier[var35.field_178201_i] = var65 * var48
                    + var66 * var49
                    + var67 * var50
                    + var68 * var51;
                this.vertexColorMultiplier[var35.field_178198_j] = var65 * var52
                    + var66 * var53
                    + var67 * var54
                    + var68 * var55;
                int var56 = this.getAoBrightness(var16, var13, var60, var63);
                int var57 = this.getAoBrightness(var15, var13, var26, var63);
                int var58 = this.getAoBrightness(var15, var14, var61, var63);
                int var59 = this.getAoBrightness(var16, var14, var62, var63);
                this.vertexBrightness[var35.field_178191_g] = this.getVertexBrightness(
                    var56, var57, var58, var59, var40, var41, var42, var43
                );
                this.vertexBrightness[var35.field_178200_h] = this.getVertexBrightness(
                    var56, var57, var58, var59, var44, var45, var46, var47
                );
                this.vertexBrightness[var35.field_178201_i] = this.getVertexBrightness(
                    var56, var57, var58, var59, var48, var49, var50, var51
                );
                this.vertexBrightness[var35.field_178198_j] = this.getVertexBrightness(
                    var56, var57, var58, var59, var52, var53, var54, var55
                );
            } else {
                float var36 = (var20 + var17 + var28 + var34) * 0.25F;
                float var37 = (var19 + var17 + var25 + var34) * 0.25F;
                float var38 = (var19 + var18 + var30 + var34) * 0.25F;
                float var39 = (var20 + var18 + var32 + var34) * 0.25F;
                this.vertexBrightness[var35.field_178191_g] = this.getAoBrightness(var16, var13, var60, var63);
                this.vertexBrightness[var35.field_178200_h] = this.getAoBrightness(var15, var13, var26, var63);
                this.vertexBrightness[var35.field_178201_i] = this.getAoBrightness(var15, var14, var61, var63);
                this.vertexBrightness[var35.field_178198_j] = this.getAoBrightness(var16, var14, var62, var63);
                this.vertexColorMultiplier[var35.field_178191_g] = var36;
                this.vertexColorMultiplier[var35.field_178200_h] = var37;
                this.vertexColorMultiplier[var35.field_178201_i] = var38;
                this.vertexColorMultiplier[var35.field_178198_j] = var39;
            }
        }

        private int getAoBrightness(int par0, int par1, int par2, int par3) {
            if (par0 == 0) {
                par0 = par3;
            }

            if (par1 == 0) {
                par1 = par3;
            }

            if (par2 == 0) {
                par2 = par3;
            }

            return par0 + par1 + par2 + par3 >> 2 & 16711935;
        }

        private int getVertexBrightness(
            int par0, int par1, int par2, int par3, float par4, float par5, float par6, float par7
        ) {
            int var9 = (int)(
                    (par0 >> 16 & 0xFF) * par4
                        + (par1 >> 16 & 0xFF) * par5
                        + (par2 >> 16 & 0xFF) * par6
                        + (par3 >> 16 & 0xFF) * par7
                )
                & 0xFF;
            int var10 = (int)((par0 & 0xFF) * par4 + (par1 & 0xFF) * par5 + (par2 & 0xFF) * par6 + (par3 & 0xFF) * par7)
                & 0xFF;
            return var9 << 16 | var10;
        }
    }

    public enum EnumNeighborInfo {
        DOWN(
            new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.5F,
            false,
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0]
        ),
        UP(
            new EnumFacing[]{EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH},
            1.0F,
            false,
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0]
        ),
        NORTH(
            new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST},
            0.8F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST
            }
        ),
        SOUTH(
            new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.UP},
            0.8F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.EAST
            }
        ),
        WEST(
            new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.6F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.SOUTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.SOUTH
            }
        ),
        EAST(
            new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.6F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.SOUTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.SOUTH
            }
        );

        protected final EnumFacing[] field_178276_g;
        protected final float field_178288_h;
        protected final boolean field_178289_i;
        protected final BlockModelRenderer.Orientation[] field_178286_j;
        protected final BlockModelRenderer.Orientation[] field_178287_k;
        protected final BlockModelRenderer.Orientation[] field_178284_l;
        protected final BlockModelRenderer.Orientation[] field_178285_m;
        private static final BlockModelRenderer.EnumNeighborInfo[] VALUES = new BlockModelRenderer.EnumNeighborInfo[6];

        EnumNeighborInfo(
            EnumFacing[] par2,
            float par3,
            boolean par4,
            BlockModelRenderer.Orientation[] par5,
            BlockModelRenderer.Orientation[] par6,
            BlockModelRenderer.Orientation[] par7,
            BlockModelRenderer.Orientation[] par8
        ) {
            this.field_178276_g = par2;
            this.field_178288_h = par3;
            this.field_178289_i = par4;
            this.field_178286_j = par5;
            this.field_178287_k = par6;
            this.field_178284_l = par7;
            this.field_178285_m = par8;
        }

        public static BlockModelRenderer.EnumNeighborInfo getNeighbourInfo(EnumFacing par0) {
            return VALUES[par0.getIndex()];
        }

        static {
            VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            VALUES[EnumFacing.UP.getIndex()] = UP;
            VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            VALUES[EnumFacing.WEST.getIndex()] = WEST;
            VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }

    public enum Orientation {
        DOWN(EnumFacing.DOWN, false),
        UP(EnumFacing.UP, false),
        NORTH(EnumFacing.NORTH, false),
        SOUTH(EnumFacing.SOUTH, false),
        WEST(EnumFacing.WEST, false),
        EAST(EnumFacing.EAST, false),
        FLIP_DOWN(EnumFacing.DOWN, true),
        FLIP_UP(EnumFacing.UP, true),
        FLIP_NORTH(EnumFacing.NORTH, true),
        FLIP_SOUTH(EnumFacing.SOUTH, true),
        FLIP_WEST(EnumFacing.WEST, true),
        FLIP_EAST(EnumFacing.EAST, true);

        protected final int field_178229_m;

        Orientation(EnumFacing par2, boolean par3) {
            this.field_178229_m = par2.getIndex() + (par3 ? EnumFacing.values().length : 0);
        }
    }

    enum VertexTranslations {
        DOWN(0, 1, 2, 3),
        UP(2, 3, 0, 1),
        NORTH(3, 0, 1, 2),
        SOUTH(0, 1, 2, 3),
        WEST(3, 0, 1, 2),
        EAST(1, 2, 3, 0);

        private final int field_178191_g;
        private final int field_178200_h;
        private final int field_178201_i;
        private final int field_178198_j;
        private static final BlockModelRenderer.VertexTranslations[] VALUES = new BlockModelRenderer.VertexTranslations[6];

        VertexTranslations(int par2, int par3, int par4, int par5) {
            this.field_178191_g = par2;
            this.field_178200_h = par3;
            this.field_178201_i = par4;
            this.field_178198_j = par5;
        }

        public static BlockModelRenderer.VertexTranslations getVertexTranslations(EnumFacing par0) {
            return VALUES[par0.getIndex()];
        }

        static {
            VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            VALUES[EnumFacing.UP.getIndex()] = UP;
            VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            VALUES[EnumFacing.WEST.getIndex()] = WEST;
            VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }
}
