package net.minecraft.world;

import a.core.util.C325;
import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ITickable;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3;
import net.minecraft.village.VillageCollection;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldInfo;

public abstract class World implements IBlockAccess {
   private int seaLevel = 63;
   protected boolean scheduledUpdatesAreImmediate;
   public final List<Entity> loadedEntityList = Lists.newArrayList();
   protected final List<Entity> unloadedEntityList = Lists.newArrayList();
   public final List<TileEntity> loadedTileEntityList = Lists.newArrayList();
   public final List<TileEntity> tickableTileEntities = Lists.newArrayList();
   private final List<TileEntity> addedTileEntityList = Lists.newArrayList();
   private final List<TileEntity> tileEntitiesToBeRemoved = Lists.newArrayList();
   public final List<EntityPlayer> playerEntities = Lists.newArrayList();
   public final List<Entity> weatherEffects = Lists.newArrayList();
   protected final IntHashMap entitiesById = new IntHashMap();
   private int skylightSubtracted;
   protected int updateLCG = new Random().nextInt();
   protected float prevRainingStrength;
   protected float rainingStrength;
   protected float prevThunderingStrength;
   protected float thunderingStrength;
   private int lastLightningBolt;
   public final Random rand = new Random();
   public final WorldProvider provider;
   protected List<IWorldAccess> worldAccesses = Lists.newArrayList();
   protected IChunkProvider chunkProvider;
   protected final ISaveHandler saveHandler;
   protected WorldInfo worldInfo;
   protected boolean findingSpawnPoint;
   protected MapStorage mapStorage;
   protected VillageCollection villageCollectionObj;
   public final Profiler theProfiler;
   private final Calendar theCalendar = Calendar.getInstance();
   protected Scoreboard worldScoreboard = new Scoreboard();
   public final boolean isRemote;
   protected Set<ChunkCoordIntPair> activeChunkSet = Sets.newHashSet();
   private int ambientTickCountdown = this.rand.nextInt(12000);
   protected boolean spawnHostileMobs = true;
   protected boolean spawnPeacefulMobs = true;
   private boolean processingLoadedTiles;
   private final WorldBorder worldBorder;
   int[] lightUpdateBlockList = new int[32768];

   protected World(ISaveHandler var1, WorldInfo var2, WorldProvider var3, Profiler var4, boolean var5) {
      this.saveHandler = var1;
      this.theProfiler = var4;
      this.worldInfo = var2;
      this.provider = var3;
      this.isRemote = var5;
      this.worldBorder = var3.getWorldBorder();
   }

   public World init() {
      return this;
   }

   @Override
   public BiomeGenBase getBiomeGenForCoords(BlockPos var1) {
      if (this.isBlockLoaded(var1)) {
         Chunk var2 = this.getChunkFromBlockCoords(var1);

         try {
            return var2.getBiome(var1, this.provider.getWorldChunkManager());
         } catch (Throwable var6) {
            CrashReport var4 = CrashReport.makeCrashReport(var6, "Getting biome");
            CrashReportCategory var5 = var4.makeCategory("Coordinates of biome request");
            var5.addCrashSectionCallable("Location", () -> CrashReportCategory.getCoordinateInfo(var1));
            throw new ReportedException(var4);
         }
      } else {
         return this.provider.getWorldChunkManager().getBiomeGenerator(var1, BiomeGenBase.plains);
      }
   }

   public WorldChunkManager getWorldChunkManager() {
      return this.provider.getWorldChunkManager();
   }

   protected abstract IChunkProvider createChunkProvider();

   public void initialize(WorldSettings var1) {
      this.worldInfo.setServerInitialized(true);
   }

   public void setInitialSpawnLocation() {
      this.setSpawnPoint(new BlockPos(8, 64, 8));
   }

   public Block getGroundAboveSeaLevel(BlockPos var1) {
      BlockPos var2 = new BlockPos(var1.getX(), this.getSeaLevel(), var1.getZ());

      while (!this.isAirBlock(var2.up())) {
         var2 = var2.up();
      }

      return this.getBlockState(var2).getBlock();
   }

   private boolean isValid(BlockPos var1) {
      return var1.getX() >= -30000000 && var1.getZ() >= -30000000 && var1.getX() < 30000000 && var1.getZ() < 30000000 && var1.getY() >= 0 && var1.getY() < 256;
   }

   @Override
   public boolean isAirBlock(BlockPos var1) {
      return this.getBlockState(var1).getBlock().getMaterial() == Material.air;
   }

   public boolean isBlockLoaded(BlockPos var1) {
      return this.isBlockLoaded(var1, true);
   }

   public boolean isBlockLoaded(BlockPos var1, boolean var2) {
      return this.isValid(var1) && this.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4, var2);
   }

   public boolean isAreaLoaded(BlockPos var1, int var2) {
      return this.isAreaLoaded(var1, var2, true);
   }

   public boolean isAreaLoaded(BlockPos var1, int var2, boolean var3) {
      return this.isAreaLoaded(var1.getX() - var2, var1.getY() - var2, var1.getZ() - var2, var1.getX() + var2, var1.getY() + var2, var1.getZ() + var2, var3);
   }

   public boolean isAreaLoaded(BlockPos var1, BlockPos var2) {
      return this.isAreaLoaded(var1, var2, true);
   }

   public boolean isAreaLoaded(BlockPos var1, BlockPos var2, boolean var3) {
      return this.isAreaLoaded(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ(), var3);
   }

   public boolean isAreaLoaded(StructureBoundingBox var1) {
      return this.isAreaLoaded(var1, true);
   }

   public boolean isAreaLoaded(StructureBoundingBox var1, boolean var2) {
      return this.isAreaLoaded(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2);
   }

   private boolean isAreaLoaded(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (var5 >= 0 && var2 < 256) {
         var1 >>= 4;
         var3 >>= 4;
         var4 >>= 4;
         var6 >>= 4;

         for (int var8 = var1; var8 <= var4; var8++) {
            for (int var9 = var3; var9 <= var6; var9++) {
               if (!this.isChunkLoaded(var8, var9, var7)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean isChunkLoaded(int var1, int var2, boolean var3) {
      return this.chunkProvider.chunkExists(var1, var2) && (var3 || !this.chunkProvider.provideChunk(var1, var2).isEmpty());
   }

   public Chunk getChunkFromBlockCoords(BlockPos var1) {
      return this.getChunkFromChunkCoords(var1.getX() >> 4, var1.getZ() >> 4);
   }

   public Chunk getChunkFromChunkCoords(int var1, int var2) {
      return this.chunkProvider.provideChunk(var1, var2);
   }

   public boolean setBlockState(BlockPos var1, IBlockState var2, int var3) {
      if (!this.isValid(var1)) {
         return false;
      } else if (!this.isRemote && this.worldInfo.getTerrainType() == WorldType.DEBUG_WORLD) {
         return false;
      } else {
         Chunk var4 = this.getChunkFromBlockCoords(var1);
         Block var5 = var2.getBlock();
         IBlockState var6 = var4.setBlockState(var1, var2);
         if (var6 == null) {
            return false;
         } else {
            Block var7 = var6.getBlock();
            if (var5.getLightOpacity() != var7.getLightOpacity() || var5.getLightValue() != var7.getLightValue()) {
               this.theProfiler.startSection("checkLight");
               this.checkLight(var1);
               this.theProfiler.endSection();
            }

            if ((var3 & 2) != 0 && (!this.isRemote || (var3 & 4) == 0) && var4.isPopulated()) {
               this.markBlockForUpdate(var1);
            }

            if (!this.isRemote && (var3 & 1) != 0) {
               this.notifyNeighborsRespectDebug(var1, var6.getBlock());
               if (var5.hasComparatorInputOverride()) {
                  this.updateComparatorOutputLevel(var1, var5);
               }
            }

            return true;
         }
      }
   }

   public boolean setBlockToAir(BlockPos var1) {
      return this.setBlockState(var1, Blocks.air.getDefaultState(), 3);
   }

   public boolean destroyBlock(BlockPos var1, boolean var2) {
      return C325.destroyBlock(this, var1, var2);
   }

   public boolean setBlockState(BlockPos var1, IBlockState var2) {
      return this.setBlockState(var1, var2, 3);
   }

   public void markBlockForUpdate(BlockPos var1) {
      for (IWorldAccess var3 : this.worldAccesses) {
         var3.markBlockForUpdate(var1);
      }
   }

   public void notifyNeighborsRespectDebug(BlockPos var1, Block var2) {
      if (this.worldInfo.getTerrainType() != WorldType.DEBUG_WORLD) {
         this.notifyNeighborsOfStateChange(var1, var2);
      }
   }

   public void markBlocksDirtyVertical(int var1, int var2, int var3, int var4) {
      if (var3 > var4) {
         int var5 = var4;
         var4 = var3;
         var3 = var5;
      }

      if (!this.provider.getHasNoSky()) {
         BlockPos.MutableBlockPos var7 = new BlockPos.MutableBlockPos(var1, var3, var2);

         for (int var6 = var3; var6 <= var4; var6++) {
            this.checkLightFor(EnumSkyBlock.SKY, var7.set(var1, var6, var2));
         }
      }

      this.markBlockRangeForRenderUpdate(var1, var3, var2, var1, var4, var2);
   }

   public void markBlockRangeForRenderUpdate(BlockPos var1, BlockPos var2) {
      this.markBlockRangeForRenderUpdate(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ());
   }

   public void markBlockRangeForRenderUpdate(int var1, int var2, int var3, int var4, int var5, int var6) {
      for (IWorldAccess var8 : this.worldAccesses) {
         var8.markBlockRangeForRenderUpdate(var1, var2, var3, var4, var5, var6);
      }
   }

   public void notifyNeighborsOfStateChange(BlockPos var1, Block var2) {
      this.notifyBlockOfStateChange(var1.west(), var2);
      this.notifyBlockOfStateChange(var1.east(), var2);
      this.notifyBlockOfStateChange(var1.down(), var2);
      this.notifyBlockOfStateChange(var1.up(), var2);
      this.notifyBlockOfStateChange(var1.north(), var2);
      this.notifyBlockOfStateChange(var1.south(), var2);
   }

   public void notifyNeighborsOfStateExcept(BlockPos var1, Block var2, EnumFacing var3) {
      if (var3 != EnumFacing.WEST) {
         this.notifyBlockOfStateChange(var1.west(), var2);
      }

      if (var3 != EnumFacing.EAST) {
         this.notifyBlockOfStateChange(var1.east(), var2);
      }

      if (var3 != EnumFacing.DOWN) {
         this.notifyBlockOfStateChange(var1.down(), var2);
      }

      if (var3 != EnumFacing.UP) {
         this.notifyBlockOfStateChange(var1.up(), var2);
      }

      if (var3 != EnumFacing.NORTH) {
         this.notifyBlockOfStateChange(var1.north(), var2);
      }

      if (var3 != EnumFacing.SOUTH) {
         this.notifyBlockOfStateChange(var1.south(), var2);
      }
   }

   public void notifyBlockOfStateChange(BlockPos var1, Block var2) {
      if (!this.isRemote) {
         IBlockState var3 = this.getBlockState(var1);

         try {
            var3.getBlock().onNeighborBlockChange(this, var1, var3, var2);
         } catch (Throwable var7) {
            CrashReport var5 = CrashReport.makeCrashReport(var7, "Exception while updating neighbours");
            CrashReportCategory var6 = var5.makeCategory("Block being updated");
            var6.addCrashSectionCallable("Source block type", () -> {
               try {
                  return String.format("ID #%d (%s // %s)", Block.getIdFromBlock(var2), var2.getUnlocalizedName(), var2.getClass().getCanonicalName());
               } catch (Throwable var1x) {
                  return "ID #" + Block.getIdFromBlock(var2);
               }
            });
            CrashReportCategory.addBlockInfo(var6, var1, var3);
            throw new ReportedException(var5);
         }
      }
   }

   public boolean isBlockTickPending(BlockPos var1, Block var2) {
      return false;
   }

   public boolean canSeeSky(BlockPos var1) {
      return this.getChunkFromBlockCoords(var1).canSeeSky(var1);
   }

   public boolean canBlockSeeSky(BlockPos var1) {
      if (var1.getY() >= this.getSeaLevel()) {
         return this.canSeeSky(var1);
      } else {
         BlockPos var2 = new BlockPos(var1.getX(), this.getSeaLevel(), var1.getZ());
         if (!this.canSeeSky(var2)) {
            return false;
         } else {
            for (BlockPos var4 = var2.down(); var4.getY() > var1.getY(); var4 = var4.down()) {
               Block var3 = this.getBlockState(var4).getBlock();
               if (var3.getLightOpacity() > 0 && !var3.getMaterial().isLiquid()) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int getLight(BlockPos var1) {
      if (var1.getY() < 0) {
         return 0;
      } else {
         if (var1.getY() >= 256) {
            var1 = new BlockPos(var1.getX(), 255, var1.getZ());
         }

         return this.getChunkFromBlockCoords(var1).getLightSubtracted(var1, 0);
      }
   }

   public int getLightFromNeighbors(BlockPos var1) {
      return this.getLight(var1, true);
   }

   public int getLight(BlockPos var1, boolean var2) {
      if (var1.getX() < -30000000 || var1.getZ() < -30000000 || var1.getX() >= 30000000 || var1.getZ() >= 30000000) {
         return 15;
      } else if (var2 && this.getBlockState(var1).getBlock().getUseNeighborBrightness()) {
         BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();
         int var4 = this.getLight(var9.set(var1.getX(), var1.getY() + 1, var1.getZ()), false);
         int var5 = this.getLight(var9.set(var1.getX() + 1, var1.getY(), var1.getZ()), false);
         int var6 = this.getLight(var9.set(var1.getX() - 1, var1.getY(), var1.getZ()), false);
         int var7 = this.getLight(var9.set(var1.getX(), var1.getY(), var1.getZ() + 1), false);
         int var8 = this.getLight(var9.set(var1.getX(), var1.getY(), var1.getZ() - 1), false);
         if (var5 > var4) {
            var4 = var5;
         }

         if (var6 > var4) {
            var4 = var6;
         }

         if (var7 > var4) {
            var4 = var7;
         }

         if (var8 > var4) {
            var4 = var8;
         }

         return var4;
      } else if (var1.getY() < 0) {
         return 0;
      } else {
         if (var1.getY() >= 256) {
            var1 = new BlockPos(var1.getX(), 255, var1.getZ());
         }

         Chunk var3 = this.getChunkFromBlockCoords(var1);
         return var3.getLightSubtracted(var1, this.skylightSubtracted);
      }
   }

   public BlockPos getHeight(BlockPos var1) {
      int var2;
      if (var1.getX() >= -30000000 && var1.getZ() >= -30000000 && var1.getX() < 30000000 && var1.getZ() < 30000000) {
         if (this.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4, true)) {
            var2 = this.getChunkFromChunkCoords(var1.getX() >> 4, var1.getZ() >> 4).getHeightValue(var1.getX() & 15, var1.getZ() & 15);
         } else {
            var2 = 0;
         }
      } else {
         var2 = this.getSeaLevel() + 1;
      }

      return new BlockPos(var1.getX(), var2, var1.getZ());
   }

   public int getChunksLowestHorizon(int var1, int var2) {
      if (var1 >= -30000000 && var2 >= -30000000 && var1 < 30000000 && var2 < 30000000) {
         if (!this.isChunkLoaded(var1 >> 4, var2 >> 4, true)) {
            return 0;
         } else {
            Chunk var3 = this.getChunkFromChunkCoords(var1 >> 4, var2 >> 4);
            return var3.getLowestHeight();
         }
      } else {
         return this.getSeaLevel() + 1;
      }
   }

   public int getLightFromNeighborsFor(EnumSkyBlock var1, BlockPos var2) {
      if (this.provider.getHasNoSky() && var1 == EnumSkyBlock.SKY) {
         return 0;
      } else {
         if (var2.getY() < 0) {
            var2 = new BlockPos(var2.getX(), 0, var2.getZ());
         }

         if (!this.isValid(var2)) {
            return var1.defaultLightValue;
         } else if (!this.isBlockLoaded(var2)) {
            return var1.defaultLightValue;
         } else if (this.getBlockState(var2).getBlock().getUseNeighborBrightness()) {
            BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();
            int var4 = this.getLightFor(var1, var9.set(var2.getX(), var2.getY() + 1, var2.getZ()));
            int var5 = this.getLightFor(var1, var9.set(var2.getX() + 1, var2.getY(), var2.getZ()));
            int var6 = this.getLightFor(var1, var9.set(var2.getX() - 1, var2.getY(), var2.getZ()));
            int var7 = this.getLightFor(var1, var9.set(var2.getX(), var2.getY(), var2.getZ() + 1));
            int var8 = this.getLightFor(var1, var9.set(var2.getX(), var2.getY(), var2.getZ() - 1));
            if (var5 > var4) {
               var4 = var5;
            }

            if (var6 > var4) {
               var4 = var6;
            }

            if (var7 > var4) {
               var4 = var7;
            }

            if (var8 > var4) {
               var4 = var8;
            }

            return var4;
         } else {
            Chunk var3 = this.getChunkFromBlockCoords(var2);
            return var3.getLightFor(var1, var2);
         }
      }
   }

   public int getLightFor(EnumSkyBlock var1, BlockPos var2) {
      if (var2.getY() < 0) {
         var2 = new BlockPos(var2.getX(), 0, var2.getZ());
      }

      if (!this.isValid(var2)) {
         return var1.defaultLightValue;
      } else if (!this.isBlockLoaded(var2)) {
         return var1.defaultLightValue;
      } else {
         Chunk var3 = this.getChunkFromBlockCoords(var2);
         return var3.getLightFor(var1, var2);
      }
   }

   public void setLightFor(EnumSkyBlock var1, BlockPos var2, int var3) {
      if (this.isValid(var2) && this.isBlockLoaded(var2)) {
         Chunk var4 = this.getChunkFromBlockCoords(var2);
         var4.setLightFor(var1, var2, var3);
         this.notifyLightSet(var2);
      }
   }

   public void notifyLightSet(BlockPos var1) {
      for (IWorldAccess var3 : this.worldAccesses) {
         var3.notifyLightSet(var1);
      }
   }

   @Override
   public int getCombinedLight(BlockPos var1, int var2) {
      int var3 = this.getLightFromNeighborsFor(EnumSkyBlock.SKY, var1);
      int var4 = this.getLightFromNeighborsFor(EnumSkyBlock.BLOCK, var1);
      if (var4 < var2) {
         var4 = var2;
      }

      return var3 << 20 | var4 << 4;
   }

   public float getLightBrightness(BlockPos var1) {
      return this.provider.getLightBrightnessTable()[this.getLightFromNeighbors(var1)];
   }

   @Override
   public IBlockState getBlockState(BlockPos var1) {
      if (!this.isValid(var1)) {
         return Blocks.air.getDefaultState();
      } else {
         Chunk var2 = this.getChunkFromBlockCoords(var1);
         return var2.getBlockState(var1);
      }
   }

   public boolean isDaytime() {
      return this.skylightSubtracted < 4;
   }

   public MovingObjectPosition rayTraceBlocks(Vec3 var1, Vec3 var2) {
      return this.rayTraceBlocks(var1, var2, false, false, false);
   }

   public MovingObjectPosition rayTraceBlocks(Vec3 var1, Vec3 var2, boolean var3) {
      return this.rayTraceBlocks(var1, var2, var3, false, false);
   }

   public MovingObjectPosition rayTraceBlocks(Vec3 var1, Vec3 var2, boolean var3, boolean var4, boolean var5) {
      if (Double.isNaN(var1.xCoord) || Double.isNaN(var1.yCoord) || Double.isNaN(var1.zCoord)) {
         return null;
      } else if (!Double.isNaN(var2.xCoord) && !Double.isNaN(var2.yCoord) && !Double.isNaN(var2.zCoord)) {
         int var6 = MathHelper.floor_double(var2.xCoord);
         int var7 = MathHelper.floor_double(var2.yCoord);
         int var8 = MathHelper.floor_double(var2.zCoord);
         int var9 = MathHelper.floor_double(var1.xCoord);
         int var10 = MathHelper.floor_double(var1.yCoord);
         int var11 = MathHelper.floor_double(var1.zCoord);
         BlockPos var12 = new BlockPos(var9, var10, var11);
         IBlockState var13 = this.getBlockState(var12);
         Block var14 = var13.getBlock();
         if ((!var4 || var14.getCollisionBoundingBox(this, var12, var13) != null) && var14.canCollideCheck(var13, var3)) {
            MovingObjectPosition var15 = var14.collisionRayTrace(this, var12, var1, var2);
            if (var15 != null) {
               return var15;
            }
         }

         MovingObjectPosition var43 = null;
         int var16 = 200;

         while (var16-- >= 0) {
            if (Double.isNaN(var1.xCoord) || Double.isNaN(var1.yCoord) || Double.isNaN(var1.zCoord)) {
               return null;
            }

            if (var9 == var6 && var10 == var7 && var11 == var8) {
               return var5 ? var43 : null;
            }

            boolean var17 = true;
            boolean var18 = true;
            boolean var19 = true;
            double var20 = 999.0;
            double var22 = 999.0;
            double var24 = 999.0;
            if (var6 > var9) {
               var20 = var9 + 1.0;
            } else if (var6 < var9) {
               var20 = var9 + 0.0;
            } else {
               var17 = false;
            }

            if (var7 > var10) {
               var22 = var10 + 1.0;
            } else if (var7 < var10) {
               var22 = var10 + 0.0;
            } else {
               var18 = false;
            }

            if (var8 > var11) {
               var24 = var11 + 1.0;
            } else if (var8 < var11) {
               var24 = var11 + 0.0;
            } else {
               var19 = false;
            }

            double var26 = 999.0;
            double var28 = 999.0;
            double var30 = 999.0;
            double var32 = var2.xCoord - var1.xCoord;
            double var34 = var2.yCoord - var1.yCoord;
            double var36 = var2.zCoord - var1.zCoord;
            if (var17) {
               var26 = (var20 - var1.xCoord) / var32;
            }

            if (var18) {
               var28 = (var22 - var1.yCoord) / var34;
            }

            if (var19) {
               var30 = (var24 - var1.zCoord) / var36;
            }

            if (var26 == -0.0) {
               var26 = -1.0E-4;
            }

            if (var28 == -0.0) {
               var28 = -1.0E-4;
            }

            if (var30 == -0.0) {
               var30 = -1.0E-4;
            }

            EnumFacing var38;
            if (var26 < var28 && var26 < var30) {
               var38 = var6 > var9 ? EnumFacing.WEST : EnumFacing.EAST;
               var1 = new Vec3(var20, var1.yCoord + var34 * var26, var1.zCoord + var36 * var26);
            } else if (var28 < var30) {
               var38 = var7 > var10 ? EnumFacing.DOWN : EnumFacing.UP;
               var1 = new Vec3(var1.xCoord + var32 * var28, var22, var1.zCoord + var36 * var28);
            } else {
               var38 = var8 > var11 ? EnumFacing.NORTH : EnumFacing.SOUTH;
               var1 = new Vec3(var1.xCoord + var32 * var30, var1.yCoord + var34 * var30, var24);
            }

            var9 = MathHelper.floor_double(var1.xCoord) - (var38 == EnumFacing.EAST ? 1 : 0);
            var10 = MathHelper.floor_double(var1.yCoord) - (var38 == EnumFacing.UP ? 1 : 0);
            var11 = MathHelper.floor_double(var1.zCoord) - (var38 == EnumFacing.SOUTH ? 1 : 0);
            var12 = new BlockPos(var9, var10, var11);
            IBlockState var39 = this.getBlockState(var12);
            Block var40 = var39.getBlock();
            if (!var4 || var40.getCollisionBoundingBox(this, var12, var39) != null) {
               if (var40.canCollideCheck(var39, var3)) {
                  MovingObjectPosition var41 = var40.collisionRayTrace(this, var12, var1, var2);
                  if (var41 != null) {
                     return var41;
                  }
               } else {
                  var43 = new MovingObjectPosition(MovingObjectPosition.MovingObjectType.MISS, var1, var38, var12);
               }
            }
         }

         return var5 ? var43 : null;
      } else {
         return null;
      }
   }

   public void playSoundAtEntity(Entity var1, String var2, float var3, float var4) {
      for (IWorldAccess var6 : this.worldAccesses) {
         var6.playSound(var2, var1.posX, var1.posY, var1.posZ, var3, var4);
      }
   }

   public void playSoundToNearExcept(EntityPlayer var1, String var2, float var3, float var4) {
      for (IWorldAccess var6 : this.worldAccesses) {
         var6.playSoundToNearExcept(var1, var2, var1.posX, var1.posY, var1.posZ, var3, var4);
      }
   }

   public void playSoundEffect(double var1, double var3, double var5, String var7, float var8, float var9) {
      for (IWorldAccess var11 : this.worldAccesses) {
         var11.playSound(var7, var1, var3, var5, var8, var9);
      }
   }

   public void playSound(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
   }

   public void playRecord(BlockPos var1, String var2) {
      for (IWorldAccess var4 : this.worldAccesses) {
         var4.playRecord(var2, var1);
      }
   }

   public void spawnParticle(EnumParticleTypes var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.spawnParticle(var1.getParticleID(), var1.getShouldIgnoreRange(), var2, var4, var6, var8, var10, var12, var14);
   }

   public void spawnParticle(EnumParticleTypes var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      this.spawnParticle(var1.getParticleID(), var1.getShouldIgnoreRange() | var2, var3, var5, var7, var9, var11, var13, var15);
   }

   private void spawnParticle(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      for (IWorldAccess var17 : this.worldAccesses) {
         var17.spawnParticle(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      }
   }

   public boolean addWeatherEffect(Entity var1) {
      this.weatherEffects.add(var1);
      return true;
   }

   public boolean spawnEntityInWorld(Entity var1) {
      int var2 = MathHelper.floor_double(var1.posX / 16.0);
      int var3 = MathHelper.floor_double(var1.posZ / 16.0);
      boolean var4 = var1.forceSpawn;
      if (var1 instanceof EntityPlayer) {
         var4 = true;
      }

      if (!var4 && !this.isChunkLoaded(var2, var3, true)) {
         return false;
      } else {
         if (var1 instanceof EntityPlayer) {
            EntityPlayer var5 = (EntityPlayer)var1;
            this.playerEntities.add(var5);
            this.updateAllPlayersSleepingFlag();
         }

         this.getChunkFromChunkCoords(var2, var3).addEntity(var1);
         this.loadedEntityList.add(var1);
         this.onEntityAdded(var1);
         return true;
      }
   }

   protected void onEntityAdded(Entity var1) {
      for (IWorldAccess var3 : this.worldAccesses) {
         var3.onEntityAdded(var1);
      }
   }

   protected void onEntityRemoved(Entity var1) {
      for (IWorldAccess var3 : this.worldAccesses) {
         var3.onEntityRemoved(var1);
      }
   }

   public void removeEntity(Entity var1) {
      if (var1.riddenByEntity != null) {
         var1.riddenByEntity.mountEntity(null);
      }

      if (var1.ridingEntity != null) {
         var1.mountEntity(null);
      }

      var1.setDead();
      if (var1 instanceof EntityPlayer) {
         this.playerEntities.remove(var1);
         this.updateAllPlayersSleepingFlag();
         this.onEntityRemoved(var1);
      }
   }

   public void removePlayerEntityDangerously(Entity var1) {
      var1.setDead();
      if (var1 instanceof EntityPlayer) {
         this.playerEntities.remove(var1);
         this.updateAllPlayersSleepingFlag();
      }

      int var2 = var1.chunkCoordX;
      int var3 = var1.chunkCoordZ;
      if (var1.addedToChunk && this.isChunkLoaded(var2, var3, true)) {
         this.getChunkFromChunkCoords(var2, var3).removeEntity(var1);
      }

      this.loadedEntityList.remove(var1);
      this.onEntityRemoved(var1);
   }

   public void addWorldAccess(IWorldAccess var1) {
      this.worldAccesses.add(var1);
   }

   public void removeWorldAccess(IWorldAccess var1) {
      this.worldAccesses.remove(var1);
   }

   public List<AxisAlignedBB> getCollidingBoundingBoxes(Entity var1, AxisAlignedBB var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = MathHelper.floor_double(var2.minX);
      int var5 = MathHelper.floor_double(var2.maxX + 1.0);
      int var6 = MathHelper.floor_double(var2.minY);
      int var7 = MathHelper.floor_double(var2.maxY + 1.0);
      int var8 = MathHelper.floor_double(var2.minZ);
      int var9 = MathHelper.floor_double(var2.maxZ + 1.0);
      WorldBorder var10 = this.getWorldBorder();
      boolean var11 = var1.isOutsideBorder();
      boolean var12 = this.isInsideBorder(var10, var1);
      IBlockState var13 = Blocks.stone.getDefaultState();
      BlockPos.MutableBlockPos var14 = new BlockPos.MutableBlockPos();

      for (int var15 = var4; var15 < var5; var15++) {
         for (int var16 = var8; var16 < var9; var16++) {
            if (this.isBlockLoaded(var14.set(var15, 64, var16))) {
               for (int var17 = var6 - 1; var17 < var7; var17++) {
                  var14.set(var15, var17, var16);
                  if (var11 && var12) {
                     var1.setOutsideBorder(false);
                  } else if (!var11 && !var12) {
                     var1.setOutsideBorder(true);
                  }

                  IBlockState var18 = var13;
                  if (var10.contains(var14) || !var12) {
                     var18 = this.getBlockState(var14);
                  }

                  var18.getBlock().addCollisionBoxesToList(this, var14, var18, var2, var3, var1);
               }
            }
         }
      }

      if (!(var1 instanceof EntityTNTPrimed) && !(var1 instanceof EntityFallingBlock) && !(var1 instanceof EntityItem) && !(var1 instanceof EntityFX)) {
         List var20 = this.getEntitiesWithinAABBExcludingEntity(var1, var2.expand(0.25, 0.25, 0.25));

         for (int var21 = 0; var21 < var20.size(); var21++) {
            if (var1.riddenByEntity != var20 && var1.ridingEntity != var20) {
               AxisAlignedBB var19 = ((Entity)var20.get(var21)).getCollisionBoundingBox();
               if (var19 != null && var19.intersectsWith(var2)) {
                  var3.add(var19);
               }

               var19 = var1.getCollisionBox((Entity)var20.get(var21));
               if (var19 != null && var19.intersectsWith(var2)) {
                  var3.add(var19);
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public boolean isInsideBorder(WorldBorder var1, Entity var2) {
      double var3 = var1.minX();
      double var5 = var1.minZ();
      double var7 = var1.maxX();
      double var9 = var1.maxZ();
      if (var2.isOutsideBorder()) {
         var3++;
         var5++;
         var7--;
         var9--;
      } else {
         var3--;
         var5--;
         var7++;
         var9++;
      }

      return var2.posX > var3 && var2.posX < var7 && var2.posZ > var5 && var2.posZ < var9;
   }

   public List<AxisAlignedBB> getCollisionBoxes(AxisAlignedBB var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = MathHelper.floor_double(var1.minX);
      int var4 = MathHelper.floor_double(var1.maxX + 1.0);
      int var5 = MathHelper.floor_double(var1.minY);
      int var6 = MathHelper.floor_double(var1.maxY + 1.0);
      int var7 = MathHelper.floor_double(var1.minZ);
      int var8 = MathHelper.floor_double(var1.maxZ + 1.0);
      BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var7; var11 < var8; var11++) {
            if (this.isBlockLoaded(var9.set(var10, 64, var11))) {
               for (int var12 = var5 - 1; var12 < var6; var12++) {
                  var9.set(var10, var12, var11);
                  IBlockState var13;
                  if (var10 >= -30000000 && var10 < 30000000 && var11 >= -30000000 && var11 < 30000000) {
                     var13 = this.getBlockState(var9);
                  } else {
                     var13 = Blocks.bedrock.getDefaultState();
                  }

                  var13.getBlock().addCollisionBoxesToList(this, var9, var13, var1, var2, null);
               }
            }
         }
      }

      return var2;
   }

   public int calculateSkylightSubtracted(float var1) {
      float var2 = this.getCelestialAngle(var1);
      float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
      var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)(var3 * (1.0 - this.getRainStrength(var1) * 5.0F / 16.0));
      var3 = (float)(var3 * (1.0 - this.getThunderStrength(var1) * 5.0F / 16.0));
      var3 = 1.0F - var3;
      return (int)(var3 * 11.0F);
   }

   public float getSunBrightness(float var1) {
      float var2 = this.getCelestialAngle(var1);
      float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
      var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)(var3 * (1.0 - this.getRainStrength(var1) * 5.0F / 16.0));
      var3 = (float)(var3 * (1.0 - this.getThunderStrength(var1) * 5.0F / 16.0));
      return var3 * 0.8F + 0.2F;
   }

   public Vec3 getSkyColor(Entity var1, float var2) {
      float var3 = this.getCelestialAngle(var2);
      float var4 = MathHelper.cos(var3 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var4 = MathHelper.clamp_float(var4, 0.0F, 1.0F);
      int var5 = MathHelper.floor_double(var1.posX);
      int var6 = MathHelper.floor_double(var1.posY);
      int var7 = MathHelper.floor_double(var1.posZ);
      BlockPos var8 = new BlockPos(var5, var6, var7);
      BiomeGenBase var9 = this.getBiomeGenForCoords(var8);
      float var10 = var9.getFloatTemperature(var8);
      int var11 = var9.getSkyColorByTemp(var10);
      float var12 = (var11 >> 16 & 0xFF) / 255.0F;
      float var13 = (var11 >> 8 & 0xFF) / 255.0F;
      float var14 = (var11 & 0xFF) / 255.0F;
      var12 *= var4;
      var13 *= var4;
      var14 *= var4;
      float var15 = this.getRainStrength(var2);
      if (var15 > 0.0F) {
         float var16 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.6F;
         float var17 = 1.0F - var15 * 0.75F;
         var12 = var12 * var17 + var16 * (1.0F - var17);
         var13 = var13 * var17 + var16 * (1.0F - var17);
         var14 = var14 * var17 + var16 * (1.0F - var17);
      }

      float var23 = this.getThunderStrength(var2);
      if (var23 > 0.0F) {
         float var24 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.2F;
         float var18 = 1.0F - var23 * 0.75F;
         var12 = var12 * var18 + var24 * (1.0F - var18);
         var13 = var13 * var18 + var24 * (1.0F - var18);
         var14 = var14 * var18 + var24 * (1.0F - var18);
      }

      if (this.lastLightningBolt > 0) {
         float var25 = this.lastLightningBolt - var2;
         if (var25 > 1.0F) {
            var25 = 1.0F;
         }

         var25 *= 0.45F;
         var12 = var12 * (1.0F - var25) + 0.8F * var25;
         var13 = var13 * (1.0F - var25) + 0.8F * var25;
         var14 = var14 * (1.0F - var25) + var25;
      }

      return new Vec3(var12, var13, var14);
   }

   public float getCelestialAngle(float var1) {
      return this.provider.calculateCelestialAngle(this.worldInfo.getWorldTime(), var1);
   }

   public int getMoonPhase() {
      return this.provider.getMoonPhase(this.worldInfo.getWorldTime());
   }

   public float getCurrentMoonPhaseFactor() {
      return WorldProvider.moonPhaseFactors[this.provider.getMoonPhase(this.worldInfo.getWorldTime())];
   }

   public float getCelestialAngleRadians(float var1) {
      float var2 = this.getCelestialAngle(var1);
      return var2 * (float) Math.PI * 2.0F;
   }

   public Vec3 getCloudColour(float var1) {
      float var2 = this.getCelestialAngle(var1);
      float var3 = MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
      float var6 = 1.0F;
      float var7 = 1.0F;
      float var8 = 1.0F;
      float var9 = this.getRainStrength(var1);
      if (var9 > 0.0F) {
         float var10 = 0.6F;
         float var11 = 1.0F - var9 * 0.95F;
         var6 = var6 * var11 + var10 * (1.0F - var11);
         var7 = var7 * var11 + var10 * (1.0F - var11);
         var8 = var8 * var11 + var10 * (1.0F - var11);
      }

      var6 *= var3 * 0.9F + 0.1F;
      var7 *= var3 * 0.9F + 0.1F;
      var8 *= var3 * 0.85F + 0.15F;
      float var17 = this.getThunderStrength(var1);
      if (var17 > 0.0F) {
         float var18 = (var6 * 0.3F + var7 * 0.59F + var8 * 0.11F) * 0.2F;
         float var12 = 1.0F - var17 * 0.95F;
         var6 = var6 * var12 + var18 * (1.0F - var12);
         var7 = var7 * var12 + var18 * (1.0F - var12);
         var8 = var8 * var12 + var18 * (1.0F - var12);
      }

      return new Vec3(var6, var7, var8);
   }

   public Vec3 getFogColor(float var1) {
      float var2 = this.getCelestialAngle(var1);
      return this.provider.getFogColor(var2, var1);
   }

   public BlockPos getPrecipitationHeight(BlockPos var1) {
      return this.getChunkFromBlockCoords(var1).getPrecipitationHeight(var1);
   }

   public BlockPos getTopSolidOrLiquidBlock(BlockPos var1) {
      Chunk var2 = this.getChunkFromBlockCoords(var1);
      BlockPos var3 = new BlockPos(var1.getX(), var2.getTopFilledSegment() + 16, var1.getZ());

      while (var3.getY() >= 0) {
         BlockPos var4 = var3.down();
         Material var5 = var2.getBlock(var4).getMaterial();
         if (var5.blocksMovement() && var5 != Material.leaves) {
            break;
         }

         var3 = var4;
      }

      return var3;
   }

   public float getStarBrightness(float var1) {
      float var2 = this.getCelestialAngle(var1);
      float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
      var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
      return var3 * var3 * 0.5F;
   }

   public void scheduleUpdate(BlockPos var1, Block var2, int var3) {
   }

   public void updateBlockTick(BlockPos var1, Block var2, int var3, int var4) {
   }

   public void scheduleBlockUpdate(BlockPos var1, Block var2, int var3, int var4) {
   }

   public void updateEntities() {
      this.theProfiler.startSection("entities");
      this.theProfiler.startSection("global");

      for (int var1 = 0; var1 < this.weatherEffects.size(); var1++) {
         Entity var2 = this.weatherEffects.get(var1);

         try {
            var2.ticksExisted++;
            var2.onUpdate();
         } catch (Throwable var9) {
            CrashReport var4 = CrashReport.makeCrashReport(var9, "Ticking entity");
            CrashReportCategory var5 = var4.makeCategory("Entity being ticked");
            if (var2 == null) {
               var5.addCrashSection("Entity", "~~NULL~~");
            } else {
               var2.addEntityCrashInfo(var5);
            }

            throw new ReportedException(var4);
         }

         if (var2.isDead) {
            this.weatherEffects.remove(var1--);
         }
      }

      this.theProfiler.endStartSection("remove");
      this.loadedEntityList.removeAll(this.unloadedEntityList);

      for (Entity var14 : this.unloadedEntityList) {
         int var3 = var14.chunkCoordX;
         int var22 = var14.chunkCoordZ;
         if (var14.addedToChunk && this.isChunkLoaded(var3, var22, true)) {
            this.getChunkFromChunkCoords(var3, var22).removeEntity(var14);
         }
      }

      for (Entity var15 : this.unloadedEntityList) {
         this.onEntityRemoved(var15);
      }

      this.unloadedEntityList.clear();
      this.theProfiler.endStartSection("regular");

      for (int var12 = 0; var12 < this.loadedEntityList.size(); var12++) {
         Entity var16 = this.loadedEntityList.get(var12);
         if (var16.ridingEntity != null) {
            if (!var16.ridingEntity.isDead && var16.ridingEntity.riddenByEntity == var16) {
               continue;
            }

            var16.ridingEntity.riddenByEntity = null;
            var16.ridingEntity = null;
         }

         this.theProfiler.startSection("tick");
         if (!var16.isDead) {
            try {
               this.updateEntity(var16);
            } catch (Throwable var8) {
               CrashReport var23 = CrashReport.makeCrashReport(var8, "Ticking entity");
               CrashReportCategory var25 = var23.makeCategory("Entity being ticked");
               var16.addEntityCrashInfo(var25);
               throw new ReportedException(var23);
            }
         }

         this.theProfiler.endSection();
         this.theProfiler.startSection("remove");
         if (var16.isDead) {
            int var19 = var16.chunkCoordX;
            int var24 = var16.chunkCoordZ;
            if (var16.addedToChunk && this.isChunkLoaded(var19, var24, true)) {
               this.getChunkFromChunkCoords(var19, var24).removeEntity(var16);
            }

            this.loadedEntityList.remove(var12--);
            this.onEntityRemoved(var16);
         }

         this.theProfiler.endSection();
      }

      this.theProfiler.endStartSection("blockEntities");
      this.processingLoadedTiles = true;
      Iterator var13 = this.tickableTileEntities.iterator();

      while (var13.hasNext()) {
         TileEntity var17 = (TileEntity)var13.next();
         if (!var17.isInvalid() && var17.hasWorldObj()) {
            BlockPos var20 = var17.getPos();
            if (this.isBlockLoaded(var20) && this.worldBorder.contains(var20)) {
               try {
                  ((ITickable)var17).update();
               } catch (Throwable var7) {
                  CrashReport var26 = CrashReport.makeCrashReport(var7, "Ticking block entity");
                  CrashReportCategory var6 = var26.makeCategory("Block entity being ticked");
                  var17.addInfoToCrashReport(var6);
                  throw new ReportedException(var26);
               }
            }
         }

         if (var17.isInvalid()) {
            var13.remove();
            this.loadedTileEntityList.remove(var17);
            if (this.isBlockLoaded(var17.getPos())) {
               this.getChunkFromBlockCoords(var17.getPos()).removeTileEntity(var17.getPos());
            }
         }
      }

      this.processingLoadedTiles = false;
      if (!this.tileEntitiesToBeRemoved.isEmpty()) {
         this.tickableTileEntities.removeAll(this.tileEntitiesToBeRemoved);
         this.loadedTileEntityList.removeAll(this.tileEntitiesToBeRemoved);
         this.tileEntitiesToBeRemoved.clear();
      }

      this.theProfiler.endStartSection("pendingBlockEntities");
      if (!this.addedTileEntityList.isEmpty()) {
         for (TileEntity var21 : this.addedTileEntityList) {
            if (!var21.isInvalid()) {
               if (!this.loadedTileEntityList.contains(var21)) {
                  this.addTileEntity(var21);
               }

               if (this.isBlockLoaded(var21.getPos())) {
                  this.getChunkFromBlockCoords(var21.getPos()).addTileEntity(var21.getPos(), var21);
               }

               this.markBlockForUpdate(var21.getPos());
            }
         }

         this.addedTileEntityList.clear();
      }

      this.theProfiler.endSection();
      this.theProfiler.endSection();
   }

   public void addTileEntity(TileEntity var1) {
      if (var1 instanceof ITickable) {
         this.tickableTileEntities.add(var1);
      }
   }

   public void addTileEntities(Collection<TileEntity> var1) {
      if (this.processingLoadedTiles) {
         this.addedTileEntityList.addAll(var1);
      } else {
         for (TileEntity var3 : var1) {
            this.loadedTileEntityList.add(var3);
            if (var3 instanceof ITickable) {
               this.tickableTileEntities.add(var3);
            }
         }
      }
   }

   public void updateEntity(Entity var1) {
      this.updateEntityWithOptionalForce(var1, true);
   }

   public void updateEntityWithOptionalForce(Entity var1, boolean var2) {
      int var3 = MathHelper.floor_double(var1.posX);
      int var4 = MathHelper.floor_double(var1.posZ);
      if (!var2 || this.isAreaLoaded(var3 - 32, 0, var4 - 32, var3 + 32, 0, var4 + 32, true)) {
         var1.lastTickPosX = var1.posX;
         var1.lastTickPosY = var1.posY;
         var1.lastTickPosZ = var1.posZ;
         var1.prevRotationYaw = var1.rotationYaw;
         var1.prevRotationPitch = var1.rotationPitch;
         if (var2 && var1.addedToChunk) {
            var1.ticksExisted++;
            if (var1.ridingEntity != null) {
               var1.updateRidden();
            } else {
               var1.onUpdate();
            }
         }

         this.theProfiler.startSection("chunkCheck");
         if (Double.isNaN(var1.posX) || Double.isInfinite(var1.posX)) {
            var1.posX = var1.lastTickPosX;
         }

         if (Double.isNaN(var1.posY) || Double.isInfinite(var1.posY)) {
            var1.posY = var1.lastTickPosY;
         }

         if (Double.isNaN(var1.posZ) || Double.isInfinite(var1.posZ)) {
            var1.posZ = var1.lastTickPosZ;
         }

         if (Double.isNaN(var1.rotationPitch) || Double.isInfinite(var1.rotationPitch)) {
            var1.rotationPitch = var1.prevRotationPitch;
         }

         if (Double.isNaN(var1.rotationYaw) || Double.isInfinite(var1.rotationYaw)) {
            var1.rotationYaw = var1.prevRotationYaw;
         }

         int var6 = MathHelper.floor_double(var1.posX / 16.0);
         int var7 = MathHelper.floor_double(var1.posY / 16.0);
         int var8 = MathHelper.floor_double(var1.posZ / 16.0);
         if (!var1.addedToChunk || var1.chunkCoordX != var6 || var1.chunkCoordY != var7 || var1.chunkCoordZ != var8) {
            if (var1.addedToChunk && this.isChunkLoaded(var1.chunkCoordX, var1.chunkCoordZ, true)) {
               this.getChunkFromChunkCoords(var1.chunkCoordX, var1.chunkCoordZ).removeEntityAtIndex(var1, var1.chunkCoordY);
            }

            if (this.isChunkLoaded(var6, var8, true)) {
               var1.addedToChunk = true;
               this.getChunkFromChunkCoords(var6, var8).addEntity(var1);
            } else {
               var1.addedToChunk = false;
            }
         }

         this.theProfiler.endSection();
         if (var2 && var1.addedToChunk && var1.riddenByEntity != null) {
            if (!var1.riddenByEntity.isDead && var1.riddenByEntity.ridingEntity == var1) {
               this.updateEntity(var1.riddenByEntity);
            } else {
               var1.riddenByEntity.ridingEntity = null;
               var1.riddenByEntity = null;
            }
         }
      }
   }

   public boolean checkNoEntityCollision(AxisAlignedBB var1) {
      return this.checkNoEntityCollision(var1, null);
   }

   public boolean checkNoEntityCollision(AxisAlignedBB var1, Entity var2) {
      for (Entity var5 : this.getEntitiesWithinAABBExcludingEntity(null, var1)) {
         if (!var5.isDead && var5.preventEntitySpawning && var5 != var2 && (var2 == null || var2.ridingEntity != var5 && var2.riddenByEntity != var5)) {
            return false;
         }
      }

      return true;
   }

   public boolean checkBlockCollision(AxisAlignedBB var1) {
      int var2 = MathHelper.floor_double(var1.minX);
      int var3 = MathHelper.floor_double(var1.maxX);
      int var4 = MathHelper.floor_double(var1.minY);
      int var5 = MathHelper.floor_double(var1.maxY);
      int var6 = MathHelper.floor_double(var1.minZ);
      int var7 = MathHelper.floor_double(var1.maxZ);
      BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

      for (int var9 = var2; var9 <= var3; var9++) {
         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               Block var12 = this.getBlockState(var8.set(var9, var10, var11)).getBlock();
               if (var12.getMaterial() != Material.air) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean isAnyLiquid(AxisAlignedBB var1) {
      int var2 = MathHelper.floor_double(var1.minX);
      int var3 = MathHelper.floor_double(var1.maxX);
      int var4 = MathHelper.floor_double(var1.minY);
      int var5 = MathHelper.floor_double(var1.maxY);
      int var6 = MathHelper.floor_double(var1.minZ);
      int var7 = MathHelper.floor_double(var1.maxZ);
      BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

      for (int var9 = var2; var9 <= var3; var9++) {
         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               Block var12 = this.getBlockState(var8.set(var9, var10, var11)).getBlock();
               if (var12.getMaterial().isLiquid()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean isFlammableWithin(AxisAlignedBB var1) {
      int var2 = MathHelper.floor_double(var1.minX);
      int var3 = MathHelper.floor_double(var1.maxX + 1.0);
      int var4 = MathHelper.floor_double(var1.minY);
      int var5 = MathHelper.floor_double(var1.maxY + 1.0);
      int var6 = MathHelper.floor_double(var1.minZ);
      int var7 = MathHelper.floor_double(var1.maxZ + 1.0);
      if (this.isAreaLoaded(var2, var4, var6, var3, var5, var7, true)) {
         BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

         for (int var9 = var2; var9 < var3; var9++) {
            for (int var10 = var4; var10 < var5; var10++) {
               for (int var11 = var6; var11 < var7; var11++) {
                  Block var12 = this.getBlockState(var8.set(var9, var10, var11)).getBlock();
                  if (var12 == Blocks.fire || var12 == Blocks.flowing_lava || var12 == Blocks.lava) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean handleMaterialAcceleration(AxisAlignedBB var1, Material var2, Entity var3) {
      int var4 = MathHelper.floor_double(var1.minX);
      int var5 = MathHelper.floor_double(var1.maxX + 1.0);
      int var6 = MathHelper.floor_double(var1.minY);
      int var7 = MathHelper.floor_double(var1.maxY + 1.0);
      int var8 = MathHelper.floor_double(var1.minZ);
      int var9 = MathHelper.floor_double(var1.maxZ + 1.0);
      if (!this.isAreaLoaded(var4, var6, var8, var5, var7, var9, true)) {
         return false;
      } else {
         boolean var10 = false;
         Vec3 var11 = new Vec3(0.0, 0.0, 0.0);
         BlockPos.MutableBlockPos var12 = new BlockPos.MutableBlockPos();

         for (int var13 = var4; var13 < var5; var13++) {
            for (int var14 = var6; var14 < var7; var14++) {
               for (int var15 = var8; var15 < var9; var15++) {
                  var12.set(var13, var14, var15);
                  IBlockState var16 = this.getBlockState(var12);
                  Block var17 = var16.getBlock();
                  if (var17.getMaterial() == var2) {
                     double var18 = var14 + 1 - BlockLiquid.getLiquidHeightPercent(var16.getValue(BlockLiquid.LEVEL));
                     if (var7 >= var18) {
                        var10 = true;
                        var11 = var17.modifyAcceleration(this, var12, var3, var11);
                     }
                  }
               }
            }
         }

         if (var11.lengthVector() > 0.0 && var3.isPushedByWater()) {
            var11 = var11.normalize();
            var3.motionX = var3.motionX + var11.xCoord * 0.014;
            var3.motionY = var3.motionY + var11.yCoord * 0.014;
            var3.motionZ = var3.motionZ + var11.zCoord * 0.014;
         }

         return var10;
      }
   }

   public boolean isMaterialInBB(AxisAlignedBB var1, Material var2) {
      int var3 = MathHelper.floor_double(var1.minX);
      int var4 = MathHelper.floor_double(var1.maxX + 1.0);
      int var5 = MathHelper.floor_double(var1.minY);
      int var6 = MathHelper.floor_double(var1.maxY + 1.0);
      int var7 = MathHelper.floor_double(var1.minZ);
      int var8 = MathHelper.floor_double(var1.maxZ + 1.0);
      BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var5; var11 < var6; var11++) {
            for (int var12 = var7; var12 < var8; var12++) {
               if (this.getBlockState(var9.set(var10, var11, var12)).getBlock().getMaterial() == var2) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean isAABBInMaterial(AxisAlignedBB var1, Material var2) {
      int var3 = MathHelper.floor_double(var1.minX);
      int var4 = MathHelper.floor_double(var1.maxX + 1.0);
      int var5 = MathHelper.floor_double(var1.minY);
      int var6 = MathHelper.floor_double(var1.maxY + 1.0);
      int var7 = MathHelper.floor_double(var1.minZ);
      int var8 = MathHelper.floor_double(var1.maxZ + 1.0);
      BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var5; var11 < var6; var11++) {
            for (int var12 = var7; var12 < var8; var12++) {
               IBlockState var13 = this.getBlockState(var9.set(var10, var11, var12));
               Block var14 = var13.getBlock();
               if (var14.getMaterial() == var2) {
                  int var15 = var13.getValue(BlockLiquid.LEVEL);
                  double var16 = var11 + 1;
                  if (var15 < 8) {
                     var16 = var11 + 1 - var15 / 8.0;
                  }

                  if (var16 >= var1.minY) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public Explosion createExplosion(Entity var1, double var2, double var4, double var6, float var8, boolean var9) {
      return this.newExplosion(var1, var2, var4, var6, var8, false, var9);
   }

   public Explosion newExplosion(Entity var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      Explosion var11 = new Explosion(this, var1, var2, var4, var6, var8, var9, var10);
      var11.doExplosionA();
      var11.doExplosionB(true);
      return var11;
   }

   public float getBlockDensity(Vec3 var1, AxisAlignedBB var2) {
      double var3 = 1.0 / ((var2.maxX - var2.minX) * 2.0 + 1.0);
      double var5 = 1.0 / ((var2.maxY - var2.minY) * 2.0 + 1.0);
      double var7 = 1.0 / ((var2.maxZ - var2.minZ) * 2.0 + 1.0);
      double var9 = (1.0 - Math.floor(1.0 / var3) * var3) / 2.0;
      double var11 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
      if (var3 >= 0.0 && var5 >= 0.0 && var7 >= 0.0) {
         int var13 = 0;
         int var14 = 0;

         for (float var15 = 0.0F; var15 <= 1.0F; var15 = (float)(var15 + var3)) {
            for (float var16 = 0.0F; var16 <= 1.0F; var16 = (float)(var16 + var5)) {
               for (float var17 = 0.0F; var17 <= 1.0F; var17 = (float)(var17 + var7)) {
                  double var18 = var2.minX + (var2.maxX - var2.minX) * var15;
                  double var20 = var2.minY + (var2.maxY - var2.minY) * var16;
                  double var22 = var2.minZ + (var2.maxZ - var2.minZ) * var17;
                  if (this.rayTraceBlocks(new Vec3(var18 + var9, var20, var22 + var11), var1) == null) {
                     var13++;
                  }

                  var14++;
               }
            }
         }

         return (float)var13 / var14;
      } else {
         return 0.0F;
      }
   }

   public boolean extinguishFire(EntityPlayer var1, BlockPos var2, EnumFacing var3) {
      var2 = var2.offset(var3);
      if (this.getBlockState(var2).getBlock() == Blocks.fire) {
         this.playAuxSFXAtEntity(var1, 1004, var2, 0);
         this.setBlockToAir(var2);
         return true;
      } else {
         return false;
      }
   }

   public String getDebugLoadedEntities() {
      return "All: " + this.loadedEntityList.size();
   }

   public String getProviderName() {
      return this.chunkProvider.makeString();
   }

   @Override
   public TileEntity getTileEntity(BlockPos var1) {
      if (!this.isValid(var1)) {
         return null;
      } else {
         TileEntity var2 = null;
         if (this.processingLoadedTiles) {
            for (TileEntity var4 : this.addedTileEntityList) {
               if (!var4.isInvalid() && var4.getPos().equals(var1)) {
                  var2 = var4;
                  break;
               }
            }
         }

         if (var2 == null) {
            var2 = this.getChunkFromBlockCoords(var1).getTileEntity(var1, Chunk.EnumCreateEntityType.IMMEDIATE);
         }

         if (var2 == null) {
            for (TileEntity var6 : this.addedTileEntityList) {
               if (!var6.isInvalid() && var6.getPos().equals(var1)) {
                  var2 = var6;
                  break;
               }
            }
         }

         return var2;
      }
   }

   public void setTileEntity(BlockPos var1, TileEntity var2) {
      if (var2 != null && !var2.isInvalid()) {
         if (this.processingLoadedTiles) {
            var2.setPos(var1);
            Iterator var3 = this.addedTileEntityList.iterator();

            while (var3.hasNext()) {
               TileEntity var4 = (TileEntity)var3.next();
               if (var4.getPos().equals(var1)) {
                  var4.invalidate();
                  var3.remove();
               }
            }

            this.addedTileEntityList.add(var2);
         } else {
            this.addTileEntity(var2);
            this.getChunkFromBlockCoords(var1).addTileEntity(var1, var2);
         }
      }
   }

   public void removeTileEntity(BlockPos var1) {
      TileEntity var2 = this.getTileEntity(var1);
      if (var2 != null && this.processingLoadedTiles) {
         var2.invalidate();
         this.addedTileEntityList.remove(var2);
      } else {
         if (var2 != null) {
            this.addedTileEntityList.remove(var2);
            this.loadedTileEntityList.remove(var2);
            this.tickableTileEntities.remove(var2);
         }

         this.getChunkFromBlockCoords(var1).removeTileEntity(var1);
      }
   }

   public void markTileEntityForRemoval(TileEntity var1) {
      this.tileEntitiesToBeRemoved.add(var1);
   }

   public boolean isBlockFullCube(BlockPos var1) {
      IBlockState var2 = this.getBlockState(var1);
      AxisAlignedBB var3 = var2.getBlock().getCollisionBoundingBox(this, var1, var2);
      return var3 != null && var3.getAverageEdgeLength() >= 1.0;
   }

   public static boolean doesBlockHaveSolidTopSurface(IBlockAccess var0, BlockPos var1) {
      IBlockState var2 = var0.getBlockState(var1);
      Block var3 = var2.getBlock();
      return var3.getMaterial().isOpaque() && var3.isFullCube()
         || (
            var3 instanceof BlockStairs
               ? var2.getValue(BlockStairs.HALF) == BlockStairs.EnumHalf.TOP
               : (
                  var3 instanceof BlockSlab
                     ? var2.getValue(BlockSlab.HALF) == BlockSlab.EnumBlockHalf.TOP
                     : var3 instanceof BlockHopper || var3 instanceof BlockSnow && var2.getValue(BlockSnow.LAYERS) == 7
               )
         );
   }

   public boolean isBlockNormalCube(BlockPos var1, boolean var2) {
      if (!this.isValid(var1)) {
         return var2;
      } else {
         Chunk var3 = this.chunkProvider.provideChunk(var1);
         if (var3.isEmpty()) {
            return var2;
         } else {
            Block var4 = this.getBlockState(var1).getBlock();
            return var4.getMaterial().isOpaque() && var4.isFullCube();
         }
      }
   }

   public void calculateInitialSkylight() {
      int var1 = this.calculateSkylightSubtracted(1.0F);
      if (var1 != this.skylightSubtracted) {
         this.skylightSubtracted = var1;
      }
   }

   public void setAllowedSpawnTypes(boolean var1, boolean var2) {
      this.spawnHostileMobs = var1;
      this.spawnPeacefulMobs = var2;
   }

   public void tick() {
      this.updateWeather();
   }

   protected void calculateInitialWeather() {
      if (this.worldInfo.isRaining()) {
         this.rainingStrength = 1.0F;
         if (this.worldInfo.isThundering()) {
            this.thunderingStrength = 1.0F;
         }
      }
   }

   protected void updateWeather() {
      if (!this.provider.getHasNoSky() && !this.isRemote) {
         int var1 = this.worldInfo.getCleanWeatherTime();
         if (var1 > 0) {
            this.worldInfo.setCleanWeatherTime(--var1);
            this.worldInfo.setThunderTime(this.worldInfo.isThundering() ? 1 : 2);
            this.worldInfo.setRainTime(this.worldInfo.isRaining() ? 1 : 2);
         }

         int var2 = this.worldInfo.getThunderTime();
         if (var2 <= 0) {
            if (this.worldInfo.isThundering()) {
               this.worldInfo.setThunderTime(this.rand.nextInt(12000) + 3600);
            } else {
               this.worldInfo.setThunderTime(this.rand.nextInt(168000) + 12000);
            }
         } else {
            this.worldInfo.setThunderTime(--var2);
            if (var2 <= 0) {
               this.worldInfo.setThundering(!this.worldInfo.isThundering());
            }
         }

         this.prevThunderingStrength = this.thunderingStrength;
         if (this.worldInfo.isThundering()) {
            this.thunderingStrength = (float)(this.thunderingStrength + 0.01);
         } else {
            this.thunderingStrength = (float)(this.thunderingStrength - 0.01);
         }

         this.thunderingStrength = MathHelper.clamp_float(this.thunderingStrength, 0.0F, 1.0F);
         int var3 = this.worldInfo.getRainTime();
         if (var3 <= 0) {
            if (this.worldInfo.isRaining()) {
               this.worldInfo.setRainTime(this.rand.nextInt(12000) + 12000);
            } else {
               this.worldInfo.setRainTime(this.rand.nextInt(168000) + 12000);
            }
         } else {
            this.worldInfo.setRainTime(--var3);
            if (var3 <= 0) {
               this.worldInfo.setRaining(!this.worldInfo.isRaining());
            }
         }

         this.prevRainingStrength = this.rainingStrength;
         if (this.worldInfo.isRaining()) {
            this.rainingStrength = (float)(this.rainingStrength + 0.01);
         } else {
            this.rainingStrength = (float)(this.rainingStrength - 0.01);
         }

         this.rainingStrength = MathHelper.clamp_float(this.rainingStrength, 0.0F, 1.0F);
      }
   }

   protected void setActivePlayerChunksAndCheckLight() {
      this.activeChunkSet.clear();
      this.theProfiler.startSection("buildList");

      for (EntityPlayer var2 : this.playerEntities) {
         int var3 = MathHelper.floor_double(var2.posX / 16.0);
         int var4 = MathHelper.floor_double(var2.posZ / 16.0);
         int var5 = this.getRenderDistanceChunks();

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               this.activeChunkSet.add(new ChunkCoordIntPair(var6 + var3, var7 + var4));
            }
         }
      }

      this.theProfiler.endSection();
      if (this.ambientTickCountdown > 0) {
         this.ambientTickCountdown--;
      }

      this.theProfiler.startSection("playerCheckLight");
      if (!this.playerEntities.isEmpty()) {
         int var8 = this.rand.nextInt(this.playerEntities.size());
         EntityPlayer var9 = this.playerEntities.get(var8);
         int var10 = MathHelper.floor_double(var9.posX) + this.rand.nextInt(11) - 5;
         int var11 = MathHelper.floor_double(var9.posY) + this.rand.nextInt(11) - 5;
         int var12 = MathHelper.floor_double(var9.posZ) + this.rand.nextInt(11) - 5;
         this.checkLight(new BlockPos(var10, var11, var12));
      }

      this.theProfiler.endSection();
   }

   protected abstract int getRenderDistanceChunks();

   protected void playMoodSoundAndCheckLight(int var1, int var2, Chunk var3) {
      this.theProfiler.endStartSection("moodSound");
      if (this.ambientTickCountdown == 0 && !this.isRemote) {
         this.updateLCG = this.updateLCG * 3 + 1013904223;
         int var4 = this.updateLCG >> 2;
         int var5 = var4 & 15;
         int var6 = var4 >> 8 & 15;
         int var7 = var4 >> 16 & 0xFF;
         BlockPos var8 = new BlockPos(var5, var7, var6);
         Block var9 = var3.getBlock(var8);
         var5 += var1;
         var6 += var2;
         if (var9.getMaterial() == Material.air && this.getLight(var8) <= this.rand.nextInt(8) && this.getLightFor(EnumSkyBlock.SKY, var8) <= 0) {
            EntityPlayer var10 = this.getClosestPlayer(var5 + 0.5, var7 + 0.5, var6 + 0.5, 8.0);
            if (var10 != null && var10.getDistanceSq(var5 + 0.5, var7 + 0.5, var6 + 0.5) > 4.0) {
               this.playSoundEffect(var5 + 0.5, var7 + 0.5, var6 + 0.5, "ambient.cave.cave", 0.7F, 0.8F + this.rand.nextFloat() * 0.2F);
               this.ambientTickCountdown = this.rand.nextInt(12000) + 6000;
            }
         }
      }

      this.theProfiler.endStartSection("checkLight");
      var3.enqueueRelightChecks();
   }

   protected void updateBlocks() {
      this.setActivePlayerChunksAndCheckLight();
   }

   public void forceBlockUpdateTick(Block var1, BlockPos var2, Random var3) {
      this.scheduledUpdatesAreImmediate = true;
      var1.updateTick(this, var2, this.getBlockState(var2), var3);
      this.scheduledUpdatesAreImmediate = false;
   }

   public boolean canBlockFreezeWater(BlockPos var1) {
      return this.canBlockFreeze(var1, false);
   }

   public boolean canBlockFreezeNoWater(BlockPos var1) {
      return this.canBlockFreeze(var1, true);
   }

   public boolean canBlockFreeze(BlockPos var1, boolean var2) {
      BiomeGenBase var3 = this.getBiomeGenForCoords(var1);
      float var4 = var3.getFloatTemperature(var1);
      if (!(var4 > 0.15F) && var1.getY() >= 0 && var1.getY() < 256 && this.getLightFor(EnumSkyBlock.BLOCK, var1) < 10) {
         IBlockState var5 = this.getBlockState(var1);
         Block var6 = var5.getBlock();
         if ((var6 == Blocks.water || var6 == Blocks.flowing_water) && var5.getValue(BlockLiquid.LEVEL) == 0) {
            if (!var2) {
               return true;
            }

            boolean var7 = this.isWater(var1.west()) && this.isWater(var1.east()) && this.isWater(var1.north()) && this.isWater(var1.south());
            return !var7;
         }
      }

      return false;
   }

   private boolean isWater(BlockPos var1) {
      return this.getBlockState(var1).getBlock().getMaterial() == Material.water;
   }

   public boolean canSnowAt(BlockPos var1, boolean var2) {
      BiomeGenBase var3 = this.getBiomeGenForCoords(var1);
      float var4 = var3.getFloatTemperature(var1);
      if (var4 > 0.15F) {
         return false;
      } else if (!var2) {
         return true;
      } else if (var1.getY() >= 0 && var1.getY() < 256 && this.getLightFor(EnumSkyBlock.BLOCK, var1) < 10) {
         Block var5 = this.getBlockState(var1).getBlock();
         return var5.getMaterial() == Material.air && Blocks.snow_layer.canPlaceBlockAt(this, var1);
      } else {
         return false;
      }
   }

   public boolean checkLight(BlockPos var1) {
      boolean var2 = false;
      if (!this.provider.getHasNoSky()) {
         var2 = this.checkLightFor(EnumSkyBlock.SKY, var1);
      }

      return var2 | this.checkLightFor(EnumSkyBlock.BLOCK, var1);
   }

   private int getRawLight(BlockPos var1, EnumSkyBlock var2) {
      if (var2 == EnumSkyBlock.SKY && this.canSeeSky(var1)) {
         return 15;
      } else {
         Block var3 = this.getBlockState(var1).getBlock();
         int var4 = var2 == EnumSkyBlock.SKY ? 0 : var3.getLightValue();
         int var5 = var3.getLightOpacity();
         if (var5 >= 15 && var3.getLightValue() > 0) {
            var5 = 1;
         }

         if (var5 < 1) {
            var5 = 1;
         }

         if (var5 >= 15) {
            return 0;
         } else if (var4 >= 14) {
            return var4;
         } else {
            BlockPos.MutableBlockPos var6 = new BlockPos.MutableBlockPos();

            for (EnumFacing var10 : EnumFacing.values()) {
               var6.set(var1.getX() + var10.getFrontOffsetX(), var1.getY() + var10.getFrontOffsetY(), var1.getZ() + var10.getFrontOffsetZ());
               int var11 = this.getLightFor(var2, var6) - var5;
               if (var11 > var4) {
                  var4 = var11;
               }

               if (var4 >= 14) {
                  return var4;
               }
            }

            return var4;
         }
      }
   }

   public boolean checkLightFor(EnumSkyBlock var1, BlockPos var2) {
      if (!this.isAreaLoaded(var2, 17, false)) {
         return false;
      } else {
         int var3 = 0;
         int var4 = 0;
         this.theProfiler.startSection("getBrightness");
         int var5 = this.getLightFor(var1, var2);
         int var6 = this.getRawLight(var2, var1);
         int var7 = var2.getX();
         int var8 = var2.getY();
         int var9 = var2.getZ();
         BlockPos.MutableBlockPos var10 = new BlockPos.MutableBlockPos();
         BlockPos.MutableBlockPos var11 = new BlockPos.MutableBlockPos();
         if (var6 > var5) {
            var4++;
            this.lightUpdateBlockList[0] = 133152;
         } else if (var6 < var5) {
            var4++;
            this.lightUpdateBlockList[0] = 133152 | var5 << 18;

            while (var3 < var4) {
               int var12 = this.lightUpdateBlockList[var3++];
               int var13 = (var12 & 63) - 32 + var7;
               int var14 = (var12 >> 6 & 63) - 32 + var8;
               int var15 = (var12 >> 12 & 63) - 32 + var9;
               int var16 = var12 >> 18 & 15;
               var10.set(var13, var14, var15);
               int var17 = this.getLightFor(var1, var10);
               if (var17 == var16) {
                  this.setLightFor(var1, var10, 0);
                  if (var16 > 0) {
                     int var18 = MathHelper.abs_int(var13 - var7);
                     int var19 = MathHelper.abs_int(var14 - var8);
                     int var20 = MathHelper.abs_int(var15 - var9);
                     if (var18 + var19 + var20 < 17) {
                        for (EnumFacing var24 : EnumFacing.values()) {
                           int var25 = var13 + var24.getFrontOffsetX();
                           int var26 = var14 + var24.getFrontOffsetY();
                           int var27 = var15 + var24.getFrontOffsetZ();
                           var11.set(var25, var26, var27);
                           int var28 = Math.max(1, this.getBlockState(var11).getBlock().getLightOpacity());
                           var17 = this.getLightFor(var1, var11);
                           if (var17 == var16 - var28 && var4 < this.lightUpdateBlockList.length) {
                              this.lightUpdateBlockList[var4++] = var25 - var7 + 32 | var26 - var8 + 32 << 6 | var27 - var9 + 32 << 12 | var16 - var28 << 18;
                           }
                        }
                     }
                  }
               }
            }

            var3 = 0;
         }

         this.theProfiler.endSection();
         this.theProfiler.startSection("checkedPosition < toCheckCount");

         while (var3 < var4) {
            int var29 = this.lightUpdateBlockList[var3++];
            int var30 = (var29 & 63) - 32 + var7;
            int var31 = (var29 >> 6 & 63) - 32 + var8;
            int var32 = (var29 >> 12 & 63) - 32 + var9;
            var10.set(var30, var31, var32);
            int var33 = this.getLightFor(var1, var10);
            int var35 = this.getRawLight(var10, var1);
            if (var35 != var33) {
               this.setLightFor(var1, var10, var35);
               if (var35 > var33) {
                  int var36 = Math.abs(var30 - var7);
                  int var37 = Math.abs(var31 - var8);
                  int var38 = Math.abs(var32 - var9);
                  boolean var39 = var4 < this.lightUpdateBlockList.length - 6;
                  if (var36 + var37 + var38 < 17 && var39) {
                     if (this.getLightFor(var1, var11.set(var30 - 1, var31, var32)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 - 1 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var11.set(var30 + 1, var31, var32)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 + 1 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var11.set(var30, var31 - 1, var32)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 - var7 + 32 + (var31 - 1 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var11.set(var30, var31 + 1, var32)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 - var7 + 32 + (var31 + 1 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var11.set(var30, var31, var32 - 1)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - 1 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var11.set(var30, var31, var32 + 1)) < var35) {
                        this.lightUpdateBlockList[var4++] = var30 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 + 1 - var9 + 32 << 12);
                     }
                  }
               }
            }
         }

         this.theProfiler.endSection();
         return true;
      }
   }

   public void tickUpdates(boolean var1) {
   }

   public List<NextTickListEntry> getPendingBlockUpdates(Chunk var1, boolean var2) {
      return null;
   }

   public List<NextTickListEntry> func_175712_a(StructureBoundingBox var1, boolean var2) {
      return null;
   }

   public List<Entity> getEntitiesWithinAABBExcludingEntity(Entity var1, AxisAlignedBB var2) {
      return this.getEntitiesInAABBexcluding(var1, var2, EntitySelectors.NOT_SPECTATING);
   }

   public List<Entity> getEntitiesInAABBexcluding(Entity var1, AxisAlignedBB var2, Predicate<? super Entity> var3) {
      ArrayList var4 = Lists.newArrayList();
      int var5 = MathHelper.floor_double((var2.minX - 2.0) / 16.0);
      int var6 = MathHelper.floor_double((var2.maxX + 2.0) / 16.0);
      int var7 = MathHelper.floor_double((var2.minZ - 2.0) / 16.0);
      int var8 = MathHelper.floor_double((var2.maxZ + 2.0) / 16.0);

      for (int var9 = var5; var9 <= var6; var9++) {
         for (int var10 = var7; var10 <= var8; var10++) {
            if (this.isChunkLoaded(var9, var10, true)) {
               this.getChunkFromChunkCoords(var9, var10).getEntitiesWithinAABBForEntity(var1, var2, var4, var3);
            }
         }
      }

      return var4;
   }

   public <T extends Entity> List<T> getEntities(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Entity var5 : this.loadedEntityList) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply(var5)) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public <T extends Entity> List<T> getPlayers(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Entity var5 : this.playerEntities) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply(var5)) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public <T extends Entity> List<T> getEntitiesWithinAABB(Class<? extends T> var1, AxisAlignedBB var2) {
      return this.getEntitiesWithinAABB(var1, var2, EntitySelectors.NOT_SPECTATING);
   }

   public <T extends Entity> List<T> getEntitiesWithinAABB(Class<? extends T> var1, AxisAlignedBB var2, Predicate<? super T> var3) {
      int var4 = MathHelper.floor_double((var2.minX - 2.0) / 16.0);
      int var5 = MathHelper.floor_double((var2.maxX + 2.0) / 16.0);
      int var6 = MathHelper.floor_double((var2.minZ - 2.0) / 16.0);
      int var7 = MathHelper.floor_double((var2.maxZ + 2.0) / 16.0);
      ArrayList var8 = Lists.newArrayList();

      for (int var9 = var4; var9 <= var5; var9++) {
         for (int var10 = var6; var10 <= var7; var10++) {
            if (this.isChunkLoaded(var9, var10, true)) {
               this.getChunkFromChunkCoords(var9, var10).getEntitiesOfTypeWithinAAAB(var1, var2, var8, var3);
            }
         }
      }

      return var8;
   }

   public <T extends Entity> T findNearestEntityWithinAABB(Class<? extends T> var1, AxisAlignedBB var2, T var3) {
      List var4 = this.getEntitiesWithinAABB(var1, var2);
      Entity var5 = null;
      double var6 = Double.MAX_VALUE;

      for (Entity var9 : var4) {
         if (var9 != var3 && EntitySelectors.NOT_SPECTATING.apply(var9)) {
            double var10 = var3.getDistanceSqToEntity(var9);
            if (var10 <= var6) {
               var5 = var9;
               var6 = var10;
            }
         }
      }

      return (T)var5;
   }

   public Entity getEntityByID(int var1) {
      return (Entity)this.entitiesById.lookup(var1);
   }

   public List<Entity> getLoadedEntityList() {
      return this.loadedEntityList;
   }

   public void markChunkDirty(BlockPos var1, TileEntity var2) {
      if (this.isBlockLoaded(var1)) {
         this.getChunkFromBlockCoords(var1).setChunkModified();
      }
   }

   public int countEntities(Class<?> var1) {
      int var2 = 0;

      for (Entity var4 : this.loadedEntityList) {
         if ((!(var4 instanceof EntityLiving) || !((EntityLiving)var4).isNoDespawnRequired()) && var1.isAssignableFrom(var4.getClass())) {
            var2++;
         }
      }

      return var2;
   }

   public void loadEntities(Collection<Entity> var1) {
      this.loadedEntityList.addAll(var1);

      for (Entity var3 : var1) {
         this.onEntityAdded(var3);
      }
   }

   public void unloadEntities(Collection<Entity> var1) {
      this.unloadedEntityList.addAll(var1);
   }

   public boolean canBlockBePlaced(Block var1, BlockPos var2, boolean var3, EnumFacing var4, Entity var5, ItemStack var6) {
      Block var7 = this.getBlockState(var2).getBlock();
      AxisAlignedBB var8 = var3 ? null : var1.getCollisionBoundingBox(this, var2, var1.getDefaultState());
      return (var8 == null || this.checkNoEntityCollision(var8, var5))
         && (var7.getMaterial() == Material.circuits && var1 == Blocks.anvil || var7.getMaterial().isReplaceable() && var1.canReplace(this, var2, var4, var6));
   }

   public int getSeaLevel() {
      return this.seaLevel;
   }

   public void setSeaLevel(int var1) {
      this.seaLevel = var1;
   }

   @Override
   public int getStrongPower(BlockPos var1, EnumFacing var2) {
      IBlockState var3 = this.getBlockState(var1);
      return var3.getBlock().getStrongPower(this, var1, var3, var2);
   }

   @Override
   public WorldType getWorldType() {
      return this.worldInfo.getTerrainType();
   }

   public int getStrongPower(BlockPos var1) {
      int var2 = Math.max(0, this.getStrongPower(var1.down(), EnumFacing.DOWN));
      if (var2 < 15) {
         var2 = Math.max(var2, this.getStrongPower(var1.up(), EnumFacing.UP));
         if (var2 < 15) {
            var2 = Math.max(var2, this.getStrongPower(var1.north(), EnumFacing.NORTH));
            if (var2 < 15) {
               var2 = Math.max(var2, this.getStrongPower(var1.south(), EnumFacing.SOUTH));
               if (var2 < 15) {
                  var2 = Math.max(var2, this.getStrongPower(var1.west(), EnumFacing.WEST));
                  if (var2 < 15) {
                     var2 = Math.max(var2, this.getStrongPower(var1.east(), EnumFacing.EAST));
                  }
               }
            }
         }
      }

      return var2;
   }

   public boolean isSidePowered(BlockPos var1, EnumFacing var2) {
      return this.getRedstonePower(var1, var2) > 0;
   }

   public int getRedstonePower(BlockPos var1, EnumFacing var2) {
      IBlockState var3 = this.getBlockState(var1);
      Block var4 = var3.getBlock();
      return var4.isNormalCube() ? this.getStrongPower(var1) : var4.getWeakPower(this, var1, var3, var2);
   }

   public boolean isBlockPowered(BlockPos var1) {
      return this.getRedstonePower(var1.down(), EnumFacing.DOWN) > 0
         || this.getRedstonePower(var1.up(), EnumFacing.UP) > 0
         || this.getRedstonePower(var1.north(), EnumFacing.NORTH) > 0
         || this.getRedstonePower(var1.south(), EnumFacing.SOUTH) > 0
         || this.getRedstonePower(var1.west(), EnumFacing.WEST) > 0
         || this.getRedstonePower(var1.east(), EnumFacing.EAST) > 0;
   }

   public int isBlockIndirectlyGettingPowered(BlockPos var1) {
      int var2 = 0;

      for (EnumFacing var6 : EnumFacing.values()) {
         int var7 = this.getRedstonePower(var1.offset(var6), var6);
         if (var7 >= 15) {
            return 15;
         }

         if (var7 > var2) {
            var2 = var7;
         }
      }

      return var2;
   }

   public EntityPlayer getClosestPlayerToEntity(Entity var1, double var2) {
      return this.getClosestPlayer(var1.posX, var1.posY, var1.posZ, var2);
   }

   public EntityPlayer getClosestPlayer(double var1, double var3, double var5, double var7) {
      double var9 = -1.0;
      EntityPlayer var11 = null;

      for (EntityPlayer var13 : this.playerEntities) {
         if (EntitySelectors.NOT_SPECTATING.apply(var13)) {
            double var14 = var13.getDistanceSq(var1, var3, var5);
            if ((var7 < 0.0 || var14 < var7 * var7) && (var9 == -1.0 || var14 < var9)) {
               var9 = var14;
               var11 = var13;
            }
         }
      }

      return var11;
   }

   public boolean isAnyPlayerWithinRangeAt(double var1, double var3, double var5, double var7) {
      for (EntityPlayer var10 : this.playerEntities) {
         if (EntitySelectors.NOT_SPECTATING.apply(var10)) {
            double var11 = var10.getDistanceSq(var1, var3, var5);
            if (var7 < 0.0 || var11 < var7 * var7) {
               return true;
            }
         }
      }

      return false;
   }

   public EntityPlayer getPlayerEntityByName(String var1) {
      for (EntityPlayer var3 : this.playerEntities) {
         if (var1.equals(var3.getName())) {
            return var3;
         }
      }

      return null;
   }

   public EntityPlayer getPlayerEntityByUUID(UUID var1) {
      for (EntityPlayer var3 : this.playerEntities) {
         if (var1.equals(var3.getUniqueID())) {
            return var3;
         }
      }

      return null;
   }

   public void sendQuittingDisconnectingPacket() {
   }

   public void checkSessionLock() throws MinecraftException {
      this.saveHandler.checkSessionLock();
   }

   public void setTotalWorldTime(long var1) {
      this.worldInfo.setWorldTotalTime(var1);
   }

   public long getSeed() {
      return this.worldInfo.getSeed();
   }

   public long getTotalWorldTime() {
      return this.worldInfo.getWorldTotalTime();
   }

   public long getWorldTime() {
      return this.worldInfo.getWorldTime();
   }

   public void setWorldTime(long var1) {
      this.worldInfo.setWorldTime(var1);
   }

   public BlockPos getSpawnPoint() {
      BlockPos var1 = new BlockPos(this.worldInfo.getSpawnX(), this.worldInfo.getSpawnY(), this.worldInfo.getSpawnZ());
      if (!this.getWorldBorder().contains(var1)) {
         var1 = this.getHeight(new BlockPos(this.getWorldBorder().getCenterX(), 0.0, this.getWorldBorder().getCenterZ()));
      }

      return var1;
   }

   public void setSpawnPoint(BlockPos var1) {
      this.worldInfo.setSpawn(var1);
   }

   public void joinEntityInSurroundings(Entity var1) {
      int var2 = MathHelper.floor_double(var1.posX / 16.0);
      int var3 = MathHelper.floor_double(var1.posZ / 16.0);

      for (int var5 = var2 - 2; var5 <= var2 + 2; var5++) {
         for (int var6 = var3 - 2; var6 <= var3 + 2; var6++) {
            this.getChunkFromChunkCoords(var5, var6);
         }
      }

      if (!this.loadedEntityList.contains(var1)) {
         this.loadedEntityList.add(var1);
      }
   }

   public boolean isBlockModifiable(EntityPlayer var1, BlockPos var2) {
      return true;
   }

   public void setEntityState(Entity var1, byte var2) {
   }

   public IChunkProvider getChunkProvider() {
      return this.chunkProvider;
   }

   public void addBlockEvent(BlockPos var1, Block var2, int var3, int var4) {
      var2.onBlockEventReceived(this, var1, this.getBlockState(var1), var3, var4);
   }

   public ISaveHandler getSaveHandler() {
      return this.saveHandler;
   }

   public WorldInfo getWorldInfo() {
      return this.worldInfo;
   }

   public GameRules getGameRules() {
      return this.worldInfo.getGameRulesInstance();
   }

   public void updateAllPlayersSleepingFlag() {
   }

   public float getThunderStrength(float var1) {
      return (this.prevThunderingStrength + (this.thunderingStrength - this.prevThunderingStrength) * var1) * this.getRainStrength(var1);
   }

   public void setThunderStrength(float var1) {
      this.prevThunderingStrength = var1;
      this.thunderingStrength = var1;
   }

   public float getRainStrength(float var1) {
      return this.prevRainingStrength + (this.rainingStrength - this.prevRainingStrength) * var1;
   }

   public void setRainStrength(float var1) {
      this.prevRainingStrength = var1;
      this.rainingStrength = var1;
   }

   public boolean isThundering() {
      return this.getThunderStrength(1.0F) > 0.9;
   }

   public boolean isRaining() {
      return this.getRainStrength(1.0F) > 0.2;
   }

   public boolean isRainingAt(BlockPos var1) {
      if (!this.isRaining()) {
         return false;
      } else if (!this.canSeeSky(var1)) {
         return false;
      } else if (this.getPrecipitationHeight(var1).getY() > var1.getY()) {
         return false;
      } else {
         BiomeGenBase var2 = this.getBiomeGenForCoords(var1);
         return !var2.getEnableSnow() && !this.canSnowAt(var1, false) && var2.canRain();
      }
   }

   public boolean isBlockinHighHumidity(BlockPos var1) {
      BiomeGenBase var2 = this.getBiomeGenForCoords(var1);
      return var2.isHighHumidity();
   }

   public MapStorage getMapStorage() {
      return this.mapStorage;
   }

   public void setItemData(String var1, WorldSavedData var2) {
      this.mapStorage.setData(var1, var2);
   }

   public WorldSavedData loadItemData(Class<? extends WorldSavedData> var1, String var2) {
      return this.mapStorage.loadData(var1, var2);
   }

   public int getUniqueDataId(String var1) {
      return this.mapStorage.getUniqueDataId(var1);
   }

   public void playBroadcastSound(int var1, BlockPos var2, int var3) {
      for (IWorldAccess var5 : this.worldAccesses) {
         var5.broadcastSound(var1, var2, var3);
      }
   }

   public void playAuxSFX(int var1, BlockPos var2, int var3) {
      this.playAuxSFXAtEntity(null, var1, var2, var3);
   }

   public void playAuxSFXAtEntity(EntityPlayer var1, int var2, BlockPos var3, int var4) {
      try {
         for (IWorldAccess var9 : this.worldAccesses) {
            var9.playAuxSFX(var1, var2, var3, var4);
         }
      } catch (Throwable var8) {
         CrashReport var6 = CrashReport.makeCrashReport(var8, "Playing level event");
         CrashReportCategory var7 = var6.makeCategory("Level event being played");
         var7.addCrashSection("Block coordinates", CrashReportCategory.getCoordinateInfo(var3));
         var7.addCrashSection("Event source", var1);
         var7.addCrashSection("Event type", var2);
         var7.addCrashSection("Event data", var4);
         throw new ReportedException(var6);
      }
   }

   public int getHeight() {
      return 256;
   }

   public int getActualHeight() {
      return this.provider.getHasNoSky() ? 128 : 256;
   }

   public Random setRandomSeed(int var1, int var2, int var3) {
      long var4 = var1 * 341873128712L + var2 * 132897987541L + this.getWorldInfo().getSeed() + var3;
      this.rand.setSeed(var4);
      return this.rand;
   }

   public BlockPos getStrongholdPos(String var1, BlockPos var2) {
      return this.getChunkProvider().getStrongholdGen(this, var1, var2);
   }

   @Override
   public boolean extendedLevelsInChunkCache() {
      return false;
   }

   public double getHorizon() {
      return this.worldInfo.getTerrainType() == WorldType.FLAT ? 0.0 : 63.0;
   }

   public CrashReportCategory addWorldInfoToCrashReport(CrashReport var1) {
      CrashReportCategory var2 = var1.makeCategoryDepth("Affected level", 1);
      var2.addCrashSection("Level name", this.worldInfo == null ? "????" : this.worldInfo.getWorldName());
      var2.addCrashSectionCallable("All players", () -> this.playerEntities.size() + " total; " + this.playerEntities);
      var2.addCrashSectionCallable("Chunk stats", () -> this.chunkProvider.makeString());

      try {
         this.worldInfo.addToCrashReport(var2);
      } catch (Throwable var4) {
         var2.addCrashSectionThrowable("Level Data Unobtainable", var4);
      }

      return var2;
   }

   public void sendBlockBreakProgress(int var1, BlockPos var2, int var3) {
      for (IWorldAccess var5 : this.worldAccesses) {
         var5.sendBlockBreakProgress(var1, var2, var3);
      }
   }

   public Calendar getCurrentDate() {
      if (this.getTotalWorldTime() % 600L == 0L) {
         this.theCalendar.setTimeInMillis(MinecraftServer.getCurrentTimeMillis());
      }

      return this.theCalendar;
   }

   public void makeFireworks(double var1, double var3, double var5, double var7, double var9, double var11, NBTTagCompound var13) {
   }

   public Scoreboard getScoreboard() {
      return this.worldScoreboard;
   }

   public void updateComparatorOutputLevel(BlockPos var1, Block var2) {
      for (EnumFacing var4 : EnumFacing.Plane.HORIZONTAL) {
         BlockPos var5 = var1.offset(var4);
         if (this.isBlockLoaded(var5)) {
            IBlockState var6 = this.getBlockState(var5);
            if (Blocks.unpowered_comparator.isAssociated(var6.getBlock())) {
               var6.getBlock().onNeighborBlockChange(this, var5, var6, var2);
            } else if (var6.getBlock().isNormalCube()) {
               var5 = var5.offset(var4);
               var6 = this.getBlockState(var5);
               if (Blocks.unpowered_comparator.isAssociated(var6.getBlock())) {
                  var6.getBlock().onNeighborBlockChange(this, var5, var6, var2);
               }
            }
         }
      }
   }

   public DifficultyInstance getDifficultyForLocation(BlockPos var1) {
      long var2 = 0L;
      float var4 = 0.0F;
      if (this.isBlockLoaded(var1)) {
         var4 = this.getCurrentMoonPhaseFactor();
         var2 = this.getChunkFromBlockCoords(var1).getInhabitedTime();
      }

      return new DifficultyInstance(this.getDifficulty(), this.getWorldTime(), var2, var4);
   }

   public EnumDifficulty getDifficulty() {
      return this.getWorldInfo().getDifficulty();
   }

   public int getSkylightSubtracted() {
      return this.skylightSubtracted;
   }

   public void setSkylightSubtracted(int var1) {
      this.skylightSubtracted = var1;
   }

   public int getLastLightningBolt() {
      return this.lastLightningBolt;
   }

   public void setLastLightningBolt(int var1) {
      this.lastLightningBolt = var1;
   }

   public boolean isFindingSpawnPoint() {
      return this.findingSpawnPoint;
   }

   public VillageCollection getVillageCollection() {
      return this.villageCollectionObj;
   }

   public WorldBorder getWorldBorder() {
      return this.worldBorder;
   }

   public boolean isSpawnChunk(int var1, int var2) {
      BlockPos var3 = this.getSpawnPoint();
      int var4 = var1 * 16 + 8 - var3.getX();
      int var5 = var2 * 16 + 8 - var3.getZ();
      return var4 >= -128 && var4 <= 128 && var5 >= -128 && var5 <= 128;
   }
}
