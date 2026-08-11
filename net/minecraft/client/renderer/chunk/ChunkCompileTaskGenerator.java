package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;

public class ChunkCompileTaskGenerator {
    private final RenderChunk renderChunk;
    private final ReentrantLock lock = new ReentrantLock();
    private final List<Runnable> listFinishRunnables = Lists.newArrayList();
    private final ChunkCompileTaskGenerator.Type type;
    private RegionRenderCacheBuilder regionRenderCacheBuilder;
    private CompiledChunk compiledChunk;
    private ChunkCompileTaskGenerator.Status status = ChunkCompileTaskGenerator.Status.PENDING;
    private boolean finished;

    public ChunkCompileTaskGenerator(RenderChunk par0, ChunkCompileTaskGenerator.Type par1) {
        this.renderChunk = par0;
        this.type = par1;
    }

    public ChunkCompileTaskGenerator.Status getStatus() {
        return this.status;
    }

    public RenderChunk getRenderChunk() {
        return this.renderChunk;
    }

    public CompiledChunk getCompiledChunk() {
        return this.compiledChunk;
    }

    public void setCompiledChunk(CompiledChunk par0) {
        this.compiledChunk = par0;
    }

    public RegionRenderCacheBuilder getRegionRenderCacheBuilder() {
        return this.regionRenderCacheBuilder;
    }

    public void setRegionRenderCacheBuilder(RegionRenderCacheBuilder par0) {
        this.regionRenderCacheBuilder = par0;
    }

    public void setStatus(ChunkCompileTaskGenerator.Status par0) {
        this.lock.lock();

        try {
            this.status = par0;
        } finally {
            this.lock.unlock();
        }
    }

    public void finish() {
        this.lock.lock();

        try {
            if (this.type == ChunkCompileTaskGenerator.Type.REBUILD_CHUNK
                && this.status != ChunkCompileTaskGenerator.Status.DONE) {
                this.renderChunk.setNeedsUpdate(true);
            }

            this.finished = true;
            this.status = ChunkCompileTaskGenerator.Status.DONE;

            for (Runnable var2 : this.listFinishRunnables) {
                var2.run();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void addFinishRunnable(Runnable par0) {
        this.lock.lock();

        try {
            this.listFinishRunnables.add(par0);
            if (this.finished) {
                par0.run();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public ReentrantLock getLock() {
        return this.lock;
    }

    public ChunkCompileTaskGenerator.Type getType() {
        return this.type;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public enum Status {
        PENDING,
        COMPILING,
        UPLOADING,
        DONE;
    }

    public enum Type {
        REBUILD_CHUNK,
        RESORT_TRANSPARENCY;
    }
}
