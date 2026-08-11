package net.minecraft.client.renderer.nothirium.engine;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

final class NothiriumChunkDispatcher {
    private final ExecutorService executor;
    private final BlockingQueue<Runnable> renderThreadUploads = new ArrayBlockingQueue<>(64);
    private final AtomicInteger activeTasks = new AtomicInteger();
    private volatile boolean disposed;
    private volatile Throwable workerFailure;

    NothiriumChunkDispatcher() {
        int var1 = Math.max(Runtime.getRuntime().availableProcessors() - 2, 1);
        this.executor = Executors.newFixedThreadPool(
            var1, new ThreadFactoryBuilder().setNameFormat("Nothirium Compiler %d").setDaemon(true).build()
        );
    }

    Future<?> submit(Runnable par0) {
        this.activeTasks.incrementAndGet();
        return this.executor.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    if (!NothiriumChunkDispatcher.this.disposed) {
                        par0.run();
                    }
                } catch (Throwable var5) {
                    NothiriumChunkDispatcher.this.workerFailure = var5;
                } finally {
                    NothiriumChunkDispatcher.this.activeTasks.decrementAndGet();
                }
            }
        });
    }

    void queueUpload(Runnable par0) {
        if (!this.disposed) {
            try {
                this.renderThreadUploads.put(par0);
            } catch (InterruptedException var3) {
                Thread.currentThread().interrupt();
            }
        }
    }

    boolean drainUploads(long par0) {
        if (this.workerFailure != null) {
            Throwable var5 = this.workerFailure;
            this.workerFailure = null;
            throw new RuntimeException("Nothirium chunk compiler failed", var5);
        }

        boolean var3 = false;

        Runnable var4;
        while ((var4 = this.renderThreadUploads.poll()) != null) {
            var4.run();
            var3 = true;
            if (par0 != 0L && System.nanoTime() >= par0) {
                break;
            }
        }

        return var3;
    }

    boolean isIdle() {
        return this.activeTasks.get() == 0 && this.renderThreadUploads.isEmpty();
    }

    String getDebugInfo() {
        return "pC: " + this.activeTasks.get() + ", pU: " + this.renderThreadUploads.size();
    }

    void dispose() {
        this.disposed = true;
        this.executor.shutdownNow();

        try {
            this.executor.awaitTermination(5L, TimeUnit.SECONDS);
        } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
        }

        this.renderThreadUploads.clear();
    }
}
