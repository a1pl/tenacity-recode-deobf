package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.optifine.BlockPosM;
import net.optifine.CustomBlockLayers;
import net.optifine.override.ChunkCacheOF;
import net.optifine.reflect.ReflectorForge;
import net.optifine.render.AabbFrame;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

public class RenderChunk {
   private final World world;
   private final RenderGlobal renderGlobal;
   public static int renderChunksUpdated;
   private BlockPos position;
   public CompiledChunk compiledChunk = CompiledChunk.DUMMY;
   private final ReentrantLock lockCompileTask = new ReentrantLock();
   private final ReentrantLock lockCompiledChunk = new ReentrantLock();
   private ChunkCompileTaskGenerator compileTask = null;
   private final Set<TileEntity> setTileEntities = Sets.newHashSet();
   private final int index;
   private final FloatBuffer modelviewMatrix = GLAllocation.createDirectFloatBuffer(16);
   private final VertexBuffer[] vertexBuffers = new VertexBuffer[EnumWorldBlockLayer.values().length];
   public AxisAlignedBB boundingBox;
   private int frameIndex = -1;
   private boolean needsUpdate = true;
   private EnumMap<EnumFacing, BlockPos> mapEnumFacing = null;
   private BlockPos[] positionOffsets16 = new BlockPos[EnumFacing.VALUES.length];
   public static final EnumWorldBlockLayer[] ENUM_WORLD_BLOCK_LAYERS = EnumWorldBlockLayer.values();
   private final EnumWorldBlockLayer[] blockLayersSingle = new EnumWorldBlockLayer[1];
   private final boolean isMipmaps = Config.isMipmaps();
   private boolean playerUpdate = false;
   public int regionX;
   public int regionZ;
   private final RenderChunk[] renderChunksOfset16 = new RenderChunk[6];
   private boolean renderChunksOffset16Updated = false;
   private Chunk chunk;
   private RenderChunk[] renderChunkNeighbours = new RenderChunk[EnumFacing.VALUES.length];
   private RenderChunk[] renderChunkNeighboursValid = new RenderChunk[EnumFacing.VALUES.length];
   private boolean renderChunkNeighboursUpated = false;
   private RenderGlobal.ContainerLocalRenderInformation renderInfo = new RenderGlobal.ContainerLocalRenderInformation(this, (EnumFacing)null, 0);
   public AabbFrame boundingBoxParent;

   public RenderChunk(World var1, RenderGlobal var2, BlockPos var3, int var4) {
      this.world = var1;
      this.renderGlobal = var2;
      this.index = var4;
      if (!var3.equals(this.getPosition())) {
         this.setPosition(var3);
      }

      if (OpenGlHelper.useVbo()) {
         for (int var5 = 0; var5 < EnumWorldBlockLayer.values().length; var5++) {
            this.vertexBuffers[var5] = new VertexBuffer(DefaultVertexFormats.BLOCK);
         }
      }
   }

   public boolean setFrameIndex(int var1) {
      if (this.frameIndex == var1) {
         return false;
      } else {
         this.frameIndex = var1;
         return true;
      }
   }

   public VertexBuffer getVertexBufferByLayer(int var1) {
      return this.vertexBuffers[var1];
   }

   public void setPosition(BlockPos var1) {
      this.stopCompileTask();
      this.position = var1;
      this.regionX = var1.getX() >> 8 << 8;
      this.regionZ = var1.getZ() >> 8 << 8;
      this.boundingBox = new AxisAlignedBB(var1, var1.add(16, 16, 16));
      this.initModelviewMatrix();

      for (int var3 = 0; var3 < this.positionOffsets16.length; var3++) {
         this.positionOffsets16[var3] = null;
      }

      this.renderChunksOffset16Updated = false;
      this.renderChunkNeighboursUpated = false;

      for (int var5 = 0; var5 < this.renderChunkNeighbours.length; var5++) {
         RenderChunk var4 = this.renderChunkNeighbours[var5];
         if (var4 != null) {
            var4.renderChunkNeighboursUpated = false;
         }
      }

      this.chunk = null;
      this.boundingBoxParent = null;
   }

   public void resortTransparency(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = var4.getCompiledChunk();
      if (var5.getState() != null && !var5.isLayerEmpty(EnumWorldBlockLayer.TRANSLUCENT)) {
         WorldRenderer var6 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT);
         this.preRenderBlocks(var6, this.position);
         var6.setVertexState(var5.getState());
         this.postRenderBlocks(EnumWorldBlockLayer.TRANSLUCENT, var1, var2, var3, var6, var5);
      }
   }

   public void rebuildChunk(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = new CompiledChunk();
      BlockPos var7 = new BlockPos(this.position);
      BlockPos var8 = var7.add(15, 15, 15);
      var4.getLock().lock();

      try {
         if (var4.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
            return;
         }

         var4.setCompiledChunk(var5);
      } finally {
         var4.getLock().unlock();
      }

      VisGraph var9 = new VisGraph();
      HashSet var10 = Sets.newHashSet();
      if (!this.isChunkRegionEmpty(var7)) {
         renderChunksUpdated++;
         ChunkCacheOF var11 = this.makeChunkCacheOF(var7);
         var11.renderStart();
         boolean[] var12 = new boolean[ENUM_WORLD_BLOCK_LAYERS.length];
         BlockRendererDispatcher var13 = Minecraft.getMinecraft().getBlockRendererDispatcher();

         for (Object var15 : BlockPosM.getAllInBoxMutable(var7, var8)) {
            BlockPosM var16 = (BlockPosM)var15;
            IBlockState var17 = var11.getBlockState(var16);
            Block var18 = var17.getBlock();
            if (var18.isOpaqueCube()) {
               var9.func_178606_a(var16);
            }

            if (ReflectorForge.blockHasTileEntity(var17)) {
               TileEntity var19 = var11.getTileEntity(new BlockPos(var16));
               TileEntitySpecialRenderer var20 = TileEntityRendererDispatcher.instance.getSpecialRenderer(var19);
               if (var19 != null && var20 != null) {
                  var5.addTileEntity(var19);
                  if (var20.forceTileEntityRender()) {
                     var10.add(var19);
                  }
               }
            }

            EnumWorldBlockLayer[] var39 = this.blockLayersSingle;
            var39[0] = var18.getBlockLayer();

            for (int var40 = 0; var40 < var39.length; var40++) {
               EnumWorldBlockLayer var21 = var39[var40];
               var21 = this.fixBlockLayer(var17, var21);
               int var22 = var21.ordinal();
               if (var18.getRenderType() != -1) {
                  WorldRenderer var23 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayerId(var22);
                  var23.setBlockLayer(var21);
                  RenderEnv var24 = var23.getRenderEnv(var17, var16);
                  var24.setRegionRenderCacheBuilder(var4.getRegionRenderCacheBuilder());
                  if (!var5.isLayerStarted(var21)) {
                     var5.setLayerStarted(var21);
                     this.preRenderBlocks(var23, var7);
                  }

                  var12[var22] |= var13.renderBlock(var17, var16, var11, var23);
                  if (var24.isOverlaysRendered()) {
                     this.postRenderOverlays(var4.getRegionRenderCacheBuilder(), var5, var12);
                     var24.setOverlaysRendered(false);
                  }
               }
            }
         }

         for (EnumWorldBlockLayer var37 : ENUM_WORLD_BLOCK_LAYERS) {
            if (var12[var37.ordinal()]) {
               var5.setLayerUsed(var37);
            }

            if (var5.isLayerStarted(var37)) {
               if (Config.isShaders()) {
                  SVertexBuilder.calcNormalChunkLayer(var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(var37));
               }

               WorldRenderer var38 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(var37);
               this.postRenderBlocks(var37, var1, var2, var3, var38, var5);
               if (var38.animatedSprites != null) {
                  var5.setAnimatedSprites(var37, (BitSet)var38.animatedSprites.clone());
               }
            } else {
               var5.setAnimatedSprites(var37, (BitSet)null);
            }
         }

         var11.renderFinish();
      }

      var5.setVisibility(var9.computeVisibility());
      this.lockCompileTask.lock();

      try {
         HashSet var32 = Sets.newHashSet(var10);
         HashSet var33 = Sets.newHashSet(this.setTileEntities);
         var32.removeAll(this.setTileEntities);
         var33.removeAll(var10);
         this.setTileEntities.clear();
         this.setTileEntities.addAll(var10);
         this.renderGlobal.updateTileEntities(var33, var32);
      } finally {
         this.lockCompileTask.unlock();
      }
   }

   protected void finishCompileTask() {
      this.lockCompileTask.lock();

      try {
         if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
            this.compileTask.finish();
            this.compileTask = null;
         }
      } finally {
         this.lockCompileTask.unlock();
      }
   }

   public ReentrantLock getLockCompileTask() {
      return this.lockCompileTask;
   }

   public ChunkCompileTaskGenerator makeCompileTaskChunk() {
      this.lockCompileTask.lock();

      ChunkCompileTaskGenerator var1;
      try {
         this.finishCompileTask();
         this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.REBUILD_CHUNK);
         var1 = this.compileTask;
      } finally {
         this.lockCompileTask.unlock();
      }

      return var1;
   }

   public ChunkCompileTaskGenerator makeCompileTaskTransparency() {
      this.lockCompileTask.lock();

      try {
         if (this.compileTask == null || this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.PENDING) {
            if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
               this.compileTask.finish();
               this.compileTask = null;
            }

            this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY);
            this.compileTask.setCompiledChunk(this.compiledChunk);
            return this.compileTask;
         }
      } finally {
         this.lockCompileTask.unlock();
      }

      return null;
   }

   private void preRenderBlocks(WorldRenderer var1, BlockPos var2) {
      var1.begin(7, DefaultVertexFormats.BLOCK);
      if (Config.isRenderRegions()) {
         int var10000 = var2.getX() >> 8 << 8;
         int var5 = var2.getY() >> 8 << 8;
         var10000 = var2.getZ() >> 8 << 8;
         int var4 = this.regionX;
         int var6 = this.regionZ;
         var1.setTranslation(-var4, -var5, -var6);
      } else {
         var1.setTranslation(-var2.getX(), -var2.getY(), -var2.getZ());
      }
   }

   private void postRenderBlocks(EnumWorldBlockLayer var1, float var2, float var3, float var4, WorldRenderer var5, CompiledChunk var6) {
      if (var1 == EnumWorldBlockLayer.TRANSLUCENT && !var6.isLayerEmpty(var1)) {
         var5.sortVertexData(var2, var3, var4);
         var6.setState(var5.getVertexState());
      }

      var5.finishDrawing();
   }

   private void initModelviewMatrix() {
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      GlStateManager.translate(-8.0F, -8.0F, -8.0F);
      GlStateManager.scale(1.000001F, 1.000001F, 1.000001F);
      GlStateManager.translate(8.0F, 8.0F, 8.0F);
      GlStateManager.getFloat(2982, this.modelviewMatrix);
      GlStateManager.popMatrix();
   }

   public void multModelviewMatrix() {
      GlStateManager.multMatrix(this.modelviewMatrix);
   }

   public CompiledChunk getCompiledChunk() {
      return this.compiledChunk;
   }

   public void setCompiledChunk(CompiledChunk var1) {
      this.lockCompiledChunk.lock();

      try {
         this.compiledChunk = var1;
      } finally {
         this.lockCompiledChunk.unlock();
      }
   }

   public void stopCompileTask() {
      this.finishCompileTask();
      this.compiledChunk = CompiledChunk.DUMMY;
   }

   public void deleteGlResources() {
      this.stopCompileTask();

      for (int var1 = 0; var1 < EnumWorldBlockLayer.values().length; var1++) {
         if (this.vertexBuffers[var1] != null) {
            this.vertexBuffers[var1].deleteGlBuffers();
         }
      }
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public void setNeedsUpdate(boolean var1) {
      this.needsUpdate = var1;
      if (var1) {
         if (this.isWorldPlayerUpdate()) {
            this.playerUpdate = true;
         }
      } else {
         this.playerUpdate = false;
      }
   }

   public boolean isNeedsUpdate() {
      return this.needsUpdate;
   }

   public BlockPos getBlockPosOffset16(EnumFacing var1) {
      return this.getPositionOffset16(var1);
   }

   public BlockPos getPositionOffset16(EnumFacing var1) {
      int var2 = var1.getIndex();
      BlockPos var3 = this.positionOffsets16[var2];
      if (var3 == null) {
         var3 = this.getPosition().offset(var1, 16);
         this.positionOffsets16[var2] = var3;
      }

      return var3;
   }

   private boolean isWorldPlayerUpdate() {
      if (this.world instanceof WorldClient) {
         WorldClient var1 = (WorldClient)this.world;
         return var1.isPlayerUpdate();
      } else {
         return false;
      }
   }

   public boolean isPlayerUpdate() {
      return this.playerUpdate;
   }

   protected RegionRenderCache createRegionRenderCache(World var1, BlockPos var2, BlockPos var3, int var4) {
      return new RegionRenderCache(var1, var2, var3, var4);
   }

   private EnumWorldBlockLayer fixBlockLayer(IBlockState var1, EnumWorldBlockLayer var2) {
      if (CustomBlockLayers.isActive()) {
         EnumWorldBlockLayer var3 = CustomBlockLayers.getRenderLayer(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (this.isMipmaps) {
         if (var2 == EnumWorldBlockLayer.CUTOUT) {
            Block var4 = var1.getBlock();
            if (var4 instanceof BlockRedstoneWire) {
               return var2;
            }

            if (var4 instanceof BlockCactus) {
               return var2;
            }

            return EnumWorldBlockLayer.CUTOUT_MIPPED;
         }
      } else if (var2 == EnumWorldBlockLayer.CUTOUT_MIPPED) {
         return EnumWorldBlockLayer.CUTOUT;
      }

      return var2;
   }

   private void postRenderOverlays(RegionRenderCacheBuilder var1, CompiledChunk var2, boolean[] var3) {
      this.postRenderOverlay(EnumWorldBlockLayer.CUTOUT, var1, var2, var3);
      this.postRenderOverlay(EnumWorldBlockLayer.CUTOUT_MIPPED, var1, var2, var3);
      this.postRenderOverlay(EnumWorldBlockLayer.TRANSLUCENT, var1, var2, var3);
   }

   private void postRenderOverlay(EnumWorldBlockLayer var1, RegionRenderCacheBuilder var2, CompiledChunk var3, boolean[] var4) {
      WorldRenderer var5 = var2.getWorldRendererByLayer(var1);
      if (var5.isDrawing()) {
         var3.setLayerStarted(var1);
         var4[var1.ordinal()] = true;
      }
   }

   private ChunkCacheOF makeChunkCacheOF(BlockPos var1) {
      BlockPos var2 = var1.add(-1, -1, -1);
      BlockPos var3 = var1.add(16, 16, 16);
      RegionRenderCache var4 = this.createRegionRenderCache(this.world, var2, var3, 1);
      return new ChunkCacheOF(var4, var2, var3, 1);
   }

   public RenderChunk getRenderChunkOffset16(ViewFrustum var1, EnumFacing var2) {
      if (!this.renderChunksOffset16Updated) {
         for (int var3 = 0; var3 < EnumFacing.VALUES.length; var3++) {
            EnumFacing var4 = EnumFacing.VALUES[var3];
            BlockPos var5 = this.getBlockPosOffset16(var4);
            this.renderChunksOfset16[var3] = var1.getRenderChunk(var5);
         }

         this.renderChunksOffset16Updated = true;
      }

      return this.renderChunksOfset16[var2.ordinal()];
   }

   public Chunk getChunk() {
      return this.getChunk(this.position);
   }

   private Chunk getChunk(BlockPos var1) {
      Chunk var2 = this.chunk;
      if (var2 != null && var2.isLoaded()) {
         return var2;
      } else {
         var2 = this.world.getChunkFromBlockCoords(var1);
         this.chunk = var2;
         return var2;
      }
   }

   public boolean isChunkRegionEmpty() {
      return this.isChunkRegionEmpty(this.position);
   }

   private boolean isChunkRegionEmpty(BlockPos var1) {
      int var2 = var1.getY();
      int var3 = var2 + 15;
      return this.getChunk(var1).getAreLevelsEmpty(var2, var3);
   }

   public void setRenderChunkNeighbour(EnumFacing var1, RenderChunk var2) {
      this.renderChunkNeighbours[var1.ordinal()] = var2;
      this.renderChunkNeighboursValid[var1.ordinal()] = var2;
   }

   public RenderChunk getRenderChunkNeighbour(EnumFacing var1) {
      if (!this.renderChunkNeighboursUpated) {
         this.updateRenderChunkNeighboursValid();
      }

      return this.renderChunkNeighboursValid[var1.ordinal()];
   }

   public RenderGlobal.ContainerLocalRenderInformation getRenderInfo() {
      return this.renderInfo;
   }

   private void updateRenderChunkNeighboursValid() {
      int var1 = this.getPosition().getX();
      int var2 = this.getPosition().getZ();
      int var3 = EnumFacing.NORTH.ordinal();
      int var4 = EnumFacing.SOUTH.ordinal();
      int var5 = EnumFacing.WEST.ordinal();
      int var6 = EnumFacing.EAST.ordinal();
      this.renderChunkNeighboursValid[var3] = this.renderChunkNeighbours[var3].getPosition().getZ() == var2 - 16 ? this.renderChunkNeighbours[var3] : null;
      this.renderChunkNeighboursValid[var4] = this.renderChunkNeighbours[var4].getPosition().getZ() == var2 + 16 ? this.renderChunkNeighbours[var4] : null;
      this.renderChunkNeighboursValid[var5] = this.renderChunkNeighbours[var5].getPosition().getX() == var1 - 16 ? this.renderChunkNeighbours[var5] : null;
      this.renderChunkNeighboursValid[var6] = this.renderChunkNeighbours[var6].getPosition().getX() == var1 + 16 ? this.renderChunkNeighbours[var6] : null;
      this.renderChunkNeighboursUpated = true;
   }

   public boolean isBoundingBoxInFrustum(ICamera var1, int var2) {
      return this.getBoundingBoxParent().isBoundingBoxInFrustumFully(var1, var2) ? true : var1.isBoundingBoxInFrustum(this.boundingBox);
   }

   public AabbFrame getBoundingBoxParent() {
      if (this.boundingBoxParent == null) {
         BlockPos var1 = this.getPosition();
         int var2 = var1.getX();
         int var3 = var1.getY();
         int var4 = var1.getZ();
         int var6 = var2 >> 5 << 5;
         int var7 = var3 >> 5 << 5;
         int var8 = var4 >> 5 << 5;
         if (var6 != var2 || var7 != var3 || var8 != var4) {
            AabbFrame var9 = this.renderGlobal.getRenderChunk(new BlockPos(var6, var7, var8)).getBoundingBoxParent();
            if (var9 != null && var9.minX == var6 && var9.minY == var7 && var9.minZ == var8) {
               this.boundingBoxParent = var9;
            }
         }

         if (this.boundingBoxParent == null) {
            byte var10 = 32;
            this.boundingBoxParent = new AabbFrame(var6, var7, var8, var6 + var10, var7 + var10, var8 + var10);
         }
      }

      return this.boundingBoxParent;
   }

   @Override
   public String toString() {
      return "pos: " + this.getPosition() + ", frameIndex: " + this.frameIndex;
   }
}
