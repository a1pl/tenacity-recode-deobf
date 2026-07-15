package net.minecraft.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.util.concurrent.Futures;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.Callable;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.stats.AchievementList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ITickable;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldServer;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerPlayServer implements INetHandlerPlayServer, ITickable {
   private static final Logger logger = LogManager.getLogger();
   public final NetworkManager netManager;
   private final MinecraftServer serverController;
   public EntityPlayerMP playerEntity;
   private int networkTickCount;
   private int field_175090_f;
   private int floatingTickCount;
   private boolean field_147366_g;
   private int field_147378_h;
   private long lastPingTime;
   private long lastSentPingPacket;
   private int chatSpamThresholdCount;
   private int itemDropThreshold;
   private IntHashMap<Short> field_147372_n = new IntHashMap<>();
   private double lastPosX;
   private double lastPosY;
   private double lastPosZ;
   private boolean hasMoved = true;

   public NetHandlerPlayServer(MinecraftServer var1, NetworkManager var2, EntityPlayerMP var3) {
      this.serverController = var1;
      this.netManager = var2;
      var2.setNetHandler(this);
      this.playerEntity = var3;
      var3.playerNetServerHandler = this;
   }

   @Override
   public void update() {
      this.field_147366_g = false;
      this.networkTickCount++;
      this.serverController.theProfiler.startSection("keepAlive");
      if (this.networkTickCount - this.lastSentPingPacket > 40L) {
         this.lastSentPingPacket = this.networkTickCount;
         this.lastPingTime = this.currentTimeMillis();
         this.field_147378_h = (int)this.lastPingTime;
         this.sendPacket(new S00PacketKeepAlive(this.field_147378_h));
      }

      this.serverController.theProfiler.endSection();
      if (this.chatSpamThresholdCount > 0) {
         this.chatSpamThresholdCount--;
      }

      if (this.itemDropThreshold > 0) {
         this.itemDropThreshold--;
      }

      if (this.playerEntity.getLastActiveTime() > 0L
         && this.serverController.getMaxPlayerIdleMinutes() > 0
         && MinecraftServer.getCurrentTimeMillis() - this.playerEntity.getLastActiveTime() > this.serverController.getMaxPlayerIdleMinutes() * 1000 * 60) {
         this.kickPlayerFromServer("You have been idle for too long!");
      }
   }

   public NetworkManager getNetworkManager() {
      return this.netManager;
   }

   public void kickPlayerFromServer(String var1) {
      final ChatComponentText var2 = new ChatComponentText(var1);
      this.netManager.sendPacket(new S40PacketDisconnect(var2), new GenericFutureListener<Future<? super Void>>() {
         public void operationComplete(Future<? super Void> var1) throws Exception {
            NetHandlerPlayServer.this.netManager.closeChannel(var2);
         }
      });
      this.netManager.disableAutoRead();
      Futures.getUnchecked(this.serverController.addScheduledTask(new Runnable() {
         @Override
         public void run() {
            NetHandlerPlayServer.this.netManager.checkDisconnected();
         }
      }));
   }

   @Override
   public void processInput(C0CPacketInput var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.setEntityActionState(var1.getStrafeSpeed(), var1.getForwardSpeed(), var1.isJumping(), var1.isSneaking());
   }

   private boolean func_183006_b(C03PacketPlayer var1) {
      return !Doubles.isFinite(var1.getPositionX())
         || !Doubles.isFinite(var1.getPositionY())
         || !Doubles.isFinite(var1.getPositionZ())
         || !Floats.isFinite(var1.getPitch())
         || !Floats.isFinite(var1.getYaw());
   }

   @Override
   public void processPlayer(C03PacketPlayer var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.func_183006_b(var1)) {
         this.kickPlayerFromServer("Invalid move packet received");
      } else {
         WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
         this.field_147366_g = true;
         if (!this.playerEntity.playerConqueredTheEnd) {
            double var3 = this.playerEntity.posX;
            double var5 = this.playerEntity.posY;
            double var7 = this.playerEntity.posZ;
            double var9 = 0.0;
            double var11 = var1.getPositionX() - this.lastPosX;
            double var13 = var1.getPositionY() - this.lastPosY;
            double var15 = var1.getPositionZ() - this.lastPosZ;
            if (var1.isMoving()) {
               var9 = var11 * var11 + var13 * var13 + var15 * var15;
               if (!this.hasMoved && var9 < 0.25) {
                  this.hasMoved = true;
               }
            }

            if (this.hasMoved) {
               this.field_175090_f = this.networkTickCount;
               if (this.playerEntity.ridingEntity != null) {
                  float var41 = this.playerEntity.rotationYaw;
                  float var18 = this.playerEntity.rotationPitch;
                  this.playerEntity.ridingEntity.updateRiderPosition();
                  double var42 = this.playerEntity.posX;
                  double var43 = this.playerEntity.posY;
                  double var44 = this.playerEntity.posZ;
                  if (var1.getRotating()) {
                     var41 = var1.getYaw();
                     var18 = var1.getPitch();
                  }

                  this.playerEntity.onGround = var1.isOnGround();
                  this.playerEntity.onUpdateEntity();
                  this.playerEntity.setPositionAndRotation(var42, var43, var44, var41, var18);
                  if (this.playerEntity.ridingEntity != null) {
                     this.playerEntity.ridingEntity.updateRiderPosition();
                  }

                  this.serverController.getConfigurationManager().serverUpdateMountedMovingPlayer(this.playerEntity);
                  if (this.playerEntity.ridingEntity != null) {
                     if (var9 > 4.0) {
                        Entity var45 = this.playerEntity.ridingEntity;
                        this.playerEntity.playerNetServerHandler.sendPacket(new S18PacketEntityTeleport(var45));
                        this.setPlayerLocation(
                           this.playerEntity.posX,
                           this.playerEntity.posY,
                           this.playerEntity.posZ,
                           this.playerEntity.rotationYaw,
                           this.playerEntity.rotationPitch
                        );
                     }

                     this.playerEntity.ridingEntity.isAirBorne = true;
                  }

                  if (this.hasMoved) {
                     this.lastPosX = this.playerEntity.posX;
                     this.lastPosY = this.playerEntity.posY;
                     this.lastPosZ = this.playerEntity.posZ;
                  }

                  var2.updateEntity(this.playerEntity);
                  return;
               }

               if (this.playerEntity.isPlayerSleeping()) {
                  this.playerEntity.onUpdateEntity();
                  this.playerEntity
                     .setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
                  var2.updateEntity(this.playerEntity);
                  return;
               }

               double var17 = this.playerEntity.posY;
               this.lastPosX = this.playerEntity.posX;
               this.lastPosY = this.playerEntity.posY;
               this.lastPosZ = this.playerEntity.posZ;
               double var19 = this.playerEntity.posX;
               double var21 = this.playerEntity.posY;
               double var23 = this.playerEntity.posZ;
               float var25 = this.playerEntity.rotationYaw;
               float var26 = this.playerEntity.rotationPitch;
               if (var1.isMoving() && var1.getPositionY() == -999.0) {
                  var1.setMoving(false);
               }

               if (var1.isMoving()) {
                  var19 = var1.getPositionX();
                  var21 = var1.getPositionY();
                  var23 = var1.getPositionZ();
                  if (Math.abs(var1.getPositionX()) > 3.0E7 || Math.abs(var1.getPositionZ()) > 3.0E7) {
                     this.kickPlayerFromServer("Illegal position");
                     return;
                  }
               }

               if (var1.getRotating()) {
                  var25 = var1.getYaw();
                  var26 = var1.getPitch();
               }

               this.playerEntity.onUpdateEntity();
               this.playerEntity.setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, var25, var26);
               if (!this.hasMoved) {
                  return;
               }

               double var27 = var19 - this.playerEntity.posX;
               double var29 = var21 - this.playerEntity.posY;
               double var31 = var23 - this.playerEntity.posZ;
               double var33 = this.playerEntity.motionX * this.playerEntity.motionX
                  + this.playerEntity.motionY * this.playerEntity.motionY
                  + this.playerEntity.motionZ * this.playerEntity.motionZ;
               double var35 = var27 * var27 + var29 * var29 + var31 * var31;
               if (var35 - var33 > 100.0
                  && (!this.serverController.isSinglePlayer() || !this.serverController.getServerOwner().equals(this.playerEntity.getName()))) {
                  logger.warn(
                     this.playerEntity.getName()
                        + " moved too quickly! "
                        + var27
                        + ","
                        + var29
                        + ","
                        + var31
                        + " ("
                        + var27
                        + ", "
                        + var29
                        + ", "
                        + var31
                        + ")"
                  );
                  this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
                  return;
               }

               boolean var38 = var2.getCollidingBoundingBoxes(this.playerEntity, this.playerEntity.getEntityBoundingBox().contract(0.0625, 0.0625, 0.0625))
                  .isEmpty();
               if (this.playerEntity.onGround && !var1.isOnGround() && var29 > 0.0) {
                  this.playerEntity.jump();
               }

               this.playerEntity.moveEntity(var27, var29, var31);
               this.playerEntity.onGround = var1.isOnGround();
               var27 = var19 - this.playerEntity.posX;
               var29 = var21 - this.playerEntity.posY;
               if (var29 > -0.5 || var29 < 0.5) {
                  var29 = 0.0;
               }

               var31 = var23 - this.playerEntity.posZ;
               var35 = var27 * var27 + var29 * var29 + var31 * var31;
               boolean var39 = false;
               if (var35 > 0.0625 && !this.playerEntity.isPlayerSleeping() && !this.playerEntity.theItemInWorldManager.isCreative()) {
                  var39 = true;
                  logger.warn(this.playerEntity.getName() + " moved wrongly!");
               }

               this.playerEntity.setPositionAndRotation(var19, var21, var23, var25, var26);
               this.playerEntity.addMovementStat(this.playerEntity.posX - var3, this.playerEntity.posY - var5, this.playerEntity.posZ - var7);
               if (!this.playerEntity.noClip) {
                  boolean var40 = var2.getCollidingBoundingBoxes(this.playerEntity, this.playerEntity.getEntityBoundingBox().contract(0.0625, 0.0625, 0.0625))
                     .isEmpty();
                  if (var38 && (var39 || !var40) && !this.playerEntity.isPlayerSleeping()) {
                     this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, var25, var26);
                     return;
                  }
               }

               AxisAlignedBB var50 = this.playerEntity.getEntityBoundingBox().expand(0.0625, 0.0625, 0.0625).addCoord(0.0, -0.55, 0.0);
               if (this.serverController.isFlightAllowed() || this.playerEntity.capabilities.allowFlying || var2.checkBlockCollision(var50)) {
                  this.floatingTickCount = 0;
               } else if (var29 >= -0.03125) {
                  this.floatingTickCount++;
                  if (this.floatingTickCount > 80) {
                     logger.warn(this.playerEntity.getName() + " was kicked for floating too long!");
                     this.kickPlayerFromServer("Flying is not enabled on this server");
                     return;
                  }
               }

               this.playerEntity.onGround = var1.isOnGround();
               this.serverController.getConfigurationManager().serverUpdateMountedMovingPlayer(this.playerEntity);
               this.playerEntity.handleFalling(this.playerEntity.posY - var17, var1.isOnGround());
            } else if (this.networkTickCount - this.field_175090_f > 20) {
               this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
            }
         }
      }
   }

   public void setPlayerLocation(double var1, double var3, double var5, float var7, float var8) {
      this.setPlayerLocation(var1, var3, var5, var7, var8, Collections.emptySet());
   }

   public void setPlayerLocation(double var1, double var3, double var5, float var7, float var8, Set<S08PacketPlayerPosLook.EnumFlags> var9) {
      this.hasMoved = false;
      this.lastPosX = var1;
      this.lastPosY = var3;
      this.lastPosZ = var5;
      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.X)) {
         this.lastPosX = this.lastPosX + this.playerEntity.posX;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Y)) {
         this.lastPosY = this.lastPosY + this.playerEntity.posY;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Z)) {
         this.lastPosZ = this.lastPosZ + this.playerEntity.posZ;
      }

      float var10 = var7;
      float var11 = var8;
      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Y_ROT)) {
         var10 = var7 + this.playerEntity.rotationYaw;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.X_ROT)) {
         var11 = var8 + this.playerEntity.rotationPitch;
      }

      this.playerEntity.setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, var10, var11);
      this.playerEntity.playerNetServerHandler.sendPacket(new S08PacketPlayerPosLook(var1, var3, var5, var7, var8, var9));
   }

   @Override
   public void processPlayerDigging(C07PacketPlayerDigging var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      BlockPos var3 = var1.getPosition();
      this.playerEntity.markPlayerActive();
      switch (var1.getStatus()) {
         case DROP_ITEM:
            if (!this.playerEntity.isSpectator()) {
               this.playerEntity.dropOneItem(false);
            }

            return;
         case DROP_ALL_ITEMS:
            if (!this.playerEntity.isSpectator()) {
               this.playerEntity.dropOneItem(true);
            }

            return;
         case RELEASE_USE_ITEM:
            this.playerEntity.stopUsingItem();
            return;
         case START_DESTROY_BLOCK:
         case ABORT_DESTROY_BLOCK:
         case STOP_DESTROY_BLOCK:
            double var4 = this.playerEntity.posX - (var3.getX() + 0.5);
            double var6 = this.playerEntity.posY - (var3.getY() + 0.5) + 1.5;
            double var8 = this.playerEntity.posZ - (var3.getZ() + 0.5);
            double var10 = var4 * var4 + var6 * var6 + var8 * var8;
            if (var10 > 36.0) {
               return;
            } else if (var3.getY() >= this.serverController.getBuildLimit()) {
               return;
            } else {
               if (var1.getStatus() == C07PacketPlayerDigging.Action.START_DESTROY_BLOCK) {
                  if (!this.serverController.isBlockProtected(var2, var3, this.playerEntity) && var2.getWorldBorder().contains(var3)) {
                     this.playerEntity.theItemInWorldManager.onBlockClicked(var3, var1.getFacing());
                  } else {
                     this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var3));
                  }
               } else {
                  if (var1.getStatus() == C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK) {
                     this.playerEntity.theItemInWorldManager.blockRemoving(var3);
                  } else if (var1.getStatus() == C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK) {
                     this.playerEntity.theItemInWorldManager.cancelDestroyingBlock();
                  }

                  if (var2.getBlockState(var3).getBlock().getMaterial() != Material.air) {
                     this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var3));
                  }
               }

               return;
            }
         default:
            throw new IllegalArgumentException("Invalid player action");
      }
   }

   @Override
   public void processPlayerBlockPlacement(C08PacketPlayerBlockPlacement var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      ItemStack var3 = this.playerEntity.inventory.getCurrentItem();
      boolean var4 = false;
      BlockPos var5 = var1.getPosition();
      EnumFacing var6 = EnumFacing.getFront(var1.getPlacedBlockDirection());
      this.playerEntity.markPlayerActive();
      if (var1.getPlacedBlockDirection() == 255) {
         if (var3 == null) {
            return;
         }

         this.playerEntity.theItemInWorldManager.tryUseItem(this.playerEntity, var2, var3);
      } else if (var5.getY() < this.serverController.getBuildLimit() - 1 || var6 != EnumFacing.UP && var5.getY() < this.serverController.getBuildLimit()) {
         if (this.hasMoved
            && this.playerEntity.getDistanceSq(var5.getX() + 0.5, var5.getY() + 0.5, var5.getZ() + 0.5) < 64.0
            && !this.serverController.isBlockProtected(var2, var5, this.playerEntity)
            && var2.getWorldBorder().contains(var5)) {
            this.playerEntity
               .theItemInWorldManager
               .activateBlockOrUseItem(
                  this.playerEntity, var2, var3, var5, var6, var1.getPlacedBlockOffsetX(), var1.getPlacedBlockOffsetY(), var1.getPlacedBlockOffsetZ()
               );
         }

         var4 = true;
      } else {
         ChatComponentTranslation var7 = new ChatComponentTranslation("build.tooHigh", this.serverController.getBuildLimit());
         var7.getChatStyle().setColor(EnumChatFormatting.RED);
         this.playerEntity.playerNetServerHandler.sendPacket(new S02PacketChat(var7));
         var4 = true;
      }

      if (var4) {
         this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var5));
         this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var5.offset(var6)));
      }

      var3 = this.playerEntity.inventory.getCurrentItem();
      if (var3 != null && var3.stackSize == 0) {
         this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem] = null;
         var3 = null;
      }

      if (var3 == null || var3.getMaxItemUseDuration() == 0) {
         this.playerEntity.isChangingQuantityOnly = true;
         this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem] = ItemStack.copyItemStack(
            this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem]
         );
         Slot var9 = this.playerEntity.openContainer.getSlotFromInventory(this.playerEntity.inventory, this.playerEntity.inventory.currentItem);
         this.playerEntity.openContainer.detectAndSendChanges();
         this.playerEntity.isChangingQuantityOnly = false;
         if (!ItemStack.areItemStacksEqual(this.playerEntity.inventory.getCurrentItem(), var1.getStack())) {
            this.sendPacket(new S2FPacketSetSlot(this.playerEntity.openContainer.windowId, var9.slotNumber, this.playerEntity.inventory.getCurrentItem()));
         }
      }
   }

   @Override
   public void handleSpectate(C18PacketSpectate var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.isSpectator()) {
         Entity var2 = null;

         for (WorldServer var6 : this.serverController.worldServers) {
            if (var6 != null) {
               var2 = var1.getEntity(var6);
               if (var2 != null) {
                  break;
               }
            }
         }

         if (var2 != null) {
            this.playerEntity.setSpectatingEntity(this.playerEntity);
            this.playerEntity.mountEntity((Entity)null);
            if (var2.worldObj != this.playerEntity.worldObj) {
               WorldServer var7 = this.playerEntity.getServerForPlayer();
               WorldServer var8 = (WorldServer)var2.worldObj;
               this.playerEntity.dimension = var2.dimension;
               this.sendPacket(
                  new S07PacketRespawn(
                     this.playerEntity.dimension,
                     var7.getDifficulty(),
                     var7.getWorldInfo().getTerrainType(),
                     this.playerEntity.theItemInWorldManager.getGameType()
                  )
               );
               var7.removePlayerEntityDangerously(this.playerEntity);
               this.playerEntity.isDead = false;
               this.playerEntity.setLocationAndAngles(var2.posX, var2.posY, var2.posZ, var2.rotationYaw, var2.rotationPitch);
               if (this.playerEntity.isEntityAlive()) {
                  var7.updateEntityWithOptionalForce(this.playerEntity, false);
                  var8.spawnEntityInWorld(this.playerEntity);
                  var8.updateEntityWithOptionalForce(this.playerEntity, false);
               }

               this.playerEntity.setWorld(var8);
               this.serverController.getConfigurationManager().preparePlayer(this.playerEntity, var7);
               this.playerEntity.setPositionAndUpdate(var2.posX, var2.posY, var2.posZ);
               this.playerEntity.theItemInWorldManager.setWorld(var8);
               this.serverController.getConfigurationManager().updateTimeAndWeatherForPlayer(this.playerEntity, var8);
               this.serverController.getConfigurationManager().syncPlayerInventory(this.playerEntity);
            } else {
               this.playerEntity.setPositionAndUpdate(var2.posX, var2.posY, var2.posZ);
            }
         }
      }
   }

   @Override
   public void handleResourcePackStatus(C19PacketResourcePackStatus var1) {
   }

   @Override
   public void onDisconnect(IChatComponent var1) {
      logger.info(this.playerEntity.getName() + " lost connection: " + var1);
      this.serverController.refreshStatusNextTick();
      ChatComponentTranslation var2 = new ChatComponentTranslation("multiplayer.player.left", this.playerEntity.getDisplayName());
      var2.getChatStyle().setColor(EnumChatFormatting.YELLOW);
      this.serverController.getConfigurationManager().sendChatMsg(var2);
      this.playerEntity.mountEntityAndWakeUp();
      this.serverController.getConfigurationManager().playerLoggedOut(this.playerEntity);
      if (this.serverController.isSinglePlayer() && this.playerEntity.getName().equals(this.serverController.getServerOwner())) {
         logger.info("Stopping singleplayer server as player logged out");
         this.serverController.initiateShutdown();
      }
   }

   public void sendPacket(final Packet var1) {
      if (var1 instanceof S02PacketChat) {
         S02PacketChat var2 = (S02PacketChat)var1;
         EntityPlayer.EnumChatVisibility var3 = this.playerEntity.getChatVisibility();
         if (var3 == EntityPlayer.EnumChatVisibility.HIDDEN) {
            return;
         }

         if (var3 == EntityPlayer.EnumChatVisibility.SYSTEM && !var2.isChat()) {
            return;
         }
      }

      try {
         this.netManager.sendPacket(var1);
      } catch (Throwable var5) {
         CrashReport var6 = CrashReport.makeCrashReport(var5, "Sending packet");
         CrashReportCategory var4 = var6.makeCategory("Packet being sent");
         var4.addCrashSectionCallable("Packet class", new Callable<String>() {
            public String call() throws Exception {
               return var1.getClass().getCanonicalName();
            }
         });
         throw new ReportedException(var6);
      }
   }

   @Override
   public void processHeldItemChange(C09PacketHeldItemChange var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (var1.getSlotId() >= 0 && var1.getSlotId() < InventoryPlayer.getHotbarSize()) {
         this.playerEntity.inventory.currentItem = var1.getSlotId();
         this.playerEntity.markPlayerActive();
      } else {
         logger.warn(this.playerEntity.getName() + " tried to set an invalid carried item");
      }
   }

   @Override
   public void processChatMessage(C01PacketChatMessage var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.getChatVisibility() == EntityPlayer.EnumChatVisibility.HIDDEN) {
         ChatComponentTranslation var2 = new ChatComponentTranslation("chat.cannotSend");
         var2.getChatStyle().setColor(EnumChatFormatting.RED);
         this.sendPacket(new S02PacketChat(var2));
      } else {
         this.playerEntity.markPlayerActive();
         String var4 = var1.getMessage();
         var4 = StringUtils.normalizeSpace(var4);

         for (int var3 = 0; var3 < var4.length(); var3++) {
            if (!ChatAllowedCharacters.isAllowedCharacter(var4.charAt(var3))) {
               this.kickPlayerFromServer("Illegal characters in chat");
               return;
            }
         }

         if (var4.startsWith("/")) {
            this.handleSlashCommand(var4);
         } else {
            ChatComponentTranslation var6 = new ChatComponentTranslation("chat.type.text", this.playerEntity.getDisplayName(), var4);
            this.serverController.getConfigurationManager().sendChatMsgImpl(var6, false);
         }

         this.chatSpamThresholdCount += 20;
         if (this.chatSpamThresholdCount > 200 && !this.serverController.getConfigurationManager().canSendCommands(this.playerEntity.getGameProfile())) {
            this.kickPlayerFromServer("disconnect.spam");
         }
      }
   }

   private void handleSlashCommand(String var1) {
      this.serverController.getCommandManager().executeCommand(this.playerEntity, var1);
   }

   @Override
   public void handleAnimation(C0APacketAnimation var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      this.playerEntity.swingItem();
   }

   @Override
   public void processEntityAction(C0BPacketEntityAction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      switch (var1.getAction()) {
         case START_SNEAKING:
            this.playerEntity.setSneaking(true);
            break;
         case STOP_SNEAKING:
            this.playerEntity.setSneaking(false);
            break;
         case START_SPRINTING:
            this.playerEntity.setSprinting(true);
            break;
         case STOP_SPRINTING:
            this.playerEntity.setSprinting(false);
            break;
         case STOP_SLEEPING:
            this.playerEntity.wakeUpPlayer(false, true, true);
            this.hasMoved = false;
            break;
         case RIDING_JUMP:
            if (this.playerEntity.ridingEntity instanceof EntityHorse) {
               ((EntityHorse)this.playerEntity.ridingEntity).setJumpPower(var1.getAuxData());
            }
            break;
         case OPEN_INVENTORY:
            if (this.playerEntity.ridingEntity instanceof EntityHorse) {
               ((EntityHorse)this.playerEntity.ridingEntity).openGUI(this.playerEntity);
            }
            break;
         default:
            throw new IllegalArgumentException("Invalid client command!");
      }
   }

   @Override
   public void processUseEntity(C02PacketUseEntity var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      Entity var3 = var1.getEntityFromWorld(var2);
      this.playerEntity.markPlayerActive();
      if (var3 != null) {
         boolean var4 = this.playerEntity.canEntityBeSeen(var3);
         double var5 = 36.0;
         if (!var4) {
            var5 = 9.0;
         }

         if (this.playerEntity.getDistanceSqToEntity(var3) < var5) {
            if (var1.getAction() == C02PacketUseEntity.Action.INTERACT) {
               this.playerEntity.interactWith(var3);
            } else if (var1.getAction() == C02PacketUseEntity.Action.INTERACT_AT) {
               var3.interactAt(this.playerEntity, var1.getHitVec());
            } else if (var1.getAction() == C02PacketUseEntity.Action.ATTACK) {
               if (var3 instanceof EntityItem || var3 instanceof EntityXPOrb || var3 instanceof EntityArrow || var3 == this.playerEntity) {
                  this.kickPlayerFromServer("Attempting to attack an invalid entity");
                  this.serverController.logWarning("Player " + this.playerEntity.getName() + " tried to attack an invalid entity");
                  return;
               }

               this.playerEntity.attackTargetEntityWithCurrentItem(var3);
            }
         }
      }
   }

   @Override
   public void processClientStatus(C16PacketClientStatus var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      C16PacketClientStatus.EnumState var2 = var1.getStatus();
      switch (var2) {
         case PERFORM_RESPAWN:
            if (this.playerEntity.playerConqueredTheEnd) {
               this.playerEntity = this.serverController.getConfigurationManager().recreatePlayerEntity(this.playerEntity, 0, true);
            } else if (this.playerEntity.getServerForPlayer().getWorldInfo().isHardcoreModeEnabled()) {
               if (this.serverController.isSinglePlayer() && this.playerEntity.getName().equals(this.serverController.getServerOwner())) {
                  this.playerEntity.playerNetServerHandler.kickPlayerFromServer("You have died. Game over, man, it's game over!");
                  this.serverController.deleteWorldAndStopServer();
               } else {
                  UserListBansEntry var3 = new UserListBansEntry(
                     this.playerEntity.getGameProfile(), (Date)null, "(You just lost the game)", (Date)null, "Death in Hardcore"
                  );
                  this.serverController.getConfigurationManager().getBannedPlayers().addEntry(var3);
                  this.playerEntity.playerNetServerHandler.kickPlayerFromServer("You have died. Game over, man, it's game over!");
               }
            } else {
               if (this.playerEntity.getHealth() > 0.0F) {
                  return;
               }

               this.playerEntity = this.serverController.getConfigurationManager().recreatePlayerEntity(this.playerEntity, 0, false);
            }
            break;
         case REQUEST_STATS:
            this.playerEntity.getStatFile().func_150876_a(this.playerEntity);
            break;
         case OPEN_INVENTORY_ACHIEVEMENT:
            this.playerEntity.triggerAchievement(AchievementList.openInventory);
      }
   }

   @Override
   public void processCloseWindow(C0DPacketCloseWindow var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.closeContainer();
   }

   @Override
   public void processClickWindow(C0EPacketClickWindow var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      if (this.playerEntity.openContainer.windowId == var1.getWindowId() && this.playerEntity.openContainer.getCanCraft(this.playerEntity)) {
         if (this.playerEntity.isSpectator()) {
            ArrayList var2 = Lists.newArrayList();

            for (int var3 = 0; var3 < this.playerEntity.openContainer.inventorySlots.size(); var3++) {
               var2.add(this.playerEntity.openContainer.inventorySlots.get(var3).getStack());
            }

            this.playerEntity.updateCraftingInventory(this.playerEntity.openContainer, var2);
         } else {
            ItemStack var5 = this.playerEntity.openContainer.slotClick(var1.getSlotId(), var1.getUsedButton(), var1.getMode(), this.playerEntity);
            if (ItemStack.areItemStacksEqual(var1.getClickedItem(), var5)) {
               this.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(var1.getWindowId(), var1.getActionNumber(), true));
               this.playerEntity.isChangingQuantityOnly = true;
               this.playerEntity.openContainer.detectAndSendChanges();
               this.playerEntity.updateHeldItem();
               this.playerEntity.isChangingQuantityOnly = false;
            } else {
               this.field_147372_n.addKey(this.playerEntity.openContainer.windowId, var1.getActionNumber());
               this.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(var1.getWindowId(), var1.getActionNumber(), false));
               this.playerEntity.openContainer.setCanCraft(this.playerEntity, false);
               ArrayList var6 = Lists.newArrayList();

               for (int var4 = 0; var4 < this.playerEntity.openContainer.inventorySlots.size(); var4++) {
                  var6.add(this.playerEntity.openContainer.inventorySlots.get(var4).getStack());
               }

               this.playerEntity.updateCraftingInventory(this.playerEntity.openContainer, var6);
            }
         }
      }
   }

   @Override
   public void processEnchantItem(C11PacketEnchantItem var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      if (this.playerEntity.openContainer.windowId == var1.getWindowId()
         && this.playerEntity.openContainer.getCanCraft(this.playerEntity)
         && !this.playerEntity.isSpectator()) {
         this.playerEntity.openContainer.enchantItem(this.playerEntity, var1.getButton());
         this.playerEntity.openContainer.detectAndSendChanges();
      }
   }

   @Override
   public void processCreativeInventoryAction(C10PacketCreativeInventoryAction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.theItemInWorldManager.isCreative()) {
         boolean var2 = var1.getSlotId() < 0;
         ItemStack var3 = var1.getStack();
         if (var3 != null && var3.hasTagCompound() && var3.getTagCompound().hasKey("BlockEntityTag", 10)) {
            NBTTagCompound var4 = var3.getTagCompound().getCompoundTag("BlockEntityTag");
            if (var4.hasKey("x") && var4.hasKey("y") && var4.hasKey("z")) {
               BlockPos var5 = new BlockPos(var4.getInteger("x"), var4.getInteger("y"), var4.getInteger("z"));
               TileEntity var6 = this.playerEntity.worldObj.getTileEntity(var5);
               if (var6 != null) {
                  NBTTagCompound var7 = new NBTTagCompound();
                  var6.writeToNBT(var7);
                  var7.removeTag("x");
                  var7.removeTag("y");
                  var7.removeTag("z");
                  var3.setTagInfo("BlockEntityTag", var7);
               }
            }
         }

         boolean var8 = var1.getSlotId() >= 1 && var1.getSlotId() < 36 + InventoryPlayer.getHotbarSize();
         boolean var9 = var3 == null || var3.getItem() != null;
         boolean var10 = var3 == null || var3.getMetadata() >= 0 && var3.stackSize <= 64 && var3.stackSize > 0;
         if (var8 && var9 && var10) {
            if (var3 == null) {
               this.playerEntity.inventoryContainer.putStackInSlot(var1.getSlotId(), (ItemStack)null);
            } else {
               this.playerEntity.inventoryContainer.putStackInSlot(var1.getSlotId(), var3);
            }

            this.playerEntity.inventoryContainer.setCanCraft(this.playerEntity, true);
         } else if (var2 && var9 && var10 && this.itemDropThreshold < 200) {
            this.itemDropThreshold += 20;
            EntityItem var11 = this.playerEntity.dropPlayerItemWithRandomChoice(var3, true);
            if (var11 != null) {
               var11.setAgeToCreativeDespawnTime();
            }
         }
      }
   }

   @Override
   public void processConfirmTransaction(C0FPacketConfirmTransaction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      Short var2 = this.field_147372_n.lookup(this.playerEntity.openContainer.windowId);
      if (var2 != null
         && var1.getUid() == var2
         && this.playerEntity.openContainer.windowId == var1.getWindowId()
         && !this.playerEntity.openContainer.getCanCraft(this.playerEntity)
         && !this.playerEntity.isSpectator()) {
         this.playerEntity.openContainer.setCanCraft(this.playerEntity, true);
      }
   }

   @Override
   public void processUpdateSign(C12PacketUpdateSign var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      BlockPos var3 = var1.getPosition();
      if (var2.isBlockLoaded(var3)) {
         TileEntity var4 = var2.getTileEntity(var3);
         if (!(var4 instanceof TileEntitySign)) {
            return;
         }

         TileEntitySign var5 = (TileEntitySign)var4;
         if (!var5.getIsEditable() || var5.getPlayer() != this.playerEntity) {
            this.serverController.logWarning("Player " + this.playerEntity.getName() + " just tried to change non-editable sign");
            return;
         }

         IChatComponent[] var6 = var1.getLines();

         for (int var7 = 0; var7 < var6.length; var7++) {
            var5.signText[var7] = new ChatComponentText(EnumChatFormatting.getTextWithoutFormattingCodes(var6[var7].getUnformattedText()));
         }

         var5.markDirty();
         var2.markBlockForUpdate(var3);
      }
   }

   @Override
   public void processKeepAlive(C00PacketKeepAlive var1) {
      if (var1.getKey() == this.field_147378_h) {
         int var2 = (int)(this.currentTimeMillis() - this.lastPingTime);
         this.playerEntity.ping = (this.playerEntity.ping * 3 + var2) / 4;
      }
   }

   private long currentTimeMillis() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public void processPlayerAbilities(C13PacketPlayerAbilities var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.capabilities.isFlying = var1.isFlying() && this.playerEntity.capabilities.allowFlying;
   }

   @Override
   public void processTabComplete(C14PacketTabComplete var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      ArrayList var2 = Lists.newArrayList();

      for (String var4 : this.serverController.getTabCompletions(this.playerEntity, var1.getMessage(), var1.getTargetBlock())) {
         var2.add(var4);
      }

      this.playerEntity.playerNetServerHandler.sendPacket(new S3APacketTabComplete(var2.toArray(new String[var2.size()])));
   }

   @Override
   public void processClientSettings(C15PacketClientSettings var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.handleClientSettings(var1);
   }

   @Override
   public void processVanilla250Packet(C17PacketCustomPayload param1) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: aload 1
         // Corpseflower: 01: aload 0
         // Corpseflower: 02: aload 0
         // Corpseflower: 03: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 06: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getServerForPlayer ()Lnet/minecraft/world/WorldServer;
         // Corpseflower: 09: invokestatic net/minecraft/network/PacketThreadUtil.checkThreadAndEnqueue (Lnet/minecraft/network/Packet;Lnet/minecraft/network/INetHandler;Lnet/minecraft/util/IThreadListener;)V
         // Corpseflower: 0c: ldc_w "MC|BEdit"
         // Corpseflower: 0f: aload 1
         // Corpseflower: 10: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: 13: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 16: ifeq b3
         // Corpseflower: targets: block_18, block_2
      // Corpseflower: block_2:
         // Corpseflower: 19: new net/minecraft/network/PacketBuffer
         // Corpseflower: 1c: dup
         // Corpseflower: 1d: aload 1
         // Corpseflower: 1e: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 21: invokestatic io/netty/buffer/Unpooled.wrappedBuffer (Lio/netty/buffer/ByteBuf;)Lio/netty/buffer/ByteBuf;
         // Corpseflower: 24: invokespecial net/minecraft/network/PacketBuffer.<init> (Lio/netty/buffer/ByteBuf;)V
         // Corpseflower: 27: astore 2
         // Corpseflower: targets: block_3
      // Corpseflower: block_3:
         // Corpseflower: 28: aload 2
         // Corpseflower: 29: invokevirtual net/minecraft/network/PacketBuffer.readItemStackFromBuffer ()Lnet/minecraft/item/ItemStack;
         // Corpseflower: 2c: astore 3
         // Corpseflower: 2d: aload 3
         // Corpseflower: 2e: ifnull 8d
         // Corpseflower: targets: block_12, block_4, exception -> block_81, exception -> block_84
      // Corpseflower: block_4:
         // Corpseflower: 31: aload 3
         // Corpseflower: 32: invokevirtual net/minecraft/item/ItemStack.getTagCompound ()Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 35: invokestatic net/minecraft/item/ItemWritableBook.isNBTValid (Lnet/minecraft/nbt/NBTTagCompound;)Z
         // Corpseflower: 38: ifne 46
         // Corpseflower: targets: block_6, block_5, exception -> block_81, exception -> block_84
      // Corpseflower: block_5:
         // Corpseflower: 3b: new java/io/IOException
         // Corpseflower: 3e: dup
         // Corpseflower: 3f: ldc_w "Invalid book tag!"
         // Corpseflower: 42: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
         // Corpseflower: 45: athrow
         // Corpseflower: targets: exit, exception -> block_81, exception -> block_84
      // Corpseflower: block_6:
         // Corpseflower: 46: aload 0
         // Corpseflower: 47: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 4a: getfield net/minecraft/entity/player/EntityPlayerMP.inventory Lnet/minecraft/entity/player/InventoryPlayer;
         // Corpseflower: 4d: invokevirtual net/minecraft/entity/player/InventoryPlayer.getCurrentItem ()Lnet/minecraft/item/ItemStack;
         // Corpseflower: 50: astore 4
         // Corpseflower: 52: aload 4
         // Corpseflower: 54: ifnonnull 5d
         // Corpseflower: targets: block_8, block_7, exception -> block_81, exception -> block_84
      // Corpseflower: block_7:
         // Corpseflower: 57: aload 2
         // Corpseflower: 58: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 5b: pop
         // Corpseflower: 5c: return
         // Corpseflower: targets: exit
      // Corpseflower: block_8:
         // Corpseflower: 5d: aload 3
         // Corpseflower: 5e: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 61: getstatic net/minecraft/init/Items.writable_book Lnet/minecraft/item/Item;
         // Corpseflower: 64: if_acmpne 87
         // Corpseflower: targets: block_11, block_9, exception -> block_103, exception -> block_101
      // Corpseflower: block_9:
         // Corpseflower: 67: aload 3
         // Corpseflower: 68: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 6b: aload 4
         // Corpseflower: 6d: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 70: if_acmpne 87
         // Corpseflower: targets: block_11, block_10, exception -> block_103, exception -> block_101
      // Corpseflower: block_10:
         // Corpseflower: 73: aload 4
         // Corpseflower: 75: ldc_w "pages"
         // Corpseflower: 78: aload 3
         // Corpseflower: 79: invokevirtual net/minecraft/item/ItemStack.getTagCompound ()Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 7c: ldc_w "pages"
         // Corpseflower: 7f: bipush 8
         // Corpseflower: 81: invokevirtual net/minecraft/nbt/NBTTagCompound.getTagList (Ljava/lang/String;I)Lnet/minecraft/nbt/NBTTagList;
         // Corpseflower: 84: invokevirtual net/minecraft/item/ItemStack.setTagInfo (Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
         // Corpseflower: targets: block_11, exception -> block_103, exception -> block_101
      // Corpseflower: block_11:
         // Corpseflower: 87: aload 2
         // Corpseflower: 88: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 8b: pop
         // Corpseflower: 8c: return
         // Corpseflower: targets: exit
      // Corpseflower: block_12:
         // Corpseflower: 8d: aload 2
         // Corpseflower: 8e: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 91: pop
         // Corpseflower: 92: return
         // Corpseflower: targets: exit
      // Corpseflower: block_14:
         // Corpseflower: a2: aload 2
         // Corpseflower: a3: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: a6: pop
         // Corpseflower: a7: return
         // Corpseflower: targets: exit
      // Corpseflower: block_18:
         // Corpseflower: b3: ldc_w "MC|BSign"
         // Corpseflower: b6: aload 1
         // Corpseflower: b7: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: ba: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: bd: ifeq 190
         // Corpseflower: targets: block_35, block_19
      // Corpseflower: block_19:
         // Corpseflower: c0: new net/minecraft/network/PacketBuffer
         // Corpseflower: c3: dup
         // Corpseflower: c4: aload 1
         // Corpseflower: c5: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: c8: invokestatic io/netty/buffer/Unpooled.wrappedBuffer (Lio/netty/buffer/ByteBuf;)Lio/netty/buffer/ByteBuf;
         // Corpseflower: cb: invokespecial net/minecraft/network/PacketBuffer.<init> (Lio/netty/buffer/ByteBuf;)V
         // Corpseflower: ce: astore 2
         // Corpseflower: targets: block_20
      // Corpseflower: block_20:
         // Corpseflower: cf: aload 2
         // Corpseflower: d0: invokevirtual net/minecraft/network/PacketBuffer.readItemStackFromBuffer ()Lnet/minecraft/item/ItemStack;
         // Corpseflower: d3: astore 3
         // Corpseflower: d4: aload 3
         // Corpseflower: d5: ifnull 16a
         // Corpseflower: targets: block_29, block_21, exception -> block_86, exception -> block_89
      // Corpseflower: block_21:
         // Corpseflower: d8: aload 3
         // Corpseflower: d9: invokevirtual net/minecraft/item/ItemStack.getTagCompound ()Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: dc: invokestatic net/minecraft/item/ItemEditableBook.validBookTagContents (Lnet/minecraft/nbt/NBTTagCompound;)Z
         // Corpseflower: df: ifne ed
         // Corpseflower: targets: block_23, block_22, exception -> block_86, exception -> block_89
      // Corpseflower: block_22:
         // Corpseflower: e2: new java/io/IOException
         // Corpseflower: e5: dup
         // Corpseflower: e6: ldc_w "Invalid book tag!"
         // Corpseflower: e9: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
         // Corpseflower: ec: athrow
         // Corpseflower: targets: exit, exception -> block_86, exception -> block_89
      // Corpseflower: block_23:
         // Corpseflower: ed: aload 0
         // Corpseflower: ee: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: f1: getfield net/minecraft/entity/player/EntityPlayerMP.inventory Lnet/minecraft/entity/player/InventoryPlayer;
         // Corpseflower: f4: invokevirtual net/minecraft/entity/player/InventoryPlayer.getCurrentItem ()Lnet/minecraft/item/ItemStack;
         // Corpseflower: f7: astore 4
         // Corpseflower: f9: aload 4
         // Corpseflower: fb: ifnonnull 104
         // Corpseflower: targets: block_25, block_24, exception -> block_86, exception -> block_89
      // Corpseflower: block_24:
         // Corpseflower: 0fe: aload 2
         // Corpseflower: 0ff: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 102: pop
         // Corpseflower: 103: return
         // Corpseflower: targets: exit
      // Corpseflower: block_25:
         // Corpseflower: 104: aload 3
         // Corpseflower: 105: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 108: getstatic net/minecraft/init/Items.written_book Lnet/minecraft/item/Item;
         // Corpseflower: 10b: if_acmpne 164
         // Corpseflower: targets: block_28, block_26, exception -> block_100, exception -> block_104
      // Corpseflower: block_26:
         // Corpseflower: 10e: aload 4
         // Corpseflower: 110: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 113: getstatic net/minecraft/init/Items.writable_book Lnet/minecraft/item/Item;
         // Corpseflower: 116: if_acmpne 164
         // Corpseflower: targets: block_28, block_27, exception -> block_100, exception -> block_104
      // Corpseflower: block_27:
         // Corpseflower: 119: aload 4
         // Corpseflower: 11b: ldc_w "author"
         // Corpseflower: 11e: new net/minecraft/nbt/NBTTagString
         // Corpseflower: 121: dup
         // Corpseflower: 122: aload 0
         // Corpseflower: 123: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 126: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getName ()Ljava/lang/String;
         // Corpseflower: 129: invokespecial net/minecraft/nbt/NBTTagString.<init> (Ljava/lang/String;)V
         // Corpseflower: 12c: invokevirtual net/minecraft/item/ItemStack.setTagInfo (Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
         // Corpseflower: 12f: aload 4
         // Corpseflower: 131: ldc_w "title"
         // Corpseflower: 134: new net/minecraft/nbt/NBTTagString
         // Corpseflower: 137: dup
         // Corpseflower: 138: aload 3
         // Corpseflower: 139: invokevirtual net/minecraft/item/ItemStack.getTagCompound ()Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 13c: ldc_w "title"
         // Corpseflower: 13f: invokevirtual net/minecraft/nbt/NBTTagCompound.getString (Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 142: invokespecial net/minecraft/nbt/NBTTagString.<init> (Ljava/lang/String;)V
         // Corpseflower: 145: invokevirtual net/minecraft/item/ItemStack.setTagInfo (Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
         // Corpseflower: 148: aload 4
         // Corpseflower: 14a: ldc_w "pages"
         // Corpseflower: 14d: aload 3
         // Corpseflower: 14e: invokevirtual net/minecraft/item/ItemStack.getTagCompound ()Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 151: ldc_w "pages"
         // Corpseflower: 154: bipush 8
         // Corpseflower: 156: invokevirtual net/minecraft/nbt/NBTTagCompound.getTagList (Ljava/lang/String;I)Lnet/minecraft/nbt/NBTTagList;
         // Corpseflower: 159: invokevirtual net/minecraft/item/ItemStack.setTagInfo (Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
         // Corpseflower: 15c: aload 4
         // Corpseflower: 15e: getstatic net/minecraft/init/Items.written_book Lnet/minecraft/item/Item;
         // Corpseflower: 161: invokevirtual net/minecraft/item/ItemStack.setItem (Lnet/minecraft/item/Item;)V
         // Corpseflower: targets: block_28, exception -> block_100, exception -> block_104
      // Corpseflower: block_28:
         // Corpseflower: 164: aload 2
         // Corpseflower: 165: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 168: pop
         // Corpseflower: 169: return
         // Corpseflower: targets: exit
      // Corpseflower: block_29:
         // Corpseflower: 16a: aload 2
         // Corpseflower: 16b: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 16e: pop
         // Corpseflower: 16f: return
         // Corpseflower: targets: exit
      // Corpseflower: block_31:
         // Corpseflower: 17f: aload 2
         // Corpseflower: 180: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 183: pop
         // Corpseflower: 184: return
         // Corpseflower: targets: exit
      // Corpseflower: block_35:
         // Corpseflower: 190: ldc_w "MC|TrSel"
         // Corpseflower: 193: aload 1
         // Corpseflower: 194: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: 197: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 19a: ifeq 1cf
         // Corpseflower: targets: block_40, block_36
      // Corpseflower: block_36:
         // Corpseflower: 19d: aload 1
         // Corpseflower: 19e: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 1a1: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 1a4: istore 2
         // Corpseflower: 1a5: aload 0
         // Corpseflower: 1a6: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 1a9: getfield net/minecraft/entity/player/EntityPlayerMP.openContainer Lnet/minecraft/inventory/Container;
         // Corpseflower: 1ac: astore 3
         // Corpseflower: 1ad: aload 3
         // Corpseflower: 1ae: instanceof net/minecraft/inventory/ContainerMerchant
         // Corpseflower: 1b1: ifeq 1bc
         // Corpseflower: targets: block_110, block_37, exception -> block_90
      // Corpseflower: block_37:
         // Corpseflower: 1b4: aload 3
         // Corpseflower: 1b5: checkcast net/minecraft/inventory/ContainerMerchant
         // Corpseflower: 1b8: iload 2
         // Corpseflower: 1b9: invokevirtual net/minecraft/inventory/ContainerMerchant.setCurrentRecipeIndex (I)V
         // Corpseflower: targets: block_110, exception -> block_90
      // Corpseflower: block_40:
         // Corpseflower: 1cf: ldc_w "MC|AdvCdm"
         // Corpseflower: 1d2: aload 1
         // Corpseflower: 1d3: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: 1d6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1d9: ifeq 317
         // Corpseflower: targets: block_116, block_41
      // Corpseflower: block_41:
         // Corpseflower: 1dc: aload 0
         // Corpseflower: 1dd: getfield net/minecraft/network/NetHandlerPlayServer.serverController Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: 1e0: invokevirtual net/minecraft/server/MinecraftServer.isCommandBlockEnabled ()Z
         // Corpseflower: 1e3: ifne 1fe
         // Corpseflower: targets: block_43, block_42
      // Corpseflower: block_42:
         // Corpseflower: 1e6: aload 0
         // Corpseflower: 1e7: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 1ea: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 1ed: dup
         // Corpseflower: 1ee: ldc_w "advMode.notEnabled"
         // Corpseflower: 1f1: bipush 0
         // Corpseflower: 1f2: anewarray 4
         // Corpseflower: 1f5: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 1f8: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addChatMessage (Lnet/minecraft/util/IChatComponent;)V
         // Corpseflower: targets: block_110
      // Corpseflower: block_43:
         // Corpseflower: 1fe: aload 0
         // Corpseflower: 1ff: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 202: bipush 2
         // Corpseflower: 203: ldc_w ""
         // Corpseflower: 206: invokevirtual net/minecraft/entity/player/EntityPlayerMP.canCommandSenderUseCommand (ILjava/lang/String;)Z
         // Corpseflower: 209: ifeq 2ff
         // Corpseflower: targets: block_115, block_113
      // Corpseflower: block_44:
         // Corpseflower: 20c: aload 0
         // Corpseflower: 20d: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 210: getfield net/minecraft/entity/player/EntityPlayerMP.capabilities Lnet/minecraft/entity/player/PlayerCapabilities;
         // Corpseflower: 213: getfield net/minecraft/entity/player/PlayerCapabilities.isCreativeMode Z
         // Corpseflower: 216: ifeq 2ff
         // Corpseflower: targets: block_115, block_45
      // Corpseflower: block_45:
         // Corpseflower: 219: aload 1
         // Corpseflower: 21a: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 21d: astore 2
         // Corpseflower: targets: block_46
      // Corpseflower: block_46:
         // Corpseflower: 21e: aload 2
         // Corpseflower: 21f: invokevirtual net/minecraft/network/PacketBuffer.readByte ()B
         // Corpseflower: 222: istore 3
         // Corpseflower: 223: aconst_null
         // Corpseflower: 224: astore 4
         // Corpseflower: 226: iload 3
         // Corpseflower: 227: ifne 25e
         // Corpseflower: targets: block_50, block_47, exception -> block_96, exception -> block_99
      // Corpseflower: block_47:
         // Corpseflower: 22a: aload 0
         // Corpseflower: 22b: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 22e: getfield net/minecraft/entity/player/EntityPlayerMP.worldObj Lnet/minecraft/world/World;
         // Corpseflower: 231: new net/minecraft/util/BlockPos
         // Corpseflower: 234: dup
         // Corpseflower: 235: aload 2
         // Corpseflower: 236: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 239: aload 2
         // Corpseflower: 23a: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 23d: aload 2
         // Corpseflower: 23e: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 241: invokespecial net/minecraft/util/BlockPos.<init> (III)V
         // Corpseflower: 244: invokevirtual net/minecraft/world/World.getTileEntity (Lnet/minecraft/util/BlockPos;)Lnet/minecraft/tileentity/TileEntity;
         // Corpseflower: 247: astore 5
         // Corpseflower: 249: aload 5
         // Corpseflower: 24b: instanceof net/minecraft/tileentity/TileEntityCommandBlock
         // Corpseflower: 24e: ifeq 25b
         // Corpseflower: targets: block_53, block_48, exception -> block_96, exception -> block_99
      // Corpseflower: block_48:
         // Corpseflower: 251: aload 5
         // Corpseflower: 253: checkcast net/minecraft/tileentity/TileEntityCommandBlock
         // Corpseflower: 256: invokevirtual net/minecraft/tileentity/TileEntityCommandBlock.getCommandBlockLogic ()Lnet/minecraft/command/server/CommandBlockLogic;
         // Corpseflower: 259: astore 4
         // Corpseflower: targets: block_53, exception -> block_96, exception -> block_99
      // Corpseflower: block_50:
         // Corpseflower: 25e: iload 3
         // Corpseflower: 25f: bipush 1
         // Corpseflower: 260: if_icmpne 285
         // Corpseflower: targets: block_53, block_51
      // Corpseflower: block_51:
         // Corpseflower: 263: aload 0
         // Corpseflower: 264: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 267: getfield net/minecraft/entity/player/EntityPlayerMP.worldObj Lnet/minecraft/world/World;
         // Corpseflower: 26a: aload 2
         // Corpseflower: 26b: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 26e: invokevirtual net/minecraft/world/World.getEntityByID (I)Lnet/minecraft/entity/Entity;
         // Corpseflower: 271: astore 5
         // Corpseflower: 273: aload 5
         // Corpseflower: 275: instanceof net/minecraft/entity/EntityMinecartCommandBlock
         // Corpseflower: 278: ifeq 285
         // Corpseflower: targets: block_53, block_52, exception -> block_91, exception -> block_93
      // Corpseflower: block_52:
         // Corpseflower: 27b: aload 5
         // Corpseflower: 27d: checkcast net/minecraft/entity/EntityMinecartCommandBlock
         // Corpseflower: 280: invokevirtual net/minecraft/entity/EntityMinecartCommandBlock.getCommandBlockLogic ()Lnet/minecraft/command/server/CommandBlockLogic;
         // Corpseflower: 283: astore 4
         // Corpseflower: targets: block_53, exception -> block_91, exception -> block_93
      // Corpseflower: block_53:
         // Corpseflower: 285: aload 2
         // Corpseflower: 286: aload 2
         // Corpseflower: 287: invokevirtual net/minecraft/network/PacketBuffer.readableBytes ()I
         // Corpseflower: 28a: invokevirtual net/minecraft/network/PacketBuffer.readStringFromBuffer (I)Ljava/lang/String;
         // Corpseflower: 28d: astore 5
         // Corpseflower: 28f: aload 2
         // Corpseflower: 290: invokevirtual net/minecraft/network/PacketBuffer.readBoolean ()Z
         // Corpseflower: 293: istore 6
         // Corpseflower: 295: aload 4
         // Corpseflower: 297: ifnull 2d5
         // Corpseflower: targets: block_57, block_54, exception -> block_95, exception -> block_98
      // Corpseflower: block_54:
         // Corpseflower: 29a: aload 4
         // Corpseflower: 29c: aload 5
         // Corpseflower: 29e: invokevirtual net/minecraft/command/server/CommandBlockLogic.setCommand (Ljava/lang/String;)V
         // Corpseflower: 2a1: aload 4
         // Corpseflower: 2a3: iload 6
         // Corpseflower: 2a5: invokevirtual net/minecraft/command/server/CommandBlockLogic.setTrackOutput (Z)V
         // Corpseflower: 2a8: iload 6
         // Corpseflower: 2aa: ifne 2b6
         // Corpseflower: targets: block_56, block_55, exception -> block_95, exception -> block_98
      // Corpseflower: block_55:
         // Corpseflower: 2ad: aload 4
         // Corpseflower: 2af: aconst_null
         // Corpseflower: 2b0: checkcast net/minecraft/util/IChatComponent
         // Corpseflower: 2b3: invokevirtual net/minecraft/command/server/CommandBlockLogic.setLastOutput (Lnet/minecraft/util/IChatComponent;)V
         // Corpseflower: targets: block_56, exception -> block_95, exception -> block_98
      // Corpseflower: block_56:
         // Corpseflower: 2b6: aload 4
         // Corpseflower: 2b8: invokevirtual net/minecraft/command/server/CommandBlockLogic.updateCommand ()V
         // Corpseflower: 2bb: aload 0
         // Corpseflower: 2bc: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 2bf: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 2c2: dup
         // Corpseflower: 2c3: ldc_w "advMode.setCommand.success"
         // Corpseflower: 2c6: bipush 1
         // Corpseflower: 2c7: anewarray 4
         // Corpseflower: 2ca: dup
         // Corpseflower: 2cb: bipush 0
         // Corpseflower: 2cc: aload 5
         // Corpseflower: 2ce: aastore
         // Corpseflower: 2cf: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 2d2: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addChatMessage (Lnet/minecraft/util/IChatComponent;)V
         // Corpseflower: targets: block_57, exception -> block_95, exception -> block_98
      // Corpseflower: block_57:
         // Corpseflower: 2d5: aload 2
         // Corpseflower: 2d6: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 2d9: pop
         // Corpseflower: targets: block_110
      // Corpseflower: block_59:
         // Corpseflower: 2ea: aload 2
         // Corpseflower: 2eb: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 2ee: pop
         // Corpseflower: targets: block_110
      // Corpseflower: block_63:
         // Corpseflower: 2ff: aload 0
         // Corpseflower: 300: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 303: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 306: dup
         // Corpseflower: 307: ldc_w "advMode.notAllowed"
         // Corpseflower: 30a: bipush 0
         // Corpseflower: 30b: anewarray 4
         // Corpseflower: 30e: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 311: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addChatMessage (Lnet/minecraft/util/IChatComponent;)V
         // Corpseflower: targets: block_110
      // Corpseflower: block_64:
         // Corpseflower: 317: ldc_w "MC|Beacon"
         // Corpseflower: 31a: aload 1
         // Corpseflower: 31b: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: 31e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 321: ifeq 398
         // Corpseflower: targets: block_70, block_65
      // Corpseflower: block_65:
         // Corpseflower: 324: aload 0
         // Corpseflower: 325: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 328: getfield net/minecraft/entity/player/EntityPlayerMP.openContainer Lnet/minecraft/inventory/Container;
         // Corpseflower: 32b: instanceof net/minecraft/inventory/ContainerBeacon
         // Corpseflower: 32e: ifeq 3f5
         // Corpseflower: targets: block_110, block_66
      // Corpseflower: block_66:
         // Corpseflower: 331: aload 1
         // Corpseflower: 332: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 335: astore 2
         // Corpseflower: 336: aload 2
         // Corpseflower: 337: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 33a: istore 3
         // Corpseflower: 33b: aload 2
         // Corpseflower: 33c: invokevirtual net/minecraft/network/PacketBuffer.readInt ()I
         // Corpseflower: 33f: istore 4
         // Corpseflower: 341: aload 0
         // Corpseflower: 342: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 345: getfield net/minecraft/entity/player/EntityPlayerMP.openContainer Lnet/minecraft/inventory/Container;
         // Corpseflower: 348: checkcast net/minecraft/inventory/ContainerBeacon
         // Corpseflower: 34b: astore 5
         // Corpseflower: 34d: aload 5
         // Corpseflower: 34f: bipush 0
         // Corpseflower: 350: invokevirtual net/minecraft/inventory/ContainerBeacon.getSlot (I)Lnet/minecraft/inventory/Slot;
         // Corpseflower: 353: astore 6
         // Corpseflower: 355: aload 6
         // Corpseflower: 357: invokevirtual net/minecraft/inventory/Slot.getHasStack ()Z
         // Corpseflower: 35a: ifeq 385
         // Corpseflower: targets: block_110, block_67, exception -> block_94
      // Corpseflower: block_67:
         // Corpseflower: 35d: aload 6
         // Corpseflower: 35f: bipush 1
         // Corpseflower: 360: invokevirtual net/minecraft/inventory/Slot.decrStackSize (I)Lnet/minecraft/item/ItemStack;
         // Corpseflower: 363: pop
         // Corpseflower: 364: aload 5
         // Corpseflower: 366: invokevirtual net/minecraft/inventory/ContainerBeacon.func_180611_e ()Lnet/minecraft/inventory/IInventory;
         // Corpseflower: 369: astore 7
         // Corpseflower: 36b: aload 7
         // Corpseflower: 36d: bipush 1
         // Corpseflower: 36e: iload 3
         // Corpseflower: 36f: invokeinterface net/minecraft/inventory/IInventory.setField (II)V 3
         // Corpseflower: 374: aload 7
         // Corpseflower: 376: bipush 2
         // Corpseflower: 377: iload 4
         // Corpseflower: 379: invokeinterface net/minecraft/inventory/IInventory.setField (II)V 3
         // Corpseflower: 37e: aload 7
         // Corpseflower: 380: invokeinterface net/minecraft/inventory/IInventory.markDirty ()V 1
         // Corpseflower: targets: block_110, exception -> block_94
      // Corpseflower: block_70:
         // Corpseflower: 398: ldc_w "MC|ItemName"
         // Corpseflower: 39b: aload 1
         // Corpseflower: 39c: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getChannelName ()Ljava/lang/String;
         // Corpseflower: 39f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3a2: ifeq 3f5
         // Corpseflower: targets: block_110, block_71
      // Corpseflower: block_71:
         // Corpseflower: 3a5: aload 0
         // Corpseflower: 3a6: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 3a9: getfield net/minecraft/entity/player/EntityPlayerMP.openContainer Lnet/minecraft/inventory/Container;
         // Corpseflower: 3ac: instanceof net/minecraft/inventory/ContainerRepair
         // Corpseflower: 3af: ifeq 3f5
         // Corpseflower: targets: block_110, block_72
      // Corpseflower: block_72:
         // Corpseflower: 3b2: aload 0
         // Corpseflower: 3b3: getfield net/minecraft/network/NetHandlerPlayServer.playerEntity Lnet/minecraft/entity/player/EntityPlayerMP;
         // Corpseflower: 3b6: getfield net/minecraft/entity/player/EntityPlayerMP.openContainer Lnet/minecraft/inventory/Container;
         // Corpseflower: 3b9: checkcast net/minecraft/inventory/ContainerRepair
         // Corpseflower: 3bc: astore 2
         // Corpseflower: 3bd: aload 1
         // Corpseflower: 3be: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 3c1: ifnull 3ee
         // Corpseflower: targets: block_109, block_108
      // Corpseflower: block_73:
         // Corpseflower: 3c4: aload 1
         // Corpseflower: 3c5: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 3c8: invokevirtual net/minecraft/network/PacketBuffer.readableBytes ()I
         // Corpseflower: 3cb: bipush 1
         // Corpseflower: 3cc: if_icmplt 3ee
         // Corpseflower: targets: block_109, block_74
      // Corpseflower: block_74:
         // Corpseflower: 3cf: aload 1
         // Corpseflower: 3d0: invokevirtual net/minecraft/network/play/client/C17PacketCustomPayload.getBufferData ()Lnet/minecraft/network/PacketBuffer;
         // Corpseflower: 3d3: sipush 32767
         // Corpseflower: 3d6: invokevirtual net/minecraft/network/PacketBuffer.readStringFromBuffer (I)Ljava/lang/String;
         // Corpseflower: 3d9: invokestatic net/minecraft/util/ChatAllowedCharacters.filterAllowedCharacters (Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 3dc: astore 3
         // Corpseflower: 3dd: aload 3
         // Corpseflower: 3de: invokevirtual java/lang/String.length ()I
         // Corpseflower: 3e1: bipush 30
         // Corpseflower: 3e3: if_icmpgt 3eb
         // Corpseflower: targets: block_110, block_75
      // Corpseflower: block_75:
         // Corpseflower: 3e6: aload 2
         // Corpseflower: 3e7: aload 3
         // Corpseflower: 3e8: invokevirtual net/minecraft/inventory/ContainerRepair.updateItemName (Ljava/lang/String;)V
         // Corpseflower: targets: block_110
      // Corpseflower: block_77:
         // Corpseflower: 3ee: aload 2
         // Corpseflower: 3ef: ldc_w ""
         // Corpseflower: 3f2: invokevirtual net/minecraft/inventory/ContainerRepair.updateItemName (Ljava/lang/String;)V
         // Corpseflower: targets: block_110
      // Corpseflower: block_78:
         // Corpseflower: 3f5: return
         // Corpseflower: targets: exit
      // Corpseflower: block_81:
         // Corpseflower: 95: astore 3
         // Corpseflower: 96: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 99: ldc_w "Couldn't handle book info"
         // Corpseflower: 9c: aload 3
         // Corpseflower: 9d: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_14, exception -> block_102
      // Corpseflower: block_84:
         // Corpseflower: a8: astore 5
         // Corpseflower: aa: aload 2
         // Corpseflower: ab: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: ae: pop
         // Corpseflower: af: aload 5
         // Corpseflower: b1: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_86:
         // Corpseflower: 172: astore 3
         // Corpseflower: 173: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 176: ldc_w "Couldn't sign book"
         // Corpseflower: 179: aload 3
         // Corpseflower: 17a: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_31, exception -> block_105
      // Corpseflower: block_89:
         // Corpseflower: 185: astore 6
         // Corpseflower: 187: aload 2
         // Corpseflower: 188: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 18b: pop
         // Corpseflower: 18c: aload 6
         // Corpseflower: 18e: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_90:
         // Corpseflower: 1bf: astore 2
         // Corpseflower: 1c0: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 1c3: ldc_w "Couldn't select trade"
         // Corpseflower: 1c6: aload 2
         // Corpseflower: 1c7: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_110
      // Corpseflower: block_91:
         // Corpseflower: 2dd: astore 3
         // Corpseflower: 2de: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 2e1: ldc_w "Couldn't set command block"
         // Corpseflower: 2e4: aload 3
         // Corpseflower: 2e5: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_114, exception -> block_97
      // Corpseflower: block_93:
         // Corpseflower: 2f2: astore 7
         // Corpseflower: 2f4: aload 2
         // Corpseflower: 2f5: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 2f8: pop
         // Corpseflower: 2f9: aload 7
         // Corpseflower: 2fb: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_94:
         // Corpseflower: 388: astore 2
         // Corpseflower: 389: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 38c: ldc_w "Couldn't set beacon"
         // Corpseflower: 38f: aload 2
         // Corpseflower: 390: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_110
      // Corpseflower: block_95:
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't set command block"
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_114, exception -> block_93
      // Corpseflower: block_96:
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't set command block"
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_114, exception -> block_93
      // Corpseflower: block_97:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_98:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_99:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_100:
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't sign book"
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_31, exception -> block_89
      // Corpseflower: block_101:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_102:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_103:
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: getstatic net/minecraft/network/NetHandlerPlayServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't handle book info"
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_14, exception -> block_102
      // Corpseflower: block_104:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_105:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/network/PacketBuffer.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_106:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 12
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_107, block_73, block_77, block_78
      // Corpseflower: block_107:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_108
      // Corpseflower: block_108:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 12
         // Corpseflower: targets: block_106
      // Corpseflower: block_109:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 12
         // Corpseflower: targets: block_106
      // Corpseflower: block_110:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 12
         // Corpseflower: targets: block_106
      // Corpseflower: block_111:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 17
         // Corpseflower: 0: lookupswitch -9 7 0 -8 1 -7 2 -6 3 -5 4 -4 5 -3 6 -2
         // Corpseflower: targets: block_112, block_44, block_59, block_63, block_64, block_73, block_77, block_78
      // Corpseflower: block_112:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_113
      // Corpseflower: block_113:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_114:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_115:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_116:
         // Corpseflower: 0: iconst_3
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_117:
         // Corpseflower: 0: iconst_4
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_118:
         // Corpseflower: 0: iconst_5
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      // Corpseflower: block_119:
         // Corpseflower: 0: bipush 6
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_111
      throw new IllegalStateException("Corpseflower linearized fallback");
   }
}
