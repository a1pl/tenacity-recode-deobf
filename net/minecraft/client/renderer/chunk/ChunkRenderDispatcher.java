package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.VertexBufferUploader;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class ChunkRenderDispatcher {
    private static final Logger logger = LogManager.getLogger();
    private static final ThreadFactory threadFactory = new ThreadFactoryBuilder()
        .setNameFormat("Chunk Batcher %d")
        .setDaemon(true)
        .build();
    private final List<ChunkRenderWorker> listThreadedWorkers = Lists.newArrayList();
    private final List<Thread> workerThreads = Lists.newArrayList();
    private final BlockingQueue<ChunkCompileTaskGenerator> queueChunkUpdates = Queues.newArrayBlockingQueue(100);
    private final BlockingQueue<RegionRenderCacheBuilder> queueFreeRenderBuilders;
    private final WorldVertexBufferUploader worldVertexUploader = new WorldVertexBufferUploader();
    private final VertexBufferUploader vertexUploader = new VertexBufferUploader();
    private final Queue<ListenableFutureTask<?>> queueChunkUploads = Queues.newArrayDeque();
    private final ChunkRenderWorker renderWorker;
    private final int countRenderBuilders;
    private List<RegionRenderCacheBuilder> listPausedBuilders = new ArrayList<>();

    public ChunkRenderDispatcher() {
        this(-1);
    }

    public ChunkRenderDispatcher(int par0) {
        int var2 = Math.max(1, (int)(Runtime.getRuntime().maxMemory() * 0.3) / 10485760);
        int var3 = Math.max(1, MathHelper.clamp_int(Runtime.getRuntime().availableProcessors() - 2, 1, var2 / 5));
        if (par0 < 0) {
            this.countRenderBuilders = MathHelper.clamp_int(var3 * 2, 1, var2);
        } else {
            this.countRenderBuilders = par0;
        }

        for (int var4 = 0; var4 < var3; var4++) {
            ChunkRenderWorker var5 = new ChunkRenderWorker(this);
            Thread var6 = threadFactory.newThread(var5);
            var6.start();
            this.listThreadedWorkers.add(var5);
            this.workerThreads.add(var6);
        }

        this.queueFreeRenderBuilders = Queues.newArrayBlockingQueue(this.countRenderBuilders);

        for (int var7 = 0; var7 < this.countRenderBuilders; var7++) {
            this.queueFreeRenderBuilders.add(new RegionRenderCacheBuilder());
        }

        this.renderWorker = new ChunkRenderWorker(this, new RegionRenderCacheBuilder());
    }

    public String getDebugInfo() {
        return String.format(
            "pC: %03d, pU: %1d, aB: %1d",
            this.queueChunkUpdates.size(),
            this.queueChunkUploads.size(),
            this.queueFreeRenderBuilders.size()
        );
    }

    public boolean runChunkUploads(long par0) {
        boolean var3 = false;

        long var10;
        do {
            boolean var4 = false;
            ListenableFutureTask var5 = null;
            synchronized (this.queueChunkUploads) {
                var5 = this.queueChunkUploads.poll();
            }

            if (var5 != null) {
                var5.run();
                var4 = true;
                var3 = true;
            }

            if (par0 == 0L || !var4) {
                break;
            }

            var10 = par0 - System.nanoTime();
        } while (var10 >= 0L);

        return var3;
    }

    public boolean updateChunkLater(RenderChunk par0) {
        par0.getLockCompileTask().lock();

        boolean var2;
        try {
            final ChunkCompileTaskGenerator var3 = par0.makeCompileTaskChunk();
            var3.addFinishRunnable(new Runnable() {
                @Override
                public void run() {
                    ChunkRenderDispatcher.this.queueChunkUpdates.remove(var3);
                }
            });
            boolean var4 = this.queueChunkUpdates.offer(var3);
            if (!var4) {
                var3.finish();
            }

            var2 = var4;
        } finally {
            par0.getLockCompileTask().unlock();
        }

        return var2;
    }

    public boolean updateChunkNow(RenderChunk par0) {
        par0.getLockCompileTask().lock();

        boolean var2;
        try {
            ChunkCompileTaskGenerator var3 = par0.makeCompileTaskChunk();

            try {
                this.renderWorker.processTask(var3);
            } catch (InterruptedException var8) {
            }

            var2 = true;
        } finally {
            par0.getLockCompileTask().unlock();
        }

        return var2;
    }

    public void stopChunkUpdates() {
        this.clearChunkUpdates();

        while (this.runChunkUploads(0L)) {
        }

        ArrayList var1 = Lists.newArrayList();

        while (var1.size() != this.countRenderBuilders) {
            try {
                var1.add(this.allocateRenderBuilder());
            } catch (InterruptedException var3) {
            }
        }

        this.queueFreeRenderBuilders.addAll(var1);
    }

    public void freeRenderBuilder(RegionRenderCacheBuilder par0) {
        this.queueFreeRenderBuilders.add(par0);
    }

    public RegionRenderCacheBuilder allocateRenderBuilder() throws InterruptedException {
        return this.queueFreeRenderBuilders.take();
    }

    public ChunkCompileTaskGenerator getNextChunkUpdate() throws InterruptedException {
        return this.queueChunkUpdates.take();
    }

    public boolean updateTransparencyLater(RenderChunk par0) {
        par0.getLockCompileTask().lock();

        boolean var2;
        try {
            final ChunkCompileTaskGenerator var3 = par0.makeCompileTaskTransparency();
            if (var3 != null) {
                var3.addFinishRunnable(new Runnable() {
                    @Override
                    public void run() {
                        ChunkRenderDispatcher.this.queueChunkUpdates.remove(var3);
                    }
                });
                return this.queueChunkUpdates.offer(var3);
            }

            boolean var4 = true;
            var2 = var4;
        } finally {
            par0.getLockCompileTask().unlock();
        }

        return var2;
    }

    public ListenableFuture<Object> uploadChunk(
        EnumWorldBlockLayer par0, WorldRenderer par1, RenderChunk par2, CompiledChunk par3
    ) {
        if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            if (OpenGlHelper.useVbo()) {
                this.uploadVertexBuffer(par1, par2.getVertexBufferByLayer(par0.ordinal()));
            } else {
                this.uploadDisplayList(par1, ((ListedRenderChunk)par2).getDisplayList(par0, par3), par2);
            }

            par1.setTranslation(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        } else {
            ListenableFutureTask var5 = ListenableFutureTask.create(new Runnable() {
                @Override
                public void run() {
                    ChunkRenderDispatcher.this.uploadChunk(par0, par1, par2, par3);
                }
            }, null);
            synchronized (this.queueChunkUploads) {
                this.queueChunkUploads.add(var5);
                return var5;
            }
        }
    }

    private void uploadDisplayList(WorldRenderer par0, int par1, RenderChunk par2) {
        GL11.glNewList(par1, 4864);
        GlStateManager.pushMatrix();
        par2.multModelviewMatrix();
        this.worldVertexUploader.draw(par0);
        GlStateManager.popMatrix();
        GL11.glEndList();
    }

    private void uploadVertexBuffer(WorldRenderer par0, VertexBuffer par1) {
        this.vertexUploader.setVertexBuffer(par1);
        this.vertexUploader.draw(par0);
    }

    public void clearChunkUpdates() {
        while (!this.queueChunkUpdates.isEmpty()) {
            ChunkCompileTaskGenerator var1 = this.queueChunkUpdates.poll();
            if (var1 != null) {
                var1.finish();
            }
        }
    }

    public boolean hasChunkUpdates() {
        return this.queueChunkUpdates.isEmpty() && this.queueChunkUploads.isEmpty();
    }

    public void pauseChunkUpdates() {
        while (this.listPausedBuilders.size() != this.countRenderBuilders) {
            try {
                this.runChunkUploads(Long.MAX_VALUE);
                RegionRenderCacheBuilder var1 = this.queueFreeRenderBuilders.poll(100L, TimeUnit.MILLISECONDS);
                if (var1 != null) {
                    this.listPausedBuilders.add(var1);
                }
            } catch (InterruptedException var2) {
            }
        }
    }

    public void resumeChunkUpdates() {
        this.queueFreeRenderBuilders.addAll(this.listPausedBuilders);
        this.listPausedBuilders.clear();
    }

    public void shutdown() {
        this.stopChunkUpdates();

        for (Thread var2 : this.workerThreads) {
            var2.interrupt();
        }

        this.workerThreads.clear();
        this.listThreadedWorkers.clear();
    }
}
