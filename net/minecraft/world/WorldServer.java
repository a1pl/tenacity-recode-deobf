package net.minecraft.world;

import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEventData;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityTracker;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.INpc;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.ScoreboardSaveData;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.ReportedException;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.village.VillageCollection;
import net.minecraft.village.VillageSiege;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.gen.feature.WorldGeneratorBonusChest;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WorldServer extends World implements IThreadListener {
    private static final Logger logger = LogManager.getLogger();
    private final MinecraftServer mcServer;
    private final EntityTracker theEntityTracker;
    private final PlayerManager thePlayerManager;
    private final Set<NextTickListEntry> pendingTickListEntriesHashSet = Sets.newHashSet();
    private final TreeSet<NextTickListEntry> pendingTickListEntriesTreeSet = new TreeSet<>();
    private final Map<UUID, Entity> entitiesByUuid = Maps.newHashMap();
    public ChunkProviderServer theChunkProviderServer;
    public boolean disableLevelSaving;
    private boolean allPlayersSleeping;
    private int updateEntityTick;
    private final Teleporter worldTeleporter;
    private final SpawnerAnimals mobSpawner = new SpawnerAnimals();
    protected final VillageSiege villageSiege = new VillageSiege(this);
    private WorldServer.ServerBlockEventList[] blockEventQueue = new WorldServer.ServerBlockEventList[]{
        new WorldServer.ServerBlockEventList(), new WorldServer.ServerBlockEventList()
    };
    private int blockEventCacheIndex;
    private static final List<WeightedRandomChestContent> bonusChestContent = Lists.newArrayList(
        new WeightedRandomChestContent[]{
            new WeightedRandomChestContent(Items.stick, 0, 1, 3, 10),
            new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.planks), 0, 1, 3, 10),
            new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.log), 0, 1, 3, 10),
            new WeightedRandomChestContent(Items.stone_axe, 0, 1, 1, 3),
            new WeightedRandomChestContent(Items.wooden_axe, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.stone_pickaxe, 0, 1, 1, 3),
            new WeightedRandomChestContent(Items.wooden_pickaxe, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.apple, 0, 2, 3, 5),
            new WeightedRandomChestContent(Items.bread, 0, 2, 3, 3),
            new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.log2), 0, 1, 3, 10)
        }
    );
    private List<NextTickListEntry> pendingTickListEntriesThisTick = Lists.newArrayList();

    public WorldServer(MinecraftServer par0, ISaveHandler par1, WorldInfo par2, int par3, Profiler par4) {
        super(par1, par2, WorldProvider.getProviderForDimension(par3), par4, false);
        this.mcServer = par0;
        this.theEntityTracker = new EntityTracker(this);
        this.thePlayerManager = new PlayerManager(this);
        this.provider.registerWorld(this);
        this.chunkProvider = this.createChunkProvider();
        this.worldTeleporter = new Teleporter(this);
        this.calculateInitialSkylight();
        this.calculateInitialWeather();
        this.getWorldBorder().setSize(par0.getMaxWorldSize());
    }

    @Override
    public World init() {
        this.mapStorage = new MapStorage(this.saveHandler);
        String var1 = VillageCollection.fileNameForProvider(this.provider);
        VillageCollection var2 = (VillageCollection)this.mapStorage.loadData(VillageCollection.class, var1);
        if (var2 == null) {
            this.villageCollectionObj = new VillageCollection(this);
            this.mapStorage.setData(var1, this.villageCollectionObj);
        } else {
            this.villageCollectionObj = var2;
            this.villageCollectionObj.setWorldsForAll(this);
        }

        this.worldScoreboard = new ServerScoreboard(this.mcServer);
        ScoreboardSaveData var3 = (ScoreboardSaveData)this.mapStorage.loadData(ScoreboardSaveData.class, "scoreboard");
        if (var3 == null) {
            var3 = new ScoreboardSaveData();
            this.mapStorage.setData("scoreboard", var3);
        }

        var3.setScoreboard(this.worldScoreboard);
        ((ServerScoreboard)this.worldScoreboard).func_96547_a(var3);
        this.getWorldBorder().setCenter(this.worldInfo.getBorderCenterX(), this.worldInfo.getBorderCenterZ());
        this.getWorldBorder().setDamageAmount(this.worldInfo.getBorderDamagePerBlock());
        this.getWorldBorder().setDamageBuffer(this.worldInfo.getBorderSafeZone());
        this.getWorldBorder().setWarningDistance(this.worldInfo.getBorderWarningDistance());
        this.getWorldBorder().setWarningTime(this.worldInfo.getBorderWarningTime());
        if (this.worldInfo.getBorderLerpTime() > 0L) {
            this.getWorldBorder()
                .setTransition(
                    this.worldInfo.getBorderSize(),
                    this.worldInfo.getBorderLerpTarget(),
                    this.worldInfo.getBorderLerpTime()
                );
        } else {
            this.getWorldBorder().setTransition(this.worldInfo.getBorderSize());
        }

        return this;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorldInfo().isHardcoreModeEnabled() && this.getDifficulty() != EnumDifficulty.HARD) {
            this.getWorldInfo().setDifficulty(EnumDifficulty.HARD);
        }

        this.provider.getWorldChunkManager().cleanupCache();
        if (this.areAllPlayersAsleep()) {
            if (this.getGameRules().getBoolean("doDaylightCycle")) {
                long var1 = this.worldInfo.getWorldTime() + 24000L;
                this.worldInfo.setWorldTime(var1 - var1 % 24000L);
            }

            this.wakeAllPlayers();
        }

        this.theProfiler.startSection("mobSpawner");
        if (this.getGameRules().getBoolean("doMobSpawning") && this.worldInfo.getTerrainType() != WorldType.DEBUG_WORLD
            )
         {
            this.mobSpawner
                .findChunksForSpawning(
                    this,
                    this.spawnHostileMobs,
                    this.spawnPeacefulMobs,
                    this.worldInfo.getWorldTotalTime() % 400L == 0L
                );
        }

        this.theProfiler.endStartSection("chunkSource");
        this.chunkProvider.unloadQueuedChunks();
        int var3 = this.calculateSkylightSubtracted(1.0F);
        if (var3 != this.getSkylightSubtracted()) {
            this.setSkylightSubtracted(var3);
        }

        this.worldInfo.setWorldTotalTime(this.worldInfo.getWorldTotalTime() + 1L);
        if (this.getGameRules().getBoolean("doDaylightCycle")) {
            this.worldInfo.setWorldTime(this.worldInfo.getWorldTime() + 1L);
        }

        this.theProfiler.endStartSection("tickPending");
        this.theProfiler.endStartSection("tickBlocks");
        this.updateBlocks();
        this.theProfiler.endStartSection("chunkMap");
        this.thePlayerManager.updatePlayerInstances();
        this.theProfiler.endStartSection("village");
        this.villageCollectionObj.tick();
        this.villageSiege.tick();
        this.theProfiler.endStartSection("portalForcer");
        this.worldTeleporter.removeStalePortalLocations(this.getTotalWorldTime());
        this.theProfiler.endSection();
        this.sendQueuedBlockEvents();
    }

    public BiomeGenBase.SpawnListEntry getSpawnListEntryForTypeAt(EnumCreatureType par0, BlockPos par1) {
        List var3 = this.getChunkProvider().getPossibleCreatures(par0, par1);
        return var3 != null && !var3.isEmpty() ? WeightedRandom.getRandomItem(this.rand, var3) : null;
    }

    public boolean canCreatureTypeSpawnHere(EnumCreatureType par0, BiomeGenBase.SpawnListEntry par1, BlockPos par2) {
        List var4 = this.getChunkProvider().getPossibleCreatures(par0, par2);
        return var4 != null && !var4.isEmpty() ? var4.contains(par1) : false;
    }

    @Override
    public void updateAllPlayersSleepingFlag() {
        this.allPlayersSleeping = false;
        if (!this.playerEntities.isEmpty()) {
            int var1 = 0;
            int var2 = 0;

            for (EntityPlayer var4 : this.playerEntities) {
                if (var4.isSpectator()) {
                    var1++;
                } else if (var4.isPlayerSleeping()) {
                    var2++;
                }
            }

            this.allPlayersSleeping = var2 > 0 && var2 >= this.playerEntities.size() - var1;
        }
    }

    protected void wakeAllPlayers() {
        this.allPlayersSleeping = false;

        for (EntityPlayer var2 : this.playerEntities) {
            if (var2.isPlayerSleeping()) {
                var2.wakeUpPlayer(false, false, true);
            }
        }

        this.resetRainAndThunder();
    }

    private void resetRainAndThunder() {
        this.worldInfo.setRainTime(0);
        this.worldInfo.setRaining(false);
        this.worldInfo.setThunderTime(0);
        this.worldInfo.setThundering(false);
    }

    public boolean areAllPlayersAsleep() {
        if (this.allPlayersSleeping && !this.isRemote) {
            for (EntityPlayer var2 : this.playerEntities) {
                if (var2.isSpectator() || !var2.isPlayerFullyAsleep()) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public void setInitialSpawnLocation() {
        if (this.worldInfo.getSpawnY() <= 0) {
            this.worldInfo.setSpawnY(this.getSeaLevel() + 1);
        }

        int var1 = this.worldInfo.getSpawnX();
        int var2 = this.worldInfo.getSpawnZ();
        int var3 = 0;

        while (this.getGroundAboveSeaLevel(new BlockPos(var1, 0, var2)).getMaterial() == Material.air) {
            var1 += this.rand.nextInt(8) - this.rand.nextInt(8);
            var2 += this.rand.nextInt(8) - this.rand.nextInt(8);
            if (++var3 == 10000) {
                break;
            }
        }

        this.worldInfo.setSpawnX(var1);
        this.worldInfo.setSpawnZ(var2);
    }

    @Override
    protected void updateBlocks() {
        super.updateBlocks();
        if (this.worldInfo.getTerrainType() == WorldType.DEBUG_WORLD) {
            for (ChunkCoordIntPair var2 : this.activeChunkSet) {
                this.getChunkFromChunkCoords(var2.chunkXPos, var2.chunkZPos).func_150804_b(false);
            }
        } else {
            int var20 = 0;
            int var21 = 0;

            for (ChunkCoordIntPair var4 : this.activeChunkSet) {
                int var5 = var4.chunkXPos * 16;
                int var6 = var4.chunkZPos * 16;
                this.theProfiler.startSection("getChunk");
                Chunk var7 = this.getChunkFromChunkCoords(var4.chunkXPos, var4.chunkZPos);
                this.playMoodSoundAndCheckLight(var5, var6, var7);
                this.theProfiler.endStartSection("tickChunk");
                var7.func_150804_b(false);
                this.theProfiler.endStartSection("thunder");
                if (this.rand.nextInt(100000) == 0 && this.isRaining() && this.isThundering()) {
                    this.updateLCG = this.updateLCG * 3 + 1013904223;
                    int var8 = this.updateLCG >> 2;
                    BlockPos var9 = this.adjustPosToNearbyEntity(
                        new BlockPos(var5 + (var8 & 15), 0, var6 + (var8 >> 8 & 15))
                    );
                    if (this.isRainingAt(var9)) {
                        this.addWeatherEffect(new EntityLightningBolt(this, var9.getX(), var9.getY(), var9.getZ()));
                    }
                }

                this.theProfiler.endStartSection("iceandsnow");
                if (this.rand.nextInt(16) == 0) {
                    this.updateLCG = this.updateLCG * 3 + 1013904223;
                    int var22 = this.updateLCG >> 2;
                    BlockPos var24 = this.getPrecipitationHeight(
                        new BlockPos(var5 + (var22 & 15), 0, var6 + (var22 >> 8 & 15))
                    );
                    BlockPos var10 = var24.down();
                    if (this.canBlockFreezeNoWater(var10)) {
                        this.setBlockState(var10, Blocks.ice.getDefaultState());
                    }

                    if (this.isRaining() && this.canSnowAt(var24, true)) {
                        this.setBlockState(var24, Blocks.snow_layer.getDefaultState());
                    }

                    if (this.isRaining() && this.getBiomeGenForCoords(var10).canRain()) {
                        this.getBlockState(var10).getBlock().fillWithRain(this, var10);
                    }
                }

                this.theProfiler.endStartSection("tickBlocks");
                int var23 = this.getGameRules().getInt("randomTickSpeed");
                if (var23 > 0) {
                    for (ExtendedBlockStorage var12 : var7.getBlockStorageArray()) {
                        if (var12 != null && var12.getNeedsRandomTick()) {
                            for (int var13 = 0; var13 < var23; var13++) {
                                this.updateLCG = this.updateLCG * 3 + 1013904223;
                                int var14 = this.updateLCG >> 2;
                                int var15 = var14 & 15;
                                int var16 = var14 >> 8 & 15;
                                int var17 = var14 >> 16 & 15;
                                var21++;
                                IBlockState var18 = var12.get(var15, var17, var16);
                                Block var19 = var18.getBlock();
                                if (var19.getTickRandomly()) {
                                    var20++;
                                    var19.randomTick(
                                        this,
                                        new BlockPos(var15 + var5, var17 + var12.getYLocation(), var16 + var6),
                                        var18,
                                        this.rand
                                    );
                                }
                            }
                        }
                    }
                }

                this.theProfiler.endSection();
            }
        }
    }

    protected BlockPos adjustPosToNearbyEntity(BlockPos par0) {
        BlockPos var2 = this.getPrecipitationHeight(par0);
        AxisAlignedBB var3 = new AxisAlignedBB(var2, new BlockPos(var2.getX(), this.getHeight(), var2.getZ()))
            .expand(3.0, 3.0, 3.0);
        List var4 = this.getEntitiesWithinAABB(EntityLivingBase.class, var3, new Predicate<EntityLivingBase>() {
            public boolean apply(EntityLivingBase par0) {
                return par0 != null && par0.isEntityAlive() && WorldServer.this.canSeeSky(par0.getPosition());
            }
        });
        return !var4.isEmpty() ? ((EntityLivingBase)var4.get(this.rand.nextInt(var4.size()))).getPosition() : var2;
    }

    @Override
    public boolean isBlockTickPending(BlockPos par0, Block par1) {
        NextTickListEntry var3 = new NextTickListEntry(par0, par1);
        return this.pendingTickListEntriesThisTick.contains(var3);
    }

    @Override
    public void scheduleUpdate(BlockPos par0, Block par1, int par2) {
        this.updateBlockTick(par0, par1, par2, 0);
    }

    @Override
    public void updateBlockTick(BlockPos par0, Block par1, int par2, int par3) {
        NextTickListEntry var5 = new NextTickListEntry(par0, par1);
        byte var6 = 0;
        if (this.scheduledUpdatesAreImmediate && par1.getMaterial() != Material.air) {
            if (par1.requiresUpdates()) {
                var6 = 8;
                if (this.isAreaLoaded(var5.position.add(-var6, -var6, -var6), var5.position.add(var6, var6, var6))) {
                    IBlockState var7 = this.getBlockState(var5.position);
                    if (var7.getBlock().getMaterial() != Material.air && var7.getBlock() == var5.getBlock()) {
                        var7.getBlock().updateTick(this, var5.position, var7, this.rand);
                    }
                }

                return;
            }

            par2 = 1;
        }

        if (this.isAreaLoaded(par0.add(-var6, -var6, -var6), par0.add(var6, var6, var6))) {
            if (par1.getMaterial() != Material.air) {
                var5.setScheduledTime(par2 + this.worldInfo.getWorldTotalTime());
                var5.setPriority(par3);
            }

            if (!this.pendingTickListEntriesHashSet.contains(var5)) {
                this.pendingTickListEntriesHashSet.add(var5);
                this.pendingTickListEntriesTreeSet.add(var5);
            }
        }
    }

    @Override
    public void scheduleBlockUpdate(BlockPos par0, Block par1, int par2, int par3) {
        NextTickListEntry var5 = new NextTickListEntry(par0, par1);
        var5.setPriority(par3);
        if (par1.getMaterial() != Material.air) {
            var5.setScheduledTime(par2 + this.worldInfo.getWorldTotalTime());
        }

        if (!this.pendingTickListEntriesHashSet.contains(var5)) {
            this.pendingTickListEntriesHashSet.add(var5);
            this.pendingTickListEntriesTreeSet.add(var5);
        }
    }

    @Override
    public void updateEntities() {
        if (this.playerEntities.isEmpty()) {
            if (this.updateEntityTick++ >= 1200) {
                return;
            }
        } else {
            this.resetUpdateEntityTick();
        }

        super.updateEntities();
    }

    public void resetUpdateEntityTick() {
        this.updateEntityTick = 0;
    }

    @Override
    public void tickUpdates(boolean par0) {
        if (this.worldInfo.getTerrainType() != WorldType.DEBUG_WORLD) {
            int var2 = this.pendingTickListEntriesTreeSet.size();
            if (var2 != this.pendingTickListEntriesHashSet.size()) {
                throw new IllegalStateException("TickNextTick list out of synch");
            }

            if (var2 > 1000) {
                var2 = 1000;
            }

            this.theProfiler.startSection("cleaning");

            for (int var3 = 0; var3 < var2; var3++) {
                NextTickListEntry var4 = this.pendingTickListEntriesTreeSet.first();
                if (!par0 && var4.scheduledTime > this.worldInfo.getWorldTotalTime()) {
                    break;
                }

                this.pendingTickListEntriesTreeSet.remove(var4);
                this.pendingTickListEntriesHashSet.remove(var4);
                this.pendingTickListEntriesThisTick.add(var4);
            }

            this.theProfiler.endSection();
            this.theProfiler.startSection("ticking");
            Iterator var11 = this.pendingTickListEntriesThisTick.iterator();

            while (var11.hasNext()) {
                NextTickListEntry var12 = (NextTickListEntry)var11.next();
                var11.remove();
                byte var5 = 0;
                if (this.isAreaLoaded(var12.position.add(-var5, -var5, -var5), var12.position.add(var5, var5, var5))) {
                    IBlockState var6 = this.getBlockState(var12.position);
                    if (var6.getBlock().getMaterial() != Material.air
                        && Block.isEqualTo(var6.getBlock(), var12.getBlock())) {
                        try {
                            var6.getBlock().updateTick(this, var12.position, var6, this.rand);
                        } catch (Throwable var10) {
                            CrashReport var8 = CrashReport.makeCrashReport(var10, "Exception while ticking a block");
                            CrashReportCategory var9 = var8.makeCategory("Block being ticked");
                            CrashReportCategory.addBlockInfo(var9, var12.position, var6);
                            throw new ReportedException(var8);
                        }
                    }
                } else {
                    this.scheduleUpdate(var12.position, var12.getBlock(), 0);
                }
            }

            this.theProfiler.endSection();
            this.pendingTickListEntriesThisTick.clear();
        }
    }

    @Override
    public List<NextTickListEntry> getPendingBlockUpdates(Chunk par0, boolean par1) {
        ChunkCoordIntPair var3 = par0.getChunkCoordIntPair();
        int var4 = (var3.chunkXPos << 4) - 2;
        int var5 = var4 + 16 + 2;
        int var6 = (var3.chunkZPos << 4) - 2;
        int var7 = var6 + 16 + 2;
        return this.func_175712_a(new StructureBoundingBox(var4, 0, var6, var5, 256, var7), par1);
    }

    @Override
    public List<NextTickListEntry> func_175712_a(StructureBoundingBox par0, boolean par1) {
        ArrayList var3 = null;

        for (int var4 = 0; var4 < 2; var4++) {
            Iterator var5;
            if (var4 == 0) {
                var5 = this.pendingTickListEntriesTreeSet.iterator();
            } else {
                var5 = this.pendingTickListEntriesThisTick.iterator();
            }

            while (var5.hasNext()) {
                NextTickListEntry var6 = (NextTickListEntry)var5.next();
                BlockPos var7 = var6.position;
                if (var7.getX() >= par0.minX
                    && var7.getX() < par0.maxX
                    && var7.getZ() >= par0.minZ
                    && var7.getZ() < par0.maxZ) {
                    if (par1) {
                        this.pendingTickListEntriesHashSet.remove(var6);
                        var5.remove();
                    }

                    if (var3 == null) {
                        var3 = Lists.newArrayList();
                    }

                    var3.add(var6);
                }
            }
        }

        return var3;
    }

    @Override
    public void updateEntityWithOptionalForce(Entity par0, boolean par1) {
        if (!this.canSpawnAnimals() && (par0 instanceof EntityAnimal || par0 instanceof EntityWaterMob)) {
            par0.setDead();
        }

        if (!this.canSpawnNPCs() && par0 instanceof INpc) {
            par0.setDead();
        }

        super.updateEntityWithOptionalForce(par0, par1);
    }

    private boolean canSpawnNPCs() {
        return this.mcServer.getCanSpawnNPCs();
    }

    private boolean canSpawnAnimals() {
        return this.mcServer.getCanSpawnAnimals();
    }

    @Override
    protected IChunkProvider createChunkProvider() {
        IChunkLoader var1 = this.saveHandler.getChunkLoader(this.provider);
        this.theChunkProviderServer = new ChunkProviderServer(this, var1, this.provider.createChunkGenerator());
        return this.theChunkProviderServer;
    }

    public List<TileEntity> getTileEntitiesIn(int par0, int par1, int par2, int par3, int par4, int par5) {
        ArrayList var7 = Lists.newArrayList();

        for (int var8 = 0; var8 < this.loadedTileEntityList.size(); var8++) {
            TileEntity var9 = this.loadedTileEntityList.get(var8);
            BlockPos var10 = var9.getPos();
            if (var10.getX() >= par0
                && var10.getY() >= par1
                && var10.getZ() >= par2
                && var10.getX() < par3
                && var10.getY() < par4
                && var10.getZ() < par5) {
                var7.add(var9);
            }
        }

        return var7;
    }

    @Override
    public boolean isBlockModifiable(EntityPlayer par0, BlockPos par1) {
        return !this.mcServer.isBlockProtected(this, par1, par0) && this.getWorldBorder().contains(par1);
    }

    @Override
    public void initialize(WorldSettings par0) {
        if (!this.worldInfo.isInitialized()) {
            try {
                this.createSpawnPosition(par0);
                if (this.worldInfo.getTerrainType() == WorldType.DEBUG_WORLD) {
                    this.setDebugWorldSettings();
                }

                super.initialize(par0);
            } catch (Throwable var6) {
                CrashReport var3 = CrashReport.makeCrashReport(var6, "Exception initializing level");

                try {
                    this.addWorldInfoToCrashReport(var3);
                } catch (Throwable var5) {
                }

                throw new ReportedException(var3);
            }

            this.worldInfo.setServerInitialized(true);
        }
    }

    private void setDebugWorldSettings() {
        this.worldInfo.setMapFeaturesEnabled(false);
        this.worldInfo.setAllowCommands(true);
        this.worldInfo.setRaining(false);
        this.worldInfo.setThundering(false);
        this.worldInfo.setCleanWeatherTime(1000000000);
        this.worldInfo.setWorldTime(6000L);
        this.worldInfo.setGameType(WorldSettings.GameType.SPECTATOR);
        this.worldInfo.setHardcore(false);
        this.worldInfo.setDifficulty(EnumDifficulty.PEACEFUL);
        this.worldInfo.setDifficultyLocked(true);
        this.getGameRules().setOrCreateGameRule("doDaylightCycle", "false");
    }

    private void createSpawnPosition(WorldSettings par0) {
        if (!this.provider.canRespawnHere()) {
            this.worldInfo.setSpawn(BlockPos.ORIGIN.up(this.provider.getAverageGroundLevel()));
        } else if (this.worldInfo.getTerrainType() == WorldType.DEBUG_WORLD) {
            this.worldInfo.setSpawn(BlockPos.ORIGIN.up());
        } else {
            this.findingSpawnPoint = true;
            WorldChunkManager var2 = this.provider.getWorldChunkManager();
            List var3 = var2.getBiomesToSpawnIn();
            Random var4 = new Random(this.getSeed());
            BlockPos var5 = var2.findBiomePosition(0, 0, 256, var3, var4);
            int var6 = 0;
            int var7 = this.provider.getAverageGroundLevel();
            int var8 = 0;
            if (var5 != null) {
                var6 = var5.getX();
                var8 = var5.getZ();
            } else {
                logger.warn("Unable to find spawn biome");
            }

            int var9 = 0;

            while (!this.provider.canCoordinateBeSpawn(var6, var8)) {
                var6 += var4.nextInt(64) - var4.nextInt(64);
                var8 += var4.nextInt(64) - var4.nextInt(64);
                if (++var9 == 1000) {
                    break;
                }
            }

            this.worldInfo.setSpawn(new BlockPos(var6, var7, var8));
            this.findingSpawnPoint = false;
            if (par0.isBonusChestEnabled()) {
                this.createBonusChest();
            }
        }
    }

    protected void createBonusChest() {
        WorldGeneratorBonusChest var1 = new WorldGeneratorBonusChest(bonusChestContent, 10);

        for (int var2 = 0; var2 < 10; var2++) {
            int var3 = this.worldInfo.getSpawnX() + this.rand.nextInt(6) - this.rand.nextInt(6);
            int var4 = this.worldInfo.getSpawnZ() + this.rand.nextInt(6) - this.rand.nextInt(6);
            BlockPos var5 = this.getTopSolidOrLiquidBlock(new BlockPos(var3, 0, var4)).up();
            if (var1.generate(this, this.rand, var5)) {
                break;
            }
        }
    }

    public BlockPos getSpawnCoordinate() {
        return this.provider.getSpawnCoordinate();
    }

    public void saveAllChunks(boolean par0, IProgressUpdate par1) throws MinecraftException {
        if (this.chunkProvider.canSave()) {
            if (par1 != null) {
                par1.displaySavingString("Saving level");
            }

            this.saveLevel();
            if (par1 != null) {
                par1.displayLoadingString("Saving chunks");
            }

            this.chunkProvider.saveChunks(par0, par1);

            for (Chunk var4 : Lists.newArrayList(this.theChunkProviderServer.func_152380_a())) {
                if (var4 != null && !this.thePlayerManager.hasPlayerInstance(var4.xPosition, var4.zPosition)) {
                    this.theChunkProviderServer.dropChunk(var4.xPosition, var4.zPosition);
                }
            }
        }
    }

    public void saveChunkData() {
        if (this.chunkProvider.canSave()) {
            this.chunkProvider.saveExtraData();
        }
    }

    protected void saveLevel() throws MinecraftException {
        this.checkSessionLock();
        this.worldInfo.setBorderSize(this.getWorldBorder().getDiameter());
        this.worldInfo.getBorderCenterX(this.getWorldBorder().getCenterX());
        this.worldInfo.getBorderCenterZ(this.getWorldBorder().getCenterZ());
        this.worldInfo.setBorderSafeZone(this.getWorldBorder().getDamageBuffer());
        this.worldInfo.setBorderDamagePerBlock(this.getWorldBorder().getDamageAmount());
        this.worldInfo.setBorderWarningDistance(this.getWorldBorder().getWarningDistance());
        this.worldInfo.setBorderWarningTime(this.getWorldBorder().getWarningTime());
        this.worldInfo.setBorderLerpTarget(this.getWorldBorder().getTargetSize());
        this.worldInfo.setBorderLerpTime(this.getWorldBorder().getTimeUntilTarget());
        this.saveHandler
            .saveWorldInfoWithPlayer(this.worldInfo, this.mcServer.getConfigurationManager().getHostPlayerData());
        this.mapStorage.saveAllData();
    }

    @Override
    protected void onEntityAdded(Entity par0) {
        super.onEntityAdded(par0);
        this.entitiesById.addKey(par0.getEntityId(), par0);
        this.entitiesByUuid.put(par0.getUniqueID(), par0);
        Entity[] var2 = par0.getParts();
        if (var2 != null) {
            for (int var3 = 0; var3 < var2.length; var3++) {
                this.entitiesById.addKey(var2[var3].getEntityId(), var2[var3]);
            }
        }
    }

    @Override
    protected void onEntityRemoved(Entity par0) {
        super.onEntityRemoved(par0);
        this.entitiesById.removeObject(par0.getEntityId());
        this.entitiesByUuid.remove(par0.getUniqueID());
        Entity[] var2 = par0.getParts();
        if (var2 != null) {
            for (int var3 = 0; var3 < var2.length; var3++) {
                this.entitiesById.removeObject(var2[var3].getEntityId());
            }
        }
    }

    @Override
    public boolean addWeatherEffect(Entity par0) {
        if (super.addWeatherEffect(par0)) {
            this.mcServer
                .getConfigurationManager()
                .sendToAllNear(
                    par0.posX,
                    par0.posY,
                    par0.posZ,
                    512.0,
                    this.provider.getDimensionId(),
                    new S2CPacketSpawnGlobalEntity(par0)
                );
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void setEntityState(Entity par0, byte par1) {
        this.getEntityTracker().func_151248_b(par0, new S19PacketEntityStatus(par0, par1));
    }

    @Override
    public Explosion newExplosion(
        Entity par0, double par1, double par2, double par3, float par4, boolean par5, boolean par6
    ) {
        Explosion var11 = new Explosion(this, par0, par1, par3, (double)par5, par4, par5, par6);
        var11.doExplosionA();
        var11.doExplosionB(false);
        if (!par6) {
            var11.clearAffectedBlockPositions();
        }

        for (EntityPlayer var13 : this.playerEntities) {
            if (var13.getDistanceSq(par1, par3, (double)par5) < 4096.0) {
                ((EntityPlayerMP)var13)
                    .playerNetServerHandler
                    .sendPacket(
                        new S27PacketExplosion(
                            par1,
                            par3,
                            (double)par5,
                            par4,
                            var11.getAffectedBlockPositions(),
                            var11.getPlayerKnockbackMap().get(var13)
                        )
                    );
            }
        }

        return var11;
    }

    @Override
    public void addBlockEvent(BlockPos par0, Block par1, int par2, int par3) {
        BlockEventData var5 = new BlockEventData(par0, par1, par2, par3);

        for (BlockEventData var7 : this.blockEventQueue[this.blockEventCacheIndex]) {
            if (var7.equals(var5)) {
                return;
            }
        }

        this.blockEventQueue[this.blockEventCacheIndex].add(var5);
    }

    private void sendQueuedBlockEvents() {
        while (!this.blockEventQueue[this.blockEventCacheIndex].isEmpty()) {
            int var1 = this.blockEventCacheIndex;
            this.blockEventCacheIndex ^= 1;

            for (BlockEventData var3 : this.blockEventQueue[var1]) {
                if (this.fireBlockEvent(var3)) {
                    this.mcServer
                        .getConfigurationManager()
                        .sendToAllNear(
                            var3.getPosition().getX(),
                            var3.getPosition().getY(),
                            var3.getPosition().getZ(),
                            64.0,
                            this.provider.getDimensionId(),
                            new S24PacketBlockAction(
                                var3.getPosition(), var3.getBlock(), var3.getEventID(), var3.getEventParameter()
                            )
                        );
                }
            }

            this.blockEventQueue[var1].clear();
        }
    }

    private boolean fireBlockEvent(BlockEventData par0) {
        IBlockState var2 = this.getBlockState(par0.getPosition());
        return var2.getBlock() == par0.getBlock()
            ? var2.getBlock()
                .onBlockEventReceived(this, par0.getPosition(), var2, par0.getEventID(), par0.getEventParameter())
            : false;
    }

    public void flush() {
        this.saveHandler.flush();
    }

    @Override
    protected void updateWeather() {
        boolean var1 = this.isRaining();
        super.updateWeather();
        if (this.prevRainingStrength != this.rainingStrength) {
            this.mcServer
                .getConfigurationManager()
                .sendPacketToAllPlayersInDimension(
                    new S2BPacketChangeGameState(7, this.rainingStrength), this.provider.getDimensionId()
                );
        }

        if (this.prevThunderingStrength != this.thunderingStrength) {
            this.mcServer
                .getConfigurationManager()
                .sendPacketToAllPlayersInDimension(
                    new S2BPacketChangeGameState(8, this.thunderingStrength), this.provider.getDimensionId()
                );
        }

        if (var1 != this.isRaining()) {
            if (var1) {
                this.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(2, 0.0F));
            } else {
                this.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(1, 0.0F));
            }

            this.mcServer
                .getConfigurationManager()
                .sendPacketToAllPlayers(new S2BPacketChangeGameState(7, this.rainingStrength));
            this.mcServer
                .getConfigurationManager()
                .sendPacketToAllPlayers(new S2BPacketChangeGameState(8, this.thunderingStrength));
        }
    }

    @Override
    protected int getRenderDistanceChunks() {
        return this.mcServer.getConfigurationManager().getViewDistance();
    }

    public MinecraftServer getMinecraftServer() {
        return this.mcServer;
    }

    public EntityTracker getEntityTracker() {
        return this.theEntityTracker;
    }

    public PlayerManager getPlayerManager() {
        return this.thePlayerManager;
    }

    public Teleporter getDefaultTeleporter() {
        return this.worldTeleporter;
    }

    public void spawnParticle(
        EnumParticleTypes par0,
        double par1,
        double par2,
        double par3,
        int par4,
        double par5,
        double par6,
        double par7,
        double par8,
        int... par9
    ) {
        this.spawnParticle(par0, false, par1, par3, par5, (int)par7, par8, par6, par7, par8, par9);
    }

    public void spawnParticle(
        EnumParticleTypes par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        int par5,
        double par6,
        double par7,
        double par8,
        double par9,
        int... par10
    ) {
        S2APacketParticles var19 = new S2APacketParticles(
            par0,
            par1,
            (float)par2,
            (float)par4,
            (float)par6,
            (float)par9,
            (float)par7,
            (float)par8,
            (float)par9,
            (int)par8,
            par10
        );

        for (int var20 = 0; var20 < this.playerEntities.size(); var20++) {
            EntityPlayerMP var21 = (EntityPlayerMP)this.playerEntities.get(var20);
            BlockPos var22 = var21.getPosition();
            double var23 = var22.distanceSq(par2, par4, par6);
            if (var23 <= 256.0 || par1 && var23 <= 65536.0) {
                var21.playerNetServerHandler.sendPacket(var19);
            }
        }
    }

    public Entity getEntityFromUuid(UUID par0) {
        return this.entitiesByUuid.get(par0);
    }

    @Override
    public ListenableFuture<Object> addScheduledTask(Runnable par0) {
        return this.mcServer.addScheduledTask(par0);
    }

    @Override
    public boolean isCallingFromMinecraftThread() {
        return this.mcServer.isCallingFromMinecraftThread();
    }

    static class ServerBlockEventList extends ArrayList<BlockEventData> {
        private ServerBlockEventList() {
        }
    }
}
