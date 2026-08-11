package net.minecraft.entity.player;

import dev.tenacity.Client;
import dev.tenacity.event.impl.player.LivingDeathEvent;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMapBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.server.management.UserListOpsEntry;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatisticsFile;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonSerializableSet;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityPlayerMP extends EntityPlayer implements ICrafting {
    private static final Logger logger = LogManager.getLogger();
    private String translator = "en_US";
    public NetHandlerPlayServer playerNetServerHandler;
    public final MinecraftServer mcServer;
    public final ItemInWorldManager theItemInWorldManager;
    public double managedPosX;
    public double managedPosZ;
    public final List<ChunkCoordIntPair> loadedChunks = Lists.newLinkedList();
    private final List<Integer> destroyedItemsNetCache = Lists.newLinkedList();
    private final StatisticsFile statsFile;
    private float combinedHealth = Float.MIN_VALUE;
    private float lastHealth = -1.0E8F;
    private int lastFoodLevel = -99999999;
    private boolean wasHungry = true;
    private int lastExperience = -99999999;
    private int respawnInvulnerabilityTicks = 60;
    private EntityPlayer.EnumChatVisibility chatVisibility;
    private boolean chatColours = true;
    private long playerLastActiveTime = System.currentTimeMillis();
    private Entity spectatingEntity = null;
    private int currentWindowId;
    public boolean isChangingQuantityOnly;
    public int ping;
    public boolean playerConqueredTheEnd;

    public EntityPlayerMP(MinecraftServer par0, WorldServer par1, GameProfile par2, ItemInWorldManager par3) {
        super(par1, par2);
        par3.thisPlayerMP = this;
        this.theItemInWorldManager = par3;
        BlockPos var5 = par1.getSpawnPoint();
        if (!par1.provider.getHasNoSky() && par1.getWorldInfo().getGameType() != WorldSettings.GameType.ADVENTURE) {
            int var6 = Math.max(5, par0.getSpawnProtectionSize() - 6);
            int var7 = MathHelper.floor_double(par1.getWorldBorder().getClosestDistance(var5.getX(), var5.getZ()));
            if (var7 < var6) {
                var6 = var7;
            }

            if (var7 <= 1) {
                var6 = 1;
            }

            var5 = par1.getTopSolidOrLiquidBlock(
                var5.add(this.rand.nextInt(var6 * 2) - var6, 0, this.rand.nextInt(var6 * 2) - var6)
            );
        }

        this.mcServer = par0;
        this.statsFile = par0.getConfigurationManager().getPlayerStatsFile(this);
        this.stepHeight = 0.0F;
        this.moveToBlockPosAndAngles(var5, 0.0F, 0.0F);

        while (!par1.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty() && this.posY < 255.0) {
            this.setPosition(this.posX, this.posY + 1.0, this.posZ);
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("playerGameType", 99)) {
            if (MinecraftServer.getServer().getForceGamemode()) {
                this.theItemInWorldManager.setGameType(MinecraftServer.getServer().getGameType());
            } else {
                this.theItemInWorldManager
                    .setGameType(WorldSettings.GameType.getByID(par0.getInteger("playerGameType")));
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("playerGameType", this.theItemInWorldManager.getGameType().getID());
    }

    @Override
    public void addExperienceLevel(int par0) {
        super.addExperienceLevel(par0);
        this.lastExperience = -1;
    }

    @Override
    public void removeExperienceLevel(int par0) {
        super.removeExperienceLevel(par0);
        this.lastExperience = -1;
    }

    public void addSelfToInternalCraftingInventory() {
        this.openContainer.onCraftGuiOpened(this);
    }

    @Override
    public void sendEnterCombat() {
        super.sendEnterCombat();
        this.playerNetServerHandler
            .sendPacket(new S42PacketCombatEvent(this.getCombatTracker(), S42PacketCombatEvent.Event.ENTER_COMBAT));
    }

    @Override
    public void sendEndCombat() {
        super.sendEndCombat();
        this.playerNetServerHandler
            .sendPacket(new S42PacketCombatEvent(this.getCombatTracker(), S42PacketCombatEvent.Event.END_COMBAT));
    }

    @Override
    public void onUpdate() {
        this.theItemInWorldManager.updateBlockRemoving();
        this.respawnInvulnerabilityTicks--;
        if (this.hurtResistantTime > 0) {
            this.hurtResistantTime--;
        }

        this.openContainer.detectAndSendChanges();
        if (!this.worldObj.isRemote && !this.openContainer.canInteractWith(this)) {
            this.closeScreen();
            this.openContainer = this.inventoryContainer;
        }

        while (!this.destroyedItemsNetCache.isEmpty()) {
            int var1 = Math.min(this.destroyedItemsNetCache.size(), Integer.MAX_VALUE);
            int[] var2 = new int[var1];
            Iterator var3 = this.destroyedItemsNetCache.iterator();
            int var4 = 0;

            while (var3.hasNext() && var4 < var1) {
                var2[var4++] = (Integer)var3.next();
                var3.remove();
            }

            this.playerNetServerHandler.sendPacket(new S13PacketDestroyEntities(var2));
        }

        if (!this.loadedChunks.isEmpty()) {
            ArrayList var6 = Lists.newArrayList();
            Iterator var8 = this.loadedChunks.iterator();
            ArrayList var9 = Lists.newArrayList();

            while (var8.hasNext() && var6.size() < 10) {
                ChunkCoordIntPair var10 = (ChunkCoordIntPair)var8.next();
                if (var10 != null) {
                    if (this.worldObj.isBlockLoaded(new BlockPos(var10.chunkXPos << 4, 0, var10.chunkZPos << 4))) {
                        Chunk var5 = this.worldObj.getChunkFromChunkCoords(var10.chunkXPos, var10.chunkZPos);
                        if (var5.isPopulated()) {
                            var6.add(var5);
                            var9.addAll(
                                ((WorldServer)this.worldObj)
                                    .getTileEntitiesIn(
                                        var10.chunkXPos * 16,
                                        0,
                                        var10.chunkZPos * 16,
                                        var10.chunkXPos * 16 + 16,
                                        256,
                                        var10.chunkZPos * 16 + 16
                                    )
                            );
                            var8.remove();
                        }
                    }
                } else {
                    var8.remove();
                }
            }

            if (!var6.isEmpty()) {
                if (var6.size() == 1) {
                    this.playerNetServerHandler.sendPacket(new S21PacketChunkData((Chunk)var6.get(0), true, 65535));
                } else {
                    this.playerNetServerHandler.sendPacket(new S26PacketMapChunkBulk(var6));
                }

                for (TileEntity var13 : var9) {
                    this.sendTileEntityUpdate(var13);
                }

                for (Chunk var14 : var6) {
                    this.getServerForPlayer().getEntityTracker().func_85172_a(this, var14);
                }
            }
        }

        Entity var7 = this.getSpectatingEntity();
        if (var7 != this) {
            if (!var7.isEntityAlive()) {
                this.setSpectatingEntity(this);
            } else {
                this.setPositionAndRotation(var7.posX, var7.posY, var7.posZ, var7.rotationYaw, var7.rotationPitch);
                this.mcServer.getConfigurationManager().serverUpdateMountedMovingPlayer(this);
                if (this.isSneaking()) {
                    this.setSpectatingEntity(this);
                }
            }
        }
    }

    public void onUpdateEntity() {
        try {
            super.onUpdate();

            for (int var1 = 0; var1 < this.inventory.getSizeInventory(); var1++) {
                ItemStack var6 = this.inventory.getStackInSlot(var1);
                if (var6 != null && var6.getItem().isMap()) {
                    Packet var8 = ((ItemMapBase)var6.getItem()).createMapDataPacket(var6, this.worldObj, this);
                    if (var8 != null) {
                        this.playerNetServerHandler.sendPacket(var8);
                    }
                }
            }

            if (this.getHealth() != this.lastHealth
                || this.lastFoodLevel != this.foodStats.getFoodLevel()
                || this.foodStats.getSaturationLevel() == 0.0F != this.wasHungry) {
                this.playerNetServerHandler
                    .sendPacket(
                        new S06PacketUpdateHealth(
                            this.getHealth(), this.foodStats.getFoodLevel(), this.foodStats.getSaturationLevel()
                        )
                    );
                this.lastHealth = this.getHealth();
                this.lastFoodLevel = this.foodStats.getFoodLevel();
                this.wasHungry = this.foodStats.getSaturationLevel() == 0.0F;
            }

            if (this.getHealth() + this.getAbsorptionAmount() != this.combinedHealth) {
                this.combinedHealth = this.getHealth() + this.getAbsorptionAmount();

                for (ScoreObjective var7 : this.getWorldScoreboard()
                    .getObjectivesFromCriteria(IScoreObjectiveCriteria.health)) {
                    this.getWorldScoreboard()
                        .getValueFromObjective(this.getName(), var7)
                        .func_96651_a(Arrays.asList(this));
                }
            }

            if (this.experienceTotal != this.lastExperience) {
                this.lastExperience = this.experienceTotal;
                this.playerNetServerHandler
                    .sendPacket(new S1FPacketSetExperience(this.experience, this.experienceTotal, this.experienceLevel));
            }

            if (this.ticksExisted % 20 * 5 == 0
                && !this.getStatFile().hasAchievementUnlocked(AchievementList.exploreAllBiomes)) {
                this.updateBiomesExplored();
            }
        } catch (Throwable var4) {
            CrashReport var2 = CrashReport.makeCrashReport(var4, "Ticking player");
            CrashReportCategory var3 = var2.makeCategory("Player being ticked");
            this.addEntityCrashInfo(var3);
            throw new ReportedException(var2);
        }
    }

    protected void updateBiomesExplored() {
        BiomeGenBase var1 = this.worldObj
            .getBiomeGenForCoords(
                new BlockPos(MathHelper.floor_double(this.posX), 0, MathHelper.floor_double(this.posZ))
            );
        String var2 = var1.biomeName;
        JsonSerializableSet var3 = this.getStatFile().func_150870_b(AchievementList.exploreAllBiomes);
        if (var3 == null) {
            var3 = this.getStatFile().func_150872_a(AchievementList.exploreAllBiomes, new JsonSerializableSet());
        }

        var3.add(var2);
        if (this.getStatFile().canUnlockAchievement(AchievementList.exploreAllBiomes)
            && var3.size() >= BiomeGenBase.explorationBiomesList.size()) {
            HashSet var4 = Sets.newHashSet(BiomeGenBase.explorationBiomesList);

            for (String var6 : var3) {
                Iterator var7 = var4.iterator();

                while (var7.hasNext()) {
                    BiomeGenBase var8 = (BiomeGenBase)var7.next();
                    if (var8.biomeName.equals(var6)) {
                        var7.remove();
                    }
                }

                if (var4.isEmpty()) {
                    break;
                }
            }

            if (var4.isEmpty()) {
                this.triggerAchievement(AchievementList.exploreAllBiomes);
            }
        }
    }

    @Override
    public void onDeath(DamageSource par0) {
        if (this.worldObj.getGameRules().getBoolean("showDeathMessages")) {
            Team var2 = this.getTeam();
            if (var2 == null || var2.getDeathMessageVisibility() == Team.EnumVisible.ALWAYS) {
                this.mcServer.getConfigurationManager().sendChatMsg(this.getCombatTracker().getDeathMessage());
            } else if (var2.getDeathMessageVisibility() == Team.EnumVisible.HIDE_FOR_OTHER_TEAMS) {
                this.mcServer
                    .getConfigurationManager()
                    .sendMessageToAllTeamMembers(this, this.getCombatTracker().getDeathMessage());
            } else if (var2.getDeathMessageVisibility() == Team.EnumVisible.HIDE_FOR_OWN_TEAM) {
                this.mcServer
                    .getConfigurationManager()
                    .sendMessageToTeamOrEvryPlayer(this, this.getCombatTracker().getDeathMessage());
            }
        }

        if (!this.worldObj.getGameRules().getBoolean("keepInventory")) {
            this.inventory.dropAllItems();
        }

        for (ScoreObjective var3 : this.worldObj
            .getScoreboard()
            .getObjectivesFromCriteria(IScoreObjectiveCriteria.deathCount)) {
            Score var4 = this.getWorldScoreboard().getValueFromObjective(this.getName(), var3);
            var4.func_96648_a();
        }

        EntityLivingBase var6 = this.getAttackingEntity();
        if (var6 != null) {
            EntityList.EntityEggInfo var7 = EntityList.entityEggs.get(EntityList.getEntityID(var6));
            if (var7 != null) {
                this.triggerAchievement(var7.field_151513_e);
            }

            var6.addToPlayerScore(this, this.scoreValue);
            Client.INSTANCE.getEventProtocol().handleEvent(new LivingDeathEvent(this, par0));
        }

        this.triggerAchievement(StatList.deathsStat);
        this.func_175145_a(StatList.timeSinceDeathStat);
        this.getCombatTracker().reset();
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        boolean var3 = this.mcServer.isDedicatedServer() && this.canPlayersAttack() && "fall".equals(par0.damageType);
        if (!var3 && this.respawnInvulnerabilityTicks > 0 && par0 != DamageSource.outOfWorld) {
            return false;
        }

        if (par0 instanceof EntityDamageSource) {
            Entity var4 = par0.getEntity();
            if (var4 instanceof EntityPlayer && !this.canAttackPlayer((EntityPlayer)var4)) {
                return false;
            }

            if (var4 instanceof EntityArrow) {
                EntityArrow var5 = (EntityArrow)var4;
                if (var5.shootingEntity instanceof EntityPlayer
                    && !this.canAttackPlayer((EntityPlayer)var5.shootingEntity)) {
                    return false;
                }
            }
        }

        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public boolean canAttackPlayer(EntityPlayer par0) {
        return !this.canPlayersAttack() ? false : super.canAttackPlayer(par0);
    }

    private boolean canPlayersAttack() {
        return this.mcServer.isPVPEnabled();
    }

    @Override
    public void travelToDimension(int par0) {
        if (this.dimension == 1 && par0 == 1) {
            this.triggerAchievement(AchievementList.theEnd2);
            this.worldObj.removeEntity(this);
            this.playerConqueredTheEnd = true;
            this.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(4, 0.0F));
        } else {
            if (this.dimension == 0 && par0 == 1) {
                this.triggerAchievement(AchievementList.theEnd);
                BlockPos var2 = this.mcServer.worldServerForDimension(par0).getSpawnCoordinate();
                if (var2 != null) {
                    this.playerNetServerHandler.setPlayerLocation(var2.getX(), var2.getY(), var2.getZ(), 0.0F, 0.0F);
                }

                par0 = 1;
            } else {
                this.triggerAchievement(AchievementList.portal);
            }

            this.mcServer.getConfigurationManager().transferPlayerToDimension(this, par0);
            this.lastExperience = -1;
            this.lastHealth = -1.0F;
            this.lastFoodLevel = -1;
        }
    }

    @Override
    public boolean isSpectatedByPlayer(EntityPlayerMP par0) {
        return par0.isSpectator()
            ? this.getSpectatingEntity() == this
            : (this.isSpectator() ? false : super.isSpectatedByPlayer(par0));
    }

    private void sendTileEntityUpdate(TileEntity par0) {
        if (par0 != null) {
            Packet var2 = par0.getDescriptionPacket();
            if (var2 != null) {
                this.playerNetServerHandler.sendPacket(var2);
            }
        }
    }

    @Override
    public void onItemPickup(Entity par0, int par1) {
        super.onItemPickup(par0, par1);
        this.openContainer.detectAndSendChanges();
    }

    @Override
    public EntityPlayer.EnumStatus trySleep(BlockPos par0) {
        EntityPlayer.EnumStatus var2 = super.trySleep(par0);
        if (var2 == EntityPlayer.EnumStatus.OK) {
            S0APacketUseBed var3 = new S0APacketUseBed(this, par0);
            this.getServerForPlayer().getEntityTracker().sendToAllTrackingEntity(this, var3);
            this.playerNetServerHandler
                .setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
            this.playerNetServerHandler.sendPacket(var3);
        }

        return var2;
    }

    @Override
    public void wakeUpPlayer(boolean par0, boolean par1, boolean par2) {
        if (this.isPlayerSleeping()) {
            this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(this, 2));
        }

        super.wakeUpPlayer(par0, par1, par2);
        if (this.playerNetServerHandler != null) {
            this.playerNetServerHandler
                .setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
        }
    }

    @Override
    public void mountEntity(Entity par0) {
        Entity var2 = this.ridingEntity;
        super.mountEntity(par0);
        if (par0 != var2) {
            this.playerNetServerHandler.sendPacket(new S1BPacketEntityAttach(0, this, this.ridingEntity));
            this.playerNetServerHandler
                .setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
        }
    }

    @Override
    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
    }

    public void handleFalling(double par0, boolean par1) {
        int var4 = MathHelper.floor_double(this.posX);
        int var5 = MathHelper.floor_double(this.posY - 0.2F);
        int var6 = MathHelper.floor_double(this.posZ);
        BlockPos var7 = new BlockPos(var4, var5, var6);
        Block var8 = this.worldObj.getBlockState(var7).getBlock();
        if (var8.getMaterial() == Material.air) {
            Block var9 = this.worldObj.getBlockState(var7.down()).getBlock();
            if (var9 instanceof BlockFence || var9 instanceof BlockWall || var9 instanceof BlockFenceGate) {
                var7 = var7.down();
                var8 = this.worldObj.getBlockState(var7).getBlock();
            }
        }

        super.updateFallState(par0, par1, var8, var7);
    }

    @Override
    public void openEditSign(TileEntitySign par0) {
        par0.setPlayer(this);
        this.playerNetServerHandler.sendPacket(new S36PacketSignEditorOpen(par0.getPos()));
    }

    private void getNextWindowId() {
        this.currentWindowId = this.currentWindowId % 100 + 1;
    }

    @Override
    public void displayGui(IInteractionObject par0) {
        this.getNextWindowId();
        this.playerNetServerHandler
            .sendPacket(new S2DPacketOpenWindow(this.currentWindowId, par0.getGuiID(), par0.getDisplayName()));
        this.openContainer = par0.createContainer(this.inventory, this);
        this.openContainer.windowId = this.currentWindowId;
        this.openContainer.onCraftGuiOpened(this);
    }

    @Override
    public void displayGUIChest(IInventory par0) {
        if (this.openContainer != this.inventoryContainer) {
            this.closeScreen();
        }

        if (par0 instanceof ILockableContainer) {
            ILockableContainer var2 = (ILockableContainer)par0;
            if (var2.isLocked() && !this.canOpen(var2.getLockCode()) && !this.isSpectator()) {
                this.playerNetServerHandler
                    .sendPacket(
                        new S02PacketChat(
                            new ChatComponentTranslation("container.isLocked", par0.getDisplayName()), (byte)2
                        )
                    );
                this.playerNetServerHandler
                    .sendPacket(
                        new S29PacketSoundEffect("random.door_close", this.posX, this.posY, this.posZ, 1.0F, 1.0F)
                    );
                return;
            }
        }

        this.getNextWindowId();
        if (par0 instanceof IInteractionObject) {
            this.playerNetServerHandler
                .sendPacket(
                    new S2DPacketOpenWindow(
                        this.currentWindowId,
                        ((IInteractionObject)par0).getGuiID(),
                        par0.getDisplayName(),
                        par0.getSizeInventory()
                    )
                );
            this.openContainer = ((IInteractionObject)par0).createContainer(this.inventory, this);
        } else {
            this.playerNetServerHandler
                .sendPacket(
                    new S2DPacketOpenWindow(
                        this.currentWindowId, "minecraft:container", par0.getDisplayName(), par0.getSizeInventory()
                    )
                );
            this.openContainer = new ContainerChest(this.inventory, par0, this);
        }

        this.openContainer.windowId = this.currentWindowId;
        this.openContainer.onCraftGuiOpened(this);
    }

    @Override
    public void displayVillagerTradeGui(IMerchant par0) {
        this.getNextWindowId();
        this.openContainer = new ContainerMerchant(this.inventory, par0, this.worldObj);
        this.openContainer.windowId = this.currentWindowId;
        this.openContainer.onCraftGuiOpened(this);
        InventoryMerchant var2 = ((ContainerMerchant)this.openContainer).getMerchantInventory();
        IChatComponent var3 = par0.getDisplayName();
        this.playerNetServerHandler
            .sendPacket(
                new S2DPacketOpenWindow(this.currentWindowId, "minecraft:villager", var3, var2.getSizeInventory())
            );
        MerchantRecipeList var4 = par0.getRecipes(this);
        if (var4 != null) {
            PacketBuffer var5 = new PacketBuffer(Unpooled.buffer());
            var5.writeInt(this.currentWindowId);
            var4.writeToBuf(var5);
            this.playerNetServerHandler.sendPacket(new S3FPacketCustomPayload("MC|TrList", var5));
        }
    }

    @Override
    public void displayGUIHorse(EntityHorse par0, IInventory par1) {
        if (this.openContainer != this.inventoryContainer) {
            this.closeScreen();
        }

        this.getNextWindowId();
        this.playerNetServerHandler
            .sendPacket(
                new S2DPacketOpenWindow(
                    this.currentWindowId,
                    "EntityHorse",
                    par1.getDisplayName(),
                    par1.getSizeInventory(),
                    par0.getEntityId()
                )
            );
        this.openContainer = new ContainerHorseInventory(this.inventory, par1, par0, this);
        this.openContainer.windowId = this.currentWindowId;
        this.openContainer.onCraftGuiOpened(this);
    }

    @Override
    public void displayGUIBook(ItemStack par0) {
        Item var2 = par0.getItem();
        if (var2 == Items.written_book) {
            this.playerNetServerHandler
                .sendPacket(new S3FPacketCustomPayload("MC|BOpen", new PacketBuffer(Unpooled.buffer())));
        }
    }

    @Override
    public void sendSlotContents(Container par0, int par1, ItemStack par2) {
        if (!(par0.getSlot(par1) instanceof SlotCrafting) && !this.isChangingQuantityOnly) {
            this.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(par0.windowId, par1, par2));
        }
    }

    public void sendContainerToPlayer(Container par0) {
        this.updateCraftingInventory(par0, par0.getInventory());
    }

    @Override
    public void updateCraftingInventory(Container par0, List<ItemStack> par1) {
        this.playerNetServerHandler.sendPacket(new S30PacketWindowItems(par0.windowId, par1));
        this.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(-1, -1, this.inventory.getItemStack()));
    }

    @Override
    public void sendProgressBarUpdate(Container par0, int par1, int par2) {
        this.playerNetServerHandler.sendPacket(new S31PacketWindowProperty(par0.windowId, par1, par2));
    }

    @Override
    public void sendAllWindowProperties(Container par0, IInventory par1) {
        for (int var3 = 0; var3 < par1.getFieldCount(); var3++) {
            this.playerNetServerHandler
                .sendPacket(new S31PacketWindowProperty(par0.windowId, var3, par1.getField(var3)));
        }
    }

    @Override
    public void closeScreen() {
        this.playerNetServerHandler.sendPacket(new S2EPacketCloseWindow(this.openContainer.windowId));
        this.closeContainer();
    }

    public void updateHeldItem() {
        if (!this.isChangingQuantityOnly) {
            this.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(-1, -1, this.inventory.getItemStack()));
        }
    }

    public void closeContainer() {
        this.openContainer.onContainerClosed(this);
        this.openContainer = this.inventoryContainer;
    }

    public void setEntityActionState(float par0, float par1, boolean par2, boolean par3) {
        if (this.ridingEntity != null) {
            if (par0 >= -1.0F && par0 <= 1.0F) {
                this.moveStrafing = par0;
            }

            if (par1 >= -1.0F && par1 <= 1.0F) {
                this.moveForward = par1;
            }

            this.isJumping = par2;
            this.setSneaking(par3);
        }
    }

    @Override
    public void addStat(StatBase par0, int par1) {
        if (par0 != null) {
            this.statsFile.increaseStat(this, par0, par1);

            for (ScoreObjective var4 : this.getWorldScoreboard().getObjectivesFromCriteria(par0.getCriteria())) {
                this.getWorldScoreboard().getValueFromObjective(this.getName(), var4).increseScore(par1);
            }

            if (this.statsFile.func_150879_e()) {
                this.statsFile.func_150876_a(this);
            }
        }
    }

    @Override
    public void func_175145_a(StatBase par0) {
        if (par0 != null) {
            this.statsFile.unlockAchievement(this, par0, 0);

            for (ScoreObjective var3 : this.getWorldScoreboard().getObjectivesFromCriteria(par0.getCriteria())) {
                this.getWorldScoreboard().getValueFromObjective(this.getName(), var3).setScorePoints(0);
            }

            if (this.statsFile.func_150879_e()) {
                this.statsFile.func_150876_a(this);
            }
        }
    }

    public void mountEntityAndWakeUp() {
        if (this.riddenByEntity != null) {
            this.riddenByEntity.mountEntity(this);
        }

        if (this.sleeping) {
            this.wakeUpPlayer(true, false, false);
        }
    }

    public void setPlayerHealthUpdated() {
        this.lastHealth = -1.0E8F;
    }

    @Override
    public void addChatComponentMessage(IChatComponent par0) {
        this.playerNetServerHandler.sendPacket(new S02PacketChat(par0));
    }

    @Override
    protected void onItemUseFinish() {
        this.playerNetServerHandler.sendPacket(new S19PacketEntityStatus(this, (byte)9));
        super.onItemUseFinish();
    }

    @Override
    public void setItemInUse(ItemStack par0, int par1) {
        super.setItemInUse(par0, par1);
        if (par0 != null && par0.getItem() != null && par0.getItem().getItemUseAction(par0) == EnumAction.EAT) {
            this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(this, 3));
        }
    }

    @Override
    public void clonePlayer(EntityPlayer par0, boolean par1) {
        super.clonePlayer(par0, par1);
        this.lastExperience = -1;
        this.lastHealth = -1.0F;
        this.lastFoodLevel = -1;
        this.destroyedItemsNetCache.addAll(((EntityPlayerMP)par0).destroyedItemsNetCache);
    }

    @Override
    protected void onNewPotionEffect(PotionEffect par0) {
        super.onNewPotionEffect(par0);
        this.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(this.getEntityId(), par0));
    }

    @Override
    protected void onChangedPotionEffect(PotionEffect par0, boolean par1) {
        super.onChangedPotionEffect(par0, par1);
        this.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(this.getEntityId(), par0));
    }

    @Override
    protected void onFinishedPotionEffect(PotionEffect par0) {
        super.onFinishedPotionEffect(par0);
        this.playerNetServerHandler.sendPacket(new S1EPacketRemoveEntityEffect(this.getEntityId(), par0));
    }

    @Override
    public void setPositionAndUpdate(double par0, double par1, double par2) {
        this.playerNetServerHandler.setPlayerLocation(par0, par2, par2, this.rotationYaw, this.rotationPitch);
    }

    @Override
    public void onCriticalHit(Entity par0) {
        this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(par0, 4));
    }

    @Override
    public void onEnchantmentCritical(Entity par0) {
        this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(par0, 5));
    }

    @Override
    public void sendPlayerAbilities() {
        if (this.playerNetServerHandler != null) {
            this.playerNetServerHandler.sendPacket(new S39PacketPlayerAbilities(this.capabilities));
            this.updatePotionMetadata();
        }
    }

    public WorldServer getServerForPlayer() {
        return (WorldServer)this.worldObj;
    }

    @Override
    public void setGameType(WorldSettings.GameType par0) {
        this.theItemInWorldManager.setGameType(par0);
        this.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(3, par0.getID()));
        if (par0 == WorldSettings.GameType.SPECTATOR) {
            this.mountEntity((Entity)null);
        } else {
            this.setSpectatingEntity(this);
        }

        this.sendPlayerAbilities();
        this.markPotionsDirty();
    }

    @Override
    public boolean isSpectator() {
        return this.theItemInWorldManager.getGameType() == WorldSettings.GameType.SPECTATOR;
    }

    @Override
    public void addChatMessage(IChatComponent par0) {
        this.playerNetServerHandler.sendPacket(new S02PacketChat(par0));
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
        if ("seed".equals(par1) && !this.mcServer.isDedicatedServer()) {
            return true;
        }

        if (!"tell".equals(par1) && !"help".equals(par1) && !"me".equals(par1) && !"trigger".equals(par1)) {
            if (this.mcServer.getConfigurationManager().canSendCommands(this.getGameProfile())) {
                UserListOpsEntry var3 = this.mcServer
                    .getConfigurationManager()
                    .getOppedPlayers()
                    .getEntry(this.getGameProfile());
                return var3 != null ? var3.getPermissionLevel() >= par0 : this.mcServer.getOpPermissionLevel() >= par0;
            } else {
                return false;
            }
        } else {
            return true;
        }
    }

    public String getPlayerIP() {
        String var1 = this.playerNetServerHandler.netManager.getRemoteAddress().toString();
        var1 = var1.substring(var1.indexOf("/") + 1);
        return var1.substring(0, var1.indexOf(":"));
    }

    public void handleClientSettings(C15PacketClientSettings par0) {
        this.translator = par0.getLang();
        this.chatVisibility = par0.getChatVisibility();
        this.chatColours = par0.isColorsEnabled();
        this.getDataWatcher().updateObject(10, (byte)par0.getModelPartFlags());
    }

    public EntityPlayer.EnumChatVisibility getChatVisibility() {
        return this.chatVisibility;
    }

    public void loadResourcePack(String par0, String par1) {
        this.playerNetServerHandler.sendPacket(new S48PacketResourcePackSend(par0, par1));
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX, this.posY + 0.5, this.posZ);
    }

    public void markPlayerActive() {
        this.playerLastActiveTime = MinecraftServer.getCurrentTimeMillis();
    }

    public StatisticsFile getStatFile() {
        return this.statsFile;
    }

    public void removeEntity(Entity par0) {
        if (par0 instanceof EntityPlayer) {
            this.playerNetServerHandler.sendPacket(new S13PacketDestroyEntities(par0.getEntityId()));
        } else {
            this.destroyedItemsNetCache.add(par0.getEntityId());
        }
    }

    @Override
    protected void updatePotionMetadata() {
        if (this.isSpectator()) {
            this.resetPotionEffectMetadata();
            this.setInvisible(true);
        } else {
            super.updatePotionMetadata();
        }

        this.getServerForPlayer().getEntityTracker().func_180245_a(this);
    }

    public Entity getSpectatingEntity() {
        return this.spectatingEntity == null ? this : this.spectatingEntity;
    }

    public void setSpectatingEntity(Entity par0) {
        Entity var2 = this.getSpectatingEntity();
        this.spectatingEntity = par0 == null ? this : par0;
        if (var2 != this.spectatingEntity) {
            this.playerNetServerHandler.sendPacket(new S43PacketCamera(this.spectatingEntity));
            this.setPositionAndUpdate(
                this.spectatingEntity.posX, this.spectatingEntity.posY, this.spectatingEntity.posZ
            );
        }
    }

    @Override
    public void attackTargetEntityWithCurrentItem(Entity par0) {
        if (this.theItemInWorldManager.getGameType() == WorldSettings.GameType.SPECTATOR) {
            this.setSpectatingEntity(par0);
        } else {
            super.attackTargetEntityWithCurrentItem(par0);
        }
    }

    public long getLastActiveTime() {
        return this.playerLastActiveTime;
    }

    public IChatComponent getTabListDisplayName() {
        return null;
    }
}
