package net.minecraft.client.renderer.nothirium.engine;

import com.google.common.collect.Sets;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.SetVisibility;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;
import net.optifine.BlockPosM;
import net.optifine.CustomBlockLayers;
import net.optifine.override.ChunkCacheOF;
import net.optifine.reflect.ReflectorForge;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

final class NothiriumChunkCompiler {
    private final BlockingQueue<RegionRenderCacheBuilder> builders;
    private final boolean mipmaps = Config.isMipmaps();

    NothiriumChunkCompiler() {
        int var1 = Math.max(Runtime.getRuntime().availableProcessors() - 2, 1);
        int var2 = Math.max(1, (int)(Runtime.getRuntime().maxMemory() * 0.25 / 8388608.0));
        int var3 = Math.max(1, Math.min(var1 * 2, var2));
        this.builders = new ArrayBlockingQueue<>(var3);

        for (int var4 = 0; var4 < var3; var4++) {
            this.builders.add(new RegionRenderCacheBuilder());
        }
    }

    NothiriumCompileResult compile(
        World par0, NothiriumRenderChunk par1, long par2, int par3, float par4, float par5, float par6
    ) {
        RegionRenderCacheBuilder var9;
        try {
            var9 = this.builders.take();
        } catch (InterruptedException var15) {
            Thread.currentThread().interrupt();
            return null;
        }

        try {
            return this.compileWithBuilder(par0, par1, par2, (int)par4, par5, par6, par6, var9);
        } finally {
            this.reset(var9);
            this.builders.offer(var9);
        }
    }

    private NothiriumCompileResult compileWithBuilder(
        World par0,
        NothiriumRenderChunk par1,
        long par2,
        int par3,
        float par4,
        float par5,
        float par6,
        RegionRenderCacheBuilder par7
    ) {
        int var10 = par1.getX();
        int var11 = par1.getY();
        int var12 = par1.getZ();
        BlockPos var13 = new BlockPos(var10, var11, var12);
        BlockPos var14 = var13.add(15, 15, 15);
        EnumMap var15 = new EnumMap<>(EnumWorldBlockLayer.class);
        EnumMap var16 = new EnumMap<>(EnumWorldBlockLayer.class);
        HashSet var17 = new HashSet();
        ArrayList var18 = new ArrayList();
        WorldRenderer.State var19 = null;
        VisGraph var20 = new VisGraph();
        if (par0.getChunkFromChunkCoords(par1.getSectionX(), par1.getSectionZ()).getAreLevelsEmpty(var11, var11 + 15)) {
            return new NothiriumCompileResult(
                par2,
                (int)par4,
                par1.getSectionX(),
                par1.getSectionY(),
                par1.getSectionZ(),
                allVisible(),
                var15,
                var16,
                null,
                var18,
                var17
            );
        }

        BlockPos var21 = var13.add(-1, -1, -1);
        BlockPos var22 = var13.add(16, 16, 16);
        ChunkCacheOF var23 = new ChunkCacheOF(new ChunkCache(par0, var21, var22, 1), var21, var22, 1);
        var23.renderStart();

        try {
            BlockRendererDispatcher var24 = Minecraft.getMinecraft().getBlockRendererDispatcher();

            for (Object var26 : BlockPosM.getAllInBoxMutable(var13, var14)) {
                BlockPosM var27 = (BlockPosM)var26;
                IBlockState var28 = var23.getBlockState(var27);
                Block var29 = var28.getBlock();
                if (var29.isOpaqueCube()) {
                    var20.func_178606_a(var27);
                }

                if (ReflectorForge.blockHasTileEntity(var28)) {
                    TileEntity var30 = var23.getTileEntity(new BlockPos(var27));
                    if (var30 != null) {
                        TileEntitySpecialRenderer var31 = TileEntityRendererDispatcher.instance
                            .getSpecialRenderer(var30);
                        if (var31 != null) {
                            var18.add(var30);
                            if (var31.forceTileEntityRender()) {
                                var17.add(var30);
                            }
                        }
                    }
                }

                if (var29.getRenderType() != -1 && var29 != Blocks.air) {
                    EnumWorldBlockLayer var43 = this.fixBlockLayer(var28, var29.getBlockLayer());
                    WorldRenderer var45 = par7.getWorldRendererByLayer(var43);
                    var45.setBlockLayer(var43);
                    RenderEnv var32 = var45.getRenderEnv(var28, var27);
                    var32.setRegionRenderCacheBuilder(par7);
                    if (!var45.isDrawing()) {
                        var45.begin(7, DefaultVertexFormats.BLOCK);
                        var45.setTranslation(-var10, -var11, -var12);
                    }

                    var24.renderBlock(var28, var27, var23, var45);
                    if (var32.isOverlaysRendered()) {
                        var32.setOverlaysRendered(false);
                    }
                }
            }

            SetVisibility var39 = var20.computeVisibility();
            long var40 = toBits(var39);

            for (EnumWorldBlockLayer var46 : EnumWorldBlockLayer.values()) {
                WorldRenderer var47 = par7.getWorldRendererByLayer(var46);
                if (var47.isDrawing()) {
                    if (Config.isShaders()) {
                        SVertexBuilder.calcNormalChunkLayer(var47);
                    }

                    if (var46 == EnumWorldBlockLayer.TRANSLUCENT && var47.getVertexCount() > 0) {
                        var47.sortVertexData(par5, par6, (float)par7);
                        var19 = var47.getVertexState();
                    }

                    if (var47.animatedSprites != null) {
                        var16.put(var46, (BitSet)var47.animatedSprites.clone());
                    }

                    int var33 = var47.getVertexCount() * var47.getVertexFormat().getNextOffset();
                    var47.finishDrawing();
                    if (var33 > 0) {
                        ByteBuffer var34 = var47.getByteBuffer().duplicate();
                        ((Buffer)var34).position(0);
                        ((Buffer)var34).limit(var33);
                        ByteBuffer var35 = GLAllocation.createDirectByteBuffer(var33);
                        var35.put(var34);
                        ((Buffer)var35).flip();
                        var15.put(var46, var35);
                    }
                }
            }

            return new NothiriumCompileResult(
                par2,
                (int)par4,
                par1.getSectionX(),
                par1.getSectionY(),
                par1.getSectionZ(),
                var40,
                var15,
                var16,
                var19,
                new ArrayList<>(var18),
                Sets.newHashSet(var17)
            );
        } finally {
            var23.renderFinish();
        }
    }

    private EnumWorldBlockLayer fixBlockLayer(IBlockState par0, EnumWorldBlockLayer par1) {
        if (CustomBlockLayers.isActive()) {
            EnumWorldBlockLayer var3 = CustomBlockLayers.getRenderLayer(par0);
            if (var3 != null) {
                return var3;
            }
        }

        if (this.mipmaps && par1 == EnumWorldBlockLayer.CUTOUT) {
            Block var4 = par0.getBlock();
            if (!(var4 instanceof BlockRedstoneWire) && !(var4 instanceof BlockCactus)) {
                return EnumWorldBlockLayer.CUTOUT_MIPPED;
            }
        } else if (!this.mipmaps && par1 == EnumWorldBlockLayer.CUTOUT_MIPPED) {
            return EnumWorldBlockLayer.CUTOUT;
        }

        return par1;
    }

    private void reset(RegionRenderCacheBuilder par0) {
        for (EnumWorldBlockLayer var5 : EnumWorldBlockLayer.values()) {
            WorldRenderer var6 = par0.getWorldRendererByLayer(var5);
            if (var6.isDrawing()) {
                var6.finishDrawing();
            }

            var6.reset();
            var6.setTranslation(0.0, 0.0, 0.0);
        }
    }

    private static long toBits(SetVisibility par0) {
        long var1 = 0L;

        for (EnumFacing var6 : EnumFacing.VALUES) {
            for (EnumFacing var10 : EnumFacing.VALUES) {
                if (par0.isVisible(var6, var10)) {
                    var1 |= 1L << var6.ordinal() * 6 + var10.ordinal();
                }
            }
        }

        return var1;
    }

    private static long allVisible() {
        return 68719476735L;
    }
}
