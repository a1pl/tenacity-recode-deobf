package net.minecraft.entity.player;

import a.modules.impl.render.C359;
import a.core.event.C38;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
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
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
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

   public EntityPlayerMP(MinecraftServer var1, WorldServer var2, GameProfile var3, ItemInWorldManager var4) {
      super(var2, var3);
      var4.thisPlayerMP = this;
      this.theItemInWorldManager = var4;
      BlockPos var5 = var2.getSpawnPoint();
      if (!var2.provider.getHasNoSky() && var2.getWorldInfo().getGameType() != WorldSettings.GameType.ADVENTURE) {
         int var6 = Math.max(5, var1.getSpawnProtectionSize() - 6);
         int var7 = MathHelper.floor_double(var2.getWorldBorder().getClosestDistance(var5.getX(), var5.getZ()));
         if (var7 < var6) {
            var6 = var7;
         }

         if (var7 <= 1) {
            var6 = 1;
         }

         var5 = var2.getTopSolidOrLiquidBlock(var5.add(this.rand.nextInt(var6 * 2) - var6, 0, this.rand.nextInt(var6 * 2) - var6));
      }

      this.mcServer = var1;
      this.statsFile = var1.getConfigurationManager().getPlayerStatsFile(this);
      this.stepHeight = 0.0F;
      this.moveToBlockPosAndAngles(var5, 0.0F, 0.0F);

      while (!var2.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty() && this.posY < 255.0) {
         this.setPosition(this.posX, this.posY + 1.0, this.posZ);
      }
   }

   @Override
   public void readEntityFromNBT(NBTTagCompound var1) {
      super.readEntityFromNBT(var1);
      if (var1.hasKey("playerGameType", 99)) {
         if (MinecraftServer.getServer().getForceGamemode()) {
            this.theItemInWorldManager.setGameType(MinecraftServer.getServer().getGameType());
         } else {
            this.theItemInWorldManager.setGameType(WorldSettings.GameType.getByID(var1.getInteger("playerGameType")));
         }
      }
   }

   @Override
   public void writeEntityToNBT(NBTTagCompound var1) {
      super.writeEntityToNBT(var1);
      var1.setInteger("playerGameType", this.theItemInWorldManager.getGameType().getID());
   }

   @Override
   public void addExperienceLevel(int var1) {
      super.addExperienceLevel(var1);
      this.lastExperience = -1;
   }

   @Override
   public void removeExperienceLevel(int var1) {
      super.removeExperienceLevel(var1);
      this.lastExperience = -1;
   }

   public void addSelfToInternalCraftingInventory() {
      this.openContainer.onCraftGuiOpened(this);
   }

   @Override
   public void sendEnterCombat() {
      super.sendEnterCombat();
      this.playerNetServerHandler.sendPacket(new S42PacketCombatEvent(this.getCombatTracker(), S42PacketCombatEvent.Event.ENTER_COMBAT));
   }

   @Override
   public void sendEndCombat() {
      super.sendEndCombat();
      this.playerNetServerHandler.sendPacket(new S42PacketCombatEvent(this.getCombatTracker(), S42PacketCombatEvent.Event.END_COMBAT));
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
                           .getTileEntitiesIn(var10.chunkXPos * 16, 0, var10.chunkZPos * 16, var10.chunkXPos * 16 + 16, 256, var10.chunkZPos * 16 + 16)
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
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: invokespecial net/minecraft/entity/player/EntityPlayer.onUpdate ()V
         // Corpseflower: 4: bipush 0
         // Corpseflower: 5: istore 1
         // Corpseflower: targets: block_2, exception -> block_31
      // Corpseflower: block_2:
         // Corpseflower: 6: iload 1
         // Corpseflower: 7: aload 0
         // Corpseflower: 8: getfield net/minecraft/entity/player/EntityPlayerMP.inventory Lnet/minecraft/entity/player/InventoryPlayer;
         // Corpseflower: b: invokevirtual net/minecraft/entity/player/InventoryPlayer.getSizeInventory ()I
         // Corpseflower: e: if_icmpge 4b
         // Corpseflower: targets: block_8, block_3, exception -> block_32
      // Corpseflower: block_3:
         // Corpseflower: 11: aload 0
         // Corpseflower: 12: getfield net/minecraft/entity/player/EntityPlayerMP.inventory Lnet/minecraft/entity/player/InventoryPlayer;
         // Corpseflower: 15: iload 1
         // Corpseflower: 16: invokevirtual net/minecraft/entity/player/InventoryPlayer.getStackInSlot (I)Lnet/minecraft/item/ItemStack;
         // Corpseflower: 19: astore 2
         // Corpseflower: 1a: aload 2
         // Corpseflower: 1b: ifnull 45
         // Corpseflower: targets: block_7, block_4, exception -> block_32
      // Corpseflower: block_4:
         // Corpseflower: 1e: aload 2
         // Corpseflower: 1f: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 22: invokevirtual net/minecraft/item/Item.isMap ()Z
         // Corpseflower: 25: ifeq 45
         // Corpseflower: targets: block_7, block_5, exception -> block_32
      // Corpseflower: block_5:
         // Corpseflower: 28: aload 2
         // Corpseflower: 29: invokevirtual net/minecraft/item/ItemStack.getItem ()Lnet/minecraft/item/Item;
         // Corpseflower: 2c: checkcast net/minecraft/item/ItemMapBase
         // Corpseflower: 2f: aload 2
         // Corpseflower: 30: aload 0
         // Corpseflower: 31: getfield net/minecraft/entity/player/EntityPlayerMP.worldObj Lnet/minecraft/world/World;
         // Corpseflower: 34: aload 0
         // Corpseflower: 35: invokevirtual net/minecraft/item/ItemMapBase.createMapDataPacket (Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/network/Packet;
         // Corpseflower: 38: astore 3
         // Corpseflower: 39: aload 3
         // Corpseflower: 3a: ifnull 45
         // Corpseflower: targets: block_7, block_6, exception -> block_32
      // Corpseflower: block_6:
         // Corpseflower: 3d: aload 0
         // Corpseflower: 3e: getfield net/minecraft/entity/player/EntityPlayerMP.playerNetServerHandler Lnet/minecraft/network/NetHandlerPlayServer;
         // Corpseflower: 41: aload 3
         // Corpseflower: 42: invokevirtual net/minecraft/network/NetHandlerPlayServer.sendPacket (Lnet/minecraft/network/Packet;)V
         // Corpseflower: targets: block_7, exception -> block_32
      // Corpseflower: block_7:
         // Corpseflower: 45: iinc 1 1
         // Corpseflower: targets: block_2
      // Corpseflower: block_8:
         // Corpseflower: 4b: aload 0
         // Corpseflower: 4c: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getHealth ()F
         // Corpseflower: 4f: aload 0
         // Corpseflower: 50: getfield net/minecraft/entity/player/EntityPlayerMP.lastHealth F
         // Corpseflower: 53: fcmpl
         // Corpseflower: 54: ifne 7d
         // Corpseflower: targets: block_14, block_9, exception -> block_32
      // Corpseflower: block_9:
         // Corpseflower: 57: aload 0
         // Corpseflower: 58: getfield net/minecraft/entity/player/EntityPlayerMP.lastFoodLevel I
         // Corpseflower: 5b: aload 0
         // Corpseflower: 5c: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: 5f: invokevirtual net/minecraft/util/FoodStats.getFoodLevel ()I
         // Corpseflower: 62: if_icmpne 7d
         // Corpseflower: targets: block_14, block_10, exception -> block_32
      // Corpseflower: block_10:
         // Corpseflower: 65: aload 0
         // Corpseflower: 66: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: 69: invokevirtual net/minecraft/util/FoodStats.getSaturationLevel ()F
         // Corpseflower: 6c: fconst_0
         // Corpseflower: 6d: fcmpl
         // Corpseflower: 6e: ifne 75
         // Corpseflower: targets: block_12, block_11, exception -> block_32
      // Corpseflower: block_11:
         // Corpseflower: 71: bipush 1
         // Corpseflower: targets: block_13
      // Corpseflower: block_12:
         // Corpseflower: 75: bipush 0
         // Corpseflower: targets: block_13
      // Corpseflower: block_13:
         // Corpseflower: 76: aload 0
         // Corpseflower: 77: getfield net/minecraft/entity/player/EntityPlayerMP.wasHungry Z
         // Corpseflower: 7a: if_icmpeq c5
         // Corpseflower: targets: block_18, block_14, exception -> block_33
      // Corpseflower: block_14:
         // Corpseflower: 7d: aload 0
         // Corpseflower: 7e: getfield net/minecraft/entity/player/EntityPlayerMP.playerNetServerHandler Lnet/minecraft/network/NetHandlerPlayServer;
         // Corpseflower: 81: new net/minecraft/network/play/server/S06PacketUpdateHealth
         // Corpseflower: 84: dup
         // Corpseflower: 85: aload 0
         // Corpseflower: 86: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getHealth ()F
         // Corpseflower: 89: aload 0
         // Corpseflower: 8a: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: 8d: invokevirtual net/minecraft/util/FoodStats.getFoodLevel ()I
         // Corpseflower: 90: aload 0
         // Corpseflower: 91: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: 94: invokevirtual net/minecraft/util/FoodStats.getSaturationLevel ()F
         // Corpseflower: 97: invokespecial net/minecraft/network/play/server/S06PacketUpdateHealth.<init> (FIF)V
         // Corpseflower: 9a: invokevirtual net/minecraft/network/NetHandlerPlayServer.sendPacket (Lnet/minecraft/network/Packet;)V
         // Corpseflower: 9d: aload 0
         // Corpseflower: 9e: aload 0
         // Corpseflower: 9f: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getHealth ()F
         // Corpseflower: a2: putfield net/minecraft/entity/player/EntityPlayerMP.lastHealth F
         // Corpseflower: a5: aload 0
         // Corpseflower: a6: aload 0
         // Corpseflower: a7: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: aa: invokevirtual net/minecraft/util/FoodStats.getFoodLevel ()I
         // Corpseflower: ad: putfield net/minecraft/entity/player/EntityPlayerMP.lastFoodLevel I
         // Corpseflower: b0: aload 0
         // Corpseflower: b1: aload 0
         // Corpseflower: b2: getfield net/minecraft/entity/player/EntityPlayerMP.foodStats Lnet/minecraft/util/FoodStats;
         // Corpseflower: b5: invokevirtual net/minecraft/util/FoodStats.getSaturationLevel ()F
         // Corpseflower: b8: fconst_0
         // Corpseflower: b9: fcmpl
         // Corpseflower: ba: ifne c1
         // Corpseflower: targets: block_16, block_15, exception -> block_35
      // Corpseflower: block_15:
         // Corpseflower: bd: bipush 1
         // Corpseflower: targets: block_17
      // Corpseflower: block_16:
         // Corpseflower: c1: bipush 0
         // Corpseflower: targets: block_17
      // Corpseflower: block_17:
         // Corpseflower: c2: putfield net/minecraft/entity/player/EntityPlayerMP.wasHungry Z
         // Corpseflower: targets: block_18, exception -> block_31
      // Corpseflower: block_18:
         // Corpseflower: c5: aload 0
         // Corpseflower: c6: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getHealth ()F
         // Corpseflower: c9: aload 0
         // Corpseflower: ca: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getAbsorptionAmount ()F
         // Corpseflower: cd: fadd
         // Corpseflower: ce: aload 0
         // Corpseflower: cf: getfield net/minecraft/entity/player/EntityPlayerMP.combinedHealth F
         // Corpseflower: d2: fcmpl
         // Corpseflower: d3: ifeq 123
         // Corpseflower: targets: block_22, block_19, exception -> block_34
      // Corpseflower: block_19:
         // Corpseflower: d6: aload 0
         // Corpseflower: d7: aload 0
         // Corpseflower: d8: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getHealth ()F
         // Corpseflower: db: aload 0
         // Corpseflower: dc: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getAbsorptionAmount ()F
         // Corpseflower: df: fadd
         // Corpseflower: e0: putfield net/minecraft/entity/player/EntityPlayerMP.combinedHealth F
         // Corpseflower: e3: aload 0
         // Corpseflower: e4: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getWorldScoreboard ()Lnet/minecraft/scoreboard/Scoreboard;
         // Corpseflower: e7: getstatic net/minecraft/scoreboard/IScoreObjectiveCriteria.health Lnet/minecraft/scoreboard/IScoreObjectiveCriteria;
         // Corpseflower: ea: invokevirtual net/minecraft/scoreboard/Scoreboard.getObjectivesFromCriteria (Lnet/minecraft/scoreboard/IScoreObjectiveCriteria;)Ljava/util/Collection;
         // Corpseflower: ed: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
         // Corpseflower: f2: astore 1
         // Corpseflower: targets: block_20, exception -> block_34
      // Corpseflower: block_20:
         // Corpseflower: f3: aload 1
         // Corpseflower: f4: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: f9: ifeq 123
         // Corpseflower: targets: block_22, block_21, exception -> block_34
      // Corpseflower: block_21:
         // Corpseflower: 0fc: aload 1
         // Corpseflower: 0fd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 102: checkcast net/minecraft/scoreboard/ScoreObjective
         // Corpseflower: 105: astore 2
         // Corpseflower: 106: aload 0
         // Corpseflower: 107: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getWorldScoreboard ()Lnet/minecraft/scoreboard/Scoreboard;
         // Corpseflower: 10a: aload 0
         // Corpseflower: 10b: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getName ()Ljava/lang/String;
         // Corpseflower: 10e: aload 2
         // Corpseflower: 10f: invokevirtual net/minecraft/scoreboard/Scoreboard.getValueFromObjective (Ljava/lang/String;Lnet/minecraft/scoreboard/ScoreObjective;)Lnet/minecraft/scoreboard/Score;
         // Corpseflower: 112: bipush 1
         // Corpseflower: 113: anewarray 4
         // Corpseflower: 116: dup
         // Corpseflower: 117: bipush 0
         // Corpseflower: 118: aload 0
         // Corpseflower: 119: aastore
         // Corpseflower: 11a: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
         // Corpseflower: 11d: invokevirtual net/minecraft/scoreboard/Score.func_96651_a (Ljava/util/List;)V
         // Corpseflower: targets: block_20, exception -> block_34
      // Corpseflower: block_22:
         // Corpseflower: 123: aload 0
         // Corpseflower: 124: getfield net/minecraft/entity/player/EntityPlayerMP.experienceTotal I
         // Corpseflower: 127: aload 0
         // Corpseflower: 128: getfield net/minecraft/entity/player/EntityPlayerMP.lastExperience I
         // Corpseflower: 12b: if_icmpeq 150
         // Corpseflower: targets: block_24, block_23, exception -> block_34
      // Corpseflower: block_23:
         // Corpseflower: 12e: aload 0
         // Corpseflower: 12f: aload 0
         // Corpseflower: 130: getfield net/minecraft/entity/player/EntityPlayerMP.experienceTotal I
         // Corpseflower: 133: putfield net/minecraft/entity/player/EntityPlayerMP.lastExperience I
         // Corpseflower: 136: aload 0
         // Corpseflower: 137: getfield net/minecraft/entity/player/EntityPlayerMP.playerNetServerHandler Lnet/minecraft/network/NetHandlerPlayServer;
         // Corpseflower: 13a: new net/minecraft/network/play/server/S1FPacketSetExperience
         // Corpseflower: 13d: dup
         // Corpseflower: 13e: aload 0
         // Corpseflower: 13f: getfield net/minecraft/entity/player/EntityPlayerMP.experience F
         // Corpseflower: 142: aload 0
         // Corpseflower: 143: getfield net/minecraft/entity/player/EntityPlayerMP.experienceTotal I
         // Corpseflower: 146: aload 0
         // Corpseflower: 147: getfield net/minecraft/entity/player/EntityPlayerMP.experienceLevel I
         // Corpseflower: 14a: invokespecial net/minecraft/network/play/server/S1FPacketSetExperience.<init> (FII)V
         // Corpseflower: 14d: invokevirtual net/minecraft/network/NetHandlerPlayServer.sendPacket (Lnet/minecraft/network/Packet;)V
         // Corpseflower: targets: block_24, exception -> block_34
      // Corpseflower: block_24:
         // Corpseflower: 150: aload 0
         // Corpseflower: 151: getfield net/minecraft/entity/player/EntityPlayerMP.ticksExisted I
         // Corpseflower: 154: bipush 20
         // Corpseflower: 156: irem
         // Corpseflower: 157: bipush 5
         // Corpseflower: 158: imul
         // Corpseflower: 159: ifne 16d
         // Corpseflower: targets: block_29, block_25, exception -> block_34
      // Corpseflower: block_25:
         // Corpseflower: 15c: aload 0
         // Corpseflower: 15d: invokevirtual net/minecraft/entity/player/EntityPlayerMP.getStatFile ()Lnet/minecraft/stats/StatisticsFile;
         // Corpseflower: 160: getstatic net/minecraft/stats/AchievementList.exploreAllBiomes Lnet/minecraft/stats/Achievement;
         // Corpseflower: 163: invokevirtual net/minecraft/stats/StatisticsFile.hasAchievementUnlocked (Lnet/minecraft/stats/Achievement;)Z
         // Corpseflower: 166: ifne 16d
         // Corpseflower: targets: block_29, block_26, exception -> block_34
      // Corpseflower: block_26:
         // Corpseflower: 169: aload 0
         // Corpseflower: 16a: invokevirtual net/minecraft/entity/player/EntityPlayerMP.updateBiomesExplored ()V
         // Corpseflower: targets: block_29, exception -> block_34
      // Corpseflower: block_29:
         // Corpseflower: 18f: return
         // Corpseflower: targets: exit
      // Corpseflower: block_31:
         // Corpseflower: 170: astore 1
         // Corpseflower: 171: aload 1
         // Corpseflower: 172: ldc_w "Ticking player"
         // Corpseflower: 175: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 178: astore 2
         // Corpseflower: 179: aload 2
         // Corpseflower: 17a: ldc_w "Player being ticked"
         // Corpseflower: 17d: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 180: astore 3
         // Corpseflower: 181: aload 0
         // Corpseflower: 182: aload 3
         // Corpseflower: 183: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 186: new net/minecraft/util/ReportedException
         // Corpseflower: 189: dup
         // Corpseflower: 18a: aload 2
         // Corpseflower: 18b: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 18e: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_32:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: ldc_w "Ticking player"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: ldc_w "Player being ticked"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_33:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: ldc_w "Ticking player"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: ldc_w "Player being ticked"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_34:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: ldc_w "Ticking player"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: ldc_w "Player being ticked"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_35:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: ldc_w "Ticking player"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: ldc_w "Player being ticked"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual net/minecraft/entity/player/EntityPlayerMP.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   protected void updateBiomesExplored() {
      BiomeGenBase var1 = this.worldObj.getBiomeGenForCoords(new BlockPos(MathHelper.floor_double(this.posX), 0, MathHelper.floor_double(this.posZ)));
      String var2 = var1.biomeName;
      JsonSerializableSet var3 = this.getStatFile().func_150870_b(AchievementList.exploreAllBiomes);
      if (var3 == null) {
         var3 = this.getStatFile().func_150872_a(AchievementList.exploreAllBiomes, new JsonSerializableSet());
      }

      var3.add(var2);
      if (this.getStatFile().canUnlockAchievement(AchievementList.exploreAllBiomes) && var3.size() >= BiomeGenBase.explorationBiomesList.size()) {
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
   public void onDeath(DamageSource var1) {
      if (this.worldObj.getGameRules().getBoolean("showDeathMessages")) {
         Team var2 = this.getTeam();
         if (var2 == null || var2.getDeathMessageVisibility() == Team.EnumVisible.ALWAYS) {
            this.mcServer.getConfigurationManager().sendChatMsg(this.getCombatTracker().getDeathMessage());
         } else if (var2.getDeathMessageVisibility() == Team.EnumVisible.HIDE_FOR_OTHER_TEAMS) {
            this.mcServer.getConfigurationManager().sendMessageToAllTeamMembers(this, this.getCombatTracker().getDeathMessage());
         } else if (var2.getDeathMessageVisibility() == Team.EnumVisible.HIDE_FOR_OWN_TEAM) {
            this.mcServer.getConfigurationManager().sendMessageToTeamOrEvryPlayer(this, this.getCombatTracker().getDeathMessage());
         }
      }

      if (!this.worldObj.getGameRules().getBoolean("keepInventory")) {
         this.inventory.dropAllItems();
      }

      for (ScoreObjective var3 : this.worldObj.getScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.deathCount)) {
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
         C359.INSTANCE.getEventProtocol().handleEvent(new C38(this, var1));
      }

      this.triggerAchievement(StatList.deathsStat);
      this.func_175145_a(StatList.timeSinceDeathStat);
      this.getCombatTracker().reset();
   }

   @Override
   public boolean attackEntityFrom(DamageSource var1, float var2) {
      if (this.isEntityInvulnerable(var1)) {
         return false;
      } else {
         boolean var3 = this.mcServer.isDedicatedServer() && this.canPlayersAttack() && "fall".equals(var1.damageType);
         if (!var3 && this.respawnInvulnerabilityTicks > 0 && var1 != DamageSource.outOfWorld) {
            return false;
         } else {
            if (var1 instanceof EntityDamageSource) {
               Entity var4 = var1.getEntity();
               if (var4 instanceof EntityPlayer && !this.canAttackPlayer((EntityPlayer)var4)) {
                  return false;
               }

               if (var4 instanceof EntityArrow) {
                  EntityArrow var5 = (EntityArrow)var4;
                  if (var5.shootingEntity instanceof EntityPlayer && !this.canAttackPlayer((EntityPlayer)var5.shootingEntity)) {
                     return false;
                  }
               }
            }

            return super.attackEntityFrom(var1, var2);
         }
      }
   }

   @Override
   public boolean canAttackPlayer(EntityPlayer var1) {
      return !this.canPlayersAttack() ? false : super.canAttackPlayer(var1);
   }

   private boolean canPlayersAttack() {
      return this.mcServer.isPVPEnabled();
   }

   @Override
   public void travelToDimension(int var1) {
      if (this.dimension == 1 && var1 == 1) {
         this.triggerAchievement(AchievementList.theEnd2);
         this.worldObj.removeEntity(this);
         this.playerConqueredTheEnd = true;
         this.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(4, 0.0F));
      } else {
         if (this.dimension == 0 && var1 == 1) {
            this.triggerAchievement(AchievementList.theEnd);
            BlockPos var2 = this.mcServer.worldServerForDimension(var1).getSpawnCoordinate();
            if (var2 != null) {
               this.playerNetServerHandler.setPlayerLocation(var2.getX(), var2.getY(), var2.getZ(), 0.0F, 0.0F);
            }

            var1 = 1;
         } else {
            this.triggerAchievement(AchievementList.portal);
         }

         this.mcServer.getConfigurationManager().transferPlayerToDimension(this, var1);
         this.lastExperience = -1;
         this.lastHealth = -1.0F;
         this.lastFoodLevel = -1;
      }
   }

   @Override
   public boolean isSpectatedByPlayer(EntityPlayerMP var1) {
      return var1.isSpectator() ? this.getSpectatingEntity() == this : (this.isSpectator() ? false : super.isSpectatedByPlayer(var1));
   }

   private void sendTileEntityUpdate(TileEntity var1) {
      if (var1 != null) {
         Packet var2 = var1.getDescriptionPacket();
         if (var2 != null) {
            this.playerNetServerHandler.sendPacket(var2);
         }
      }
   }

   @Override
   public void onItemPickup(Entity var1, int var2) {
      super.onItemPickup(var1, var2);
      this.openContainer.detectAndSendChanges();
   }

   @Override
   public EntityPlayer.EnumStatus trySleep(BlockPos var1) {
      EntityPlayer.EnumStatus var2 = super.trySleep(var1);
      if (var2 == EntityPlayer.EnumStatus.OK) {
         S0APacketUseBed var3 = new S0APacketUseBed(this, var1);
         this.getServerForPlayer().getEntityTracker().sendToAllTrackingEntity(this, var3);
         this.playerNetServerHandler.setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
         this.playerNetServerHandler.sendPacket(var3);
      }

      return var2;
   }

   @Override
   public void wakeUpPlayer(boolean var1, boolean var2, boolean var3) {
      if (this.isPlayerSleeping()) {
         this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(this, 2));
      }

      super.wakeUpPlayer(var1, var2, var3);
      if (this.playerNetServerHandler != null) {
         this.playerNetServerHandler.setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
      }
   }

   @Override
   public void mountEntity(Entity var1) {
      Entity var2 = this.ridingEntity;
      super.mountEntity(var1);
      if (var1 != var2) {
         this.playerNetServerHandler.sendPacket(new S1BPacketEntityAttach(0, this, this.ridingEntity));
         this.playerNetServerHandler.setPlayerLocation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
      }
   }

   @Override
   protected void updateFallState(double var1, boolean var3, Block var4, BlockPos var5) {
   }

   public void handleFalling(double var1, boolean var3) {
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

      super.updateFallState(var1, var3, var8, var7);
   }

   @Override
   public void openEditSign(TileEntitySign var1) {
      var1.setPlayer(this);
      this.playerNetServerHandler.sendPacket(new S36PacketSignEditorOpen(var1.getPos()));
   }

   private void getNextWindowId() {
      this.currentWindowId = this.currentWindowId % 100 + 1;
   }

   @Override
   public void displayGui(IInteractionObject var1) {
      this.getNextWindowId();
      this.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(this.currentWindowId, var1.getGuiID(), var1.getDisplayName()));
      this.openContainer = var1.createContainer(this.inventory, this);
      this.openContainer.windowId = this.currentWindowId;
      this.openContainer.onCraftGuiOpened(this);
   }

   @Override
   public void displayGUIChest(IInventory var1) {
      if (this.openContainer != this.inventoryContainer) {
         this.closeScreen();
      }

      if (var1 instanceof ILockableContainer) {
         ILockableContainer var2 = (ILockableContainer)var1;
         if (var2.isLocked() && !this.canOpen(var2.getLockCode()) && !this.isSpectator()) {
            this.playerNetServerHandler.sendPacket(new S02PacketChat(new ChatComponentTranslation("container.isLocked", var1.getDisplayName()), (byte)2));
            this.playerNetServerHandler.sendPacket(new S29PacketSoundEffect("random.door_close", this.posX, this.posY, this.posZ, 1.0F, 1.0F));
            return;
         }
      }

      this.getNextWindowId();
      if (var1 instanceof IInteractionObject) {
         this.playerNetServerHandler
            .sendPacket(new S2DPacketOpenWindow(this.currentWindowId, ((IInteractionObject)var1).getGuiID(), var1.getDisplayName(), var1.getSizeInventory()));
         this.openContainer = ((IInteractionObject)var1).createContainer(this.inventory, this);
      } else {
         this.playerNetServerHandler
            .sendPacket(new S2DPacketOpenWindow(this.currentWindowId, "minecraft:container", var1.getDisplayName(), var1.getSizeInventory()));
         this.openContainer = new ContainerChest(this.inventory, var1, this);
      }

      this.openContainer.windowId = this.currentWindowId;
      this.openContainer.onCraftGuiOpened(this);
   }

   @Override
   public void displayVillagerTradeGui(IMerchant var1) {
      this.getNextWindowId();
      this.openContainer = new ContainerMerchant(this.inventory, var1, this.worldObj);
      this.openContainer.windowId = this.currentWindowId;
      this.openContainer.onCraftGuiOpened(this);
      InventoryMerchant var2 = ((ContainerMerchant)this.openContainer).getMerchantInventory();
      IChatComponent var3 = var1.getDisplayName();
      this.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(this.currentWindowId, "minecraft:villager", var3, var2.getSizeInventory()));
      MerchantRecipeList var4 = var1.getRecipes(this);
      if (var4 != null) {
         PacketBuffer var5 = new PacketBuffer(Unpooled.buffer());
         var5.writeInt(this.currentWindowId);
         var4.writeToBuf(var5);
         this.playerNetServerHandler.sendPacket(new S3FPacketCustomPayload("MC|TrList", var5));
      }
   }

   @Override
   public void displayGUIHorse(EntityHorse var1, IInventory var2) {
      if (this.openContainer != this.inventoryContainer) {
         this.closeScreen();
      }

      this.getNextWindowId();
      this.playerNetServerHandler
         .sendPacket(new S2DPacketOpenWindow(this.currentWindowId, "EntityHorse", var2.getDisplayName(), var2.getSizeInventory(), var1.getEntityId()));
      this.openContainer = new ContainerHorseInventory(this.inventory, var2, var1, this);
      this.openContainer.windowId = this.currentWindowId;
      this.openContainer.onCraftGuiOpened(this);
   }

   @Override
   public void displayGUIBook(ItemStack var1) {
      Item var2 = var1.getItem();
      if (var2 == Items.written_book) {
         this.playerNetServerHandler.sendPacket(new S3FPacketCustomPayload("MC|BOpen", new PacketBuffer(Unpooled.buffer())));
      }
   }

   @Override
   public void sendSlotContents(Container var1, int var2, ItemStack var3) {
      if (!(var1.getSlot(var2) instanceof SlotCrafting) && !this.isChangingQuantityOnly) {
         this.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(var1.windowId, var2, var3));
      }
   }

   public void sendContainerToPlayer(Container var1) {
      this.updateCraftingInventory(var1, var1.getInventory());
   }

   @Override
   public void updateCraftingInventory(Container var1, List<ItemStack> var2) {
      this.playerNetServerHandler.sendPacket(new S30PacketWindowItems(var1.windowId, var2));
      this.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(-1, -1, this.inventory.getItemStack()));
   }

   @Override
   public void sendProgressBarUpdate(Container var1, int var2, int var3) {
      this.playerNetServerHandler.sendPacket(new S31PacketWindowProperty(var1.windowId, var2, var3));
   }

   @Override
   public void sendAllWindowProperties(Container var1, IInventory var2) {
      for (int var3 = 0; var3 < var2.getFieldCount(); var3++) {
         this.playerNetServerHandler.sendPacket(new S31PacketWindowProperty(var1.windowId, var3, var2.getField(var3)));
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

   public void setEntityActionState(float var1, float var2, boolean var3, boolean var4) {
      if (this.ridingEntity != null) {
         if (var1 >= -1.0F && var1 <= 1.0F) {
            this.moveStrafing = var1;
         }

         if (var2 >= -1.0F && var2 <= 1.0F) {
            this.moveForward = var2;
         }

         this.isJumping = var3;
         this.setSneaking(var4);
      }
   }

   @Override
   public void addStat(StatBase var1, int var2) {
      if (var1 != null) {
         this.statsFile.increaseStat(this, var1, var2);

         for (ScoreObjective var4 : this.getWorldScoreboard().getObjectivesFromCriteria(var1.getCriteria())) {
            this.getWorldScoreboard().getValueFromObjective(this.getName(), var4).increseScore(var2);
         }

         if (this.statsFile.func_150879_e()) {
            this.statsFile.func_150876_a(this);
         }
      }
   }

   @Override
   public void func_175145_a(StatBase var1) {
      if (var1 != null) {
         this.statsFile.unlockAchievement(this, var1, 0);

         for (ScoreObjective var3 : this.getWorldScoreboard().getObjectivesFromCriteria(var1.getCriteria())) {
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
   public void addChatComponentMessage(IChatComponent var1) {
      this.playerNetServerHandler.sendPacket(new S02PacketChat(var1));
   }

   @Override
   protected void onItemUseFinish() {
      this.playerNetServerHandler.sendPacket(new S19PacketEntityStatus(this, (byte)9));
      super.onItemUseFinish();
   }

   @Override
   public void setItemInUse(ItemStack var1, int var2) {
      super.setItemInUse(var1, var2);
      if (var1 != null && var1.getItem() != null && var1.getItem().getItemUseAction(var1) == EnumAction.EAT) {
         this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(this, 3));
      }
   }

   @Override
   public void clonePlayer(EntityPlayer var1, boolean var2) {
      super.clonePlayer(var1, var2);
      this.lastExperience = -1;
      this.lastHealth = -1.0F;
      this.lastFoodLevel = -1;
      this.destroyedItemsNetCache.addAll(((EntityPlayerMP)var1).destroyedItemsNetCache);
   }

   @Override
   protected void onNewPotionEffect(PotionEffect var1) {
      super.onNewPotionEffect(var1);
      this.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(this.getEntityId(), var1));
   }

   @Override
   protected void onChangedPotionEffect(PotionEffect var1, boolean var2) {
      super.onChangedPotionEffect(var1, var2);
      this.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(this.getEntityId(), var1));
   }

   @Override
   protected void onFinishedPotionEffect(PotionEffect var1) {
      super.onFinishedPotionEffect(var1);
      this.playerNetServerHandler.sendPacket(new S1EPacketRemoveEntityEffect(this.getEntityId(), var1));
   }

   @Override
   public void setPositionAndUpdate(double var1, double var3, double var5) {
      this.playerNetServerHandler.setPlayerLocation(var1, var3, var5, this.rotationYaw, this.rotationPitch);
   }

   @Override
   public void onCriticalHit(Entity var1) {
      this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(var1, 4));
   }

   @Override
   public void onEnchantmentCritical(Entity var1) {
      this.getServerForPlayer().getEntityTracker().func_151248_b(this, new S0BPacketAnimation(var1, 5));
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
   public void setGameType(WorldSettings.GameType var1) {
      this.theItemInWorldManager.setGameType(var1);
      this.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(3, var1.getID()));
      if (var1 == WorldSettings.GameType.SPECTATOR) {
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
   public void addChatMessage(IChatComponent var1) {
      this.playerNetServerHandler.sendPacket(new S02PacketChat(var1));
   }

   @Override
   public boolean canCommandSenderUseCommand(int var1, String var2) {
      if ("seed".equals(var2) && !this.mcServer.isDedicatedServer()) {
         return true;
      } else if (!"tell".equals(var2) && !"help".equals(var2) && !"me".equals(var2) && !"trigger".equals(var2)) {
         if (this.mcServer.getConfigurationManager().canSendCommands(this.getGameProfile())) {
            UserListOpsEntry var3 = this.mcServer.getConfigurationManager().getOppedPlayers().getEntry(this.getGameProfile());
            return var3 != null ? var3.getPermissionLevel() >= var1 : this.mcServer.getOpPermissionLevel() >= var1;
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

   public void handleClientSettings(C15PacketClientSettings var1) {
      this.translator = var1.getLang();
      this.chatVisibility = var1.getChatVisibility();
      this.chatColours = var1.isColorsEnabled();
      this.getDataWatcher().updateObject(10, (byte)var1.getModelPartFlags());
   }

   public EntityPlayer.EnumChatVisibility getChatVisibility() {
      return this.chatVisibility;
   }

   public void loadResourcePack(String var1, String var2) {
      this.playerNetServerHandler.sendPacket(new S48PacketResourcePackSend(var1, var2));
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

   public void removeEntity(Entity var1) {
      if (var1 instanceof EntityPlayer) {
         this.playerNetServerHandler.sendPacket(new S13PacketDestroyEntities(var1.getEntityId()));
      } else {
         this.destroyedItemsNetCache.add(var1.getEntityId());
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
      return (Entity)(this.spectatingEntity == null ? this : this.spectatingEntity);
   }

   public void setSpectatingEntity(Entity var1) {
      Entity var2 = this.getSpectatingEntity();
      this.spectatingEntity = (Entity)(var1 == null ? this : var1);
      if (var2 != this.spectatingEntity) {
         this.playerNetServerHandler.sendPacket(new S43PacketCamera(this.spectatingEntity));
         this.setPositionAndUpdate(this.spectatingEntity.posX, this.spectatingEntity.posY, this.spectatingEntity.posZ);
      }
   }

   @Override
   public void attackTargetEntityWithCurrentItem(Entity var1) {
      if (this.theItemInWorldManager.getGameType() == WorldSettings.GameType.SPECTATOR) {
         this.setSpectatingEntity(var1);
      } else {
         super.attackTargetEntityWithCurrentItem(var1);
      }
   }

   public long getLastActiveTime() {
      return this.playerLastActiveTime;
   }

   public IChatComponent getTabListDisplayName() {
      return null;
   }
}
