package net.minecraft.client.multiplayer;

import com.google.common.collect.Sets;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EntityFirework;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.storage.SaveDataMemoryStorage;
import net.minecraft.world.storage.SaveHandlerMP;
import net.minecraft.world.storage.WorldInfo;
import net.optifine.CustomGuis;
import net.optifine.DynamicLights;
import net.optifine.override.PlayerControllerOF;

public class WorldClient extends World {
    private final NetHandlerPlayClient sendQueue;
    private ChunkProviderClient clientChunkProvider;
    private final Set<Entity> entityList = Sets.newHashSet();
    private final Set<Entity> entitySpawnQueue = Sets.newHashSet();
    private final Minecraft mc = Minecraft.getMinecraft();
    private final Set<ChunkCoordIntPair> previousActiveChunkSet = Sets.newHashSet();
    private boolean playerUpdate = false;

    public WorldClient(NetHandlerPlayClient par0, WorldSettings par1, int par2, EnumDifficulty par3, Profiler par4) {
        super(
            new SaveHandlerMP(),
            new WorldInfo(par1, "MpServer"),
            Objects.requireNonNull(WorldProvider.getProviderForDimension(par2)),
            par4,
            true
        );
        this.sendQueue = par0;
        this.getWorldInfo().setDifficulty(par3);
        this.provider.registerWorld(this);
        this.setSpawnPoint(new BlockPos(8, 64, 8));
        this.chunkProvider = this.createChunkProvider();
        this.mapStorage = new SaveDataMemoryStorage();
        this.calculateInitialSkylight();
        this.calculateInitialWeather();
        if (this.mc.playerController != null && this.mc.playerController.getClass() == PlayerControllerMP.class) {
            this.mc.playerController = new PlayerControllerOF(this.mc, par0);
            CustomGuis.setPlayerControllerOF((PlayerControllerOF)this.mc.playerController);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setTotalWorldTime(this.getTotalWorldTime() + 1L);
        if (this.getGameRules().getBoolean("doDaylightCycle")) {
            this.setWorldTime(this.getWorldTime() + 1L);
        }

        this.theProfiler.startSection("reEntryProcessing");

        for (int var1 = 0; var1 < 10 && !this.entitySpawnQueue.isEmpty(); var1++) {
            Entity var2 = this.entitySpawnQueue.iterator().next();
            this.entitySpawnQueue.remove(var2);
            if (!this.loadedEntityList.contains(var2)) {
                this.spawnEntityInWorld(var2);
            }
        }

        this.theProfiler.endStartSection("chunkCache");
        this.clientChunkProvider.unloadQueuedChunks();
        this.theProfiler.endStartSection("blocks");
        this.updateBlocks();
        this.theProfiler.endSection();
    }

    public void invalidateBlockReceiveRegion(int par0, int par1, int par2, int par3, int par4, int par5) {
    }

    @Override
    protected IChunkProvider createChunkProvider() {
        this.clientChunkProvider = new ChunkProviderClient(this);
        return this.clientChunkProvider;
    }

    @Override
    protected void updateBlocks() {
        super.updateBlocks();
        this.previousActiveChunkSet.retainAll(this.activeChunkSet);
        if (this.previousActiveChunkSet.size() == this.activeChunkSet.size()) {
            this.previousActiveChunkSet.clear();
        }

        int var1 = 0;

        for (ChunkCoordIntPair var3 : this.activeChunkSet) {
            if (!this.previousActiveChunkSet.contains(var3)) {
                int var4 = var3.chunkXPos * 16;
                int var5 = var3.chunkZPos * 16;
                this.theProfiler.startSection("getChunk");
                Chunk var6 = this.getChunkFromChunkCoords(var3.chunkXPos, var3.chunkZPos);
                this.playMoodSoundAndCheckLight(var4, var5, var6);
                this.theProfiler.endSection();
                this.previousActiveChunkSet.add(var3);
                if (++var1 >= 10) {
                    return;
                }
            }
        }
    }

    public void doPreChunk(int par0, int par1, boolean par2) {
        if (par2) {
            this.clientChunkProvider.loadChunk(par0, par1);
        } else {
            this.clientChunkProvider.unloadChunk(par0, par1);
        }

        if (!par2) {
            this.markBlockRangeForRenderUpdate(par0 * 16, 0, par1 * 16, par0 * 16 + 15, 256, par1 * 16 + 15);
        }
    }

    @Override
    public boolean spawnEntityInWorld(Entity par0) {
        boolean var2 = super.spawnEntityInWorld(par0);
        this.entityList.add(par0);
        if (!var2) {
            this.entitySpawnQueue.add(par0);
        } else if (par0 instanceof EntityMinecart) {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecart((EntityMinecart)par0));
        }

        return var2;
    }

    @Override
    public void removeEntity(Entity par0) {
        super.removeEntity(par0);
        this.entityList.remove(par0);
    }

    @Override
    protected void onEntityAdded(Entity par0) {
        super.onEntityAdded(par0);
        this.entitySpawnQueue.remove(par0);
    }

    @Override
    protected void onEntityRemoved(Entity par0) {
        super.onEntityRemoved(par0);
        if (this.entityList.contains(par0)) {
            if (par0.isEntityAlive()) {
                this.entitySpawnQueue.add(par0);
            } else {
                this.entityList.remove(par0);
            }
        }
    }

    public void addEntityToWorld(int par0, Entity par1) {
        Entity var3 = this.getEntityByID(par0);
        if (var3 != null) {
            this.removeEntity(var3);
        }

        this.entityList.add(par1);
        par1.setEntityId(par0);
        if (!this.spawnEntityInWorld(par1)) {
            this.entitySpawnQueue.add(par1);
        }

        this.entitiesById.addKey(par0, par1);
    }

    @Override
    public Entity getEntityByID(int par0) {
        return par0 == this.mc.thePlayer.getEntityId() ? this.mc.thePlayer : super.getEntityByID(par0);
    }

    public void removeEntityFromWorld(int par0) {
        Entity var2 = (Entity)this.entitiesById.removeObject(par0);
        if (var2 != null) {
            this.entityList.remove(var2);
            this.removeEntity(var2);
        }
    }

    public void invalidateRegionAndSetBlock(BlockPos par0, IBlockState par1) {
        int var3 = par0.getX();
        int var4 = par0.getY();
        int var5 = par0.getZ();
        this.invalidateBlockReceiveRegion(var3, var4, var5, var3, var4, var5);
        super.setBlockState(par0, par1, 3);
    }

    @Override
    public void sendQuittingDisconnectingPacket() {
        this.sendQueue.getNetworkManager().closeChannel(new ChatComponentText("Quitting"));
    }

    @Override
    protected void updateWeather() {
    }

    @Override
    protected int getRenderDistanceChunks() {
        return this.mc.gameSettings.renderDistanceChunks;
    }

    public void doVoidFogParticles(int par0, int par1, int par2) {
        byte var4 = 16;
        Random var5 = new Random();
        ItemStack var6 = this.mc.thePlayer.getHeldItem();
        boolean var7 = this.mc.playerController.getCurrentGameType() == WorldSettings.GameType.CREATIVE
            && var6 != null
            && Block.getBlockFromItem(var6.getItem()) == Blocks.barrier;
        BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

        for (int var9 = 0; var9 < 1000; var9++) {
            int var10 = par0 + this.rand.nextInt(var4) - this.rand.nextInt(var4);
            int var11 = par1 + this.rand.nextInt(var4) - this.rand.nextInt(var4);
            int var12 = par2 + this.rand.nextInt(var4) - this.rand.nextInt(var4);
            var8.set(var10, var11, var12);
            IBlockState var13 = this.getBlockState(var8);
            var13.getBlock().randomDisplayTick(this, var8, var13, var5);
            if (var7 && var13.getBlock() == Blocks.barrier) {
                this.spawnParticle(EnumParticleTypes.BARRIER, var10 + 0.5F, var11 + 0.5F, var12 + 0.5F, 0.0, 0.0, 0.0);
            }
        }
    }

    public void removeAllEntities() {
        this.loadedEntityList.removeAll(this.unloadedEntityList);

        for (Entity var2 : this.unloadedEntityList) {
            int var3 = var2.chunkCoordX;
            int var4 = var2.chunkCoordZ;
            if (var2.addedToChunk && this.isChunkLoaded(var3, var4, true)) {
                this.getChunkFromChunkCoords(var3, var4).removeEntity(var2);
            }
        }

        for (Entity var7 : this.unloadedEntityList) {
            this.onEntityRemoved(var7);
        }

        this.unloadedEntityList.clear();

        for (int var6 = 0; var6 < this.loadedEntityList.size(); var6++) {
            Entity var8 = this.loadedEntityList.get(var6);
            if (var8.ridingEntity != null) {
                if (!var8.ridingEntity.isDead && var8.ridingEntity.riddenByEntity == var8) {
                    continue;
                }

                var8.ridingEntity.riddenByEntity = null;
                var8.ridingEntity = null;
            }

            if (var8.isDead) {
                int var9 = var8.chunkCoordX;
                int var10 = var8.chunkCoordZ;
                if (var8.addedToChunk && this.isChunkLoaded(var9, var10, true)) {
                    this.getChunkFromChunkCoords(var9, var10).removeEntity(var8);
                }

                this.loadedEntityList.remove(var6--);
                this.onEntityRemoved(var8);
            }
        }
    }

    @Override
    public CrashReportCategory addWorldInfoToCrashReport(CrashReport par0) {
        CrashReportCategory var2 = super.addWorldInfoToCrashReport(par0);
        var2.addCrashSectionCallable("Forced entities", () -> this.entityList.size() + " total; " + this.entityList);
        var2.addCrashSectionCallable(
            "Retry entities", () -> this.entitySpawnQueue.size() + " total; " + this.entitySpawnQueue
        );
        var2.addCrashSectionCallable("Server brand", () -> this.mc.thePlayer.getClientBrand());
        var2.addCrashSectionCallable(
            "Server type",
            () -> this.mc.getIntegratedServer() == null
                ? "Non-integrated multiplayer server"
                : "Integrated singleplayer server"
        );
        return var2;
    }

    public void playSoundAtPos(BlockPos par0, String par1, float par2, float par3, boolean par4) {
        this.playSound(par0.getX() + 0.5, par0.getY() + 0.5, par0.getZ() + 0.5, par1, par2, par3, par4);
    }

    @Override
    public void playSound(double par0, double par1, double par2, String par3, float par4, float par5, boolean par6) {
        double var11 = this.mc.getRenderViewEntity().getDistanceSq(par0, par2, (double)par4);
        PositionedSoundRecord var13 = new PositionedSoundRecord(
            new ResourceLocation(par6), par4, par5, (float)par0, (float)par2, (float)par4
        );
        if (par6 && var11 > 100.0) {
            double var14 = Math.sqrt(var11) / 40.0;
            this.mc.getSoundHandler().playDelayedSound(var13, (int)(var14 * 20.0));
        } else {
            this.mc.getSoundHandler().playSound(var13);
        }
    }

    @Override
    public void makeFireworks(
        double par0, double par1, double par2, double par3, double par4, double par5, NBTTagCompound par6
    ) {
        this.mc
            .effectRenderer
            .addEffect(
                new EntityFirework.StarterFX(
                    this, par0, par2, par4, (double)par6, par4, par5, this.mc.effectRenderer, par6
                )
            );
    }

    public void setWorldScoreboard(Scoreboard par0) {
        this.worldScoreboard = par0;
    }

    @Override
    public void setWorldTime(long par0) {
        if (par0 < 0L) {
            par0 = -par0;
            this.getGameRules().setOrCreateGameRule("doDaylightCycle", "false");
        } else {
            this.getGameRules().setOrCreateGameRule("doDaylightCycle", "true");
        }

        super.setWorldTime(par0);
    }

    @Override
    public int getCombinedLight(BlockPos par0, int par1) {
        int var3 = super.getCombinedLight(par0, par1);
        if (Config.isDynamicLights()) {
            var3 = DynamicLights.getCombinedLight(par0, var3);
        }

        return var3;
    }

    @Override
    public boolean setBlockState(BlockPos par0, IBlockState par1, int par2) {
        this.playerUpdate = this.isPlayerActing();
        boolean var4 = super.setBlockState(par0, par1, par2);
        this.playerUpdate = false;
        return var4;
    }

    private boolean isPlayerActing() {
        if (this.mc.playerController instanceof PlayerControllerOF) {
            PlayerControllerOF var1 = (PlayerControllerOF)this.mc.playerController;
            return var1.isActing();
        } else {
            return false;
        }
    }

    public boolean isPlayerUpdate() {
        return this.playerUpdate;
    }
}
