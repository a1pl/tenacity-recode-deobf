package net.minecraft.world;

import dev.tenacity.utils.player.BlockBreakUtil;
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

    protected World(ISaveHandler par0, WorldInfo par1, WorldProvider par2, Profiler par3, boolean par4) {
        this.saveHandler = par0;
        this.theProfiler = par3;
        this.worldInfo = par1;
        this.provider = par2;
        this.isRemote = par4;
        this.worldBorder = par2.getWorldBorder();
    }

    public World init() {
        return this;
    }

    @Override
    public BiomeGenBase getBiomeGenForCoords(BlockPos par0) {
        if (this.isBlockLoaded(par0)) {
            Chunk var2 = this.getChunkFromBlockCoords(par0);

            try {
                return var2.getBiome(par0, this.provider.getWorldChunkManager());
            } catch (Throwable var6) {
                CrashReport var4 = CrashReport.makeCrashReport(var6, "Getting biome");
                CrashReportCategory var5 = var4.makeCategory("Coordinates of biome request");
                var5.addCrashSectionCallable("Location", () -> CrashReportCategory.getCoordinateInfo(par0));
                throw new ReportedException(var4);
            }
        } else {
            return this.provider.getWorldChunkManager().getBiomeGenerator(par0, BiomeGenBase.plains);
        }
    }

    public WorldChunkManager getWorldChunkManager() {
        return this.provider.getWorldChunkManager();
    }

    protected abstract IChunkProvider createChunkProvider();

    public void initialize(WorldSettings par0) {
        this.worldInfo.setServerInitialized(true);
    }

    public void setInitialSpawnLocation() {
        this.setSpawnPoint(new BlockPos(8, 64, 8));
    }

    public Block getGroundAboveSeaLevel(BlockPos par0) {
        BlockPos var2 = new BlockPos(par0.getX(), this.getSeaLevel(), par0.getZ());

        while (!this.isAirBlock(var2.up())) {
            var2 = var2.up();
        }

        return this.getBlockState(var2).getBlock();
    }

    private boolean isValid(BlockPos par0) {
        return par0.getX() >= -30000000
            && par0.getZ() >= -30000000
            && par0.getX() < 30000000
            && par0.getZ() < 30000000
            && par0.getY() >= 0
            && par0.getY() < 256;
    }

    @Override
    public boolean isAirBlock(BlockPos par0) {
        return this.getBlockState(par0).getBlock().getMaterial() == Material.air;
    }

    public boolean isBlockLoaded(BlockPos par0) {
        return this.isBlockLoaded(par0, true);
    }

    public boolean isBlockLoaded(BlockPos par0, boolean par1) {
        return this.isValid(par0) && this.isChunkLoaded(par0.getX() >> 4, par0.getZ() >> 4, par1);
    }

    public boolean isAreaLoaded(BlockPos par0, int par1) {
        return this.isAreaLoaded(par0, par1, true);
    }

    public boolean isAreaLoaded(BlockPos par0, int par1, boolean par2) {
        return this.isAreaLoaded(
            par0.getX() - par1,
            par0.getY() - par1,
            par0.getZ() - par1,
            par0.getX() + par1,
            par0.getY() + par1,
            par0.getZ() + par1,
            par2
        );
    }

    public boolean isAreaLoaded(BlockPos par0, BlockPos par1) {
        return this.isAreaLoaded(par0, par1, true);
    }

    public boolean isAreaLoaded(BlockPos par0, BlockPos par1, boolean par2) {
        return this.isAreaLoaded(par0.getX(), par0.getY(), par0.getZ(), par1.getX(), par1.getY(), par1.getZ(), par2);
    }

    public boolean isAreaLoaded(StructureBoundingBox par0) {
        return this.isAreaLoaded(par0, true);
    }

    public boolean isAreaLoaded(StructureBoundingBox par0, boolean par1) {
        return this.isAreaLoaded(par0.minX, par0.minY, par0.minZ, par0.maxX, par0.maxY, par0.maxZ, par1);
    }

    private boolean isAreaLoaded(int par0, int par1, int par2, int par3, int par4, int par5, boolean par6) {
        if (par4 >= 0 && par1 < 256) {
            par0 >>= 4;
            par2 >>= 4;
            par3 >>= 4;
            par5 >>= 4;

            for (int var8 = par0; var8 <= par3; var8++) {
                for (int var9 = par2; var9 <= par5; var9++) {
                    if (!this.isChunkLoaded(var8, var9, par6)) {
                        return false;
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    protected boolean isChunkLoaded(int par0, int par1, boolean par2) {
        return this.chunkProvider.chunkExists(par0, par1)
            && (par2 || !this.chunkProvider.provideChunk(par0, par1).isEmpty());
    }

    public Chunk getChunkFromBlockCoords(BlockPos par0) {
        return this.getChunkFromChunkCoords(par0.getX() >> 4, par0.getZ() >> 4);
    }

    public Chunk getChunkFromChunkCoords(int par0, int par1) {
        return this.chunkProvider.provideChunk(par0, par1);
    }

    public boolean setBlockState(BlockPos par0, IBlockState par1, int par2) {
        if (!this.isValid(par0)) {
            return false;
        }

        if (!this.isRemote && this.worldInfo.getTerrainType() == WorldType.DEBUG_WORLD) {
            return false;
        }

        Chunk var4 = this.getChunkFromBlockCoords(par0);
        Block var5 = par1.getBlock();
        IBlockState var6 = var4.setBlockState(par0, par1);
        if (var6 == null) {
            return false;
        }

        Block var7 = var6.getBlock();
        if (var5.getLightOpacity() != var7.getLightOpacity() || var5.getLightValue() != var7.getLightValue()) {
            this.theProfiler.startSection("checkLight");
            this.checkLight(par0);
            this.theProfiler.endSection();
        }

        if ((par2 & 2) != 0 && (!this.isRemote || (par2 & 4) == 0) && var4.isPopulated()) {
            this.markBlockForUpdate(par0);
        }

        if (!this.isRemote && (par2 & 1) != 0) {
            this.notifyNeighborsRespectDebug(par0, var6.getBlock());
            if (var5.hasComparatorInputOverride()) {
                this.updateComparatorOutputLevel(par0, var5);
            }
        }

        return true;
    }

    public boolean setBlockToAir(BlockPos par0) {
        return this.setBlockState(par0, Blocks.air.getDefaultState(), 3);
    }

    public boolean destroyBlock(BlockPos par0, boolean par1) {
        return BlockBreakUtil.destroyBlock(this, par0, par1);
    }

    public boolean setBlockState(BlockPos par0, IBlockState par1) {
        return this.setBlockState(par0, par1, 3);
    }

    public void markBlockForUpdate(BlockPos par0) {
        for (IWorldAccess var3 : this.worldAccesses) {
            var3.markBlockForUpdate(par0);
        }
    }

    public void notifyNeighborsRespectDebug(BlockPos par0, Block par1) {
        if (this.worldInfo.getTerrainType() != WorldType.DEBUG_WORLD) {
            this.notifyNeighborsOfStateChange(par0, par1);
        }
    }

    public void markBlocksDirtyVertical(int par0, int par1, int par2, int par3) {
        if (par2 > par3) {
            int var5 = par3;
            par3 = par2;
            par2 = var5;
        }

        if (!this.provider.getHasNoSky()) {
            BlockPos.MutableBlockPos var7 = new BlockPos.MutableBlockPos(par0, par2, par1);

            for (int var6 = par2; var6 <= par3; var6++) {
                this.checkLightFor(EnumSkyBlock.SKY, var7.set(par0, var6, par1));
            }
        }

        this.markBlockRangeForRenderUpdate(par0, par2, par1, par0, par3, par1);
    }

    public void markBlockRangeForRenderUpdate(BlockPos par0, BlockPos par1) {
        this.markBlockRangeForRenderUpdate(par0.getX(), par0.getY(), par0.getZ(), par1.getX(), par1.getY(), par1.getZ());
    }

    public void markBlockRangeForRenderUpdate(int par0, int par1, int par2, int par3, int par4, int par5) {
        for (IWorldAccess var8 : this.worldAccesses) {
            var8.markBlockRangeForRenderUpdate(par0, par1, par2, par3, par4, par5);
        }
    }

    public void notifyNeighborsOfStateChange(BlockPos par0, Block par1) {
        this.notifyBlockOfStateChange(par0.west(), par1);
        this.notifyBlockOfStateChange(par0.east(), par1);
        this.notifyBlockOfStateChange(par0.down(), par1);
        this.notifyBlockOfStateChange(par0.up(), par1);
        this.notifyBlockOfStateChange(par0.north(), par1);
        this.notifyBlockOfStateChange(par0.south(), par1);
    }

    public void notifyNeighborsOfStateExcept(BlockPos par0, Block par1, EnumFacing par2) {
        if (par2 != EnumFacing.WEST) {
            this.notifyBlockOfStateChange(par0.west(), par1);
        }

        if (par2 != EnumFacing.EAST) {
            this.notifyBlockOfStateChange(par0.east(), par1);
        }

        if (par2 != EnumFacing.DOWN) {
            this.notifyBlockOfStateChange(par0.down(), par1);
        }

        if (par2 != EnumFacing.UP) {
            this.notifyBlockOfStateChange(par0.up(), par1);
        }

        if (par2 != EnumFacing.NORTH) {
            this.notifyBlockOfStateChange(par0.north(), par1);
        }

        if (par2 != EnumFacing.SOUTH) {
            this.notifyBlockOfStateChange(par0.south(), par1);
        }
    }

    public void notifyBlockOfStateChange(BlockPos par0, Block par1) {
        if (!this.isRemote) {
            IBlockState var3 = this.getBlockState(par0);

            try {
                var3.getBlock().onNeighborBlockChange(this, par0, var3, par1);
            } catch (Throwable var7) {
                CrashReport var5 = CrashReport.makeCrashReport(var7, "Exception while updating neighbours");
                CrashReportCategory var6 = var5.makeCategory("Block being updated");
                var6.addCrashSectionCallable(
                    "Source block type",
                    () -> {
                        try {
                            return String.format(
                                "ID #%d (%s // %s)",
                                Block.getIdFromBlock(par1),
                                par1.getUnlocalizedName(),
                                par1.getClass().getCanonicalName()
                            );
                        } catch (Throwable var2) {
                            return "ID #" + Block.getIdFromBlock(par1);
                        }
                    }
                );
                CrashReportCategory.addBlockInfo(var6, par0, var3);
                throw new ReportedException(var5);
            }
        }
    }

    public boolean isBlockTickPending(BlockPos par0, Block par1) {
        return false;
    }

    public boolean canSeeSky(BlockPos par0) {
        return this.getChunkFromBlockCoords(par0).canSeeSky(par0);
    }

    public boolean canBlockSeeSky(BlockPos par0) {
        if (par0.getY() >= this.getSeaLevel()) {
            return this.canSeeSky(par0);
        }

        BlockPos var2 = new BlockPos(par0.getX(), this.getSeaLevel(), par0.getZ());
        if (!this.canSeeSky(var2)) {
            return false;
        }

        for (BlockPos var4 = var2.down(); var4.getY() > par0.getY(); var4 = var4.down()) {
            Block var3 = this.getBlockState(var4).getBlock();
            if (var3.getLightOpacity() > 0 && !var3.getMaterial().isLiquid()) {
                return false;
            }
        }

        return true;
    }

    public int getLight(BlockPos par0) {
        if (par0.getY() < 0) {
            return 0;
        }

        if (par0.getY() >= 256) {
            par0 = new BlockPos(par0.getX(), 255, par0.getZ());
        }

        return this.getChunkFromBlockCoords(par0).getLightSubtracted(par0, 0);
    }

    public int getLightFromNeighbors(BlockPos par0) {
        return this.getLight(par0, true);
    }

    public int getLight(BlockPos par0, boolean par1) {
        if (par0.getX() < -30000000 || par0.getZ() < -30000000 || par0.getX() >= 30000000 || par0.getZ() >= 30000000) {
            return 15;
        }

        if (par1 && this.getBlockState(par0).getBlock().getUseNeighborBrightness()) {
            BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();
            int var4 = this.getLight(var9.set(par0.getX(), par0.getY() + 1, par0.getZ()), false);
            int var5 = this.getLight(var9.set(par0.getX() + 1, par0.getY(), par0.getZ()), false);
            int var6 = this.getLight(var9.set(par0.getX() - 1, par0.getY(), par0.getZ()), false);
            int var7 = this.getLight(var9.set(par0.getX(), par0.getY(), par0.getZ() + 1), false);
            int var8 = this.getLight(var9.set(par0.getX(), par0.getY(), par0.getZ() - 1), false);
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
            if (par0.getY() < 0) {
                return 0;
            }

            if (par0.getY() >= 256) {
                par0 = new BlockPos(par0.getX(), 255, par0.getZ());
            }

            Chunk var3 = this.getChunkFromBlockCoords(par0);
            return var3.getLightSubtracted(par0, this.skylightSubtracted);
        }
    }

    public BlockPos getHeight(BlockPos par0) {
        int var2;
        if (par0.getX() >= -30000000 && par0.getZ() >= -30000000 && par0.getX() < 30000000 && par0.getZ() < 30000000) {
            if (this.isChunkLoaded(par0.getX() >> 4, par0.getZ() >> 4, true)) {
                var2 = this.getChunkFromChunkCoords(par0.getX() >> 4, par0.getZ() >> 4)
                    .getHeightValue(par0.getX() & 15, par0.getZ() & 15);
            } else {
                var2 = 0;
            }
        } else {
            var2 = this.getSeaLevel() + 1;
        }

        return new BlockPos(par0.getX(), var2, par0.getZ());
    }

    public int getChunksLowestHorizon(int par0, int par1) {
        if (par0 >= -30000000 && par1 >= -30000000 && par0 < 30000000 && par1 < 30000000) {
            if (!this.isChunkLoaded(par0 >> 4, par1 >> 4, true)) {
                return 0;
            }

            Chunk var3 = this.getChunkFromChunkCoords(par0 >> 4, par1 >> 4);
            return var3.getLowestHeight();
        } else {
            return this.getSeaLevel() + 1;
        }
    }

    public int getLightFromNeighborsFor(EnumSkyBlock par0, BlockPos par1) {
        if (this.provider.getHasNoSky() && par0 == EnumSkyBlock.SKY) {
            return 0;
        }

        if (par1.getY() < 0) {
            par1 = new BlockPos(par1.getX(), 0, par1.getZ());
        }

        if (!this.isValid(par1)) {
            return par0.defaultLightValue;
        }

        if (!this.isBlockLoaded(par1)) {
            return par0.defaultLightValue;
        }

        if (this.getBlockState(par1).getBlock().getUseNeighborBrightness()) {
            BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();
            int var4 = this.getLightFor(par0, var9.set(par1.getX(), par1.getY() + 1, par1.getZ()));
            int var5 = this.getLightFor(par0, var9.set(par1.getX() + 1, par1.getY(), par1.getZ()));
            int var6 = this.getLightFor(par0, var9.set(par1.getX() - 1, par1.getY(), par1.getZ()));
            int var7 = this.getLightFor(par0, var9.set(par1.getX(), par1.getY(), par1.getZ() + 1));
            int var8 = this.getLightFor(par0, var9.set(par1.getX(), par1.getY(), par1.getZ() - 1));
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
            Chunk var3 = this.getChunkFromBlockCoords(par1);
            return var3.getLightFor(par0, par1);
        }
    }

    public int getLightFor(EnumSkyBlock par0, BlockPos par1) {
        if (par1.getY() < 0) {
            par1 = new BlockPos(par1.getX(), 0, par1.getZ());
        }

        if (!this.isValid(par1)) {
            return par0.defaultLightValue;
        }

        if (!this.isBlockLoaded(par1)) {
            return par0.defaultLightValue;
        }

        Chunk var3 = this.getChunkFromBlockCoords(par1);
        return var3.getLightFor(par0, par1);
    }

    public void setLightFor(EnumSkyBlock par0, BlockPos par1, int par2) {
        if (this.isValid(par1) && this.isBlockLoaded(par1)) {
            Chunk var4 = this.getChunkFromBlockCoords(par1);
            var4.setLightFor(par0, par1, par2);
            this.notifyLightSet(par1);
        }
    }

    public void notifyLightSet(BlockPos par0) {
        for (IWorldAccess var3 : this.worldAccesses) {
            var3.notifyLightSet(par0);
        }
    }

    @Override
    public int getCombinedLight(BlockPos par0, int par1) {
        int var3 = this.getLightFromNeighborsFor(EnumSkyBlock.SKY, par0);
        int var4 = this.getLightFromNeighborsFor(EnumSkyBlock.BLOCK, par0);
        if (var4 < par1) {
            var4 = par1;
        }

        return var3 << 20 | var4 << 4;
    }

    public float getLightBrightness(BlockPos par0) {
        return this.provider.getLightBrightnessTable()[this.getLightFromNeighbors(par0)];
    }

    @Override
    public IBlockState getBlockState(BlockPos par0) {
        if (!this.isValid(par0)) {
            return Blocks.air.getDefaultState();
        }

        Chunk var2 = this.getChunkFromBlockCoords(par0);
        return var2.getBlockState(par0);
    }

    public boolean isDaytime() {
        return this.skylightSubtracted < 4;
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 par0, Vec3 par1) {
        return this.rayTraceBlocks(par0, par1, false, false, false);
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 par0, Vec3 par1, boolean par2) {
        return this.rayTraceBlocks(par0, par1, par2, false, false);
    }

    public MovingObjectPosition rayTraceBlocks(Vec3 par0, Vec3 par1, boolean par2, boolean par3, boolean par4) {
        if (Double.isNaN(par0.xCoord) || Double.isNaN(par0.yCoord) || Double.isNaN(par0.zCoord)) {
            return null;
        }

        if (!Double.isNaN(par1.xCoord) && !Double.isNaN(par1.yCoord) && !Double.isNaN(par1.zCoord)) {
            int var6 = MathHelper.floor_double(par1.xCoord);
            int var7 = MathHelper.floor_double(par1.yCoord);
            int var8 = MathHelper.floor_double(par1.zCoord);
            int var9 = MathHelper.floor_double(par0.xCoord);
            int var10 = MathHelper.floor_double(par0.yCoord);
            int var11 = MathHelper.floor_double(par0.zCoord);
            BlockPos var12 = new BlockPos(var9, var10, var11);
            IBlockState var13 = this.getBlockState(var12);
            Block var14 = var13.getBlock();
            if ((!par3 || var14.getCollisionBoundingBox(this, var12, var13) != null)
                && var14.canCollideCheck(var13, par2)) {
                MovingObjectPosition var15 = var14.collisionRayTrace(this, var12, par0, par1);
                if (var15 != null) {
                    return var15;
                }
            }

            MovingObjectPosition var43 = null;
            int var16 = 200;

            while (var16-- >= 0) {
                if (Double.isNaN(par0.xCoord) || Double.isNaN(par0.yCoord) || Double.isNaN(par0.zCoord)) {
                    return null;
                }

                if (var9 == var6 && var10 == var7 && var11 == var8) {
                    return par4 ? var43 : null;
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
                double var32 = par1.xCoord - par0.xCoord;
                double var34 = par1.yCoord - par0.yCoord;
                double var36 = par1.zCoord - par0.zCoord;
                if (var17) {
                    var26 = (var20 - par0.xCoord) / var32;
                }

                if (var18) {
                    var28 = (var22 - par0.yCoord) / var34;
                }

                if (var19) {
                    var30 = (var24 - par0.zCoord) / var36;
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
                    par0 = new Vec3(var20, par0.yCoord + var34 * var26, par0.zCoord + var36 * var26);
                } else if (var28 < var30) {
                    var38 = var7 > var10 ? EnumFacing.DOWN : EnumFacing.UP;
                    par0 = new Vec3(par0.xCoord + var32 * var28, var22, par0.zCoord + var36 * var28);
                } else {
                    var38 = var8 > var11 ? EnumFacing.NORTH : EnumFacing.SOUTH;
                    par0 = new Vec3(par0.xCoord + var32 * var30, par0.yCoord + var34 * var30, var24);
                }

                var9 = MathHelper.floor_double(par0.xCoord) - (var38 == EnumFacing.EAST ? 1 : 0);
                var10 = MathHelper.floor_double(par0.yCoord) - (var38 == EnumFacing.UP ? 1 : 0);
                var11 = MathHelper.floor_double(par0.zCoord) - (var38 == EnumFacing.SOUTH ? 1 : 0);
                var12 = new BlockPos(var9, var10, var11);
                IBlockState var39 = this.getBlockState(var12);
                Block var40 = var39.getBlock();
                if (!par3 || var40.getCollisionBoundingBox(this, var12, var39) != null) {
                    if (var40.canCollideCheck(var39, par2)) {
                        MovingObjectPosition var41 = var40.collisionRayTrace(this, var12, par0, par1);
                        if (var41 != null) {
                            return var41;
                        }
                    } else {
                        var43 = new MovingObjectPosition(MovingObjectPosition.MovingObjectType.MISS, par0, var38, var12);
                    }
                }
            }

            return par4 ? var43 : null;
        } else {
            return null;
        }
    }

    public void playSoundAtEntity(Entity par0, String par1, float par2, float par3) {
        for (IWorldAccess var6 : this.worldAccesses) {
            var6.playSound(par1, par0.posX, par0.posY, par0.posZ, par2, par3);
        }
    }

    public void playSoundToNearExcept(EntityPlayer par0, String par1, float par2, float par3) {
        for (IWorldAccess var6 : this.worldAccesses) {
            var6.playSoundToNearExcept(par0, par1, par0.posX, par0.posY, par0.posZ, par2, par3);
        }
    }

    public void playSoundEffect(double par0, double par1, double par2, String par3, float par4, float par5) {
        for (IWorldAccess var11 : this.worldAccesses) {
            var11.playSound(par3, par0, par2, (double)par4, par4, par5);
        }
    }

    public void playSound(double par0, double par1, double par2, String par3, float par4, float par5, boolean par6) {
    }

    public void playRecord(BlockPos par0, String par1) {
        for (IWorldAccess var4 : this.worldAccesses) {
            var4.playRecord(par1, par0);
        }
    }

    public void spawnParticle(
        EnumParticleTypes par0,
        double par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        int... par7
    ) {
        this.spawnParticle(
            par0.getParticleID(), par0.getShouldIgnoreRange(), par1, par3, par5, (double)par7, par5, par6, par7
        );
    }

    public void spawnParticle(
        EnumParticleTypes par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    ) {
        this.spawnParticle(
            par0.getParticleID(),
            par0.getShouldIgnoreRange() | par1,
            par2,
            par4,
            par6,
            (double)par8,
            par6,
            par7,
            par8
        );
    }

    private void spawnParticle(
        int par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    ) {
        for (IWorldAccess var17 : this.worldAccesses) {
            var17.spawnParticle(par0, par1, par2, par4, par6, (double)par8, par6, par7, par8);
        }
    }

    public boolean addWeatherEffect(Entity par0) {
        this.weatherEffects.add(par0);
        return true;
    }

    public boolean spawnEntityInWorld(Entity par0) {
        int var2 = MathHelper.floor_double(par0.posX / 16.0);
        int var3 = MathHelper.floor_double(par0.posZ / 16.0);
        boolean var4 = par0.forceSpawn;
        if (par0 instanceof EntityPlayer) {
            var4 = true;
        }

        if (!var4 && !this.isChunkLoaded(var2, var3, true)) {
            return false;
        }

        if (par0 instanceof EntityPlayer) {
            EntityPlayer var5 = (EntityPlayer)par0;
            this.playerEntities.add(var5);
            this.updateAllPlayersSleepingFlag();
        }

        this.getChunkFromChunkCoords(var2, var3).addEntity(par0);
        this.loadedEntityList.add(par0);
        this.onEntityAdded(par0);
        return true;
    }

    protected void onEntityAdded(Entity par0) {
        for (IWorldAccess var3 : this.worldAccesses) {
            var3.onEntityAdded(par0);
        }
    }

    protected void onEntityRemoved(Entity par0) {
        for (IWorldAccess var3 : this.worldAccesses) {
            var3.onEntityRemoved(par0);
        }
    }

    public void removeEntity(Entity par0) {
        if (par0.riddenByEntity != null) {
            par0.riddenByEntity.mountEntity(null);
        }

        if (par0.ridingEntity != null) {
            par0.mountEntity(null);
        }

        par0.setDead();
        if (par0 instanceof EntityPlayer) {
            this.playerEntities.remove(par0);
            this.updateAllPlayersSleepingFlag();
            this.onEntityRemoved(par0);
        }
    }

    public void removePlayerEntityDangerously(Entity par0) {
        par0.setDead();
        if (par0 instanceof EntityPlayer) {
            this.playerEntities.remove(par0);
            this.updateAllPlayersSleepingFlag();
        }

        int var2 = par0.chunkCoordX;
        int var3 = par0.chunkCoordZ;
        if (par0.addedToChunk && this.isChunkLoaded(var2, var3, true)) {
            this.getChunkFromChunkCoords(var2, var3).removeEntity(par0);
        }

        this.loadedEntityList.remove(par0);
        this.onEntityRemoved(par0);
    }

    public void addWorldAccess(IWorldAccess par0) {
        this.worldAccesses.add(par0);
    }

    public void removeWorldAccess(IWorldAccess par0) {
        this.worldAccesses.remove(par0);
    }

    public List<AxisAlignedBB> getCollidingBoundingBoxes(Entity par0, AxisAlignedBB par1) {
        ArrayList var3 = Lists.newArrayList();
        int var4 = MathHelper.floor_double(par1.minX);
        int var5 = MathHelper.floor_double(par1.maxX + 1.0);
        int var6 = MathHelper.floor_double(par1.minY);
        int var7 = MathHelper.floor_double(par1.maxY + 1.0);
        int var8 = MathHelper.floor_double(par1.minZ);
        int var9 = MathHelper.floor_double(par1.maxZ + 1.0);
        WorldBorder var10 = this.getWorldBorder();
        boolean var11 = par0.isOutsideBorder();
        boolean var12 = this.isInsideBorder(var10, par0);
        IBlockState var13 = Blocks.stone.getDefaultState();
        BlockPos.MutableBlockPos var14 = new BlockPos.MutableBlockPos();

        for (int var15 = var4; var15 < var5; var15++) {
            for (int var16 = var8; var16 < var9; var16++) {
                if (this.isBlockLoaded(var14.set(var15, 64, var16))) {
                    for (int var17 = var6 - 1; var17 < var7; var17++) {
                        var14.set(var15, var17, var16);
                        if (var11 && var12) {
                            par0.setOutsideBorder(false);
                        } else if (!var11 && !var12) {
                            par0.setOutsideBorder(true);
                        }

                        IBlockState var18 = var13;
                        if (var10.contains(var14) || !var12) {
                            var18 = this.getBlockState(var14);
                        }

                        var18.getBlock().addCollisionBoxesToList(this, var14, var18, par1, var3, par0);
                    }
                }
            }
        }

        double var20 = 0.25;
        if (!(par0 instanceof EntityTNTPrimed)
            && !(par0 instanceof EntityFallingBlock)
            && !(par0 instanceof EntityItem)
            && !(par0 instanceof EntityFX)) {
            List var21 = this.getEntitiesWithinAABBExcludingEntity(par0, par1.expand(var20, var20, var20));

            for (int var22 = 0; var22 < var21.size(); var22++) {
                if (par0.riddenByEntity != var21 && par0.ridingEntity != var21) {
                    AxisAlignedBB var19 = ((Entity)var21.get(var22)).getCollisionBoundingBox();
                    if (var19 != null && var19.intersectsWith(par1)) {
                        var3.add(var19);
                    }

                    var19 = par0.getCollisionBox((Entity)var21.get(var22));
                    if (var19 != null && var19.intersectsWith(par1)) {
                        var3.add(var19);
                    }
                }
            }

            return var3;
        } else {
            return var3;
        }
    }

    public boolean isInsideBorder(WorldBorder par0, Entity par1) {
        double var3 = par0.minX();
        double var5 = par0.minZ();
        double var7 = par0.maxX();
        double var9 = par0.maxZ();
        if (par1.isOutsideBorder()) {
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

        return par1.posX > var3 && par1.posX < var7 && par1.posZ > var5 && par1.posZ < var9;
    }

    public List<AxisAlignedBB> getCollisionBoxes(AxisAlignedBB par0) {
        ArrayList var2 = Lists.newArrayList();
        int var3 = MathHelper.floor_double(par0.minX);
        int var4 = MathHelper.floor_double(par0.maxX + 1.0);
        int var5 = MathHelper.floor_double(par0.minY);
        int var6 = MathHelper.floor_double(par0.maxY + 1.0);
        int var7 = MathHelper.floor_double(par0.minZ);
        int var8 = MathHelper.floor_double(par0.maxZ + 1.0);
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

                        var13.getBlock().addCollisionBoxesToList(this, var9, var13, par0, var2, null);
                    }
                }
            }
        }

        return var2;
    }

    public int calculateSkylightSubtracted(float par0) {
        float var2 = this.getCelestialAngle(par0);
        float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
        var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
        var3 = 1.0F - var3;
        var3 = (float)(var3 * (1.0 - this.getRainStrength(par0) * 5.0F / 16.0));
        var3 = (float)(var3 * (1.0 - this.getThunderStrength(par0) * 5.0F / 16.0));
        var3 = 1.0F - var3;
        return (int)(var3 * 11.0F);
    }

    public float getSunBrightness(float par0) {
        float var2 = this.getCelestialAngle(par0);
        float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
        var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
        var3 = 1.0F - var3;
        var3 = (float)(var3 * (1.0 - this.getRainStrength(par0) * 5.0F / 16.0));
        var3 = (float)(var3 * (1.0 - this.getThunderStrength(par0) * 5.0F / 16.0));
        return var3 * 0.8F + 0.2F;
    }

    public Vec3 getSkyColor(Entity par0, float par1) {
        float var3 = this.getCelestialAngle(par1);
        float var4 = MathHelper.cos(var3 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
        var4 = MathHelper.clamp_float(var4, 0.0F, 1.0F);
        int var5 = MathHelper.floor_double(par0.posX);
        int var6 = MathHelper.floor_double(par0.posY);
        int var7 = MathHelper.floor_double(par0.posZ);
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
        float var15 = this.getRainStrength(par1);
        if (var15 > 0.0F) {
            float var16 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.6F;
            float var17 = 1.0F - var15 * 0.75F;
            var12 = var12 * var17 + var16 * (1.0F - var17);
            var13 = var13 * var17 + var16 * (1.0F - var17);
            var14 = var14 * var17 + var16 * (1.0F - var17);
        }

        float var23 = this.getThunderStrength(par1);
        if (var23 > 0.0F) {
            float var24 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.2F;
            float var18 = 1.0F - var23 * 0.75F;
            var12 = var12 * var18 + var24 * (1.0F - var18);
            var13 = var13 * var18 + var24 * (1.0F - var18);
            var14 = var14 * var18 + var24 * (1.0F - var18);
        }

        if (this.lastLightningBolt > 0) {
            float var25 = this.lastLightningBolt - par1;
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

    public float getCelestialAngle(float par0) {
        return this.provider.calculateCelestialAngle(this.worldInfo.getWorldTime(), par0);
    }

    public int getMoonPhase() {
        return this.provider.getMoonPhase(this.worldInfo.getWorldTime());
    }

    public float getCurrentMoonPhaseFactor() {
        return WorldProvider.moonPhaseFactors[this.provider.getMoonPhase(this.worldInfo.getWorldTime())];
    }

    public float getCelestialAngleRadians(float par0) {
        float var2 = this.getCelestialAngle(par0);
        return var2 * (float) Math.PI * 2.0F;
    }

    public Vec3 getCloudColour(float par0) {
        float var2 = this.getCelestialAngle(par0);
        float var3 = MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
        var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
        long var4 = 16777215L;
        float var6 = (float)(var4 >> 16 & 255L) / 255.0F;
        float var7 = (float)(var4 >> 8 & 255L) / 255.0F;
        float var8 = (float)(var4 & 255L) / 255.0F;
        float var9 = this.getRainStrength(par0);
        if (var9 > 0.0F) {
            float var10 = (var6 * 0.3F + var7 * 0.59F + var8 * 0.11F) * 0.6F;
            float var11 = 1.0F - var9 * 0.95F;
            var6 = var6 * var11 + var10 * (1.0F - var11);
            var7 = var7 * var11 + var10 * (1.0F - var11);
            var8 = var8 * var11 + var10 * (1.0F - var11);
        }

        var6 *= var3 * 0.9F + 0.1F;
        var7 *= var3 * 0.9F + 0.1F;
        var8 *= var3 * 0.85F + 0.15F;
        float var17 = this.getThunderStrength(par0);
        if (var17 > 0.0F) {
            float var18 = (var6 * 0.3F + var7 * 0.59F + var8 * 0.11F) * 0.2F;
            float var12 = 1.0F - var17 * 0.95F;
            var6 = var6 * var12 + var18 * (1.0F - var12);
            var7 = var7 * var12 + var18 * (1.0F - var12);
            var8 = var8 * var12 + var18 * (1.0F - var12);
        }

        return new Vec3(var6, var7, var8);
    }

    public Vec3 getFogColor(float par0) {
        float var2 = this.getCelestialAngle(par0);
        return this.provider.getFogColor(var2, par0);
    }

    public BlockPos getPrecipitationHeight(BlockPos par0) {
        return this.getChunkFromBlockCoords(par0).getPrecipitationHeight(par0);
    }

    public BlockPos getTopSolidOrLiquidBlock(BlockPos par0) {
        Chunk var2 = this.getChunkFromBlockCoords(par0);
        BlockPos var3 = new BlockPos(par0.getX(), var2.getTopFilledSegment() + 16, par0.getZ());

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

    public float getStarBrightness(float par0) {
        float var2 = this.getCelestialAngle(par0);
        float var3 = 1.0F - (MathHelper.cos(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
        var3 = MathHelper.clamp_float(var3, 0.0F, 1.0F);
        return var3 * var3 * 0.5F;
    }

    public void scheduleUpdate(BlockPos par0, Block par1, int par2) {
    }

    public void updateBlockTick(BlockPos par0, Block par1, int par2, int par3) {
    }

    public void scheduleBlockUpdate(BlockPos par0, Block par1, int par2, int par3) {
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

    public void addTileEntity(TileEntity par0) {
        if (par0 instanceof ITickable) {
            this.tickableTileEntities.add(par0);
        }
    }

    public void addTileEntities(Collection<TileEntity> par0) {
        if (this.processingLoadedTiles) {
            this.addedTileEntityList.addAll(par0);
        } else {
            for (TileEntity var3 : par0) {
                this.loadedTileEntityList.add(var3);
                if (var3 instanceof ITickable) {
                    this.tickableTileEntities.add(var3);
                }
            }
        }
    }

    public void updateEntity(Entity par0) {
        this.updateEntityWithOptionalForce(par0, true);
    }

    public void updateEntityWithOptionalForce(Entity par0, boolean par1) {
        int var3 = MathHelper.floor_double(par0.posX);
        int var4 = MathHelper.floor_double(par0.posZ);
        byte var5 = 32;
        if (!par1 || this.isAreaLoaded(var3 - var5, 0, var4 - var5, var3 + var5, 0, var4 + var5, true)) {
            par0.lastTickPosX = par0.posX;
            par0.lastTickPosY = par0.posY;
            par0.lastTickPosZ = par0.posZ;
            par0.prevRotationYaw = par0.rotationYaw;
            par0.prevRotationPitch = par0.rotationPitch;
            if (par1 && par0.addedToChunk) {
                par0.ticksExisted++;
                if (par0.ridingEntity != null) {
                    par0.updateRidden();
                } else {
                    par0.onUpdate();
                }
            }

            this.theProfiler.startSection("chunkCheck");
            if (Double.isNaN(par0.posX) || Double.isInfinite(par0.posX)) {
                par0.posX = par0.lastTickPosX;
            }

            if (Double.isNaN(par0.posY) || Double.isInfinite(par0.posY)) {
                par0.posY = par0.lastTickPosY;
            }

            if (Double.isNaN(par0.posZ) || Double.isInfinite(par0.posZ)) {
                par0.posZ = par0.lastTickPosZ;
            }

            if (Double.isNaN(par0.rotationPitch) || Double.isInfinite(par0.rotationPitch)) {
                par0.rotationPitch = par0.prevRotationPitch;
            }

            if (Double.isNaN(par0.rotationYaw) || Double.isInfinite(par0.rotationYaw)) {
                par0.rotationYaw = par0.prevRotationYaw;
            }

            int var6 = MathHelper.floor_double(par0.posX / 16.0);
            int var7 = MathHelper.floor_double(par0.posY / 16.0);
            int var8 = MathHelper.floor_double(par0.posZ / 16.0);
            if (!par0.addedToChunk || par0.chunkCoordX != var6 || par0.chunkCoordY != var7 || par0.chunkCoordZ != var8) {
                if (par0.addedToChunk && this.isChunkLoaded(par0.chunkCoordX, par0.chunkCoordZ, true)) {
                    this.getChunkFromChunkCoords(par0.chunkCoordX, par0.chunkCoordZ)
                        .removeEntityAtIndex(par0, par0.chunkCoordY);
                }

                if (this.isChunkLoaded(var6, var8, true)) {
                    par0.addedToChunk = true;
                    this.getChunkFromChunkCoords(var6, var8).addEntity(par0);
                } else {
                    par0.addedToChunk = false;
                }
            }

            this.theProfiler.endSection();
            if (par1 && par0.addedToChunk && par0.riddenByEntity != null) {
                if (!par0.riddenByEntity.isDead && par0.riddenByEntity.ridingEntity == par0) {
                    this.updateEntity(par0.riddenByEntity);
                } else {
                    par0.riddenByEntity.ridingEntity = null;
                    par0.riddenByEntity = null;
                }
            }
        }
    }

    public boolean checkNoEntityCollision(AxisAlignedBB par0) {
        return this.checkNoEntityCollision(par0, null);
    }

    public boolean checkNoEntityCollision(AxisAlignedBB par0, Entity par1) {
        for (Entity var5 : this.getEntitiesWithinAABBExcludingEntity(null, par0)) {
            if (!var5.isDead
                && var5.preventEntitySpawning
                && var5 != par1
                && (par1 == null || par1.ridingEntity != var5 && par1.riddenByEntity != var5)) {
                return false;
            }
        }

        return true;
    }

    public boolean checkBlockCollision(AxisAlignedBB par0) {
        int var2 = MathHelper.floor_double(par0.minX);
        int var3 = MathHelper.floor_double(par0.maxX);
        int var4 = MathHelper.floor_double(par0.minY);
        int var5 = MathHelper.floor_double(par0.maxY);
        int var6 = MathHelper.floor_double(par0.minZ);
        int var7 = MathHelper.floor_double(par0.maxZ);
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

    public boolean isAnyLiquid(AxisAlignedBB par0) {
        int var2 = MathHelper.floor_double(par0.minX);
        int var3 = MathHelper.floor_double(par0.maxX);
        int var4 = MathHelper.floor_double(par0.minY);
        int var5 = MathHelper.floor_double(par0.maxY);
        int var6 = MathHelper.floor_double(par0.minZ);
        int var7 = MathHelper.floor_double(par0.maxZ);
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

    public boolean isFlammableWithin(AxisAlignedBB par0) {
        int var2 = MathHelper.floor_double(par0.minX);
        int var3 = MathHelper.floor_double(par0.maxX + 1.0);
        int var4 = MathHelper.floor_double(par0.minY);
        int var5 = MathHelper.floor_double(par0.maxY + 1.0);
        int var6 = MathHelper.floor_double(par0.minZ);
        int var7 = MathHelper.floor_double(par0.maxZ + 1.0);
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

    public boolean handleMaterialAcceleration(AxisAlignedBB par0, Material par1, Entity par2) {
        int var4 = MathHelper.floor_double(par0.minX);
        int var5 = MathHelper.floor_double(par0.maxX + 1.0);
        int var6 = MathHelper.floor_double(par0.minY);
        int var7 = MathHelper.floor_double(par0.maxY + 1.0);
        int var8 = MathHelper.floor_double(par0.minZ);
        int var9 = MathHelper.floor_double(par0.maxZ + 1.0);
        if (!this.isAreaLoaded(var4, var6, var8, var5, var7, var9, true)) {
            return false;
        }

        boolean var10 = false;
        Vec3 var11 = new Vec3(0.0, 0.0, 0.0);
        BlockPos.MutableBlockPos var12 = new BlockPos.MutableBlockPos();

        for (int var13 = var4; var13 < var5; var13++) {
            for (int var14 = var6; var14 < var7; var14++) {
                for (int var15 = var8; var15 < var9; var15++) {
                    var12.set(var13, var14, var15);
                    IBlockState var16 = this.getBlockState(var12);
                    Block var17 = var16.getBlock();
                    if (var17.getMaterial() == par1) {
                        double var18 = var14 + 1
                            - BlockLiquid.getLiquidHeightPercent(var16.getValue(BlockLiquid.LEVEL));
                        if (var7 >= var18) {
                            var10 = true;
                            var11 = var17.modifyAcceleration(this, var12, par2, var11);
                        }
                    }
                }
            }
        }

        if (var11.lengthVector() > 0.0 && par2.isPushedByWater()) {
            var11 = var11.normalize();
            double var21 = 0.014;
            par2.motionX = par2.motionX + var11.xCoord * var21;
            par2.motionY = par2.motionY + var11.yCoord * var21;
            par2.motionZ = par2.motionZ + var11.zCoord * var21;
        }

        return var10;
    }

    public boolean isMaterialInBB(AxisAlignedBB par0, Material par1) {
        int var3 = MathHelper.floor_double(par0.minX);
        int var4 = MathHelper.floor_double(par0.maxX + 1.0);
        int var5 = MathHelper.floor_double(par0.minY);
        int var6 = MathHelper.floor_double(par0.maxY + 1.0);
        int var7 = MathHelper.floor_double(par0.minZ);
        int var8 = MathHelper.floor_double(par0.maxZ + 1.0);
        BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

        for (int var10 = var3; var10 < var4; var10++) {
            for (int var11 = var5; var11 < var6; var11++) {
                for (int var12 = var7; var12 < var8; var12++) {
                    if (this.getBlockState(var9.set(var10, var11, var12)).getBlock().getMaterial() == par1) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean isAABBInMaterial(AxisAlignedBB par0, Material par1) {
        int var3 = MathHelper.floor_double(par0.minX);
        int var4 = MathHelper.floor_double(par0.maxX + 1.0);
        int var5 = MathHelper.floor_double(par0.minY);
        int var6 = MathHelper.floor_double(par0.maxY + 1.0);
        int var7 = MathHelper.floor_double(par0.minZ);
        int var8 = MathHelper.floor_double(par0.maxZ + 1.0);
        BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

        for (int var10 = var3; var10 < var4; var10++) {
            for (int var11 = var5; var11 < var6; var11++) {
                for (int var12 = var7; var12 < var8; var12++) {
                    IBlockState var13 = this.getBlockState(var9.set(var10, var11, var12));
                    Block var14 = var13.getBlock();
                    if (var14.getMaterial() == par1) {
                        int var15 = var13.getValue(BlockLiquid.LEVEL);
                        double var16 = var11 + 1;
                        if (var15 < 8) {
                            var16 = var11 + 1 - var15 / 8.0;
                        }

                        if (var16 >= par0.minY) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    public Explosion createExplosion(Entity par0, double par1, double par2, double par3, float par4, boolean par5) {
        return this.newExplosion(par0, par1, par3, (double)par5, par4, false, par5);
    }

    public Explosion newExplosion(
        Entity par0, double par1, double par2, double par3, float par4, boolean par5, boolean par6
    ) {
        Explosion var11 = new Explosion(this, par0, par1, par3, (double)par5, par4, par5, par6);
        var11.doExplosionA();
        var11.doExplosionB(true);
        return var11;
    }

    public float getBlockDensity(Vec3 par0, AxisAlignedBB par1) {
        double var3 = 1.0 / ((par1.maxX - par1.minX) * 2.0 + 1.0);
        double var5 = 1.0 / ((par1.maxY - par1.minY) * 2.0 + 1.0);
        double var7 = 1.0 / ((par1.maxZ - par1.minZ) * 2.0 + 1.0);
        double var9 = (1.0 - Math.floor(1.0 / var3) * var3) / 2.0;
        double var11 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
        if (var3 >= 0.0 && var5 >= 0.0 && var7 >= 0.0) {
            int var13 = 0;
            int var14 = 0;

            for (float var15 = 0.0F; var15 <= 1.0F; var15 = (float)(var15 + var3)) {
                for (float var16 = 0.0F; var16 <= 1.0F; var16 = (float)(var16 + var5)) {
                    for (float var17 = 0.0F; var17 <= 1.0F; var17 = (float)(var17 + var7)) {
                        double var18 = par1.minX + (par1.maxX - par1.minX) * var15;
                        double var20 = par1.minY + (par1.maxY - par1.minY) * var16;
                        double var22 = par1.minZ + (par1.maxZ - par1.minZ) * var17;
                        if (this.rayTraceBlocks(new Vec3(var18 + var9, var20, var22 + var11), par0) == null) {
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

    public boolean extinguishFire(EntityPlayer par0, BlockPos par1, EnumFacing par2) {
        par1 = par1.offset(par2);
        if (this.getBlockState(par1).getBlock() == Blocks.fire) {
            this.playAuxSFXAtEntity(par0, 1004, par1, 0);
            this.setBlockToAir(par1);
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
    public TileEntity getTileEntity(BlockPos par0) {
        if (!this.isValid(par0)) {
            return null;
        }

        TileEntity var2 = null;
        if (this.processingLoadedTiles) {
            for (TileEntity var4 : this.addedTileEntityList) {
                if (!var4.isInvalid() && var4.getPos().equals(par0)) {
                    var2 = var4;
                    break;
                }
            }
        }

        if (var2 == null) {
            var2 = this.getChunkFromBlockCoords(par0).getTileEntity(par0, Chunk.EnumCreateEntityType.IMMEDIATE);
        }

        if (var2 == null) {
            for (TileEntity var6 : this.addedTileEntityList) {
                if (!var6.isInvalid() && var6.getPos().equals(par0)) {
                    var2 = var6;
                    break;
                }
            }
        }

        return var2;
    }

    public void setTileEntity(BlockPos par0, TileEntity par1) {
        if (par1 != null && !par1.isInvalid()) {
            if (this.processingLoadedTiles) {
                par1.setPos(par0);
                Iterator var3 = this.addedTileEntityList.iterator();

                while (var3.hasNext()) {
                    TileEntity var4 = (TileEntity)var3.next();
                    if (var4.getPos().equals(par0)) {
                        var4.invalidate();
                        var3.remove();
                    }
                }

                this.addedTileEntityList.add(par1);
            } else {
                this.addTileEntity(par1);
                this.getChunkFromBlockCoords(par0).addTileEntity(par0, par1);
            }
        }
    }

    public void removeTileEntity(BlockPos par0) {
        TileEntity var2 = this.getTileEntity(par0);
        if (var2 != null && this.processingLoadedTiles) {
            var2.invalidate();
            this.addedTileEntityList.remove(var2);
        } else {
            if (var2 != null) {
                this.addedTileEntityList.remove(var2);
                this.loadedTileEntityList.remove(var2);
                this.tickableTileEntities.remove(var2);
            }

            this.getChunkFromBlockCoords(par0).removeTileEntity(par0);
        }
    }

    public void markTileEntityForRemoval(TileEntity par0) {
        this.tileEntitiesToBeRemoved.add(par0);
    }

    public boolean isBlockFullCube(BlockPos par0) {
        IBlockState var2 = this.getBlockState(par0);
        AxisAlignedBB var3 = var2.getBlock().getCollisionBoundingBox(this, par0, var2);
        return var3 != null && var3.getAverageEdgeLength() >= 1.0;
    }

    public static boolean doesBlockHaveSolidTopSurface(IBlockAccess par0, BlockPos par1) {
        IBlockState var2 = par0.getBlockState(par1);
        Block var3 = var2.getBlock();
        return var3.getMaterial().isOpaque() && var3.isFullCube()
            || (
                var3 instanceof BlockStairs
                    ? var2.getValue(BlockStairs.HALF) == BlockStairs.EnumHalf.TOP
                    : (
                        var3 instanceof BlockSlab
                            ? var2.getValue(BlockSlab.HALF) == BlockSlab.EnumBlockHalf.TOP
                            : var3 instanceof BlockHopper
                                || var3 instanceof BlockSnow && var2.getValue(BlockSnow.LAYERS) == 7
                    )
            );
    }

    public boolean isBlockNormalCube(BlockPos par0, boolean par1) {
        if (!this.isValid(par0)) {
            return par1;
        }

        Chunk var3 = this.chunkProvider.provideChunk(par0);
        if (var3.isEmpty()) {
            return par1;
        }

        Block var4 = this.getBlockState(par0).getBlock();
        return var4.getMaterial().isOpaque() && var4.isFullCube();
    }

    public void calculateInitialSkylight() {
        int var1 = this.calculateSkylightSubtracted(1.0F);
        if (var1 != this.skylightSubtracted) {
            this.skylightSubtracted = var1;
        }
    }

    public void setAllowedSpawnTypes(boolean par0, boolean par1) {
        this.spawnHostileMobs = par0;
        this.spawnPeacefulMobs = par1;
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

    protected void playMoodSoundAndCheckLight(int par0, int par1, Chunk par2) {
        this.theProfiler.endStartSection("moodSound");
        if (this.ambientTickCountdown == 0 && !this.isRemote) {
            this.updateLCG = this.updateLCG * 3 + 1013904223;
            int var4 = this.updateLCG >> 2;
            int var5 = var4 & 15;
            int var6 = var4 >> 8 & 15;
            int var7 = var4 >> 16 & 0xFF;
            BlockPos var8 = new BlockPos(var5, var7, var6);
            Block var9 = par2.getBlock(var8);
            var5 += par0;
            var6 += par1;
            if (var9.getMaterial() == Material.air
                && this.getLight(var8) <= this.rand.nextInt(8)
                && this.getLightFor(EnumSkyBlock.SKY, var8) <= 0) {
                EntityPlayer var10 = this.getClosestPlayer(var5 + 0.5, var7 + 0.5, var6 + 0.5, 8.0);
                if (var10 != null && var10.getDistanceSq(var5 + 0.5, var7 + 0.5, var6 + 0.5) > 4.0) {
                    this.playSoundEffect(
                        var5 + 0.5,
                        var7 + 0.5,
                        var6 + 0.5,
                        "ambient.cave.cave",
                        0.7F,
                        0.8F + this.rand.nextFloat() * 0.2F
                    );
                    this.ambientTickCountdown = this.rand.nextInt(12000) + 6000;
                }
            }
        }

        this.theProfiler.endStartSection("checkLight");
        par2.enqueueRelightChecks();
    }

    protected void updateBlocks() {
        this.setActivePlayerChunksAndCheckLight();
    }

    public void forceBlockUpdateTick(Block par0, BlockPos par1, Random par2) {
        this.scheduledUpdatesAreImmediate = true;
        par0.updateTick(this, par1, this.getBlockState(par1), par2);
        this.scheduledUpdatesAreImmediate = false;
    }

    public boolean canBlockFreezeWater(BlockPos par0) {
        return this.canBlockFreeze(par0, false);
    }

    public boolean canBlockFreezeNoWater(BlockPos par0) {
        return this.canBlockFreeze(par0, true);
    }

    public boolean canBlockFreeze(BlockPos par0, boolean par1) {
        BiomeGenBase var3 = this.getBiomeGenForCoords(par0);
        float var4 = var3.getFloatTemperature(par0);
        if (!(var4 > 0.15F) && par0.getY() >= 0 && par0.getY() < 256 && this.getLightFor(EnumSkyBlock.BLOCK, par0) < 10
            )
         {
            IBlockState var5 = this.getBlockState(par0);
            Block var6 = var5.getBlock();
            if ((var6 == Blocks.water || var6 == Blocks.flowing_water) && var5.getValue(BlockLiquid.LEVEL) == 0) {
                if (!par1) {
                    return true;
                }

                boolean var7 = this.isWater(par0.west())
                    && this.isWater(par0.east())
                    && this.isWater(par0.north())
                    && this.isWater(par0.south());
                return !var7;
            }
        }

        return false;
    }

    private boolean isWater(BlockPos par0) {
        return this.getBlockState(par0).getBlock().getMaterial() == Material.water;
    }

    public boolean canSnowAt(BlockPos par0, boolean par1) {
        BiomeGenBase var3 = this.getBiomeGenForCoords(par0);
        float var4 = var3.getFloatTemperature(par0);
        if (var4 > 0.15F) {
            return false;
        } else if (!par1) {
            return true;
        } else if (par0.getY() >= 0 && par0.getY() < 256 && this.getLightFor(EnumSkyBlock.BLOCK, par0) < 10) {
            Block var5 = this.getBlockState(par0).getBlock();
            return var5.getMaterial() == Material.air && Blocks.snow_layer.canPlaceBlockAt(this, par0);
        } else {
            return false;
        }
    }

    public boolean checkLight(BlockPos par0) {
        boolean var2 = false;
        if (!this.provider.getHasNoSky()) {
            var2 = this.checkLightFor(EnumSkyBlock.SKY, par0);
        }

        return var2 | this.checkLightFor(EnumSkyBlock.BLOCK, par0);
    }

    private int getRawLight(BlockPos par0, EnumSkyBlock par1) {
        if (par1 == EnumSkyBlock.SKY && this.canSeeSky(par0)) {
            return 15;
        }

        Block var3 = this.getBlockState(par0).getBlock();
        int var4 = par1 == EnumSkyBlock.SKY ? 0 : var3.getLightValue();
        int var5 = var3.getLightOpacity();
        if (var5 >= 15 && var3.getLightValue() > 0) {
            var5 = 1;
        }

        if (var5 < 1) {
            var5 = 1;
        }

        if (var5 >= 15) {
            return 0;
        }

        if (var4 >= 14) {
            return var4;
        }

        BlockPos.MutableBlockPos var6 = new BlockPos.MutableBlockPos();

        for (EnumFacing var10 : EnumFacing.values()) {
            var6.set(
                par0.getX() + var10.getFrontOffsetX(),
                par0.getY() + var10.getFrontOffsetY(),
                par0.getZ() + var10.getFrontOffsetZ()
            );
            int var11 = this.getLightFor(par1, var6) - var5;
            if (var11 > var4) {
                var4 = var11;
            }

            if (var4 >= 14) {
                return var4;
            }
        }

        return var4;
    }

    public boolean checkLightFor(EnumSkyBlock par0, BlockPos par1) {
        if (!this.isAreaLoaded(par1, 17, false)) {
            return false;
        }

        int var3 = 0;
        int var4 = 0;
        this.theProfiler.startSection("getBrightness");
        int var5 = this.getLightFor(par0, par1);
        int var6 = this.getRawLight(par1, par0);
        int var7 = par1.getX();
        int var8 = par1.getY();
        int var9 = par1.getZ();
        BlockPos.MutableBlockPos var10 = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos var11 = new BlockPos.MutableBlockPos();
        if (var6 > var5) {
            this.lightUpdateBlockList[var4++] = 133152;
        } else if (var6 < var5) {
            this.lightUpdateBlockList[var4++] = 133152 | var5 << 18;

            while (var3 < var4) {
                int var12 = this.lightUpdateBlockList[var3++];
                int var13 = (var12 & 63) - 32 + var7;
                int var14 = (var12 >> 6 & 63) - 32 + var8;
                int var15 = (var12 >> 12 & 63) - 32 + var9;
                int var16 = var12 >> 18 & 15;
                var10.set(var13, var14, var15);
                int var17 = this.getLightFor(par0, var10);
                if (var17 == var16) {
                    this.setLightFor(par0, var10, 0);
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
                                var17 = this.getLightFor(par0, var11);
                                if (var17 == var16 - var28 && var4 < this.lightUpdateBlockList.length) {
                                    this.lightUpdateBlockList[var4++] = var25 - var7 + 32
                                        | var26 - var8 + 32 << 6
                                        | var27 - var9 + 32 << 12
                                        | var16 - var28 << 18;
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
            int var33 = this.getLightFor(par0, var10);
            int var35 = this.getRawLight(var10, par0);
            if (var35 != var33) {
                this.setLightFor(par0, var10, var35);
                if (var35 > var33) {
                    int var36 = Math.abs(var30 - var7);
                    int var37 = Math.abs(var31 - var8);
                    int var38 = Math.abs(var32 - var9);
                    boolean var39 = var4 < this.lightUpdateBlockList.length - 6;
                    if (var36 + var37 + var38 < 17 && var39) {
                        if (this.getLightFor(par0, var11.set(var30 - 1, var31, var32)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                - 1
                                - var7
                                + 32
                                + (var31 - var8 + 32 << 6)
                                + (var32 - var9 + 32 << 12);
                        }

                        if (this.getLightFor(par0, var11.set(var30 + 1, var31, var32)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                + 1
                                - var7
                                + 32
                                + (var31 - var8 + 32 << 6)
                                + (var32 - var9 + 32 << 12);
                        }

                        if (this.getLightFor(par0, var11.set(var30, var31 - 1, var32)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                - var7
                                + 32
                                + (var31 - 1 - var8 + 32 << 6)
                                + (var32 - var9 + 32 << 12);
                        }

                        if (this.getLightFor(par0, var11.set(var30, var31 + 1, var32)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                - var7
                                + 32
                                + (var31 + 1 - var8 + 32 << 6)
                                + (var32 - var9 + 32 << 12);
                        }

                        if (this.getLightFor(par0, var11.set(var30, var31, var32 - 1)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                - var7
                                + 32
                                + (var31 - var8 + 32 << 6)
                                + (var32 - 1 - var9 + 32 << 12);
                        }

                        if (this.getLightFor(par0, var11.set(var30, var31, var32 + 1)) < var35) {
                            this.lightUpdateBlockList[var4++] = var30
                                - var7
                                + 32
                                + (var31 - var8 + 32 << 6)
                                + (var32 + 1 - var9 + 32 << 12);
                        }
                    }
                }
            }
        }

        this.theProfiler.endSection();
        return true;
    }

    public void tickUpdates(boolean par0) {
    }

    public List<NextTickListEntry> getPendingBlockUpdates(Chunk par0, boolean par1) {
        return null;
    }

    public List<NextTickListEntry> func_175712_a(StructureBoundingBox par0, boolean par1) {
        return null;
    }

    public List<Entity> getEntitiesWithinAABBExcludingEntity(Entity par0, AxisAlignedBB par1) {
        return this.getEntitiesInAABBexcluding(par0, par1, EntitySelectors.NOT_SPECTATING);
    }

    public List<Entity> getEntitiesInAABBexcluding(Entity par0, AxisAlignedBB par1, Predicate<? super Entity> par2) {
        ArrayList var4 = Lists.newArrayList();
        int var5 = MathHelper.floor_double((par1.minX - 2.0) / 16.0);
        int var6 = MathHelper.floor_double((par1.maxX + 2.0) / 16.0);
        int var7 = MathHelper.floor_double((par1.minZ - 2.0) / 16.0);
        int var8 = MathHelper.floor_double((par1.maxZ + 2.0) / 16.0);

        for (int var9 = var5; var9 <= var6; var9++) {
            for (int var10 = var7; var10 <= var8; var10++) {
                if (this.isChunkLoaded(var9, var10, true)) {
                    this.getChunkFromChunkCoords(var9, var10).getEntitiesWithinAABBForEntity(par0, par1, var4, par2);
                }
            }
        }

        return var4;
    }

    public <T extends Entity> List<T> getEntities(Class<? extends T> par0, Predicate<? super T> par1) {
        ArrayList var3 = Lists.newArrayList();

        for (Entity var5 : this.loadedEntityList) {
            if (par0.isAssignableFrom(var5.getClass()) && par1.apply(var5)) {
                var3.add(var5);
            }
        }

        return var3;
    }

    public <T extends Entity> List<T> getPlayers(Class<? extends T> par0, Predicate<? super T> par1) {
        ArrayList var3 = Lists.newArrayList();

        for (Entity var5 : this.playerEntities) {
            if (par0.isAssignableFrom(var5.getClass()) && par1.apply(var5)) {
                var3.add(var5);
            }
        }

        return var3;
    }

    public <T extends Entity> List<T> getEntitiesWithinAABB(Class<? extends T> par0, AxisAlignedBB par1) {
        return this.getEntitiesWithinAABB(par0, par1, EntitySelectors.NOT_SPECTATING);
    }

    public <T extends Entity> List<T> getEntitiesWithinAABB(
        Class<? extends T> par0, AxisAlignedBB par1, Predicate<? super T> par2
    ) {
        int var4 = MathHelper.floor_double((par1.minX - 2.0) / 16.0);
        int var5 = MathHelper.floor_double((par1.maxX + 2.0) / 16.0);
        int var6 = MathHelper.floor_double((par1.minZ - 2.0) / 16.0);
        int var7 = MathHelper.floor_double((par1.maxZ + 2.0) / 16.0);
        ArrayList var8 = Lists.newArrayList();

        for (int var9 = var4; var9 <= var5; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
                if (this.isChunkLoaded(var9, var10, true)) {
                    this.getChunkFromChunkCoords(var9, var10).getEntitiesOfTypeWithinAAAB(par0, par1, var8, par2);
                }
            }
        }

        return var8;
    }

    public <T extends Entity> T findNearestEntityWithinAABB(Class<? extends T> par0, AxisAlignedBB par1, T par2) {
        List var4 = this.getEntitiesWithinAABB(par0, par1);
        Entity var5 = null;
        double var6 = Double.MAX_VALUE;

        for (Entity var9 : var4) {
            if (var9 != par2 && EntitySelectors.NOT_SPECTATING.apply(var9)) {
                double var10 = par2.getDistanceSqToEntity(var9);
                if (var10 <= var6) {
                    var5 = var9;
                    var6 = var10;
                }
            }
        }

        return (T)var5;
    }

    public Entity getEntityByID(int par0) {
        return (Entity)this.entitiesById.lookup(par0);
    }

    public List<Entity> getLoadedEntityList() {
        return this.loadedEntityList;
    }

    public void markChunkDirty(BlockPos par0, TileEntity par1) {
        if (this.isBlockLoaded(par0)) {
            this.getChunkFromBlockCoords(par0).setChunkModified();
        }
    }

    public int countEntities(Class<?> par0) {
        int var2 = 0;

        for (Entity var4 : this.loadedEntityList) {
            if ((!(var4 instanceof EntityLiving) || !((EntityLiving)var4).isNoDespawnRequired())
                && par0.isAssignableFrom(var4.getClass())) {
                var2++;
            }
        }

        return var2;
    }

    public void loadEntities(Collection<Entity> par0) {
        this.loadedEntityList.addAll(par0);

        for (Entity var3 : par0) {
            this.onEntityAdded(var3);
        }
    }

    public void unloadEntities(Collection<Entity> par0) {
        this.unloadedEntityList.addAll(par0);
    }

    public boolean canBlockBePlaced(
        Block par0, BlockPos par1, boolean par2, EnumFacing par3, Entity par4, ItemStack par5
    ) {
        Block var7 = this.getBlockState(par1).getBlock();
        AxisAlignedBB var8 = par2 ? null : par0.getCollisionBoundingBox(this, par1, par0.getDefaultState());
        return (var8 == null || this.checkNoEntityCollision(var8, par4))
            && (
                var7.getMaterial() == Material.circuits && par0 == Blocks.anvil
                    || var7.getMaterial().isReplaceable() && par0.canReplace(this, par1, par3, par5)
            );
    }

    public int getSeaLevel() {
        return this.seaLevel;
    }

    public void setSeaLevel(int par0) {
        this.seaLevel = par0;
    }

    @Override
    public int getStrongPower(BlockPos par0, EnumFacing par1) {
        IBlockState var3 = this.getBlockState(par0);
        return var3.getBlock().getStrongPower(this, par0, var3, par1);
    }

    @Override
    public WorldType getWorldType() {
        return this.worldInfo.getTerrainType();
    }

    public int getStrongPower(BlockPos par0) {
        int var2 = 0;
        var2 = Math.max(var2, this.getStrongPower(par0.down(), EnumFacing.DOWN));
        if (var2 < 15) {
            var2 = Math.max(var2, this.getStrongPower(par0.up(), EnumFacing.UP));
            if (var2 < 15) {
                var2 = Math.max(var2, this.getStrongPower(par0.north(), EnumFacing.NORTH));
                if (var2 < 15) {
                    var2 = Math.max(var2, this.getStrongPower(par0.south(), EnumFacing.SOUTH));
                    if (var2 < 15) {
                        var2 = Math.max(var2, this.getStrongPower(par0.west(), EnumFacing.WEST));
                        if (var2 < 15) {
                            var2 = Math.max(var2, this.getStrongPower(par0.east(), EnumFacing.EAST));
                        }
                    }
                }
            }
        }

        return var2;
    }

    public boolean isSidePowered(BlockPos par0, EnumFacing par1) {
        return this.getRedstonePower(par0, par1) > 0;
    }

    public int getRedstonePower(BlockPos par0, EnumFacing par1) {
        IBlockState var3 = this.getBlockState(par0);
        Block var4 = var3.getBlock();
        return var4.isNormalCube() ? this.getStrongPower(par0) : var4.getWeakPower(this, par0, var3, par1);
    }

    public boolean isBlockPowered(BlockPos par0) {
        return this.getRedstonePower(par0.down(), EnumFacing.DOWN) > 0
            || this.getRedstonePower(par0.up(), EnumFacing.UP) > 0
            || this.getRedstonePower(par0.north(), EnumFacing.NORTH) > 0
            || this.getRedstonePower(par0.south(), EnumFacing.SOUTH) > 0
            || this.getRedstonePower(par0.west(), EnumFacing.WEST) > 0
            || this.getRedstonePower(par0.east(), EnumFacing.EAST) > 0;
    }

    public int isBlockIndirectlyGettingPowered(BlockPos par0) {
        int var2 = 0;

        for (EnumFacing var6 : EnumFacing.values()) {
            int var7 = this.getRedstonePower(par0.offset(var6), var6);
            if (var7 >= 15) {
                return 15;
            }

            if (var7 > var2) {
                var2 = var7;
            }
        }

        return var2;
    }

    public EntityPlayer getClosestPlayerToEntity(Entity par0, double par1) {
        return this.getClosestPlayer(par0.posX, par0.posY, par0.posZ, par1);
    }

    public EntityPlayer getClosestPlayer(double par0, double par1, double par2, double par3) {
        double var9 = -1.0;
        EntityPlayer var11 = null;

        for (EntityPlayer var13 : this.playerEntities) {
            if (EntitySelectors.NOT_SPECTATING.apply(var13)) {
                double var14 = var13.getDistanceSq(par0, par2, par2);
                if ((par3 < 0.0 || var14 < par3 * par3) && (var9 == -1.0 || var14 < var9)) {
                    var9 = var14;
                    var11 = var13;
                }
            }
        }

        return var11;
    }

    public boolean isAnyPlayerWithinRangeAt(double par0, double par1, double par2, double par3) {
        for (EntityPlayer var10 : this.playerEntities) {
            if (EntitySelectors.NOT_SPECTATING.apply(var10)) {
                double var11 = var10.getDistanceSq(par0, par2, par2);
                if (par3 < 0.0 || var11 < par3 * par3) {
                    return true;
                }
            }
        }

        return false;
    }

    public EntityPlayer getPlayerEntityByName(String par0) {
        for (EntityPlayer var3 : this.playerEntities) {
            if (par0.equals(var3.getName())) {
                return var3;
            }
        }

        return null;
    }

    public EntityPlayer getPlayerEntityByUUID(UUID par0) {
        for (EntityPlayer var3 : this.playerEntities) {
            if (par0.equals(var3.getUniqueID())) {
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

    public void setTotalWorldTime(long par0) {
        this.worldInfo.setWorldTotalTime(par0);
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

    public void setWorldTime(long par0) {
        this.worldInfo.setWorldTime(par0);
    }

    public BlockPos getSpawnPoint() {
        BlockPos var1 = new BlockPos(this.worldInfo.getSpawnX(), this.worldInfo.getSpawnY(), this.worldInfo.getSpawnZ());
        if (!this.getWorldBorder().contains(var1)) {
            var1 = this.getHeight(
                new BlockPos(this.getWorldBorder().getCenterX(), 0.0, this.getWorldBorder().getCenterZ())
            );
        }

        return var1;
    }

    public void setSpawnPoint(BlockPos par0) {
        this.worldInfo.setSpawn(par0);
    }

    public void joinEntityInSurroundings(Entity par0) {
        int var2 = MathHelper.floor_double(par0.posX / 16.0);
        int var3 = MathHelper.floor_double(par0.posZ / 16.0);
        byte var4 = 2;

        for (int var5 = var2 - var4; var5 <= var2 + var4; var5++) {
            for (int var6 = var3 - var4; var6 <= var3 + var4; var6++) {
                this.getChunkFromChunkCoords(var5, var6);
            }
        }

        if (!this.loadedEntityList.contains(par0)) {
            this.loadedEntityList.add(par0);
        }
    }

    public boolean isBlockModifiable(EntityPlayer par0, BlockPos par1) {
        return true;
    }

    public void setEntityState(Entity par0, byte par1) {
    }

    public IChunkProvider getChunkProvider() {
        return this.chunkProvider;
    }

    public void addBlockEvent(BlockPos par0, Block par1, int par2, int par3) {
        par1.onBlockEventReceived(this, par0, this.getBlockState(par0), par2, par3);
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

    public float getThunderStrength(float par0) {
        return (this.prevThunderingStrength + (this.thunderingStrength - this.prevThunderingStrength) * par0)
            * this.getRainStrength(par0);
    }

    public void setThunderStrength(float par0) {
        this.prevThunderingStrength = par0;
        this.thunderingStrength = par0;
    }

    public float getRainStrength(float par0) {
        return this.prevRainingStrength + (this.rainingStrength - this.prevRainingStrength) * par0;
    }

    public void setRainStrength(float par0) {
        this.prevRainingStrength = par0;
        this.rainingStrength = par0;
    }

    public boolean isThundering() {
        return this.getThunderStrength(1.0F) > 0.9;
    }

    public boolean isRaining() {
        return this.getRainStrength(1.0F) > 0.2;
    }

    public boolean isRainingAt(BlockPos par0) {
        if (!this.isRaining()) {
            return false;
        }

        if (!this.canSeeSky(par0)) {
            return false;
        }

        if (this.getPrecipitationHeight(par0).getY() > par0.getY()) {
            return false;
        }

        BiomeGenBase var2 = this.getBiomeGenForCoords(par0);
        return !var2.getEnableSnow() && !this.canSnowAt(par0, false) && var2.canRain();
    }

    public boolean isBlockinHighHumidity(BlockPos par0) {
        BiomeGenBase var2 = this.getBiomeGenForCoords(par0);
        return var2.isHighHumidity();
    }

    public MapStorage getMapStorage() {
        return this.mapStorage;
    }

    public void setItemData(String par0, WorldSavedData par1) {
        this.mapStorage.setData(par0, par1);
    }

    public WorldSavedData loadItemData(Class<? extends WorldSavedData> par0, String par1) {
        return this.mapStorage.loadData(par0, par1);
    }

    public int getUniqueDataId(String par0) {
        return this.mapStorage.getUniqueDataId(par0);
    }

    public void playBroadcastSound(int par0, BlockPos par1, int par2) {
        for (IWorldAccess var5 : this.worldAccesses) {
            var5.broadcastSound(par0, par1, par2);
        }
    }

    public void playAuxSFX(int par0, BlockPos par1, int par2) {
        this.playAuxSFXAtEntity(null, par0, par1, par2);
    }

    public void playAuxSFXAtEntity(EntityPlayer par0, int par1, BlockPos par2, int par3) {
        try {
            for (IWorldAccess var9 : this.worldAccesses) {
                var9.playAuxSFX(par0, par1, par2, par3);
            }
        } catch (Throwable var8) {
            CrashReport var6 = CrashReport.makeCrashReport(var8, "Playing level event");
            CrashReportCategory var7 = var6.makeCategory("Level event being played");
            var7.addCrashSection("Block coordinates", CrashReportCategory.getCoordinateInfo(par2));
            var7.addCrashSection("Event source", par0);
            var7.addCrashSection("Event type", par1);
            var7.addCrashSection("Event data", par3);
            throw new ReportedException(var6);
        }
    }

    public int getHeight() {
        return 256;
    }

    public int getActualHeight() {
        return this.provider.getHasNoSky() ? 128 : 256;
    }

    public Random setRandomSeed(int par0, int par1, int par2) {
        long var4 = par0 * 341873128712L + par1 * 132897987541L + this.getWorldInfo().getSeed() + par2;
        this.rand.setSeed(var4);
        return this.rand;
    }

    public BlockPos getStrongholdPos(String par0, BlockPos par1) {
        return this.getChunkProvider().getStrongholdGen(this, par0, par1);
    }

    @Override
    public boolean extendedLevelsInChunkCache() {
        return false;
    }

    public double getHorizon() {
        return this.worldInfo.getTerrainType() == WorldType.FLAT ? 0.0 : 63.0;
    }

    public CrashReportCategory addWorldInfoToCrashReport(CrashReport par0) {
        CrashReportCategory var2 = par0.makeCategoryDepth("Affected level", 1);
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

    public void sendBlockBreakProgress(int par0, BlockPos par1, int par2) {
        for (IWorldAccess var5 : this.worldAccesses) {
            var5.sendBlockBreakProgress(par0, par1, par2);
        }
    }

    public Calendar getCurrentDate() {
        if (this.getTotalWorldTime() % 600L == 0L) {
            this.theCalendar.setTimeInMillis(MinecraftServer.getCurrentTimeMillis());
        }

        return this.theCalendar;
    }

    public void makeFireworks(
        double par0, double par1, double par2, double par3, double par4, double par5, NBTTagCompound par6
    ) {
    }

    public Scoreboard getScoreboard() {
        return this.worldScoreboard;
    }

    public void updateComparatorOutputLevel(BlockPos par0, Block par1) {
        for (EnumFacing var4 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var5 = par0.offset(var4);
            if (this.isBlockLoaded(var5)) {
                IBlockState var6 = this.getBlockState(var5);
                if (Blocks.unpowered_comparator.isAssociated(var6.getBlock())) {
                    var6.getBlock().onNeighborBlockChange(this, var5, var6, par1);
                } else if (var6.getBlock().isNormalCube()) {
                    var5 = var5.offset(var4);
                    var6 = this.getBlockState(var5);
                    if (Blocks.unpowered_comparator.isAssociated(var6.getBlock())) {
                        var6.getBlock().onNeighborBlockChange(this, var5, var6, par1);
                    }
                }
            }
        }
    }

    public DifficultyInstance getDifficultyForLocation(BlockPos par0) {
        long var2 = 0L;
        float var4 = 0.0F;
        if (this.isBlockLoaded(par0)) {
            var4 = this.getCurrentMoonPhaseFactor();
            var2 = this.getChunkFromBlockCoords(par0).getInhabitedTime();
        }

        return new DifficultyInstance(this.getDifficulty(), this.getWorldTime(), var2, var4);
    }

    public EnumDifficulty getDifficulty() {
        return this.getWorldInfo().getDifficulty();
    }

    public int getSkylightSubtracted() {
        return this.skylightSubtracted;
    }

    public void setSkylightSubtracted(int par0) {
        this.skylightSubtracted = par0;
    }

    public int getLastLightningBolt() {
        return this.lastLightningBolt;
    }

    public void setLastLightningBolt(int par0) {
        this.lastLightningBolt = par0;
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

    public boolean isSpawnChunk(int par0, int par1) {
        BlockPos var3 = this.getSpawnPoint();
        int var4 = par0 * 16 + 8 - var3.getX();
        int var5 = par1 * 16 + 8 - var3.getZ();
        short var6 = 128;
        return var4 >= -var6 && var4 <= var6 && var5 >= -var6 && var5 <= var6;
    }
}
