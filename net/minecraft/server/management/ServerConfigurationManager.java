package net.minecraft.server.management;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatisticsFile;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.border.IBorderListener;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.demo.DemoWorldManager;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ServerConfigurationManager {
    public static final File FILE_PLAYERBANS = new File("banned-players.json");
    public static final File FILE_IPBANS = new File("banned-ips.json");
    public static final File FILE_OPS = new File("ops.json");
    public static final File FILE_WHITELIST = new File("whitelist.json");
    private static final Logger logger = LogManager.getLogger();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
    private final MinecraftServer mcServer;
    private final List<EntityPlayerMP> playerEntityList = Lists.newArrayList();
    private final Map<UUID, EntityPlayerMP> uuidToPlayerMap = Maps.newHashMap();
    private final UserListBans bannedPlayers = new UserListBans(FILE_PLAYERBANS);
    private final BanList bannedIPs = new BanList(FILE_IPBANS);
    private final UserListOps ops = new UserListOps(FILE_OPS);
    private final UserListWhitelist whiteListedPlayers = new UserListWhitelist(FILE_WHITELIST);
    private final Map<UUID, StatisticsFile> playerStatFiles = Maps.newHashMap();
    private IPlayerFileData playerNBTManagerObj;
    private boolean whiteListEnforced;
    protected int maxPlayers;
    private int viewDistance;
    private WorldSettings.GameType gameType;
    private boolean commandsAllowedForAll;
    private int playerPingIndex;

    public ServerConfigurationManager(MinecraftServer par0) {
        this.mcServer = par0;
        this.bannedPlayers.setLanServer(false);
        this.bannedIPs.setLanServer(false);
        this.maxPlayers = 8;
    }

    public void initializeConnectionToPlayer(NetworkManager par0, EntityPlayerMP par1) {
        GameProfile var3 = par1.getGameProfile();
        PlayerProfileCache var4 = this.mcServer.getPlayerProfileCache();
        GameProfile var5 = var4.getProfileByUUID(var3.getId());
        String var6 = var5 == null ? var3.getName() : var5.getName();
        var4.addEntry(var3);
        NBTTagCompound var7 = this.readPlayerDataFromFile(par1);
        par1.setWorld(this.mcServer.worldServerForDimension(par1.dimension));
        par1.theItemInWorldManager.setWorld((WorldServer)par1.worldObj);
        String var8 = "local";
        if (par0.getRemoteAddress() != null) {
            var8 = par0.getRemoteAddress().toString();
        }

        logger.info(
            par1.getName()
                + "["
                + var8
                + "] logged in with entity id "
                + par1.getEntityId()
                + " at ("
                + par1.posX
                + ", "
                + par1.posY
                + ", "
                + par1.posZ
                + ")"
        );
        WorldServer var9 = this.mcServer.worldServerForDimension(par1.dimension);
        WorldInfo var10 = var9.getWorldInfo();
        BlockPos var11 = var9.getSpawnPoint();
        this.setPlayerGameTypeBasedOnOther(par1, (EntityPlayerMP)null, var9);
        NetHandlerPlayServer var12 = new NetHandlerPlayServer(this.mcServer, par0, par1);
        var12.sendPacket(
            new S01PacketJoinGame(
                par1.getEntityId(),
                par1.theItemInWorldManager.getGameType(),
                var10.isHardcoreModeEnabled(),
                var9.provider.getDimensionId(),
                var9.getDifficulty(),
                this.getMaxPlayers(),
                var10.getTerrainType(),
                var9.getGameRules().getBoolean("reducedDebugInfo")
            )
        );
        var12.sendPacket(
            new S3FPacketCustomPayload(
                "MC|Brand",
                new PacketBuffer(Unpooled.buffer()).writeString(this.getServerInstance().getServerModName())
            )
        );
        var12.sendPacket(new S41PacketServerDifficulty(var10.getDifficulty(), var10.isDifficultyLocked()));
        var12.sendPacket(new S05PacketSpawnPosition(var11));
        var12.sendPacket(new S39PacketPlayerAbilities(par1.capabilities));
        var12.sendPacket(new S09PacketHeldItemChange(par1.inventory.currentItem));
        par1.getStatFile().func_150877_d();
        par1.getStatFile().sendAchievements(par1);
        this.sendScoreboard((ServerScoreboard)var9.getScoreboard(), par1);
        this.mcServer.refreshStatusNextTick();
        ChatComponentTranslation var13;
        if (!par1.getName().equalsIgnoreCase(var6)) {
            var13 = new ChatComponentTranslation("multiplayer.player.joined.renamed", par1.getDisplayName(), var6);
        } else {
            var13 = new ChatComponentTranslation("multiplayer.player.joined", par1.getDisplayName());
        }

        var13.getChatStyle().setColor(EnumChatFormatting.YELLOW);
        this.sendChatMsg(var13);
        this.playerLoggedIn(par1);
        var12.setPlayerLocation(par1.posX, par1.posY, par1.posZ, par1.rotationYaw, par1.rotationPitch);
        this.updateTimeAndWeatherForPlayer(par1, var9);
        if (this.mcServer.getResourcePackUrl().length() > 0) {
            par1.loadResourcePack(this.mcServer.getResourcePackUrl(), this.mcServer.getResourcePackHash());
        }

        for (PotionEffect var15 : par1.getActivePotionEffects()) {
            var12.sendPacket(new S1DPacketEntityEffect(par1.getEntityId(), var15));
        }

        par1.addSelfToInternalCraftingInventory();
        if (var7 != null && var7.hasKey("Riding", 10)) {
            Entity var16 = EntityList.createEntityFromNBT(var7.getCompoundTag("Riding"), var9);
            if (var16 != null) {
                var16.forceSpawn = true;
                var9.spawnEntityInWorld(var16);
                par1.mountEntity(var16);
                var16.forceSpawn = false;
            }
        }
    }

    protected void sendScoreboard(ServerScoreboard par0, EntityPlayerMP par1) {
        HashSet var3 = Sets.newHashSet();

        for (ScorePlayerTeam var5 : par0.getTeams()) {
            par1.playerNetServerHandler.sendPacket(new S3EPacketTeams(var5, 0));
        }

        for (int var8 = 0; var8 < 19; var8++) {
            ScoreObjective var9 = par0.getObjectiveInDisplaySlot(var8);
            if (var9 != null && !var3.contains(var9)) {
                for (Packet var7 : par0.func_96550_d(var9)) {
                    par1.playerNetServerHandler.sendPacket(var7);
                }

                var3.add(var9);
            }
        }
    }

    public void setPlayerManager(WorldServer[] par0) {
        this.playerNBTManagerObj = par0[0].getSaveHandler().getPlayerNBTManager();
        par0[0]
            .getWorldBorder()
            .addListener(
                new IBorderListener() {
                    @Override
                    public void onSizeChanged(WorldBorder par0, double par1) {
                        ServerConfigurationManager.this.sendPacketToAllPlayers(
                            new S44PacketWorldBorder(par0, S44PacketWorldBorder.Action.SET_SIZE)
                        );
                    }

                    @Override
                    public void onTransitionStarted(WorldBorder par0, double par1, double par2, long par3) {
                        ServerConfigurationManager.this.sendPacketToAllPlayers(
                            new S44PacketWorldBorder(par0, S44PacketWorldBorder.Action.LERP_SIZE)
                        );
                    }

                    @Override
                    public void onCenterChanged(WorldBorder par0, double par1, double par2) {
                        ServerConfigurationManager.this.sendPacketToAllPlayers(
                            new S44PacketWorldBorder(par0, S44PacketWorldBorder.Action.SET_CENTER)
                        );
                    }

                    @Override
                    public void onWarningTimeChanged(WorldBorder par0, int par1) {
                        ServerConfigurationManager.this.sendPacketToAllPlayers(
                            new S44PacketWorldBorder(par0, S44PacketWorldBorder.Action.SET_WARNING_TIME)
                        );
                    }

                    @Override
                    public void onWarningDistanceChanged(WorldBorder par0, int par1) {
                        ServerConfigurationManager.this.sendPacketToAllPlayers(
                            new S44PacketWorldBorder(par0, S44PacketWorldBorder.Action.SET_WARNING_BLOCKS)
                        );
                    }

                    @Override
                    public void onDamageAmountChanged(WorldBorder par0, double par1) {
                    }

                    @Override
                    public void onDamageBufferChanged(WorldBorder par0, double par1) {
                    }
                }
            );
    }

    public void preparePlayer(EntityPlayerMP par0, WorldServer par1) {
        WorldServer var3 = par0.getServerForPlayer();
        if (par1 != null) {
            par1.getPlayerManager().removePlayer(par0);
        }

        var3.getPlayerManager().addPlayer(par0);
        var3.theChunkProviderServer.loadChunk((int)par0.posX >> 4, (int)par0.posZ >> 4);
    }

    public int getEntityViewDistance() {
        return PlayerManager.getFurthestViewableBlock(this.getViewDistance());
    }

    public NBTTagCompound readPlayerDataFromFile(EntityPlayerMP par0) {
        NBTTagCompound var2 = this.mcServer.worldServers[0].getWorldInfo().getPlayerNBTTagCompound();
        NBTTagCompound var3;
        if (par0.getName().equals(this.mcServer.getServerOwner()) && var2 != null) {
            par0.readFromNBT(var2);
            var3 = var2;
            logger.debug("loading single player");
        } else {
            var3 = this.playerNBTManagerObj.readPlayerData(par0);
        }

        return var3;
    }

    protected void writePlayerData(EntityPlayerMP par0) {
        this.playerNBTManagerObj.writePlayerData(par0);
        StatisticsFile var2 = this.playerStatFiles.get(par0.getUniqueID());
        if (var2 != null) {
            var2.saveStatFile();
        }
    }

    public void playerLoggedIn(EntityPlayerMP par0) {
        this.playerEntityList.add(par0);
        this.uuidToPlayerMap.put(par0.getUniqueID(), par0);
        this.sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.ADD_PLAYER, par0));
        WorldServer var2 = this.mcServer.worldServerForDimension(par0.dimension);
        var2.spawnEntityInWorld(par0);
        this.preparePlayer(par0, (WorldServer)null);

        for (int var3 = 0; var3 < this.playerEntityList.size(); var3++) {
            EntityPlayerMP var4 = this.playerEntityList.get(var3);
            par0.playerNetServerHandler
                .sendPacket(new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.ADD_PLAYER, var4));
        }
    }

    public void serverUpdateMountedMovingPlayer(EntityPlayerMP par0) {
        par0.getServerForPlayer().getPlayerManager().updateMountedMovingPlayer(par0);
    }

    public void playerLoggedOut(EntityPlayerMP par0) {
        par0.triggerAchievement(StatList.leaveGameStat);
        this.writePlayerData(par0);
        WorldServer var2 = par0.getServerForPlayer();
        if (par0.ridingEntity != null) {
            var2.removePlayerEntityDangerously(par0.ridingEntity);
            logger.debug("removing player mount");
        }

        var2.removeEntity(par0);
        var2.getPlayerManager().removePlayer(par0);
        this.playerEntityList.remove(par0);
        UUID var3 = par0.getUniqueID();
        EntityPlayerMP var4 = this.uuidToPlayerMap.get(var3);
        if (var4 == par0) {
            this.uuidToPlayerMap.remove(var3);
            this.playerStatFiles.remove(var3);
        }

        this.sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.REMOVE_PLAYER, par0));
    }

    public String allowUserToConnect(SocketAddress par0, GameProfile par1) {
        if (this.bannedPlayers.isBanned(par1)) {
            UserListBansEntry var5 = this.bannedPlayers.getEntry(par1);
            String var6 = "You are banned from this server!\nReason: " + var5.getBanReason();
            if (var5.getBanEndDate() != null) {
                var6 = var6 + "\nYour ban will be removed on " + dateFormat.format(var5.getBanEndDate());
            }

            return var6;
        } else {
            if (!this.canJoin(par1)) {
                return "You are not white-listed on this server!";
            }

            if (this.bannedIPs.isBanned(par0)) {
                IPBanEntry var3 = this.bannedIPs.getBanEntry(par0);
                String var4 = "Your IP address is banned from this server!\nReason: " + var3.getBanReason();
                if (var3.getBanEndDate() != null) {
                    var4 = var4 + "\nYour ban will be removed on " + dateFormat.format(var3.getBanEndDate());
                }

                return var4;
            } else {
                return this.playerEntityList.size() >= this.maxPlayers && !this.bypassesPlayerLimit(par1)
                    ? "The server is full!"
                    : null;
            }
        }
    }

    public EntityPlayerMP createPlayerForUser(GameProfile par0) {
        UUID var2 = EntityPlayer.getUUID(par0);
        ArrayList var3 = Lists.newArrayList();

        for (int var4 = 0; var4 < this.playerEntityList.size(); var4++) {
            EntityPlayerMP var5 = this.playerEntityList.get(var4);
            if (var5.getUniqueID().equals(var2)) {
                var3.add(var5);
            }
        }

        EntityPlayerMP var7 = this.uuidToPlayerMap.get(par0.getId());
        if (var7 != null && !var3.contains(var7)) {
            var3.add(var7);
        }

        for (EntityPlayerMP var6 : var3) {
            var6.playerNetServerHandler.kickPlayerFromServer("You logged in from another location");
        }

        ItemInWorldManager var9;
        if (this.mcServer.isDemo()) {
            var9 = new DemoWorldManager(this.mcServer.worldServerForDimension(0));
        } else {
            var9 = new ItemInWorldManager(this.mcServer.worldServerForDimension(0));
        }

        return new EntityPlayerMP(this.mcServer, this.mcServer.worldServerForDimension(0), par0, var9);
    }

    public EntityPlayerMP recreatePlayerEntity(EntityPlayerMP par0, int par1, boolean par2) {
        par0.getServerForPlayer().getEntityTracker().removePlayerFromTrackers(par0);
        par0.getServerForPlayer().getEntityTracker().untrackEntity(par0);
        par0.getServerForPlayer().getPlayerManager().removePlayer(par0);
        this.playerEntityList.remove(par0);
        this.mcServer.worldServerForDimension(par0.dimension).removePlayerEntityDangerously(par0);
        BlockPos var4 = par0.getBedLocation();
        boolean var5 = par0.isSpawnForced();
        par0.dimension = par1;
        ItemInWorldManager var6;
        if (this.mcServer.isDemo()) {
            var6 = new DemoWorldManager(this.mcServer.worldServerForDimension(par0.dimension));
        } else {
            var6 = new ItemInWorldManager(this.mcServer.worldServerForDimension(par0.dimension));
        }

        EntityPlayerMP var7 = new EntityPlayerMP(
            this.mcServer, this.mcServer.worldServerForDimension(par0.dimension), par0.getGameProfile(), var6
        );
        var7.playerNetServerHandler = par0.playerNetServerHandler;
        var7.clonePlayer(par0, par2);
        var7.setEntityId(par0.getEntityId());
        var7.setCommandStats(par0);
        WorldServer var8 = this.mcServer.worldServerForDimension(par0.dimension);
        this.setPlayerGameTypeBasedOnOther(var7, par0, var8);
        if (var4 != null) {
            BlockPos var9 = EntityPlayer.getBedSpawnLocation(
                this.mcServer.worldServerForDimension(par0.dimension), var4, var5
            );
            if (var9 != null) {
                var7.setLocationAndAngles(var9.getX() + 0.5F, var9.getY() + 0.1F, var9.getZ() + 0.5F, 0.0F, 0.0F);
                var7.setSpawnPoint(var4, var5);
            } else {
                var7.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(0, 0.0F));
            }
        }

        var8.theChunkProviderServer.loadChunk((int)var7.posX >> 4, (int)var7.posZ >> 4);

        while (!var8.getCollidingBoundingBoxes(var7, var7.getEntityBoundingBox()).isEmpty() && var7.posY < 256.0) {
            var7.setPosition(var7.posX, var7.posY + 1.0, var7.posZ);
        }

        var7.playerNetServerHandler
            .sendPacket(
                new S07PacketRespawn(
                    var7.dimension,
                    var7.worldObj.getDifficulty(),
                    var7.worldObj.getWorldInfo().getTerrainType(),
                    var7.theItemInWorldManager.getGameType()
                )
            );
        BlockPos var10 = var8.getSpawnPoint();
        var7.playerNetServerHandler
            .setPlayerLocation(var7.posX, var7.posY, var7.posZ, var7.rotationYaw, var7.rotationPitch);
        var7.playerNetServerHandler.sendPacket(new S05PacketSpawnPosition(var10));
        var7.playerNetServerHandler
            .sendPacket(new S1FPacketSetExperience(var7.experience, var7.experienceTotal, var7.experienceLevel));
        this.updateTimeAndWeatherForPlayer(var7, var8);
        var8.getPlayerManager().addPlayer(var7);
        var8.spawnEntityInWorld(var7);
        this.playerEntityList.add(var7);
        this.uuidToPlayerMap.put(var7.getUniqueID(), var7);
        var7.addSelfToInternalCraftingInventory();
        var7.setHealth(var7.getHealth());
        return var7;
    }

    public void transferPlayerToDimension(EntityPlayerMP par0, int par1) {
        int var3 = par0.dimension;
        WorldServer var4 = this.mcServer.worldServerForDimension(par0.dimension);
        par0.dimension = par1;
        WorldServer var5 = this.mcServer.worldServerForDimension(par0.dimension);
        par0.playerNetServerHandler
            .sendPacket(
                new S07PacketRespawn(
                    par0.dimension,
                    par0.worldObj.getDifficulty(),
                    par0.worldObj.getWorldInfo().getTerrainType(),
                    par0.theItemInWorldManager.getGameType()
                )
            );
        var4.removePlayerEntityDangerously(par0);
        par0.isDead = false;
        this.transferEntityToWorld(par0, var3, var4, var5);
        this.preparePlayer(par0, var4);
        par0.playerNetServerHandler
            .setPlayerLocation(par0.posX, par0.posY, par0.posZ, par0.rotationYaw, par0.rotationPitch);
        par0.theItemInWorldManager.setWorld(var5);
        this.updateTimeAndWeatherForPlayer(par0, var5);
        this.syncPlayerInventory(par0);

        for (PotionEffect var7 : par0.getActivePotionEffects()) {
            par0.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(par0.getEntityId(), var7));
        }
    }

    public void transferEntityToWorld(Entity par0, int par1, WorldServer par2, WorldServer par3) {
        double var5 = par0.posX;
        double var7 = par0.posZ;
        double var9 = 8.0;
        float var11 = par0.rotationYaw;
        par2.theProfiler.startSection("moving");
        if (par0.dimension == -1) {
            var5 = MathHelper.clamp_double(
                var5 / var9, par3.getWorldBorder().minX() + 16.0, par3.getWorldBorder().maxX() - 16.0
            );
            var7 = MathHelper.clamp_double(
                var7 / var9, par3.getWorldBorder().minZ() + 16.0, par3.getWorldBorder().maxZ() - 16.0
            );
            par0.setLocationAndAngles(var5, par0.posY, var7, par0.rotationYaw, par0.rotationPitch);
            if (par0.isEntityAlive()) {
                par2.updateEntityWithOptionalForce(par0, false);
            }
        } else if (par0.dimension == 0) {
            var5 = MathHelper.clamp_double(
                var5 * var9, par3.getWorldBorder().minX() + 16.0, par3.getWorldBorder().maxX() - 16.0
            );
            var7 = MathHelper.clamp_double(
                var7 * var9, par3.getWorldBorder().minZ() + 16.0, par3.getWorldBorder().maxZ() - 16.0
            );
            par0.setLocationAndAngles(var5, par0.posY, var7, par0.rotationYaw, par0.rotationPitch);
            if (par0.isEntityAlive()) {
                par2.updateEntityWithOptionalForce(par0, false);
            }
        } else {
            BlockPos var12;
            if (par1 == 1) {
                var12 = par3.getSpawnPoint();
            } else {
                var12 = par3.getSpawnCoordinate();
            }

            var5 = var12.getX();
            par0.posY = var12.getY();
            var7 = var12.getZ();
            par0.setLocationAndAngles(var5, par0.posY, var7, 90.0F, 0.0F);
            if (par0.isEntityAlive()) {
                par2.updateEntityWithOptionalForce(par0, false);
            }
        }

        par2.theProfiler.endSection();
        if (par1 != 1) {
            par2.theProfiler.startSection("placing");
            var5 = MathHelper.clamp_int((int)var5, -29999872, 29999872);
            var7 = MathHelper.clamp_int((int)var7, -29999872, 29999872);
            if (par0.isEntityAlive()) {
                par0.setLocationAndAngles(var5, par0.posY, var7, par0.rotationYaw, par0.rotationPitch);
                par3.getDefaultTeleporter().placeInPortal(par0, var11);
                par3.spawnEntityInWorld(par0);
                par3.updateEntityWithOptionalForce(par0, false);
            }

            par2.theProfiler.endSection();
        }

        par0.setWorld(par3);
    }

    public void onTick() {
        if (++this.playerPingIndex > 600) {
            this.sendPacketToAllPlayers(
                new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.UPDATE_LATENCY, this.playerEntityList)
            );
            this.playerPingIndex = 0;
        }
    }

    public void sendPacketToAllPlayers(Packet par0) {
        for (int var2 = 0; var2 < this.playerEntityList.size(); var2++) {
            this.playerEntityList.get(var2).playerNetServerHandler.sendPacket(par0);
        }
    }

    public void sendPacketToAllPlayersInDimension(Packet par0, int par1) {
        for (int var3 = 0; var3 < this.playerEntityList.size(); var3++) {
            EntityPlayerMP var4 = this.playerEntityList.get(var3);
            if (var4.dimension == par1) {
                var4.playerNetServerHandler.sendPacket(par0);
            }
        }
    }

    public void sendMessageToAllTeamMembers(EntityPlayer par0, IChatComponent par1) {
        Team var3 = par0.getTeam();
        if (var3 != null) {
            for (String var5 : var3.getMembershipCollection()) {
                EntityPlayerMP var6 = this.getPlayerByUsername(var5);
                if (var6 != null && var6 != par0) {
                    var6.addChatMessage(par1);
                }
            }
        }
    }

    public void sendMessageToTeamOrEvryPlayer(EntityPlayer par0, IChatComponent par1) {
        Team var3 = par0.getTeam();
        if (var3 == null) {
            this.sendChatMsg(par1);
        } else {
            for (int var4 = 0; var4 < this.playerEntityList.size(); var4++) {
                EntityPlayerMP var5 = this.playerEntityList.get(var4);
                if (var5.getTeam() != var3) {
                    var5.addChatMessage(par1);
                }
            }
        }
    }

    public String func_181058_b(boolean par0) {
        String var2 = "";
        ArrayList var3 = Lists.newArrayList(this.playerEntityList);

        for (int var4 = 0; var4 < var3.size(); var4++) {
            if (var4 > 0) {
                var2 = var2 + ", ";
            }

            var2 = var2 + ((EntityPlayerMP)var3.get(var4)).getName();
            if (par0) {
                var2 = var2 + " (" + ((EntityPlayerMP)var3.get(var4)).getUniqueID().toString() + ")";
            }
        }

        return var2;
    }

    public String[] getAllUsernames() {
        String[] var1 = new String[this.playerEntityList.size()];

        for (int var2 = 0; var2 < this.playerEntityList.size(); var2++) {
            var1[var2] = this.playerEntityList.get(var2).getName();
        }

        return var1;
    }

    public GameProfile[] getAllProfiles() {
        GameProfile[] var1 = new GameProfile[this.playerEntityList.size()];

        for (int var2 = 0; var2 < this.playerEntityList.size(); var2++) {
            var1[var2] = this.playerEntityList.get(var2).getGameProfile();
        }

        return var1;
    }

    public UserListBans getBannedPlayers() {
        return this.bannedPlayers;
    }

    public BanList getBannedIPs() {
        return this.bannedIPs;
    }

    public void addOp(GameProfile par0) {
        this.ops
            .addEntry(
                new UserListOpsEntry(par0, this.mcServer.getOpPermissionLevel(), this.ops.bypassesPlayerLimit(par0))
            );
    }

    public void removeOp(GameProfile par0) {
        this.ops.removeEntry(par0);
    }

    public boolean canJoin(GameProfile par0) {
        return !this.whiteListEnforced || this.ops.hasEntry(par0) || this.whiteListedPlayers.hasEntry(par0);
    }

    public boolean canSendCommands(GameProfile par0) {
        return this.ops.hasEntry(par0)
            || this.mcServer.isSinglePlayer()
                && this.mcServer.worldServers[0].getWorldInfo().areCommandsAllowed()
                && this.mcServer.getServerOwner().equalsIgnoreCase(par0.getName())
            || this.commandsAllowedForAll;
    }

    public EntityPlayerMP getPlayerByUsername(String par0) {
        for (EntityPlayerMP var3 : this.playerEntityList) {
            if (var3.getName().equalsIgnoreCase(par0)) {
                return var3;
            }
        }

        return null;
    }

    public void sendToAllNear(double par0, double par1, double par2, double par3, int par4, Packet par5) {
        this.sendToAllNearExcept((EntityPlayer)null, par0, par2, (double)par4, par3, par4, par5);
    }

    public void sendToAllNearExcept(
        EntityPlayer par0, double par1, double par2, double par3, double par4, int par5, Packet par6
    ) {
        for (int var12 = 0; var12 < this.playerEntityList.size(); var12++) {
            EntityPlayerMP var13 = this.playerEntityList.get(var12);
            if (var13 != par0 && var13.dimension == par5) {
                double var14 = par1 - var13.posX;
                double var16 = par3 - var13.posY;
                double var18 = par5 - var13.posZ;
                if (var14 * var14 + var16 * var16 + var18 * var18 < par4 * par4) {
                    var13.playerNetServerHandler.sendPacket(par6);
                }
            }
        }
    }

    public void saveAllPlayerData() {
        for (int var1 = 0; var1 < this.playerEntityList.size(); var1++) {
            this.writePlayerData(this.playerEntityList.get(var1));
        }
    }

    public void addWhitelistedPlayer(GameProfile par0) {
        this.whiteListedPlayers.addEntry(new UserListWhitelistEntry(par0));
    }

    public void removePlayerFromWhitelist(GameProfile par0) {
        this.whiteListedPlayers.removeEntry(par0);
    }

    public UserListWhitelist getWhitelistedPlayers() {
        return this.whiteListedPlayers;
    }

    public String[] getWhitelistedPlayerNames() {
        return this.whiteListedPlayers.getKeys();
    }

    public UserListOps getOppedPlayers() {
        return this.ops;
    }

    public String[] getOppedPlayerNames() {
        return this.ops.getKeys();
    }

    public void loadWhiteList() {
    }

    public void updateTimeAndWeatherForPlayer(EntityPlayerMP par0, WorldServer par1) {
        WorldBorder var3 = this.mcServer.worldServers[0].getWorldBorder();
        par0.playerNetServerHandler.sendPacket(new S44PacketWorldBorder(var3, S44PacketWorldBorder.Action.INITIALIZE));
        par0.playerNetServerHandler
            .sendPacket(
                new S03PacketTimeUpdate(
                    par1.getTotalWorldTime(), par1.getWorldTime(), par1.getGameRules().getBoolean("doDaylightCycle")
                )
            );
        if (par1.isRaining()) {
            par0.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(1, 0.0F));
            par0.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(7, par1.getRainStrength(1.0F)));
            par0.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(8, par1.getThunderStrength(1.0F)));
        }
    }

    public void syncPlayerInventory(EntityPlayerMP par0) {
        par0.sendContainerToPlayer(par0.inventoryContainer);
        par0.setPlayerHealthUpdated();
        par0.playerNetServerHandler.sendPacket(new S09PacketHeldItemChange(par0.inventory.currentItem));
    }

    public int getCurrentPlayerCount() {
        return this.playerEntityList.size();
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public String[] getAvailablePlayerDat() {
        return this.mcServer.worldServers[0].getSaveHandler().getPlayerNBTManager().getAvailablePlayerDat();
    }

    public void setWhiteListEnabled(boolean par0) {
        this.whiteListEnforced = par0;
    }

    public List<EntityPlayerMP> getPlayersMatchingAddress(String par0) {
        ArrayList var2 = Lists.newArrayList();

        for (EntityPlayerMP var4 : this.playerEntityList) {
            if (var4.getPlayerIP().equals(par0)) {
                var2.add(var4);
            }
        }

        return var2;
    }

    public int getViewDistance() {
        return this.viewDistance;
    }

    public MinecraftServer getServerInstance() {
        return this.mcServer;
    }

    public NBTTagCompound getHostPlayerData() {
        return null;
    }

    public void setGameType(WorldSettings.GameType par0) {
        this.gameType = par0;
    }

    private void setPlayerGameTypeBasedOnOther(EntityPlayerMP par0, EntityPlayerMP par1, World par2) {
        if (par1 != null) {
            par0.theItemInWorldManager.setGameType(par1.theItemInWorldManager.getGameType());
        } else if (this.gameType != null) {
            par0.theItemInWorldManager.setGameType(this.gameType);
        }

        par0.theItemInWorldManager.initializeGameType(par2.getWorldInfo().getGameType());
    }

    public void setCommandsAllowedForAll(boolean par0) {
        this.commandsAllowedForAll = par0;
    }

    public void removeAllPlayers() {
        for (int var1 = 0; var1 < this.playerEntityList.size(); var1++) {
            this.playerEntityList.get(var1).playerNetServerHandler.kickPlayerFromServer("Server closed");
        }
    }

    public void sendChatMsgImpl(IChatComponent par0, boolean par1) {
        this.mcServer.addChatMessage(par0);
        byte var3 = (byte)(par1 ? 1 : 0);
        this.sendPacketToAllPlayers(new S02PacketChat(par0, var3));
    }

    public void sendChatMsg(IChatComponent par0) {
        this.sendChatMsgImpl(par0, true);
    }

    public StatisticsFile getPlayerStatsFile(EntityPlayer par0) {
        UUID var2 = par0.getUniqueID();
        StatisticsFile var3 = var2 == null ? null : this.playerStatFiles.get(var2);
        if (var3 == null) {
            File var4 = new File(this.mcServer.worldServerForDimension(0).getSaveHandler().getWorldDirectory(), "stats");
            File var5 = new File(var4, var2.toString() + ".json");
            if (!var5.exists()) {
                File var6 = new File(var4, par0.getName() + ".json");
                if (var6.exists() && var6.isFile()) {
                    var6.renameTo(var5);
                }
            }

            var3 = new StatisticsFile(this.mcServer, var5);
            var3.readStatFile();
            this.playerStatFiles.put(var2, var3);
        }

        return var3;
    }

    public void setViewDistance(int par0) {
        this.viewDistance = par0;
        if (this.mcServer.worldServers != null) {
            for (WorldServer var5 : this.mcServer.worldServers) {
                if (var5 != null) {
                    var5.getPlayerManager().setPlayerViewRadius(par0);
                }
            }
        }
    }

    public List<EntityPlayerMP> getPlayerList() {
        return this.playerEntityList;
    }

    public EntityPlayerMP getPlayerByUUID(UUID par0) {
        return this.uuidToPlayerMap.get(par0);
    }

    public boolean bypassesPlayerLimit(GameProfile par0) {
        return false;
    }
}
