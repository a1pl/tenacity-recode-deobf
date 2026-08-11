package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumWorldBlockLayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkRenderWorker implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger();
    private final ChunkRenderDispatcher chunkRenderDispatcher;
    private final RegionRenderCacheBuilder regionRenderCacheBuilder;

    public ChunkRenderWorker(ChunkRenderDispatcher par0) {
        this(par0, (RegionRenderCacheBuilder)null);
    }

    public ChunkRenderWorker(ChunkRenderDispatcher par0, RegionRenderCacheBuilder par1) {
        this.chunkRenderDispatcher = par0;
        this.regionRenderCacheBuilder = par1;
    }

    @Override
    public void run() {
        while (true) {
            try {
                this.processTask(this.chunkRenderDispatcher.getNextChunkUpdate());
            } catch (InterruptedException var3) {
                LOGGER.debug("Stopping due to interrupt");
                return;
            } catch (Throwable var4) {
                CrashReport var2 = CrashReport.makeCrashReport(var4, "Batching chunks");
                Minecraft.getMinecraft().crashed(Minecraft.getMinecraft().addGraphicsAndWorldToCrashReport(var2));
                return;
            }
        }
    }

    protected void processTask(ChunkCompileTaskGenerator par0) throws InterruptedException {
        par0.getLock().lock();

        try {
            if (par0.getStatus() != ChunkCompileTaskGenerator.Status.PENDING) {
                if (!par0.isFinished()) {
                    LOGGER.warn(
                        "Chunk render task was "
                            + par0.getStatus()
                            + " when I expected it to be pending; ignoring task"
                    );
                }

                return;
            }

            par0.setStatus(ChunkCompileTaskGenerator.Status.COMPILING);
        } finally {
            par0.getLock().unlock();
        }

        Entity var2 = Minecraft.getMinecraft().getRenderViewEntity();
        if (var2 == null) {
            par0.finish();
        } else {
            par0.setRegionRenderCacheBuilder(this.getRegionRenderCacheBuilder());
            float var3 = (float)var2.posX;
            float var4 = (float)var2.posY + var2.getEyeHeight();
            float var5 = (float)var2.posZ;
            ChunkCompileTaskGenerator.Type var6 = par0.getType();
            if (var6 == ChunkCompileTaskGenerator.Type.REBUILD_CHUNK) {
                par0.getRenderChunk().rebuildChunk(var3, var4, var5, par0);
            } else if (var6 == ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY) {
                par0.getRenderChunk().resortTransparency(var3, var4, var5, par0);
            }

            par0.getLock().lock();

            try {
                if (par0.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
                    if (!par0.isFinished()) {
                        LOGGER.warn(
                            "Chunk render task was "
                                + par0.getStatus()
                                + " when I expected it to be compiling; aborting task"
                        );
                    }

                    this.freeRenderBuilder(par0);
                    return;
                }

                par0.setStatus(ChunkCompileTaskGenerator.Status.UPLOADING);
            } finally {
                par0.getLock().unlock();
            }

            final CompiledChunk var7 = par0.getCompiledChunk();
            ArrayList var8 = Lists.newArrayList();
            if (var6 == ChunkCompileTaskGenerator.Type.REBUILD_CHUNK) {
                for (EnumWorldBlockLayer var12 : EnumWorldBlockLayer.values()) {
                    if (var7.isLayerStarted(var12)) {
                        var8.add(
                            this.chunkRenderDispatcher
                                .uploadChunk(
                                    var12,
                                    par0.getRegionRenderCacheBuilder().getWorldRendererByLayer(var12),
                                    par0.getRenderChunk(),
                                    var7
                                )
                        );
                    }
                }
            } else if (var6 == ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY) {
                var8.add(
                    this.chunkRenderDispatcher
                        .uploadChunk(
                            EnumWorldBlockLayer.TRANSLUCENT,
                            par0.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT),
                            par0.getRenderChunk(),
                            var7
                        )
                );
            }

            final ListenableFuture var19 = Futures.allAsList(var8);
            par0.addFinishRunnable(new Runnable() {
                @Override
                public void run() {
                    var19.cancel(false);
                }
            });
            Futures.addCallback(
                var19,
                new FutureCallback<List<Object>>() {
                    public void onSuccess(List<Object> par0) {
                        ChunkRenderWorker.this.freeRenderBuilder(par0);
                        par0.getLock().lock();

                        try {
                            if (par0.getStatus() != ChunkCompileTaskGenerator.Status.UPLOADING) {
                                if (!par0.isFinished()) {
                                    ChunkRenderWorker.LOGGER
                                        .warn(
                                            "Chunk render task was "
                                                + par0.getStatus()
                                                + " when I expected it to be uploading; aborting task"
                                        );
                                }

                                return;
                            }

                            par0.setStatus(ChunkCompileTaskGenerator.Status.DONE);
                        } finally {
                            par0.getLock().unlock();
                        }

                        par0.getRenderChunk().setCompiledChunk(var7);
                    }

                    public void onFailure(Throwable par0) {
                        ChunkRenderWorker.this.freeRenderBuilder(par0);
                        if (!(par0 instanceof CancellationException) && !(par0 instanceof InterruptedException)) {
                            Minecraft.getMinecraft().crashed(CrashReport.makeCrashReport(par0, "Rendering chunk"));
                        }
                    }
                },
                MoreExecutors.directExecutor()
            );
        }
    }

    private RegionRenderCacheBuilder getRegionRenderCacheBuilder() throws InterruptedException {
        return this.regionRenderCacheBuilder != null
            ? this.regionRenderCacheBuilder
            : this.chunkRenderDispatcher.allocateRenderBuilder();
    }

    private void freeRenderBuilder(ChunkCompileTaskGenerator par0) {
        if (this.regionRenderCacheBuilder == null) {
            this.chunkRenderDispatcher.freeRenderBuilder(par0.getRegionRenderCacheBuilder());
        }
    }
}
