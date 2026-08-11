package net.minecraft.client.network;

import dev.tenacity.utils.misc.ResourcePackValidator;
import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.Client;
import dev.tenacity.module.impl.movement.Flight;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.GuardianSound;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiScreenDemo;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityPickupFX;
import net.minecraft.client.player.inventory.ContainerLocalMenu;
import net.minecraft.client.player.inventory.LocalBlockIntercommunication;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.NpcMerchant;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Items;
import net.minecraft.inventory.AnimalChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StringUtils;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.Explosion;
import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerPlayClient implements INetHandlerPlayClient {
    private static final Logger logger = LogManager.getLogger();
    private final NetworkManager netManager;
    private final GameProfile profile;
    private final GuiScreen guiScreenServer;
    private Minecraft gameController;
    private WorldClient clientWorldController;
    public boolean doneLoadingTerrain;
    private final Map<UUID, NetworkPlayerInfo> playerInfoMap = Maps.newHashMap();
    public int currentServerMaxPlayers = 20;
    private boolean field_147308_k = false;
    private final Random avRandomizer = new Random();

    public NetHandlerPlayClient(Minecraft par0, GuiScreen par1, NetworkManager par2, GameProfile par3) {
        this.gameController = par0;
        this.guiScreenServer = par1;
        this.netManager = par2;
        this.profile = par3;
    }

    public void cleanup() {
        this.clientWorldController = null;
    }

    @Override
    public void handleJoinGame(S01PacketJoinGame par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.playerController = new PlayerControllerMP(this.gameController, this);
        this.clientWorldController = new WorldClient(
            this,
            new WorldSettings(0L, par0.getGameType(), false, par0.isHardcoreMode(), par0.getWorldType()),
            par0.getDimension(),
            par0.getDifficulty(),
            this.gameController.mcProfiler
        );
        this.gameController.gameSettings.difficulty = par0.getDifficulty();
        this.gameController.loadWorld(this.clientWorldController);
        this.gameController.thePlayer.dimension = par0.getDimension();
        this.gameController.displayGuiScreen(new GuiDownloadTerrain(this));
        this.gameController.thePlayer.setEntityId(par0.getEntityId());
        this.currentServerMaxPlayers = par0.getMaxPlayers();
        this.gameController.thePlayer.setReducedDebug(par0.isReducedDebugInfo());
        this.gameController.playerController.setGameType(par0.getGameType());
        this.gameController.gameSettings.sendSettingsToServer();
        this.netManager
            .sendPacket(
                new C17PacketCustomPayload(
                    "MC|Brand",
                    new PacketBuffer(Unpooled.buffer()).writeString(ClientBrandRetriever.getClientModName())
                )
            );
    }

    @Override
    public void handleSpawnObject(S0EPacketSpawnObject par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        double var2 = par0.getX() / 32.0;
        double var4 = par0.getY() / 32.0;
        double var6 = par0.getZ() / 32.0;
        Entity var8 = null;
        if (par0.getType() == 10) {
            var8 = EntityMinecart.getMinecart(
                this.clientWorldController,
                var2,
                var4,
                var6,
                EntityMinecart.EnumMinecartType.byNetworkID(par0.func_149009_m())
            );
        } else if (par0.getType() == 90) {
            Entity var9 = this.clientWorldController.getEntityByID(par0.func_149009_m());
            if (var9 instanceof EntityPlayer) {
                var8 = new EntityFishHook(this.clientWorldController, var2, var4, var6, (EntityPlayer)var9);
            }

            par0.func_149002_g(0);
        } else if (par0.getType() == 60) {
            var8 = new EntityArrow(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 61) {
            var8 = new EntitySnowball(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 71) {
            var8 = new EntityItemFrame(
                this.clientWorldController,
                new BlockPos(
                    MathHelper.floor_double(var2), MathHelper.floor_double(var4), MathHelper.floor_double(var6)
                ),
                EnumFacing.getHorizontal(par0.func_149009_m())
            );
            par0.func_149002_g(0);
        } else if (par0.getType() == 77) {
            var8 = new EntityLeashKnot(
                this.clientWorldController,
                new BlockPos(
                    MathHelper.floor_double(var2), MathHelper.floor_double(var4), MathHelper.floor_double(var6)
                )
            );
            par0.func_149002_g(0);
        } else if (par0.getType() == 65) {
            var8 = new EntityEnderPearl(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 72) {
            var8 = new EntityEnderEye(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 76) {
            var8 = new EntityFireworkRocket(this.clientWorldController, var2, var4, var6, null);
        } else if (par0.getType() == 63) {
            var8 = new EntityLargeFireball(
                this.clientWorldController,
                var2,
                var4,
                var6,
                par0.getSpeedX() / 8000.0,
                par0.getSpeedY() / 8000.0,
                par0.getSpeedZ() / 8000.0
            );
            par0.func_149002_g(0);
        } else if (par0.getType() == 64) {
            var8 = new EntitySmallFireball(
                this.clientWorldController,
                var2,
                var4,
                var6,
                par0.getSpeedX() / 8000.0,
                par0.getSpeedY() / 8000.0,
                par0.getSpeedZ() / 8000.0
            );
            par0.func_149002_g(0);
        } else if (par0.getType() == 66) {
            var8 = new EntityWitherSkull(
                this.clientWorldController,
                var2,
                var4,
                var6,
                par0.getSpeedX() / 8000.0,
                par0.getSpeedY() / 8000.0,
                par0.getSpeedZ() / 8000.0
            );
            par0.func_149002_g(0);
        } else if (par0.getType() == 62) {
            var8 = new EntityEgg(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 73) {
            var8 = new EntityPotion(this.clientWorldController, var2, var4, var6, par0.func_149009_m());
            par0.func_149002_g(0);
        } else if (par0.getType() == 75) {
            var8 = new EntityExpBottle(this.clientWorldController, var2, var4, var6);
            par0.func_149002_g(0);
        } else if (par0.getType() == 1) {
            var8 = new EntityBoat(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 50) {
            var8 = new EntityTNTPrimed(this.clientWorldController, var2, var4, var6, null);
        } else if (par0.getType() == 78) {
            var8 = new EntityArmorStand(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 51) {
            var8 = new EntityEnderCrystal(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 2) {
            var8 = new EntityItem(this.clientWorldController, var2, var4, var6);
        } else if (par0.getType() == 70) {
            var8 = new EntityFallingBlock(
                this.clientWorldController, var2, var4, var6, Block.getStateById(par0.func_149009_m() & 65535)
            );
            par0.func_149002_g(0);
        }

        if (var8 != null) {
            var8.serverPosX = par0.getX();
            var8.serverPosY = par0.getY();
            var8.serverPosZ = par0.getZ();
            var8.rotationPitch = par0.getPitch() * 360 / 256.0F;
            var8.rotationYaw = par0.getYaw() * 360 / 256.0F;
            Entity[] var12 = var8.getParts();
            if (var12 != null) {
                int var10 = par0.getEntityID() - var8.getEntityId();

                for (int var11 = 0; var11 < var12.length; var11++) {
                    var12[var11].setEntityId(var12[var11].getEntityId() + var10);
                }
            }

            var8.setEntityId(par0.getEntityID());
            this.clientWorldController.addEntityToWorld(par0.getEntityID(), var8);
            if (par0.func_149009_m() > 0) {
                if (par0.getType() == 60) {
                    Entity var13 = this.clientWorldController.getEntityByID(par0.func_149009_m());
                    if (var13 instanceof EntityLivingBase && var8 instanceof EntityArrow) {
                        ((EntityArrow)var8).shootingEntity = var13;
                    }
                }

                var8.setVelocity(par0.getSpeedX() / 8000.0, par0.getSpeedY() / 8000.0, par0.getSpeedZ() / 8000.0);
            }
        }
    }

    @Override
    public void handleSpawnExperienceOrb(S11PacketSpawnExperienceOrb par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityXPOrb var2 = new EntityXPOrb(
            this.clientWorldController, par0.getX() / 32.0, par0.getY() / 32.0, par0.getZ() / 32.0, par0.getXPValue()
        );
        var2.serverPosX = par0.getX();
        var2.serverPosY = par0.getY();
        var2.serverPosZ = par0.getZ();
        var2.rotationYaw = 0.0F;
        var2.rotationPitch = 0.0F;
        var2.setEntityId(par0.getEntityID());
        this.clientWorldController.addEntityToWorld(par0.getEntityID(), var2);
    }

    @Override
    public void handleSpawnGlobalEntity(S2CPacketSpawnGlobalEntity par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        double var2 = par0.func_149051_d() / 32.0;
        double var4 = par0.func_149050_e() / 32.0;
        double var6 = par0.func_149049_f() / 32.0;
        EntityLightningBolt var8 = null;
        if (par0.func_149053_g() == 1) {
            var8 = new EntityLightningBolt(this.clientWorldController, var2, var4, var6);
        }

        if (var8 != null) {
            var8.serverPosX = par0.func_149051_d();
            var8.serverPosY = par0.func_149050_e();
            var8.serverPosZ = par0.func_149049_f();
            var8.rotationYaw = 0.0F;
            var8.rotationPitch = 0.0F;
            var8.setEntityId(par0.func_149052_c());
            this.clientWorldController.addWeatherEffect(var8);
        }
    }

    @Override
    public void handleSpawnPainting(S10PacketSpawnPainting par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPainting var2 = new EntityPainting(
            this.clientWorldController, par0.getPosition(), par0.getFacing(), par0.getTitle()
        );
        this.clientWorldController.addEntityToWorld(par0.getEntityID(), var2);
    }

    @Override
    public void handleEntityVelocity(S12PacketEntityVelocity par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityID());
        if (var2 != null) {
            var2.setVelocity(par0.getMotionX() / 8000.0, par0.getMotionY() / 8000.0, par0.getMotionZ() / 8000.0);
        }
    }

    @Override
    public void handleEntityMetadata(S1CPacketEntityMetadata par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        if (var2 != null && par0.func_149376_c() != null) {
            var2.getDataWatcher().updateWatchedObjectsFromList(par0.func_149376_c());
        }
    }

    @Override
    public void handleSpawnPlayer(S0CPacketSpawnPlayer par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.getPlayer() != null) {
            double var2 = par0.getX() / 32.0;
            double var4 = par0.getY() / 32.0;
            double var6 = par0.getZ() / 32.0;
            float var8 = par0.getYaw() * 360 / 256.0F;
            float var9 = par0.getPitch() * 360 / 256.0F;
            NetworkPlayerInfo var10 = this.getPlayerInfo(par0.getPlayer());
            if (var10 != null) {
                EntityOtherPlayerMP var11 = new EntityOtherPlayerMP(
                    this.gameController.theWorld, var10.getGameProfile()
                );
                var11.prevPosX = var11.lastTickPosX = var11.serverPosX = par0.getX();
                var11.prevPosY = var11.lastTickPosY = var11.serverPosY = par0.getY();
                var11.prevPosZ = var11.lastTickPosZ = var11.serverPosZ = par0.getZ();
                int var12 = par0.getCurrentItemID();
                if (var12 == 0) {
                    var11.inventory.mainInventory[var11.inventory.currentItem] = null;
                } else {
                    var11.inventory.mainInventory[var11.inventory.currentItem] = new ItemStack(
                        Item.getItemById(var12), 1, 0
                    );
                }

                var11.setPositionAndRotation(var2, var4, var6, var8, var9);
                this.clientWorldController.addEntityToWorld(par0.getEntityID(), var11);
                List var13 = par0.func_148944_c();
                if (var13 != null) {
                    var11.getDataWatcher().updateWatchedObjectsFromList(var13);
                }
            }
        }
    }

    @Override
    public void handleEntityTeleport(S18PacketEntityTeleport par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        if (var2 != null) {
            var2.serverPosX = par0.getX();
            var2.serverPosY = par0.getY();
            var2.serverPosZ = par0.getZ();
            double var3 = var2.serverPosX / 32.0;
            double var5 = var2.serverPosY / 32.0;
            double var7 = var2.serverPosZ / 32.0;
            float var9 = par0.getYaw() * 360 / 256.0F;
            float var10 = par0.getPitch() * 360 / 256.0F;
            if (Math.abs(var2.posX - var3) < 0.03125
                && Math.abs(var2.posY - var5) < 0.015625
                && Math.abs(var2.posZ - var7) < 0.03125) {
                var2.setPositionAndRotation2(var2.posX, var2.posY, var2.posZ, var9, var10, 3, true);
            } else {
                var2.setPositionAndRotation2(var3, var5, var7, var9, var10, 3, true);
            }

            var2.onGround = par0.getOnGround();
        }
    }

    @Override
    public void handleHeldItemChange(S09PacketHeldItemChange par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.getHeldItemHotbarIndex() >= 0 && par0.getHeldItemHotbarIndex() < InventoryPlayer.getHotbarSize()) {
            this.gameController.thePlayer.inventory.currentItem = par0.getHeldItemHotbarIndex();
        }
    }

    @Override
    public void handleEntityMovement(S14PacketEntity par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = par0.getEntity(this.clientWorldController);
        if (var2 != null) {
            var2.serverPosX = var2.serverPosX + par0.func_149062_c();
            var2.serverPosY = var2.serverPosY + par0.func_149061_d();
            var2.serverPosZ = var2.serverPosZ + par0.func_149064_e();
            double var3 = var2.serverPosX / 32.0;
            double var5 = var2.serverPosY / 32.0;
            double var7 = var2.serverPosZ / 32.0;
            float var9 = par0.func_149060_h() ? par0.func_149066_f() * 360 / 256.0F : var2.rotationYaw;
            float var10 = par0.func_149060_h() ? par0.func_149063_g() * 360 / 256.0F : var2.rotationPitch;
            var2.setPositionAndRotation2(var3, var5, var7, var9, var10, 3, false);
            var2.onGround = par0.getOnGround();
        }
    }

    @Override
    public void handleEntityHeadLook(S19PacketEntityHeadLook par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = par0.getEntity(this.clientWorldController);
        if (var2 != null) {
            float var3 = par0.getYaw() * 360 / 256.0F;
            var2.setRotationYawHead(var3);
        }
    }

    @Override
    public void handleDestroyEntities(S13PacketDestroyEntities par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);

        for (int var2 = 0; var2 < par0.getEntityIDs().length; var2++) {
            this.clientWorldController.removeEntityFromWorld(par0.getEntityIDs()[var2]);
        }
    }

    @Override
    public void handlePlayerPosLook(S08PacketPlayerPosLook par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        double var3 = par0.getX();
        double var5 = par0.getY();
        double var7 = par0.getZ();
        float var9 = par0.getYaw();
        float var10 = par0.getPitch();
        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.X)) {
            var3 += var2.posX;
        } else {
            var2.motionX = 0.0;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.Y)) {
            var5 += var2.posY;
        } else {
            var2.motionY = 0.0;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.Z)) {
            var7 += var2.posZ;
        } else {
            var2.motionZ = 0.0;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.X_ROT)) {
            var10 += var2.rotationPitch;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.Y_ROT)) {
            var9 += var2.rotationYaw;
        }

        var2.setPositionAndRotation(var3, var5, var7, var9, var10);
        this.netManager
            .sendPacket(
                new C03PacketPlayer.C06PacketPlayerPosLook(
                    var2.posX, var2.getEntityBoundingBox().minY, var2.posZ, var2.rotationYaw, var2.rotationPitch, false
                )
            );
        if (!this.doneLoadingTerrain) {
            this.gameController.thePlayer.prevPosX = this.gameController.thePlayer.posX;
            this.gameController.thePlayer.prevPosY = this.gameController.thePlayer.posY;
            this.gameController.thePlayer.prevPosZ = this.gameController.thePlayer.posZ;
            this.doneLoadingTerrain = true;
            this.gameController.displayGuiScreen(null);
        }
    }

    @Override
    public void handlePlayerPosLookHypixel(S08PacketPlayerPosLook par0) {
        EntityPlayerSP var2 = this.gameController.thePlayer;
        double var3 = par0.getX();
        double var5 = par0.getY();
        double var7 = par0.getZ();
        float var9 = par0.getYaw();
        float var10 = par0.getPitch();
        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.X)) {
            var3 += var2.posX;
        } else {
            var2.motionX = 0.0;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.Y)) {
            var5 += var2.posY;
        } else {
            var2.motionY = 0.0;
        }

        if (par0.func_179834_f().contains(S08PacketPlayerPosLook.EnumFlags.Z)) {
            var7 += var2.posZ;
        } else {
            var2.motionZ = 0.0;
        }

        var2.setPosition(var3, var5, var7);
        this.netManager
            .sendPacket(
                new C03PacketPlayer.C04PacketPlayerPosition(
                    var2.posX, var2.getEntityBoundingBox().minY, var2.posZ, false
                )
            );
        if (!this.doneLoadingTerrain) {
            this.gameController.thePlayer.prevPosX = this.gameController.thePlayer.posX;
            this.gameController.thePlayer.prevPosY = this.gameController.thePlayer.posY;
            this.gameController.thePlayer.prevPosZ = this.gameController.thePlayer.posZ;
            this.doneLoadingTerrain = true;
        }

        this.gameController.displayGuiScreen(null);
    }

    @Override
    public void handleMultiBlockChange(S22PacketMultiBlockChange par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);

        for (S22PacketMultiBlockChange.BlockUpdateData var5 : par0.getChangedBlocks()) {
            this.clientWorldController.invalidateRegionAndSetBlock(var5.getPos(), var5.getBlockState());
        }
    }

    @Override
    public void handleChunkData(S21PacketChunkData par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.func_149274_i()) {
            if (par0.getExtractedSize() == 0) {
                this.clientWorldController.doPreChunk(par0.getChunkX(), par0.getChunkZ(), false);
                return;
            }

            this.clientWorldController.doPreChunk(par0.getChunkX(), par0.getChunkZ(), true);
        }

        this.clientWorldController
            .invalidateBlockReceiveRegion(
                par0.getChunkX() << 4,
                0,
                par0.getChunkZ() << 4,
                (par0.getChunkX() << 4) + 15,
                256,
                (par0.getChunkZ() << 4) + 15
            );
        Chunk var2 = this.clientWorldController.getChunkFromChunkCoords(par0.getChunkX(), par0.getChunkZ());
        var2.fillChunk(par0.getExtractedDataBytes(), par0.getExtractedSize(), par0.func_149274_i());
        this.clientWorldController
            .markBlockRangeForRenderUpdate(
                par0.getChunkX() << 4,
                0,
                par0.getChunkZ() << 4,
                (par0.getChunkX() << 4) + 15,
                256,
                (par0.getChunkZ() << 4) + 15
            );
        if (!par0.func_149274_i() || !(this.clientWorldController.provider instanceof WorldProviderSurface)) {
            var2.resetRelightChecks();
        }
    }

    @Override
    public void handleBlockChange(S23PacketBlockChange par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.clientWorldController.invalidateRegionAndSetBlock(par0.getBlockPosition(), par0.getBlockState());
    }

    @Override
    public void handleDisconnect(S40PacketDisconnect par0) {
        this.netManager.closeChannel(par0.getReason());
    }

    @Override
    public void onDisconnect(IChatComponent par0) {
        this.gameController.loadWorld(null);
        if (this.guiScreenServer != null) {
            this.gameController.displayGuiScreen(new GuiDisconnected(this.guiScreenServer, "disconnect.lost", par0));
        } else {
            this.gameController
                .displayGuiScreen(new GuiDisconnected(new GuiMultiplayer(new GuiMainMenu()), "disconnect.lost", par0));
        }
    }

    public void addToSendQueue(Packet par0) {
        this.netManager.sendPacket(par0);
    }

    @Override
    public void handleCollectItem(S0DPacketCollectItem par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getCollectedItemEntityID());
        EntityLivingBase var3 = (EntityLivingBase)this.clientWorldController.getEntityByID(par0.getEntityID());
        if (var3 == null) {
            var3 = this.gameController.thePlayer;
        }

        if (var2 != null) {
            if (var2 instanceof EntityXPOrb) {
                this.clientWorldController
                    .playSoundAtEntity(
                        var2,
                        "random.orb",
                        0.2F,
                        ((this.avRandomizer.nextFloat() - this.avRandomizer.nextFloat()) * 0.7F + 1.0F) * 2.0F
                    );
            } else {
                this.clientWorldController
                    .playSoundAtEntity(
                        var2,
                        "random.pop",
                        0.2F,
                        ((this.avRandomizer.nextFloat() - this.avRandomizer.nextFloat()) * 0.7F + 1.0F) * 2.0F
                    );
            }

            this.gameController
                .effectRenderer
                .addEffect(new EntityPickupFX(this.clientWorldController, var2, var3, 0.5F));
            this.clientWorldController.removeEntityFromWorld(par0.getCollectedItemEntityID());
        }
    }

    @Override
    public void handleChat(S02PacketChat par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        ChatReceivedEvent var2 = new ChatReceivedEvent(par0.getType(), par0.getChatComponent());
        Client.INSTANCE.getEventProtocol().handleEvent(var2);
        if (!var2.isCancelled() && var2.message != null) {
            if (par0.getType() == 2) {
                this.gameController.ingameGUI.setRecordPlaying(var2.message, false);
            } else {
                this.gameController.ingameGUI.getChatGUI().printChatMessage(var2.message);
            }
        }
    }

    @Override
    public void handleAnimation(S0BPacketAnimation par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityID());
        if (var2 != null) {
            if (par0.getAnimationType() == 0) {
                EntityLivingBase var3 = (EntityLivingBase)var2;
                var3.swingItem();
            } else if (par0.getAnimationType() == 1) {
                var2.performHurtAnimation();
            } else if (par0.getAnimationType() == 2) {
                EntityPlayer var4 = (EntityPlayer)var2;
                var4.wakeUpPlayer(false, false, false);
            } else if (par0.getAnimationType() == 4) {
                this.gameController.effectRenderer.emitParticleAtEntity(var2, EnumParticleTypes.CRIT);
            } else if (par0.getAnimationType() == 5) {
                this.gameController.effectRenderer.emitParticleAtEntity(var2, EnumParticleTypes.CRIT_MAGIC);
            }
        }
    }

    @Override
    public void handleUseBed(S0APacketUseBed par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        par0.getPlayer(this.clientWorldController).trySleep(par0.getBedPosition());
    }

    @Override
    public void handleSpawnMob(S0FPacketSpawnMob par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        double var2 = par0.getX() / 32.0;
        double var4 = par0.getY() / 32.0;
        double var6 = par0.getZ() / 32.0;
        float var8 = par0.getYaw() * 360 / 256.0F;
        float var9 = par0.getPitch() * 360 / 256.0F;
        EntityLivingBase var10 = (EntityLivingBase)EntityList.createEntityByID(
            par0.getEntityType(), this.gameController.theWorld
        );
        var10.serverPosX = par0.getX();
        var10.serverPosY = par0.getY();
        var10.serverPosZ = par0.getZ();
        var10.renderYawOffset = var10.rotationYawHead = par0.getHeadPitch() * 360 / 256.0F;
        Entity[] var11 = var10.getParts();
        if (var11 != null) {
            int var12 = par0.getEntityID() - var10.getEntityId();

            for (int var13 = 0; var13 < var11.length; var13++) {
                var11[var13].setEntityId(var11[var13].getEntityId() + var12);
            }
        }

        var10.setEntityId(par0.getEntityID());
        var10.setPositionAndRotation(var2, var4, var6, var8, var9);
        var10.motionX = par0.getVelocityX() / 8000.0F;
        var10.motionY = par0.getVelocityY() / 8000.0F;
        var10.motionZ = par0.getVelocityZ() / 8000.0F;
        this.clientWorldController.addEntityToWorld(par0.getEntityID(), var10);
        List var14 = par0.func_149027_c();
        if (var14 != null) {
            var10.getDataWatcher().updateWatchedObjectsFromList(var14);
        }
    }

    @Override
    public void handleTimeUpdate(S03PacketTimeUpdate par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.theWorld.setTotalWorldTime(par0.getTotalWorldTime());
        this.gameController.theWorld.setWorldTime(par0.getWorldTime());
    }

    @Override
    public void handleSpawnPosition(S05PacketSpawnPosition par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.thePlayer.setSpawnPoint(par0.getSpawnPos(), true);
        this.gameController.theWorld.getWorldInfo().setSpawn(par0.getSpawnPos());
    }

    @Override
    public void handleEntityAttach(S1BPacketEntityAttach par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        Entity var3 = this.clientWorldController.getEntityByID(par0.getVehicleEntityId());
        if (par0.getLeash() == 0) {
            boolean var4 = false;
            if (par0.getEntityId() == this.gameController.thePlayer.getEntityId()) {
                var2 = this.gameController.thePlayer;
                if (var3 instanceof EntityBoat) {
                    ((EntityBoat)var3).setIsBoatEmpty(false);
                }

                var4 = var2.ridingEntity == null && var3 != null;
            } else if (var3 instanceof EntityBoat) {
                ((EntityBoat)var3).setIsBoatEmpty(true);
            }

            if (var2 == null) {
                return;
            }

            var2.mountEntity(var3);
            if (var4) {
                GameSettings var5 = this.gameController.gameSettings;
                this.gameController
                    .ingameGUI
                    .setRecordPlaying(
                        I18n.format("mount.onboard", GameSettings.getKeyDisplayString(var5.keyBindSneak.getKeyCode())),
                        false
                    );
            }
        } else if (par0.getLeash() == 1 && var2 instanceof EntityLiving) {
            if (var3 != null) {
                ((EntityLiving)var2).setLeashedToEntity(var3, false);
            } else {
                ((EntityLiving)var2).clearLeashed(false, false);
            }
        }
    }

    @Override
    public void handleEntityStatus(S19PacketEntityStatus par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = par0.getEntity(this.clientWorldController);
        if (var2 != null) {
            if (par0.getOpCode() == 21) {
                this.gameController.getSoundHandler().playSound(new GuardianSound((EntityGuardian)var2));
            } else {
                var2.handleStatusUpdate(par0.getOpCode());
            }
        }
    }

    @Override
    public void handleUpdateHealth(S06PacketUpdateHealth par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.thePlayer.setPlayerSPHealth(par0.getHealth());
        this.gameController.thePlayer.getFoodStats().setFoodLevel(par0.getFoodLevel());
        this.gameController.thePlayer.getFoodStats().setFoodSaturationLevel(par0.getSaturationLevel());
    }

    @Override
    public void handleSetExperience(S1FPacketSetExperience par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.thePlayer.setXPStats(par0.func_149397_c(), par0.getTotalExperience(), par0.getLevel());
    }

    @Override
    public void handleRespawn(S07PacketRespawn par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.getDimensionID() != this.gameController.thePlayer.dimension) {
            this.doneLoadingTerrain = false;
            Scoreboard var2 = this.clientWorldController.getScoreboard();
            this.clientWorldController = new WorldClient(
                this,
                new WorldSettings(
                    0L,
                    par0.getGameType(),
                    false,
                    this.gameController.theWorld.getWorldInfo().isHardcoreModeEnabled(),
                    par0.getWorldType()
                ),
                par0.getDimensionID(),
                par0.getDifficulty(),
                this.gameController.mcProfiler
            );
            this.clientWorldController.setWorldScoreboard(var2);
            this.gameController.loadWorld(this.clientWorldController);
            this.gameController.thePlayer.dimension = par0.getDimensionID();
            this.gameController.displayGuiScreen(new GuiDownloadTerrain(this));
        }

        this.gameController.setDimensionAndSpawnPlayer(par0.getDimensionID());
        this.gameController.playerController.setGameType(par0.getGameType());
    }

    @Override
    public void handleExplosion(S27PacketExplosion par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Explosion var2 = new Explosion(
            this.gameController.theWorld,
            null,
            par0.getX(),
            par0.getY(),
            par0.getZ(),
            par0.getStrength(),
            par0.getAffectedBlockPositions()
        );
        var2.doExplosionB(true);
        this.gameController.thePlayer.motionX = this.gameController.thePlayer.motionX + par0.getMotionX();
        this.gameController.thePlayer.motionY = this.gameController.thePlayer.motionY + par0.getMotionY();
        this.gameController.thePlayer.motionZ = this.gameController.thePlayer.motionZ + par0.getMotionZ();
    }

    @Override
    public void handleOpenWindow(S2DPacketOpenWindow par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        if ("minecraft:container".equals(par0.getGuiId())) {
            var2.displayGUIChest(new InventoryBasic(par0.getWindowTitle(), par0.getSlotCount()));
            var2.openContainer.windowId = par0.getWindowId();
        } else if ("minecraft:villager".equals(par0.getGuiId())) {
            var2.displayVillagerTradeGui(new NpcMerchant(var2, par0.getWindowTitle()));
            var2.openContainer.windowId = par0.getWindowId();
        } else if ("EntityHorse".equals(par0.getGuiId())) {
            Entity var3 = this.clientWorldController.getEntityByID(par0.getEntityId());
            if (var3 instanceof EntityHorse) {
                var2.displayGUIHorse((EntityHorse)var3, new AnimalChest(par0.getWindowTitle(), par0.getSlotCount()));
                var2.openContainer.windowId = par0.getWindowId();
            }
        } else if (!par0.hasSlots()) {
            var2.displayGui(new LocalBlockIntercommunication(par0.getGuiId(), par0.getWindowTitle()));
            var2.openContainer.windowId = par0.getWindowId();
        } else {
            ContainerLocalMenu var4 = new ContainerLocalMenu(
                par0.getGuiId(), par0.getWindowTitle(), par0.getSlotCount()
            );
            var2.displayGUIChest(var4);
            var2.openContainer.windowId = par0.getWindowId();
        }
    }

    @Override
    public void handleSetSlot(S2FPacketSetSlot par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        if (par0.func_149175_c() == -1) {
            var2.inventory.setItemStack(par0.func_149174_e());
        } else {
            boolean var3 = false;
            if (this.gameController.currentScreen instanceof GuiContainerCreative) {
                GuiContainerCreative var4 = (GuiContainerCreative)this.gameController.currentScreen;
                var3 = var4.getSelectedTabIndex() != CreativeTabs.tabInventory.getTabIndex();
            }

            if (par0.func_149175_c() == 0 && par0.func_149173_d() >= 36 && par0.func_149173_d() < 45) {
                ItemStack var5 = var2.inventoryContainer.getSlot(par0.func_149173_d()).getStack();
                if (par0.func_149174_e() != null && (var5 == null || var5.stackSize < par0.func_149174_e().stackSize)) {
                    par0.func_149174_e().animationsToGo = 5;
                }

                var2.inventoryContainer.putStackInSlot(par0.func_149173_d(), par0.func_149174_e());
            } else if (par0.func_149175_c() == var2.openContainer.windowId && (par0.func_149175_c() != 0 || !var3)) {
                var2.openContainer.putStackInSlot(par0.func_149173_d(), par0.func_149174_e());
            }
        }
    }

    @Override
    public void handleConfirmTransaction(S32PacketConfirmTransaction par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Container var2 = null;
        EntityPlayerSP var3 = this.gameController.thePlayer;
        if (par0.getWindowId() == 0) {
            var2 = var3.inventoryContainer;
        } else if (par0.getWindowId() == var3.openContainer.windowId) {
            var2 = var3.openContainer;
        }

        if (var2 != null && !par0.func_148888_e()) {
            this.addToSendQueue(new C0FPacketConfirmTransaction(par0.getWindowId(), par0.getActionNumber(), true));
        }
    }

    @Override
    public void handleWindowItems(S30PacketWindowItems par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        if (par0.func_148911_c() == 0) {
            var2.inventoryContainer.putStacksInSlots(par0.getItemStacks());
        } else if (par0.func_148911_c() == var2.openContainer.windowId) {
            var2.openContainer.putStacksInSlots(par0.getItemStacks());
        }
    }

    @Override
    public void handleSignEditorOpen(S36PacketSignEditorOpen par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        TileEntity var2 = this.clientWorldController.getTileEntity(par0.getSignPosition());
        if (!(var2 instanceof TileEntitySign)) {
            var2 = new TileEntitySign();
            var2.setWorldObj(this.clientWorldController);
            var2.setPos(par0.getSignPosition());
        }

        this.gameController.thePlayer.openEditSign((TileEntitySign)var2);
    }

    @Override
    public void handleUpdateSign(S33PacketUpdateSign par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        boolean var2 = false;
        if (this.gameController.theWorld.isBlockLoaded(par0.getPos())) {
            TileEntity var3 = this.gameController.theWorld.getTileEntity(par0.getPos());
            if (var3 instanceof TileEntitySign) {
                TileEntitySign var4 = (TileEntitySign)var3;
                if (var4.getIsEditable()) {
                    System.arraycopy(par0.getLines(), 0, var4.signText, 0, 4);
                    var4.markDirty();
                }

                var2 = true;
            }
        }

        if (!var2 && this.gameController.thePlayer != null) {
            this.gameController
                .thePlayer
                .addChatMessage(
                    new ChatComponentText(
                        "Unable to locate sign at "
                            + par0.getPos().getX()
                            + ", "
                            + par0.getPos().getY()
                            + ", "
                            + par0.getPos().getZ()
                    )
                );
        }
    }

    @Override
    public void handleUpdateTileEntity(S35PacketUpdateTileEntity par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (this.gameController.theWorld.isBlockLoaded(par0.getPos())) {
            TileEntity var2 = this.gameController.theWorld.getTileEntity(par0.getPos());
            int var3 = par0.getTileEntityType();
            if (var3 == 1 && var2 instanceof TileEntityMobSpawner
                || var3 == 2 && var2 instanceof TileEntityCommandBlock
                || var3 == 3 && var2 instanceof TileEntityBeacon
                || var3 == 4 && var2 instanceof TileEntitySkull
                || var3 == 5 && var2 instanceof TileEntityFlowerPot
                || var3 == 6 && var2 instanceof TileEntityBanner) {
                var2.readFromNBT(par0.getNbtCompound());
            }
        }
    }

    @Override
    public void handleWindowProperty(S31PacketWindowProperty par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        if (var2.openContainer != null && var2.openContainer.windowId == par0.getWindowId()) {
            var2.openContainer.updateProgressBar(par0.getVarIndex(), par0.getVarValue());
        }
    }

    @Override
    public void handleEntityEquipment(S04PacketEntityEquipment par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityID());
        if (var2 != null) {
            var2.setCurrentItemOrArmor(par0.getEquipmentSlot(), par0.getItemStack());
        }
    }

    @Override
    public void handleCloseWindow(S2EPacketCloseWindow par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.thePlayer.closeScreenAndDropStack();
    }

    @Override
    public void handleBlockAction(S24PacketBlockAction par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController
            .theWorld
            .addBlockEvent(par0.getBlockPosition(), par0.getBlockType(), par0.getData1(), par0.getData2());
    }

    @Override
    public void handleBlockBreakAnim(S25PacketBlockBreakAnim par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController
            .theWorld
            .sendBlockBreakProgress(par0.getBreakerId(), par0.getPosition(), par0.getProgress());
    }

    @Override
    public void handleMapChunkBulk(S26PacketMapChunkBulk par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);

        for (int var2 = 0; var2 < par0.getChunkCount(); var2++) {
            int var3 = par0.getChunkX(var2);
            int var4 = par0.getChunkZ(var2);
            this.clientWorldController.doPreChunk(var3, var4, true);
            this.clientWorldController
                .invalidateBlockReceiveRegion(var3 << 4, 0, var4 << 4, (var3 << 4) + 15, 256, (var4 << 4) + 15);
            Chunk var5 = this.clientWorldController.getChunkFromChunkCoords(var3, var4);
            var5.fillChunk(par0.getChunkBytes(var2), par0.getChunkSize(var2), true);
            this.clientWorldController
                .markBlockRangeForRenderUpdate(var3 << 4, 0, var4 << 4, (var3 << 4) + 15, 256, (var4 << 4) + 15);
            if (!(this.clientWorldController.provider instanceof WorldProviderSurface)) {
                var5.resetRelightChecks();
            }
        }
    }

    @Override
    public void handleChangeGameState(S2BPacketChangeGameState par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        int var3 = par0.getGameState();
        float var4 = par0.func_149137_d();
        int var5 = MathHelper.floor_float(var4 + 0.5F);
        if (var3 >= 0
            && var3 < S2BPacketChangeGameState.MESSAGE_NAMES.length
            && S2BPacketChangeGameState.MESSAGE_NAMES[var3] != null) {
            var2.addChatComponentMessage(new ChatComponentTranslation(S2BPacketChangeGameState.MESSAGE_NAMES[var3]));
        }

        if (var3 == 1) {
            this.clientWorldController.getWorldInfo().setRaining(true);
            this.clientWorldController.setRainStrength(0.0F);
        } else if (var3 == 2) {
            this.clientWorldController.getWorldInfo().setRaining(false);
            this.clientWorldController.setRainStrength(1.0F);
        } else if (var3 == 3) {
            this.gameController.playerController.setGameType(WorldSettings.GameType.getByID(var5));
        } else if (var3 == 4) {
            this.gameController.displayGuiScreen(new GuiWinGame());
        } else if (var3 == 5) {
            GameSettings var6 = this.gameController.gameSettings;
            if (var4 == 0.0F) {
                this.gameController.displayGuiScreen(new GuiScreenDemo());
            } else if (var4 == 101.0F) {
                this.gameController
                    .ingameGUI
                    .getChatGUI()
                    .printChatMessage(
                        new ChatComponentTranslation(
                            "demo.help.movement",
                            GameSettings.getKeyDisplayString(var6.keyBindForward.getKeyCode()),
                            GameSettings.getKeyDisplayString(var6.keyBindLeft.getKeyCode()),
                            GameSettings.getKeyDisplayString(var6.keyBindBack.getKeyCode()),
                            GameSettings.getKeyDisplayString(var6.keyBindRight.getKeyCode())
                        )
                    );
            } else if (var4 == 102.0F) {
                this.gameController
                    .ingameGUI
                    .getChatGUI()
                    .printChatMessage(
                        new ChatComponentTranslation(
                            "demo.help.jump", GameSettings.getKeyDisplayString(var6.keyBindJump.getKeyCode())
                        )
                    );
            } else if (var4 == 103.0F) {
                this.gameController
                    .ingameGUI
                    .getChatGUI()
                    .printChatMessage(
                        new ChatComponentTranslation(
                            "demo.help.inventory", GameSettings.getKeyDisplayString(var6.keyBindInventory.getKeyCode())
                        )
                    );
            }
        } else if (var3 == 6) {
            this.clientWorldController
                .playSound(
                    var2.posX, var2.posY + var2.getEyeHeight(), var2.posZ, "random.successful_hit", 0.18F, 0.45F, false
                );
        } else if (var3 == 7) {
            this.clientWorldController.setRainStrength(var4);
        } else if (var3 == 8) {
            this.clientWorldController.setThunderStrength(var4);
        } else if (var3 == 10) {
            this.clientWorldController
                .spawnParticle(EnumParticleTypes.MOB_APPEARANCE, var2.posX, var2.posY, var2.posZ, 0.0, 0.0, 0.0);
            this.clientWorldController
                .playSound(var2.posX, var2.posY, var2.posZ, "mob.guardian.curse", 1.0F, 1.0F, false);
        }
    }

    @Override
    public void handleMaps(S34PacketMaps par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        MapData var2 = ItemMap.loadMapData(par0.getMapId(), this.gameController.theWorld);
        par0.setMapdataTo(var2);
        this.gameController.entityRenderer.getMapItemRenderer().updateMapTexture(var2);
    }

    @Override
    public void handleEffect(S28PacketEffect par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.isSoundServerwide()) {
            this.gameController
                .theWorld
                .playBroadcastSound(par0.getSoundType(), par0.getSoundPos(), par0.getSoundData());
        } else {
            this.gameController.theWorld.playAuxSFX(par0.getSoundType(), par0.getSoundPos(), par0.getSoundData());
        }
    }

    @Override
    public void handleStatistics(S37PacketStatistics par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        boolean var2 = false;

        for (Entry var4 : par0.func_148974_c().entrySet()) {
            StatBase var5 = (StatBase)var4.getKey();
            int var6 = (Integer)var4.getValue();
            if (var5.isAchievement() && var6 > 0) {
                if (this.field_147308_k && this.gameController.thePlayer.getStatFileWriter().readStat(var5) == 0) {
                    Achievement var7 = (Achievement)var5;
                    this.gameController.guiAchievement.displayAchievement(var7);
                    if (var5 == AchievementList.openInventory) {
                        this.gameController.gameSettings.showInventoryAchievementHint = false;
                        this.gameController.gameSettings.saveOptions();
                    }
                }

                var2 = true;
            }

            this.gameController
                .thePlayer
                .getStatFileWriter()
                .unlockAchievement(this.gameController.thePlayer, var5, var6);
        }

        if (!this.field_147308_k && !var2 && this.gameController.gameSettings.showInventoryAchievementHint) {
            this.gameController.guiAchievement.displayUnformattedAchievement(AchievementList.openInventory);
        }

        this.field_147308_k = true;
        if (this.gameController.currentScreen instanceof IProgressMeter) {
            ((IProgressMeter)this.gameController.currentScreen).doneLoading();
        }
    }

    @Override
    public void handleEntityEffect(S1DPacketEntityEffect par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        if (var2 instanceof EntityLivingBase) {
            PotionEffect var3 = new PotionEffect(
                par0.getEffectId(), par0.getDuration(), par0.getAmplifier(), false, par0.func_179707_f()
            );
            var3.setPotionDurationMax(par0.func_149429_c());
            ((EntityLivingBase)var2).addPotionEffect(var3);
        }
    }

    @Override
    public void handleCombatEvent(S42PacketCombatEvent par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.field_179775_c);
        if (!(var2 instanceof EntityLivingBase)) {
            Object var10000 = null;
        }
    }

    @Override
    public void handleServerDifficulty(S41PacketServerDifficulty par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        this.gameController.theWorld.getWorldInfo().setDifficulty(par0.getDifficulty());
        this.gameController.theWorld.getWorldInfo().setDifficultyLocked(par0.isDifficultyLocked());
    }

    @Override
    public void handleCamera(S43PacketCamera par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = par0.getEntity(this.clientWorldController);
        if (var2 != null) {
            this.gameController.setRenderViewEntity(var2);
        }
    }

    @Override
    public void handleWorldBorder(S44PacketWorldBorder par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        par0.func_179788_a(this.clientWorldController.getWorldBorder());
    }

    @Override
    public void handleTitle(S45PacketTitle par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        S45PacketTitle.Type var2 = par0.getType();
        String var3 = null;
        String var4 = null;
        String var5 = par0.getMessage() != null ? par0.getMessage().getFormattedText() : "";
        switch (var2) {
            case TITLE:
                var3 = var5;
                break;
            case SUBTITLE:
                var4 = var5;
                break;
            case RESET:
                this.gameController.ingameGUI.displayTitle("", "", -1, -1, -1);
                this.gameController.ingameGUI.setDefaultTitlesTimes();
                return;
        }

        this.gameController
            .ingameGUI
            .displayTitle(var3, var4, par0.getFadeInTime(), par0.getDisplayTime(), par0.getFadeOutTime());
    }

    @Override
    public void handleSetCompressionLevel(S46PacketSetCompressionLevel par0) {
        if (!this.netManager.isLocalChannel()) {
            this.netManager.setCompressionTreshold(par0.getThreshold());
        }
    }

    @Override
    public void handlePlayerListHeaderFooter(S47PacketPlayerListHeaderFooter par0) {
        this.gameController
            .ingameGUI
            .getTabList()
            .setHeader(par0.getHeader().getFormattedText().length() == 0 ? null : par0.getHeader());
        this.gameController
            .ingameGUI
            .getTabList()
            .setFooter(par0.getFooter().getFormattedText().length() == 0 ? null : par0.getFooter());
    }

    @Override
    public void handleRemoveEntityEffect(S1EPacketRemoveEntityEffect par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        if (var2 instanceof EntityLivingBase) {
            ((EntityLivingBase)var2).removePotionEffectClient(par0.getEffectId());
        }
    }

    @Override
    public void handlePlayerListItem(S38PacketPlayerListItem par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);

        for (S38PacketPlayerListItem.AddPlayerData var3 : par0.getEntries()) {
            if (par0.getAction() == S38PacketPlayerListItem.Action.REMOVE_PLAYER) {
                this.playerInfoMap.remove(var3.getProfile().getId());
            } else {
                NetworkPlayerInfo var4 = this.playerInfoMap.get(var3.getProfile().getId());
                if (par0.getAction() == S38PacketPlayerListItem.Action.ADD_PLAYER) {
                    var4 = new NetworkPlayerInfo(var3);
                    this.playerInfoMap.put(var4.getGameProfile().getId(), var4);
                }

                if (var4 != null) {
                    switch (par0.getAction()) {
                        case ADD_PLAYER:
                            var4.setGameType(var3.getGameMode());
                            var4.setResponseTime(var3.getPing());
                            break;
                        case UPDATE_GAME_MODE:
                            var4.setGameType(var3.getGameMode());
                            break;
                        case UPDATE_LATENCY:
                            var4.setResponseTime(var3.getPing());
                            break;
                        case UPDATE_DISPLAY_NAME:
                            var4.setDisplayName(var3.getDisplayName());
                    }
                }
            }
        }
    }

    @Override
    public void handleKeepAlive(S00PacketKeepAlive par0) {
        this.addToSendQueue(new C00PacketKeepAlive(par0.func_149134_c()));
    }

    @Override
    public void handlePlayerAbilities(S39PacketPlayerAbilities par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        EntityPlayerSP var2 = this.gameController.thePlayer;
        var2.capabilities.isFlying = par0.isFlying();
        var2.capabilities.isCreativeMode = par0.isCreativeMode();
        var2.capabilities.disableDamage = par0.isInvulnerable();
        var2.capabilities.allowFlying = par0.isAllowFlying();
        var2.capabilities.setFlySpeed(par0.getFlySpeed());
        var2.capabilities.setPlayerWalkSpeed(par0.getWalkSpeed());
    }

    @Override
    public void handleTabComplete(S3APacketTabComplete par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        String[] var2 = par0.func_149630_c();
        if (this.gameController.currentScreen instanceof GuiChat) {
            GuiChat var3 = (GuiChat)this.gameController.currentScreen;
            var3.onAutocompleteResponse(var2);
        }
    }

    @Override
    public void handleSoundEffect(S29PacketSoundEffect par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (!Flight.hiddenBlocks.contains(new BlockPos(par0.getX() - 0.5, par0.getY() + 0.5, par0.getZ() - 0.5))) {
            this.gameController
                .theWorld
                .playSound(
                    par0.getX(),
                    par0.getY(),
                    par0.getZ(),
                    par0.getSoundName(),
                    par0.getVolume(),
                    par0.getPitch(),
                    false
                );
        }
    }

    @Override
    public void handleResourcePack(S48PacketResourcePackSend par0) {
        if (ResourcePackValidator.validateResourcePackUrl(this, par0)) {
            String var2 = par0.getURL();
            final String var3 = par0.getHash();
            if (var2.startsWith("level://")) {
                String var4 = var2.substring("level://".length());
                File var5 = new File(this.gameController.mcDataDir, "saves");
                File var6 = new File(var5, var4);
                if (var6.isFile()) {
                    this.netManager
                        .sendPacket(new C19PacketResourcePackStatus(var3, C19PacketResourcePackStatus.Action.ACCEPTED));
                    Futures.addCallback(
                        this.gameController.getResourcePackRepository().setResourcePackInstance(var6),
                        new FutureCallback<Object>() {
                            public void onSuccess(Object par0) {
                                NetHandlerPlayClient.this.netManager
                                    .sendPacket(
                                        new C19PacketResourcePackStatus(
                                            var3, C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED
                                        )
                                    );
                            }

                            public void onFailure(Throwable par0) {
                                NetHandlerPlayClient.this.netManager
                                    .sendPacket(
                                        new C19PacketResourcePackStatus(
                                            var3, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD
                                        )
                                    );
                            }
                        },
                        MoreExecutors.directExecutor()
                    );
                } else {
                    this.netManager
                        .sendPacket(
                            new C19PacketResourcePackStatus(var3, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD)
                        );
                }
            } else if (this.gameController.getCurrentServerData() != null
                && this.gameController.getCurrentServerData().getResourceMode()
                    == ServerData.ServerResourceMode.ENABLED) {
                this.netManager
                    .sendPacket(new C19PacketResourcePackStatus(var3, C19PacketResourcePackStatus.Action.ACCEPTED));
                Futures.addCallback(
                    this.gameController.getResourcePackRepository().downloadResourcePack(var2, var3),
                    new FutureCallback<Object>() {
                        public void onSuccess(Object par0) {
                            NetHandlerPlayClient.this.netManager
                                .sendPacket(
                                    new C19PacketResourcePackStatus(
                                        var3, C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED
                                    )
                                );
                        }

                        public void onFailure(Throwable par0) {
                            NetHandlerPlayClient.this.netManager
                                .sendPacket(
                                    new C19PacketResourcePackStatus(
                                        var3, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD
                                    )
                                );
                        }
                    },
                    MoreExecutors.directExecutor()
                );
            } else if (this.gameController.getCurrentServerData() != null
                && this.gameController.getCurrentServerData().getResourceMode() != ServerData.ServerResourceMode.PROMPT
                )
             {
                this.netManager
                    .sendPacket(new C19PacketResourcePackStatus(var3, C19PacketResourcePackStatus.Action.DECLINED));
            } else {
                this.gameController
                    .addScheduledTask(
                        () -> this.gameController
                            .displayGuiScreen(
                                new GuiYesNo(
                                    new GuiYesNoCallback() {
                                        @Override
                                        public void confirmClicked(boolean par0, int par1) {
                                            NetHandlerPlayClient.this.gameController = Minecraft.getMinecraft();
                                            if (par0) {
                                                if (NetHandlerPlayClient.this.gameController.getCurrentServerData()
                                                    != null) {
                                                    NetHandlerPlayClient.this.gameController
                                                        .getCurrentServerData()
                                                        .setResourceMode(ServerData.ServerResourceMode.ENABLED);
                                                }

                                                NetHandlerPlayClient.this.netManager
                                                    .sendPacket(
                                                        new C19PacketResourcePackStatus(
                                                            par0, C19PacketResourcePackStatus.Action.ACCEPTED
                                                        )
                                                    );
                                                Futures.addCallback(
                                                    NetHandlerPlayClient.this.gameController
                                                        .getResourcePackRepository()
                                                        .downloadResourcePack(par1, par0),
                                                    new FutureCallback<Object>() {
                                                        public void onSuccess(Object par0) {
                                                            NetHandlerPlayClient.this.netManager
                                                                .sendPacket(
                                                                    new C19PacketResourcePackStatus(
                                                                        par0,
                                                                        C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED
                                                                    )
                                                                );
                                                        }

                                                        public void onFailure(Throwable par0) {
                                                            NetHandlerPlayClient.this.netManager
                                                                .sendPacket(
                                                                    new C19PacketResourcePackStatus(
                                                                        par0,
                                                                        C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD
                                                                    )
                                                                );
                                                        }
                                                    },
                                                    MoreExecutors.directExecutor()
                                                );
                                            } else {
                                                if (NetHandlerPlayClient.this.gameController.getCurrentServerData()
                                                    != null) {
                                                    NetHandlerPlayClient.this.gameController
                                                        .getCurrentServerData()
                                                        .setResourceMode(ServerData.ServerResourceMode.DISABLED);
                                                }

                                                NetHandlerPlayClient.this.netManager
                                                    .sendPacket(
                                                        new C19PacketResourcePackStatus(
                                                            par0, C19PacketResourcePackStatus.Action.DECLINED
                                                        )
                                                    );
                                            }

                                            ServerList.func_147414_b(
                                                NetHandlerPlayClient.this.gameController.getCurrentServerData()
                                            );
                                            NetHandlerPlayClient.this.gameController.displayGuiScreen(null);
                                        }
                                    },
                                    I18n.format("multiplayer.texturePrompt.line1"),
                                    I18n.format("multiplayer.texturePrompt.line2"),
                                    0
                                )
                            )
                    );
            }
        }
    }

    @Override
    public void handleEntityNBT(S49PacketUpdateEntityNBT par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = par0.getEntity(this.clientWorldController);
        if (var2 != null) {
            var2.clientUpdateEntityNBT(par0.getTagCompound());
        }
    }

    @Override
    public void handleCustomPayload(S3FPacketCustomPayload par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if ("MC|TrList".equals(par0.getChannelName())) {
            PacketBuffer var2 = par0.getBufferData();

            try {
                int var3 = var2.readInt();
                GuiScreen var4 = this.gameController.currentScreen;
                if (var4 instanceof GuiMerchant && var3 == this.gameController.thePlayer.openContainer.windowId) {
                    IMerchant var5 = ((GuiMerchant)var4).getMerchant();
                    MerchantRecipeList var6 = MerchantRecipeList.readFromBuf(var2);
                    var5.setRecipes(var6);
                }
            } catch (IOException var10) {
                logger.error("Couldn't load trade info", var10);
            } finally {
                var2.release();
            }
        } else if ("MC|Brand".equals(par0.getChannelName())) {
            this.gameController.thePlayer.setClientBrand(par0.getBufferData().readStringFromBuffer(32767));
        } else if ("MC|BOpen".equals(par0.getChannelName())) {
            ItemStack var12 = this.gameController.thePlayer.getCurrentEquippedItem();
            if (var12 != null && var12.getItem() == Items.written_book) {
                this.gameController.displayGuiScreen(new GuiScreenBook(this.gameController.thePlayer, var12, false));
            }
        }
    }

    @Override
    public void handleScoreboardObjective(S3BPacketScoreboardObjective par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Scoreboard var2 = this.clientWorldController.getScoreboard();
        if (par0.func_149338_e() == 0) {
            ScoreObjective var3 = var2.addScoreObjective(par0.func_149339_c(), IScoreObjectiveCriteria.DUMMY);
            var3.setDisplayName(par0.func_149337_d());
            var3.setRenderType(par0.func_179817_d());
        } else {
            ScoreObjective var4 = var2.getObjective(par0.func_149339_c());
            if (par0.func_149338_e() == 1) {
                var2.removeObjective(var4);
            } else if (par0.func_149338_e() == 2) {
                var4.setDisplayName(par0.func_149337_d());
                var4.setRenderType(par0.func_179817_d());
            }
        }
    }

    @Override
    public void handleUpdateScore(S3CPacketUpdateScore par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Scoreboard var2 = this.clientWorldController.getScoreboard();
        ScoreObjective var3 = var2.getObjective(par0.getObjectiveName());
        if (par0.getScoreAction() == S3CPacketUpdateScore.Action.CHANGE) {
            Score var4 = var2.getValueFromObjective(par0.getPlayerName(), var3);
            var4.setScorePoints(par0.getScoreValue());
        } else if (par0.getScoreAction() == S3CPacketUpdateScore.Action.REMOVE) {
            if (StringUtils.isNullOrEmpty(par0.getObjectiveName())) {
                var2.removeObjectiveFromEntity(par0.getPlayerName(), null);
            } else if (var3 != null) {
                var2.removeObjectiveFromEntity(par0.getPlayerName(), var3);
            }
        }
    }

    @Override
    public void handleDisplayScoreboard(S3DPacketDisplayScoreboard par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Scoreboard var2 = this.clientWorldController.getScoreboard();
        if (par0.func_149370_d().length() == 0) {
            var2.setObjectiveInDisplaySlot(par0.func_149371_c(), null);
        } else {
            ScoreObjective var3 = var2.getObjective(par0.func_149370_d());
            var2.setObjectiveInDisplaySlot(par0.func_149371_c(), var3);
        }
    }

    @Override
    public void handleTeams(S3EPacketTeams par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Scoreboard var2 = this.clientWorldController.getScoreboard();
        ScorePlayerTeam var3;
        if (par0.getAction() == 0) {
            var3 = var2.createTeam(par0.getName());
        } else {
            var3 = var2.getTeam(par0.getName());
        }

        if (par0.getAction() == 0 || par0.getAction() == 2) {
            var3.setTeamName(par0.getDisplayName());
            var3.setNamePrefix(par0.getPrefix());
            var3.setNameSuffix(par0.getSuffix());
            var3.setChatFormat(EnumChatFormatting.func_175744_a(par0.getColor()));
            var3.func_98298_a(par0.getFriendlyFlags());
            Team.EnumVisible var4 = Team.EnumVisible.func_178824_a(par0.getNameTagVisibility());
            if (var4 != null) {
                var3.setNameTagVisibility(var4);
            }
        }

        if (par0.getAction() == 0 || par0.getAction() == 3) {
            for (String var5 : par0.getPlayers()) {
                var2.addPlayerToTeam(var5, par0.getName());
            }
        }

        if (par0.getAction() == 4) {
            for (String var9 : par0.getPlayers()) {
                var2.removePlayerFromTeam(var9, var3);
            }
        }

        if (par0.getAction() == 1) {
            try {
                var2.removeTeam(var3);
            } catch (Exception var6) {
            }
        }
    }

    @Override
    public void handleParticles(S2APacketParticles par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        if (par0.getParticleCount() == 0) {
            double var2 = par0.getParticleSpeed() * par0.getXOffset();
            double var4 = par0.getParticleSpeed() * par0.getYOffset();
            double var6 = par0.getParticleSpeed() * par0.getZOffset();

            try {
                this.clientWorldController
                    .spawnParticle(
                        par0.getParticleType(),
                        par0.isLongDistance(),
                        par0.getXCoordinate(),
                        par0.getYCoordinate(),
                        par0.getZCoordinate(),
                        var2,
                        var4,
                        var6,
                        par0.getParticleArgs()
                    );
            } catch (Throwable var17) {
                logger.warn("Could not spawn particle effect " + par0.getParticleType());
            }
        } else {
            for (int var18 = 0; var18 < par0.getParticleCount(); var18++) {
                double var3 = this.avRandomizer.nextGaussian() * par0.getXOffset();
                double var5 = this.avRandomizer.nextGaussian() * par0.getYOffset();
                double var7 = this.avRandomizer.nextGaussian() * par0.getZOffset();
                double var9 = this.avRandomizer.nextGaussian() * par0.getParticleSpeed();
                double var11 = this.avRandomizer.nextGaussian() * par0.getParticleSpeed();
                double var13 = this.avRandomizer.nextGaussian() * par0.getParticleSpeed();

                try {
                    this.clientWorldController
                        .spawnParticle(
                            par0.getParticleType(),
                            par0.isLongDistance(),
                            par0.getXCoordinate() + var3,
                            par0.getYCoordinate() + var5,
                            par0.getZCoordinate() + var7,
                            var9,
                            var11,
                            var13,
                            par0.getParticleArgs()
                        );
                } catch (Throwable var16) {
                    logger.warn("Could not spawn particle effect " + par0.getParticleType());
                    return;
                }
            }
        }
    }

    @Override
    public void handleEntityProperties(S20PacketEntityProperties par0) {
        PacketThreadUtil.checkThreadAndEnqueue(par0, this, this.gameController);
        Entity var2 = this.clientWorldController.getEntityByID(par0.getEntityId());
        if (var2 != null) {
            if (!(var2 instanceof EntityLivingBase)) {
                throw new IllegalStateException(
                    "Server tried to update attributes of a non-living entity (actually: " + var2 + ")"
                );
            }

            BaseAttributeMap var3 = ((EntityLivingBase)var2).getAttributeMap();

            for (S20PacketEntityProperties.Snapshot var5 : par0.func_149441_d()) {
                IAttributeInstance var6 = var3.getAttributeInstanceByName(var5.func_151409_a());
                if (var6 == null) {
                    var6 = var3.registerAttribute(
                        new RangedAttribute(null, var5.func_151409_a(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE)
                    );
                }

                var6.setBaseValue(var5.func_151410_b());
                var6.removeAllModifiers();

                for (AttributeModifier var8 : var5.func_151408_c()) {
                    var6.applyModifier(var8);
                }
            }
        }
    }

    public NetworkManager getNetworkManager() {
        return this.netManager;
    }

    public Collection<NetworkPlayerInfo> getPlayerInfoMap() {
        return this.playerInfoMap.values();
    }

    public NetworkPlayerInfo getPlayerInfo(UUID par0) {
        return this.playerInfoMap.get(par0);
    }

    public NetworkPlayerInfo getPlayerInfo(String par0) {
        for (NetworkPlayerInfo var3 : this.playerInfoMap.values()) {
            if (var3.getGameProfile().getName().equals(par0)) {
                return var3;
            }
        }

        return null;
    }

    public GameProfile getGameProfile() {
        return this.profile;
    }
}
