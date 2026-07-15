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
   private static final ThreadFactory threadFactory = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
   private final List<ChunkRenderWorker> listThreadedWorkers = Lists.newArrayList();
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

   public ChunkRenderDispatcher(int var1) {
      int var2 = Math.max(1, (int)(Runtime.getRuntime().maxMemory() * 0.3) / 10485760);
      int var3 = Math.max(1, MathHelper.clamp_int(Runtime.getRuntime().availableProcessors() - 2, 1, var2 / 5));
      if (var1 < 0) {
         this.countRenderBuilders = MathHelper.clamp_int(var3 * 2, 1, var2);
      } else {
         this.countRenderBuilders = var1;
      }

      for (int var4 = 0; var4 < var3; var4++) {
         ChunkRenderWorker var5 = new ChunkRenderWorker(this);
         Thread var6 = threadFactory.newThread(var5);
         var6.start();
         this.listThreadedWorkers.add(var5);
      }

      this.queueFreeRenderBuilders = Queues.newArrayBlockingQueue(this.countRenderBuilders);

      for (int var7 = 0; var7 < this.countRenderBuilders; var7++) {
         this.queueFreeRenderBuilders.add(new RegionRenderCacheBuilder());
      }

      this.renderWorker = new ChunkRenderWorker(this, new RegionRenderCacheBuilder());
   }

   public String getDebugInfo() {
      return String.format("pC: %03d, pU: %1d, aB: %1d", this.queueChunkUpdates.size(), this.queueChunkUploads.size(), this.queueFreeRenderBuilders.size());
   }

   public boolean runChunkUploads(long var1) {
      boolean var3 = false;

      long var9;
      do {
         boolean var4 = false;
         ListenableFutureTask var5;
         synchronized (this.queueChunkUploads) {
            var5 = this.queueChunkUploads.poll();
         }

         if (var5 != null) {
            var5.run();
            var4 = true;
            var3 = true;
         }

         if (var1 == 0L || !var4) {
            break;
         }

         var9 = var1 - System.nanoTime();
      } while (var9 >= 0L);

      return var3;
   }

   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean updateChunkLater(RenderChunk var1) {
      var1.getLockCompileTask().lock();
      boolean var7 = false /* VF: Semaphore variable */;

      boolean var4;
      try {
         var7 = true;
         final ChunkCompileTaskGenerator var3 = var1.makeCompileTaskChunk();
         var3.addFinishRunnable(new Runnable() {
            @Override
            public void run() {
               ChunkRenderDispatcher.this.queueChunkUpdates.remove(var3);
            }
         });
         var4 = this.queueChunkUpdates.offer(var3);
         if (!var4) {
            var3.finish();
            var7 = false;
         } else {
            var7 = false;
         }
      } finally {
         if (var7) {
            var1.getLockCompileTask().unlock();
         }
      }

      var1.getLockCompileTask().unlock();
      return var4;
   }

   public boolean updateChunkNow(RenderChunk param1) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 1
         // Corpseflower: 1: invokevirtual net/minecraft/client/renderer/chunk/RenderChunk.getLockCompileTask ()Ljava/util/concurrent/locks/ReentrantLock;
         // Corpseflower: 4: invokevirtual java/util/concurrent/locks/ReentrantLock.lock ()V
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 7: aload 1
         // Corpseflower: 8: invokevirtual net/minecraft/client/renderer/chunk/RenderChunk.makeCompileTaskChunk ()Lnet/minecraft/client/renderer/chunk/ChunkCompileTaskGenerator;
         // Corpseflower: b: astore 3
         // Corpseflower: targets: block_3, exception -> block_12
      // Corpseflower: block_3:
         // Corpseflower: 0c: aload 0
         // Corpseflower: 0d: getfield net/minecraft/client/renderer/chunk/ChunkRenderDispatcher.renderWorker Lnet/minecraft/client/renderer/chunk/ChunkRenderWorker;
         // Corpseflower: 10: aload 3
         // Corpseflower: 11: invokevirtual net/minecraft/client/renderer/chunk/ChunkRenderWorker.processTask (Lnet/minecraft/client/renderer/chunk/ChunkCompileTaskGenerator;)V
         // Corpseflower: targets: block_6, exception -> block_11, exception -> block_12
      // Corpseflower: block_6:
         // Corpseflower: 18: aload 1
         // Corpseflower: 19: invokevirtual net/minecraft/client/renderer/chunk/RenderChunk.getLockCompileTask ()Ljava/util/concurrent/locks/ReentrantLock;
         // Corpseflower: 1c: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
         // Corpseflower: 1f: bipush 1
         // Corpseflower: 2e: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_11:
         // Corpseflower: 17: pop
         // Corpseflower: targets: block_6
      // Corpseflower: block_12:
         // Corpseflower: 22: astore 5
         // Corpseflower: 24: aload 1
         // Corpseflower: 25: invokevirtual net/minecraft/client/renderer/chunk/RenderChunk.getLockCompileTask ()Ljava/util/concurrent/locks/ReentrantLock;
         // Corpseflower: 28: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
         // Corpseflower: 2b: aload 5
         // Corpseflower: 2d: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public void stopChunkUpdates() {
      this.clearChunkUpdates();

      while (this.runChunkUploads(0L)) {
      }

      ArrayList var1 = Lists.newArrayList();

      while (var1.size() != this.countRenderBuilders) {
         try {
            var1.add(this.allocateRenderBuilder());
         } catch (InterruptedException var2) {
         }
      }

      this.queueFreeRenderBuilders.addAll(var1);
   }

   public void freeRenderBuilder(RegionRenderCacheBuilder var1) {
      this.queueFreeRenderBuilders.add(var1);
   }

   public RegionRenderCacheBuilder allocateRenderBuilder() throws InterruptedException {
      return this.queueFreeRenderBuilders.take();
   }

   public ChunkCompileTaskGenerator getNextChunkUpdate() throws InterruptedException {
      return this.queueChunkUpdates.take();
   }

   // $VF: Removed empty exception range
   public boolean updateTransparencyLater(RenderChunk var1) {
      var1.getLockCompileTask().lock();

      try {
         final ChunkCompileTaskGenerator var3 = var1.makeCompileTaskTransparency();
         if (var3 != null) {
            var3.addFinishRunnable(new Runnable() {
               @Override
               public void run() {
                  ChunkRenderDispatcher.this.queueChunkUpdates.remove(var3);
               }
            });
            return this.queueChunkUpdates.offer(var3);
         }
      } finally {
         var1.getLockCompileTask().unlock();
      }

      return true;
   }

   public ListenableFuture<Object> uploadChunk(final EnumWorldBlockLayer var1, final WorldRenderer var2, final RenderChunk var3, final CompiledChunk var4) {
      if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
         if (OpenGlHelper.useVbo()) {
            this.uploadVertexBuffer(var2, var3.getVertexBufferByLayer(var1.ordinal()));
         } else {
            this.uploadDisplayList(var2, ((ListedRenderChunk)var3).getDisplayList(var1, var4), var3);
         }

         var2.setTranslation(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask var5 = ListenableFutureTask.create(new Runnable() {
            @Override
            public void run() {
               ChunkRenderDispatcher.this.uploadChunk(var1, var2, var3, var4);
            }
         }, null);
         synchronized (this.queueChunkUploads) {
            this.queueChunkUploads.add(var5);
            return var5;
         }
      }
   }

   private void uploadDisplayList(WorldRenderer var1, int var2, RenderChunk var3) {
      GL11.glNewList(var2, 4864);
      GlStateManager.pushMatrix();
      var3.multModelviewMatrix();
      this.worldVertexUploader.draw(var1);
      GlStateManager.popMatrix();
      GL11.glEndList();
   }

   private void uploadVertexBuffer(WorldRenderer var1, VertexBuffer var2) {
      this.vertexUploader.setVertexBuffer(var2);
      this.vertexUploader.draw(var1);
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
}
