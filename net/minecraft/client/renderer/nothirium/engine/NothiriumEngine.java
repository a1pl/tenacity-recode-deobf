package net.minecraft.client.renderer.nothirium.engine;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.nothirium.NothiriumRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumWorldBlockLayer;

public final class NothiriumEngine {
    private final RenderGlobal owner;
    private final WorldClient world;
    private final NothiriumChunkProvider provider;
    private final NothiriumChunkDispatcher dispatcher = new NothiriumChunkDispatcher();
    private final NothiriumChunkCompiler compiler = new NothiriumChunkCompiler();
    private final NothiriumBackend backend;
    private final EnumMap<EnumWorldBlockLayer, List<NothiriumRenderChunk>> layerChunks = new EnumMap<>(
        EnumWorldBlockLayer.class
    );
    private final List<NothiriumVisibleSection> visibleSections = new ArrayList<>();
    private volatile boolean disposed;
    private double lastSortX = Double.NaN;
    private double lastSortY = Double.NaN;
    private double lastSortZ = Double.NaN;

    public NothiriumEngine(RenderGlobal par0, WorldClient par1, int par2) {
        this.owner = par0;
        this.world = par1;
        Entity var4 = Minecraft.getMinecraft().getRenderViewEntity();
        int var5 = var4 == null ? 0 : var4.chunkCoordX;
        int var6 = var4 == null ? 0 : var4.chunkCoordZ;
        this.provider = new NothiriumChunkProvider(par2, var5, var6);
        this.backend = new NothiriumGL15Backend();

        for (EnumWorldBlockLayer var10 : EnumWorldBlockLayer.values()) {
            this.layerChunks.put(var10, new ArrayList<>());
        }
    }

    public void setup(Entity par0, ICamera par1, int par2) {
        this.checkActive();
        this.dispatcher.drainUploads(0L);
        this.disposeChunks(this.provider.reposition(par0.chunkCoordX, par0.chunkCoordZ));
        this.visibleSections.clear();

        for (List var5 : this.layerChunks.values()) {
            var5.clear();
        }

        int var25 = Minecraft.getMinecraft().gameSettings.renderDistanceChunks;
        this.provider.setRenderDistance(var25);
        int var26 = par0.chunkCoordX;
        int var6 = par0.chunkCoordZ;
        float var7 = (float)NothiriumRenderer.getCameraX();
        float var8 = (float)NothiriumRenderer.getCameraY();
        float var9 = (float)NothiriumRenderer.getCameraZ();

        for (int var10 = var26 - var25; var10 <= var26 + var25; var10++) {
            for (int var11 = var6 - var25; var11 <= var6 + var25; var11++) {
                int var12 = var10 - var26;
                int var13 = var11 - var6;
                if (var12 * var12 + var13 * var13 <= var25 * var25
                    && this.world.getChunkProvider().chunkExists(var10, var11)) {
                    for (int var14 = 0; var14 < 16; var14++) {
                        NothiriumRenderChunk var15 = this.provider.getOrCreate(var10, var14, var11);
                        if (var15 != null && par1.isBoundingBoxInFrustum(var15.getBoundingBox())) {
                            var15.setLastVisitedFrame(par2);
                            this.visibleSections.add(new NothiriumVisibleSection(var10, var14, var11));
                            this.scheduleCompile(var15, var7, var8, var9);

                            for (EnumWorldBlockLayer var19 : EnumWorldBlockLayer.values()) {
                                NothiriumBufferPart var20 = var15.getBuffer(var19);
                                if (var20 != null && var20.isValid()) {
                                    this.layerChunks.get(var19).add(var15);
                                }
                            }
                        }
                    }
                }
            }
        }

        final double var27 = NothiriumRenderer.getCameraX();
        final double var28 = NothiriumRenderer.getCameraY();
        final double var29 = NothiriumRenderer.getCameraZ();
        Comparator var30 = new Comparator<NothiriumRenderChunk>() {
            public int compare(NothiriumRenderChunk par0, NothiriumRenderChunk par1x) {
                return Double.compare(
                    NothiriumEngine.distanceSq(par0, var27, var28, var29),
                    NothiriumEngine.distanceSq(par1x, var27, var28, var29)
                );
            }
        };

        for (List var33 : this.layerChunks.values()) {
            Collections.sort(var33, var30);
        }

        double var32 = var27 - this.lastSortX;
        double var34 = var28 - this.lastSortY;
        double var21 = var29 - this.lastSortZ;
        if (Double.isNaN(this.lastSortX) || var32 * var32 + var34 * var34 + var21 * var21 > 1.0) {
            this.lastSortX = var27;
            this.lastSortY = var28;
            this.lastSortZ = var29;
            List var23 = this.layerChunks.get(EnumWorldBlockLayer.TRANSLUCENT);

            for (int var24 = 0; var24 < var23.size() && var24 < 15; var24++) {
                ((NothiriumRenderChunk)var23.get(var24)).markDirty();
            }
        }
    }

    public int render(EnumWorldBlockLayer par0) {
        this.checkActive();
        List var2 = this.layerChunks.get(par0);
        this.backend
            .render(
                par0,
                var2,
                NothiriumRenderer.getCameraX(),
                NothiriumRenderer.getCameraY(),
                NothiriumRenderer.getCameraZ()
            );
        return var2.size();
    }

    public boolean update(long par0) {
        this.checkActive();
        return this.dispatcher.drainUploads(par0);
    }

    public void markDirty(int par0, int par1, int par2, int par3, int par4, int par5) {
        int var7 = Math.min(par0, par3) >> 4;
        int var8 = Math.max(par0, par3) >> 4;
        int var9 = Math.max(0, Math.min(par1, par4) >> 4);
        int var10 = Math.min(15, Math.max(par1, par4) >> 4);
        int var11 = Math.min(par2, par5) >> 4;
        int var12 = Math.max(par2, par5) >> 4;

        for (int var13 = var7; var13 <= var8; var13++) {
            for (int var14 = var9; var14 <= var10; var14++) {
                for (int var15 = var11; var15 <= var12; var15++) {
                    this.provider.markDirty(var13, var14, var15);
                }
            }
        }
    }

    public List<NothiriumVisibleSection> getVisibleSections() {
        return Collections.unmodifiableList(this.visibleSections);
    }

    public List<TileEntity> getTileEntities(NothiriumVisibleSection par0) {
        NothiriumRenderChunk var2 = this.provider.get(par0.getSectionX(), par0.getSectionY(), par0.getSectionZ());
        return var2 == null ? Collections.emptyList() : var2.getTileEntities();
    }

    public boolean isIdle() {
        return this.dispatcher.isIdle();
    }

    public int getManagedSectionCount() {
        return this.provider.size();
    }

    public int getVisibleSectionCount() {
        return this.visibleSections.size();
    }

    public String getDebugInfo() {
        return this.backend.getType().getDisplayName()
            + ", C: "
            + this.visibleSections.size()
            + "/"
            + this.provider.size()
            + ", "
            + this.dispatcher.getDebugInfo();
    }

    public NothiriumBackendType getBackendType() {
        return this.backend.getType();
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.dispatcher.dispose();
            this.disposeChunks(this.provider.removeAll());
            this.backend.dispose();
            this.visibleSections.clear();

            for (List var2 : this.layerChunks.values()) {
                var2.clear();
            }
        }
    }

    private void scheduleCompile(NothiriumRenderChunk par0, float par1, float par2, float par3) {
        if (par0.claimCompile()) {
            final int var5 = par0.getGeneration();
            final long var6 = NothiriumRenderer.getRendererEpoch();
            Future var8 = this.dispatcher
                .submit(
                    new Runnable() {
                        @Override
                        public void run() {
                            try {
                                final NothiriumCompileResult var1 = NothiriumEngine.this.compiler
                                    .compile(NothiriumEngine.this.world, par0, var6, var5, par1, par2, par3);
                                if (var1 != null && !NothiriumEngine.this.disposed) {
                                    NothiriumEngine.this.dispatcher.queueUpload(new Runnable() {
                                        @Override
                                        public void run() {
                                            NothiriumEngine.this.applyResult(par0, var1);
                                        }
                                    });
                                }
                            } finally {
                                par0.finishCompile(var5);
                            }
                        }
                    }
                );
            par0.setCompileFuture(var8);
        }
    }

    private void applyResult(NothiriumRenderChunk par0, NothiriumCompileResult par1) {
        if (!this.disposed
            && par0.accepts(par1)
            && this.provider.get(par1.sectionX, par1.sectionY, par1.sectionZ) == par0) {
            for (EnumWorldBlockLayer var6 : EnumWorldBlockLayer.values()) {
                ByteBuffer var7 = par1.layerData.get(var6);
                par0.setBuffer(var6, var7 == null ? null : this.backend.upload(var6, var7));
                par0.setAnimatedSprites(var6, par1.animatedSprites.get(var6));
            }

            Set var8 = par0.getForcedTileEntities();
            HashSet var9 = new HashSet(var8);
            var9.removeAll(par1.forcedTileEntities);
            HashSet var10 = new HashSet<>(par1.forcedTileEntities);
            var10.removeAll(var8);
            this.owner.updateTileEntities(var9, var10);
            par0.setVisibilityBits(par1.visibilityBits);
            par0.setTranslucentState(par1.translucentState);
            par0.setTileEntities(par1.tileEntities);
            par0.setForcedTileEntities(par1.forcedTileEntities);
        }
    }

    private void disposeChunks(List<NothiriumRenderChunk> par0) {
        for (NothiriumRenderChunk var3 : par0) {
            Set var4 = var3.getForcedTileEntities();
            if (!var4.isEmpty()) {
                this.owner.updateTileEntities(var4, Collections.emptySet());
            }

            var3.dispose();
        }
    }

    private void checkActive() {
        if (this.disposed) {
            throw new IllegalStateException("Nothirium engine has been disposed");
        }
    }

    private static double distanceSq(NothiriumRenderChunk par0, double par1, double par2, double par3) {
        double var7 = par0.getX() + 8.0 - par1;
        double var9 = par0.getY() + 8.0 - par3;
        double var11 = par0.getZ() + 8.0 - par3;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }
}
