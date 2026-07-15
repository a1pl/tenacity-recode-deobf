package net.minecraft.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ServerCommandManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetworkSystem;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.ITickable;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Util;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;
import net.minecraft.world.WorldManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class MinecraftServer implements Runnable, ICommandSender, IThreadListener, IPlayerUsage {
   private static final Logger logger = LogManager.getLogger();
   public static final File USER_CACHE_FILE = new File("usercache.json");
   private static MinecraftServer mcServer;
   private final ISaveFormat anvilConverterForAnvilFile;
   private final PlayerUsageSnooper usageSnooper = new PlayerUsageSnooper("server", this, getCurrentTimeMillis());
   private final File anvilFile;
   private final List<ITickable> playersOnline = Lists.newArrayList();
   protected final ICommandManager commandManager;
   public final Profiler theProfiler = new Profiler();
   private final NetworkSystem networkSystem;
   private final ServerStatusResponse statusResponse = new ServerStatusResponse();
   private final Random random = new Random();
   private int serverPort = -1;
   public WorldServer[] worldServers;
   private ServerConfigurationManager serverConfigManager;
   private boolean serverRunning = true;
   private boolean serverStopped;
   private int tickCounter;
   protected final Proxy serverProxy;
   public String currentTask;
   public int percentDone;
   private boolean onlineMode;
   private boolean canSpawnAnimals;
   private boolean canSpawnNPCs;
   private boolean pvpEnabled;
   private boolean allowFlight;
   private String motd;
   private int buildLimit;
   private int maxPlayerIdleMinutes = 0;
   public final long[] tickTimeArray = new long[100];
   public long[][] timeOfLastDimensionTick;
   private KeyPair serverKeyPair;
   private String serverOwner;
   private String folderName;
   private String worldName;
   private boolean isDemo;
   private boolean enableBonusChest;
   private boolean worldIsBeingDeleted;
   private String resourcePackUrl = "";
   private String resourcePackHash = "";
   private boolean serverIsRunning;
   private long timeOfLastWarning;
   private String userMessage;
   private boolean startProfiling;
   private boolean isGamemodeForced;
   private final YggdrasilAuthenticationService authService;
   private final MinecraftSessionService sessionService;
   private long nanoTimeSinceStatusRefresh = 0L;
   private final GameProfileRepository profileRepo;
   private final PlayerProfileCache profileCache;
   protected final Queue<FutureTask<?>> futureTaskQueue = Queues.newArrayDeque();
   private Thread serverThread;
   private long currentTime = getCurrentTimeMillis();

   public MinecraftServer(Proxy var1, File var2) {
      this.serverProxy = var1;
      mcServer = this;
      this.anvilFile = null;
      this.networkSystem = null;
      this.profileCache = new PlayerProfileCache(this, var2);
      this.commandManager = null;
      this.anvilConverterForAnvilFile = null;
      this.authService = new YggdrasilAuthenticationService(var1, UUID.randomUUID().toString());
      this.sessionService = this.authService.createMinecraftSessionService();
      this.profileRepo = this.authService.createProfileRepository();
   }

   public MinecraftServer(File var1, Proxy var2, File var3) {
      this.serverProxy = var2;
      mcServer = this;
      this.anvilFile = var1;
      this.networkSystem = new NetworkSystem(this);
      this.profileCache = new PlayerProfileCache(this, var3);
      this.commandManager = this.createNewCommandManager();
      this.anvilConverterForAnvilFile = new AnvilSaveConverter(var1);
      this.authService = new YggdrasilAuthenticationService(var2, UUID.randomUUID().toString());
      this.sessionService = this.authService.createMinecraftSessionService();
      this.profileRepo = this.authService.createProfileRepository();
   }

   protected ServerCommandManager createNewCommandManager() {
      return new ServerCommandManager();
   }

   protected abstract boolean startServer() throws IOException;

   protected void convertMapIfNeeded(String var1) {
      if (this.getActiveAnvilConverter().isOldMapFormat(var1)) {
         logger.info("Converting map!");
         this.setUserMessage("menu.convertingLevel");
         this.getActiveAnvilConverter().convertMapFormat(var1, new IProgressUpdate() {
            private long startTime = System.currentTimeMillis();

            @Override
            public void displaySavingString(String var1) {
            }

            @Override
            public void resetProgressAndMessage(String var1) {
            }

            @Override
            public void setLoadingProgress(int var1) {
               if (System.currentTimeMillis() - this.startTime >= 1000L) {
                  this.startTime = System.currentTimeMillis();
                  MinecraftServer.logger.info("Converting... " + var1 + "%");
               }
            }

            @Override
            public void setDoneWorking() {
            }

            @Override
            public void displayLoadingString(String var1) {
            }
         });
      }
   }

   protected synchronized void setUserMessage(String var1) {
      this.userMessage = var1;
   }

   public synchronized String getUserMessage() {
      return this.userMessage;
   }

   protected void loadAllWorlds(String var1, String var2, long var3, WorldType var5, String var6) {
      this.convertMapIfNeeded(var1);
      this.setUserMessage("menu.loadingLevel");
      this.worldServers = new WorldServer[3];
      this.timeOfLastDimensionTick = new long[this.worldServers.length][100];
      ISaveHandler var7 = this.anvilConverterForAnvilFile.getSaveLoader(var1, true);
      this.setResourcePackFromWorld(this.getFolderName(), var7);
      WorldInfo var8 = var7.loadWorldInfo();
      WorldSettings var9;
      if (var8 == null) {
         if (this.isDemo()) {
            var9 = DemoWorldServer.demoWorldSettings;
         } else {
            var9 = new WorldSettings(var3, this.getGameType(), this.canStructuresSpawn(), this.isHardcore(), var5);
            var9.setWorldName(var6);
            if (this.enableBonusChest) {
               var9.enableBonusChest();
            }
         }

         var8 = new WorldInfo(var9, var2);
      } else {
         var8.setWorldName(var2);
         var9 = new WorldSettings(var8);
      }

      for (int var10 = 0; var10 < this.worldServers.length; var10++) {
         byte var11 = 0;
         if (var10 == 1) {
            var11 = -1;
         }

         if (var10 == 2) {
            var11 = 1;
         }

         if (var10 == 0) {
            if (this.isDemo()) {
               this.worldServers[var10] = (WorldServer)new DemoWorldServer(this, var7, var8, var11, this.theProfiler).init();
            } else {
               this.worldServers[var10] = (WorldServer)new WorldServer(this, var7, var8, var11, this.theProfiler).init();
            }

            this.worldServers[var10].initialize(var9);
         } else {
            this.worldServers[var10] = (WorldServer)new WorldServerMulti(this, var7, var11, this.worldServers[0], this.theProfiler).init();
         }

         this.worldServers[var10].addWorldAccess(new WorldManager(this, this.worldServers[var10]));
         if (!this.isSinglePlayer()) {
            this.worldServers[var10].getWorldInfo().setGameType(this.getGameType());
         }
      }

      this.serverConfigManager.setPlayerManager(this.worldServers);
      this.setDifficultyForAllWorlds(this.getDifficulty());
      this.initialWorldChunkLoad();
   }

   protected void initialWorldChunkLoad() {
      int var5 = 0;
      this.setUserMessage("menu.generatingTerrain");
      logger.info("Preparing start region for level " + 0);
      WorldServer var7 = this.worldServers[0];
      BlockPos var8 = var7.getSpawnPoint();
      long var9 = getCurrentTimeMillis();

      for (short var11 = -192; var11 <= 192 && this.isServerRunning(); var11 += 16) {
         for (short var12 = -192; var12 <= 192 && this.isServerRunning(); var12 += 16) {
            long var13 = getCurrentTimeMillis();
            if (var13 - var9 > 1000L) {
               this.outputPercentRemaining("Preparing spawn area", var5 * 100 / 625);
               var9 = var13;
            }

            var5++;
            var7.theChunkProviderServer.loadChunk(var8.getX() + var11 >> 4, var8.getZ() + var12 >> 4);
         }
      }

      this.clearCurrentTask();
   }

   protected void setResourcePackFromWorld(String var1, ISaveHandler var2) {
      File var3 = new File(var2.getWorldDirectory(), "resources.zip");
      if (var3.isFile()) {
         this.setResourcePack("level://" + var1 + "/" + var3.getName(), "");
      }
   }

   public abstract boolean canStructuresSpawn();

   public abstract WorldSettings.GameType getGameType();

   public abstract EnumDifficulty getDifficulty();

   public abstract boolean isHardcore();

   public abstract int getOpPermissionLevel();

   public abstract boolean shouldBroadcastRconToOps();

   public abstract boolean shouldBroadcastConsoleToOps();

   protected void outputPercentRemaining(String var1, int var2) {
      this.currentTask = var1;
      this.percentDone = var2;
      logger.info(var1 + ": " + var2 + "%");
   }

   protected void clearCurrentTask() {
      this.currentTask = null;
      this.percentDone = 0;
   }

   protected void saveAllWorlds(boolean var1) {
      if (!this.worldIsBeingDeleted) {
         for (WorldServer var5 : this.worldServers) {
            if (var5 != null) {
               if (!var1) {
                  logger.info("Saving chunks for level '" + var5.getWorldInfo().getWorldName() + "'/" + var5.provider.getDimensionName());
               }

               try {
                  var5.saveAllChunks(true, (IProgressUpdate)null);
               } catch (MinecraftException var7) {
                  logger.warn(var7.getMessage());
               }
            }
         }
      }
   }

   public void stopServer() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: getfield net/minecraft/server/MinecraftServer.worldIsBeingDeleted Z
         // Corpseflower: 4: ifne 97
         // Corpseflower: targets: block_12, block_2, exception -> block_20
      // Corpseflower: block_2:
         // Corpseflower: 07: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0a: ldc_w "Stopping server"
         // Corpseflower: 0d: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
         // Corpseflower: 12: getstatic a/C359.INSTANCE La/C359;
         // Corpseflower: 15: invokevirtual a/C359.getEventProtocol ()La/C383;
         // Corpseflower: 18: new a/C170
         // Corpseflower: 1b: dup
         // Corpseflower: 1c: invokespecial a/C170.<init> ()V
         // Corpseflower: 1f: invokevirtual a/C383.handleEvent (La/C121;)V
         // Corpseflower: 22: aload 0
         // Corpseflower: 23: invokevirtual net/minecraft/server/MinecraftServer.getNetworkSystem ()Lnet/minecraft/network/NetworkSystem;
         // Corpseflower: 26: ifnull 30
         // Corpseflower: targets: block_4, block_3, exception -> block_20
      // Corpseflower: block_3:
         // Corpseflower: 29: aload 0
         // Corpseflower: 2a: invokevirtual net/minecraft/server/MinecraftServer.getNetworkSystem ()Lnet/minecraft/network/NetworkSystem;
         // Corpseflower: 2d: invokevirtual net/minecraft/network/NetworkSystem.terminateEndpoints ()V
         // Corpseflower: targets: block_4, exception -> block_20
      // Corpseflower: block_4:
         // Corpseflower: 30: aload 0
         // Corpseflower: 31: getfield net/minecraft/server/MinecraftServer.serverConfigManager Lnet/minecraft/server/management/ServerConfigurationManager;
         // Corpseflower: 34: ifnull 50
         // Corpseflower: targets: block_6, block_5, exception -> block_20
      // Corpseflower: block_5:
         // Corpseflower: 37: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 3a: ldc_w "Saving players"
         // Corpseflower: 3d: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
         // Corpseflower: 42: aload 0
         // Corpseflower: 43: getfield net/minecraft/server/MinecraftServer.serverConfigManager Lnet/minecraft/server/management/ServerConfigurationManager;
         // Corpseflower: 46: invokevirtual net/minecraft/server/management/ServerConfigurationManager.saveAllPlayerData ()V
         // Corpseflower: 49: aload 0
         // Corpseflower: 4a: getfield net/minecraft/server/MinecraftServer.serverConfigManager Lnet/minecraft/server/management/ServerConfigurationManager;
         // Corpseflower: 4d: invokevirtual net/minecraft/server/management/ServerConfigurationManager.removeAllPlayers ()V
         // Corpseflower: targets: block_6, exception -> block_20
      // Corpseflower: block_6:
         // Corpseflower: 50: aload 0
         // Corpseflower: 51: getfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: 54: ifnull 86
         // Corpseflower: targets: block_10, block_7, exception -> block_20
      // Corpseflower: block_7:
         // Corpseflower: 57: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 5a: ldc_w "Saving worlds"
         // Corpseflower: 5d: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
         // Corpseflower: 62: aload 0
         // Corpseflower: 63: bipush 0
         // Corpseflower: 64: invokevirtual net/minecraft/server/MinecraftServer.saveAllWorlds (Z)V
         // Corpseflower: 67: aload 0
         // Corpseflower: 68: getfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: 6b: astore 1
         // Corpseflower: 6c: aload 1
         // Corpseflower: 6d: arraylength
         // Corpseflower: 6e: istore 2
         // Corpseflower: 6f: bipush 0
         // Corpseflower: 70: istore 3
         // Corpseflower: targets: block_8, exception -> block_20
      // Corpseflower: block_8:
         // Corpseflower: 71: iload 3
         // Corpseflower: 72: iload 2
         // Corpseflower: 73: if_icmpge 86
         // Corpseflower: targets: block_10, block_9
      // Corpseflower: block_9:
         // Corpseflower: 76: aload 1
         // Corpseflower: 77: iload 3
         // Corpseflower: 78: aaload
         // Corpseflower: 79: astore 4
         // Corpseflower: 7b: aload 4
         // Corpseflower: 7d: invokevirtual net/minecraft/world/WorldServer.flush ()V
         // Corpseflower: 80: iinc 3 1
         // Corpseflower: targets: block_8, exception -> block_20
      // Corpseflower: block_10:
         // Corpseflower: 86: aload 0
         // Corpseflower: 87: getfield net/minecraft/server/MinecraftServer.usageSnooper Lnet/minecraft/profiler/PlayerUsageSnooper;
         // Corpseflower: 8a: invokevirtual net/minecraft/profiler/PlayerUsageSnooper.isSnooperRunning ()Z
         // Corpseflower: 8d: ifeq 97
         // Corpseflower: targets: block_12, block_11, exception -> block_21
      // Corpseflower: block_11:
         // Corpseflower: 90: aload 0
         // Corpseflower: 91: getfield net/minecraft/server/MinecraftServer.usageSnooper Lnet/minecraft/profiler/PlayerUsageSnooper;
         // Corpseflower: 94: invokevirtual net/minecraft/profiler/PlayerUsageSnooper.stopSnooper ()V
         // Corpseflower: targets: block_12, exception -> block_21
      // Corpseflower: block_12:
         // Corpseflower: 97: aload 0
         // Corpseflower: 98: aconst_null
         // Corpseflower: 99: putfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: 9c: aload 0
         // Corpseflower: 9d: aconst_null
         // Corpseflower: 9e: checkcast [[J
         // Corpseflower: a1: putfield net/minecraft/server/MinecraftServer.timeOfLastDimensionTick [[J
         // Corpseflower: a4: getstatic net/minecraft/server/MinecraftServer.mcServer Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: a7: aload 0
         // Corpseflower: a8: if_acmpne cf
         // Corpseflower: targets: block_27, block_24
      // Corpseflower: block_13:
         // Corpseflower: ab: aconst_null
         // Corpseflower: ac: putstatic net/minecraft/server/MinecraftServer.mcServer Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: targets: block_27
      // Corpseflower: block_16:
         // Corpseflower: c8: aconst_null
         // Corpseflower: c9: putstatic net/minecraft/server/MinecraftServer.mcServer Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: targets: block_26
      // Corpseflower: block_17:
         // Corpseflower: cc: aload 5
         // Corpseflower: ce: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_18:
         // Corpseflower: cf: return
         // Corpseflower: targets: exit
      // Corpseflower: block_20:
         // Corpseflower: b2: astore 5
         // Corpseflower: b4: aload 0
         // Corpseflower: b5: aconst_null
         // Corpseflower: b6: putfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: b9: aload 0
         // Corpseflower: ba: aconst_null
         // Corpseflower: bb: checkcast [[J
         // Corpseflower: be: putfield net/minecraft/server/MinecraftServer.timeOfLastDimensionTick [[J
         // Corpseflower: c1: getstatic net/minecraft/server/MinecraftServer.mcServer Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: c4: aload 0
         // Corpseflower: c5: if_acmpne cc
         // Corpseflower: targets: block_26, block_25
      // Corpseflower: block_21:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: putfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: checkcast [[J
         // Corpseflower: 0: putfield net/minecraft/server/MinecraftServer.timeOfLastDimensionTick [[J
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.mcServer Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: if_acmpne 7
         // Corpseflower: targets: block_26, block_25
      // Corpseflower: block_22:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 7
         // Corpseflower: 0: lookupswitch -6 4 0 -5 1 -4 2 -3 3 -2
         // Corpseflower: targets: block_23, block_13, block_16, block_17, block_18
      // Corpseflower: block_23:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_24
      // Corpseflower: block_24:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_22
      // Corpseflower: block_25:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_22
      // Corpseflower: block_26:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_22
      // Corpseflower: block_27:
         // Corpseflower: 0: iconst_3
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_22
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public boolean isServerRunning() {
      return this.serverRunning;
   }

   public void initiateShutdown() {
      this.serverRunning = false;
   }

   protected void setInstance() {
      mcServer = this;
   }

   @Override
   public void run() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: invokevirtual net/minecraft/server/MinecraftServer.startServer ()Z
         // Corpseflower: 4: ifeq f9
         // Corpseflower: targets: block_15, block_2, exception -> block_50, exception -> block_55
      // Corpseflower: block_2:
         // Corpseflower: 07: aload 0
         // Corpseflower: 08: invokestatic net/minecraft/server/MinecraftServer.getCurrentTimeMillis ()J
         // Corpseflower: 0b: putfield net/minecraft/server/MinecraftServer.currentTime J
         // Corpseflower: 0e: lconst_0
         // Corpseflower: 0f: lstore 1
         // Corpseflower: 10: aload 0
         // Corpseflower: 11: getfield net/minecraft/server/MinecraftServer.statusResponse Lnet/minecraft/network/ServerStatusResponse;
         // Corpseflower: 14: new net/minecraft/util/ChatComponentText
         // Corpseflower: 17: dup
         // Corpseflower: 18: aload 0
         // Corpseflower: 19: getfield net/minecraft/server/MinecraftServer.motd Ljava/lang/String;
         // Corpseflower: 1c: invokespecial net/minecraft/util/ChatComponentText.<init> (Ljava/lang/String;)V
         // Corpseflower: 1f: invokevirtual net/minecraft/network/ServerStatusResponse.setServerDescription (Lnet/minecraft/util/IChatComponent;)V
         // Corpseflower: 22: aload 0
         // Corpseflower: 23: getfield net/minecraft/server/MinecraftServer.statusResponse Lnet/minecraft/network/ServerStatusResponse;
         // Corpseflower: 26: new net/minecraft/network/ServerStatusResponse$MinecraftProtocolVersionIdentifier
         // Corpseflower: 29: dup
         // Corpseflower: 2a: ldc_w "1.8.9"
         // Corpseflower: 2d: bipush 47
         // Corpseflower: 2f: invokespecial net/minecraft/network/ServerStatusResponse$MinecraftProtocolVersionIdentifier.<init> (Ljava/lang/String;I)V
         // Corpseflower: 32: invokevirtual net/minecraft/network/ServerStatusResponse.setProtocolVersionInfo (Lnet/minecraft/network/ServerStatusResponse$MinecraftProtocolVersionIdentifier;)V
         // Corpseflower: 35: aload 0
         // Corpseflower: 36: aload 0
         // Corpseflower: 37: getfield net/minecraft/server/MinecraftServer.statusResponse Lnet/minecraft/network/ServerStatusResponse;
         // Corpseflower: 3a: invokespecial net/minecraft/server/MinecraftServer.addFaviconToStatusResponse (Lnet/minecraft/network/ServerStatusResponse;)V
         // Corpseflower: targets: block_3, exception -> block_50, exception -> block_55
      // Corpseflower: block_3:
         // Corpseflower: 3d: aload 0
         // Corpseflower: 3e: getfield net/minecraft/server/MinecraftServer.serverRunning Z
         // Corpseflower: 41: ifeq f6
         // Corpseflower: targets: block_16, block_4, exception -> block_67, exception -> block_62
      // Corpseflower: block_4:
         // Corpseflower: 44: invokestatic net/minecraft/server/MinecraftServer.getCurrentTimeMillis ()J
         // Corpseflower: 47: lstore 3
         // Corpseflower: 48: lload 3
         // Corpseflower: 49: aload 0
         // Corpseflower: 4a: getfield net/minecraft/server/MinecraftServer.currentTime J
         // Corpseflower: 4d: lsub
         // Corpseflower: 4e: lstore 5
         // Corpseflower: 50: lload 5
         // Corpseflower: 52: ldc2_w 2000
         // Corpseflower: 55: lcmp
         // Corpseflower: 56: ifle 99
         // Corpseflower: targets: block_7, block_5, exception -> block_67, exception -> block_62
      // Corpseflower: block_5:
         // Corpseflower: 59: aload 0
         // Corpseflower: 5a: getfield net/minecraft/server/MinecraftServer.currentTime J
         // Corpseflower: 5d: aload 0
         // Corpseflower: 5e: getfield net/minecraft/server/MinecraftServer.timeOfLastWarning J
         // Corpseflower: 61: lsub
         // Corpseflower: 62: ldc2_w 15000
         // Corpseflower: 65: lcmp
         // Corpseflower: 66: iflt 99
         // Corpseflower: targets: block_7, block_6, exception -> block_67, exception -> block_62
      // Corpseflower: block_6:
         // Corpseflower: 69: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 6c: ldc_w "Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)"
         // Corpseflower: 6f: bipush 2
         // Corpseflower: 70: anewarray 4
         // Corpseflower: 73: dup
         // Corpseflower: 74: bipush 0
         // Corpseflower: 75: lload 5
         // Corpseflower: 77: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // Corpseflower: 7a: aastore
         // Corpseflower: 7b: dup
         // Corpseflower: 7c: bipush 1
         // Corpseflower: 7d: lload 5
         // Corpseflower: 7f: ldc2_w 50
         // Corpseflower: 82: ldiv
         // Corpseflower: 83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // Corpseflower: 86: aastore
         // Corpseflower: 87: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;[Ljava/lang/Object;)V 3
         // Corpseflower: 8c: ldc2_w 2000
         // Corpseflower: 8f: lstore 5
         // Corpseflower: 91: aload 0
         // Corpseflower: 92: aload 0
         // Corpseflower: 93: getfield net/minecraft/server/MinecraftServer.currentTime J
         // Corpseflower: 96: putfield net/minecraft/server/MinecraftServer.timeOfLastWarning J
         // Corpseflower: targets: block_7, exception -> block_67, exception -> block_62
      // Corpseflower: block_7:
         // Corpseflower: 99: lload 5
         // Corpseflower: 9b: lconst_0
         // Corpseflower: 9c: lcmp
         // Corpseflower: 9d: ifge ae
         // Corpseflower: targets: block_9, block_8
      // Corpseflower: block_8:
         // Corpseflower: a0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: a3: ldc_w "Time ran backwards! Did the system time change?"
         // Corpseflower: a6: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: ab: lconst_0
         // Corpseflower: ac: lstore 5
         // Corpseflower: targets: block_9, exception -> block_68, exception -> block_63
      // Corpseflower: block_9:
         // Corpseflower: ae: lload 1
         // Corpseflower: af: lload 5
         // Corpseflower: b1: ladd
         // Corpseflower: b2: lstore 1
         // Corpseflower: b3: aload 0
         // Corpseflower: b4: lload 3
         // Corpseflower: b5: putfield net/minecraft/server/MinecraftServer.currentTime J
         // Corpseflower: b8: aload 0
         // Corpseflower: b9: getfield net/minecraft/server/MinecraftServer.worldServers [Lnet/minecraft/world/WorldServer;
         // Corpseflower: bc: bipush 0
         // Corpseflower: bd: aaload
         // Corpseflower: be: invokevirtual net/minecraft/world/WorldServer.areAllPlayersAsleep ()Z
         // Corpseflower: c1: ifeq cd
         // Corpseflower: targets: block_11, block_10, exception -> block_69, exception -> block_64
      // Corpseflower: block_10:
         // Corpseflower: c4: aload 0
         // Corpseflower: c5: invokevirtual net/minecraft/server/MinecraftServer.tick ()V
         // Corpseflower: c8: lconst_0
         // Corpseflower: c9: lstore 1
         // Corpseflower: targets: block_13, exception -> block_69, exception -> block_64
      // Corpseflower: block_11:
         // Corpseflower: cd: lload 1
         // Corpseflower: ce: ldc2_w 50
         // Corpseflower: d1: lcmp
         // Corpseflower: d2: ifle e2
         // Corpseflower: targets: block_13, block_12
      // Corpseflower: block_12:
         // Corpseflower: d5: lload 1
         // Corpseflower: d6: ldc2_w 50
         // Corpseflower: d9: lsub
         // Corpseflower: da: lstore 1
         // Corpseflower: db: aload 0
         // Corpseflower: dc: invokevirtual net/minecraft/server/MinecraftServer.tick ()V
         // Corpseflower: targets: block_11, exception -> block_50, exception -> block_55
      // Corpseflower: block_13:
         // Corpseflower: e2: lconst_1
         // Corpseflower: e3: ldc2_w 50
         // Corpseflower: e6: lload 1
         // Corpseflower: e7: lsub
         // Corpseflower: e8: invokestatic java/lang/Math.max (JJ)J
         // Corpseflower: eb: invokestatic java/lang/Thread.sleep (J)V
         // Corpseflower: ee: aload 0
         // Corpseflower: ef: bipush 1
         // Corpseflower: f0: putfield net/minecraft/server/MinecraftServer.serverIsRunning Z
         // Corpseflower: targets: block_3, exception -> block_66, exception -> block_61
      // Corpseflower: block_15:
         // Corpseflower: f9: aload 0
         // Corpseflower: fa: aconst_null
         // Corpseflower: fb: checkcast net/minecraft/crash/CrashReport
         // Corpseflower: fe: invokevirtual net/minecraft/server/MinecraftServer.finalTick (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: targets: block_16, exception -> block_50, exception -> block_55
      // Corpseflower: block_16:
         // Corpseflower: 101: aload 0
         // Corpseflower: 102: bipush 1
         // Corpseflower: 103: putfield net/minecraft/server/MinecraftServer.serverStopped Z
         // Corpseflower: 106: aload 0
         // Corpseflower: 107: invokevirtual net/minecraft/server/MinecraftServer.stopServer ()V
         // Corpseflower: targets: block_17, exception -> block_47, exception -> block_49
      // Corpseflower: block_17:
         // Corpseflower: 10a: aload 0
         // Corpseflower: 10b: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_74
      // Corpseflower: block_19:
         // Corpseflower: 11e: aload 0
         // Corpseflower: 11f: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_74
      // Corpseflower: block_24:
         // Corpseflower: 145: aload 0
         // Corpseflower: 146: aload 1
         // Corpseflower: 147: checkcast net/minecraft/util/ReportedException
         // Corpseflower: 14a: invokevirtual net/minecraft/util/ReportedException.getCrashReport ()Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 14d: invokevirtual net/minecraft/server/MinecraftServer.addServerInfoToCrashReport (Lnet/minecraft/crash/CrashReport;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 150: astore 2
         // Corpseflower: targets: block_26, exception -> block_60
      // Corpseflower: block_25:
         // Corpseflower: 154: aload 0
         // Corpseflower: 155: new net/minecraft/crash/CrashReport
         // Corpseflower: 158: dup
         // Corpseflower: 159: ldc_w "Exception in server tick loop"
         // Corpseflower: 15c: aload 1
         // Corpseflower: 15d: invokespecial net/minecraft/crash/CrashReport.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
         // Corpseflower: 160: invokevirtual net/minecraft/server/MinecraftServer.addServerInfoToCrashReport (Lnet/minecraft/crash/CrashReport;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 163: astore 2
         // Corpseflower: targets: block_26, exception -> block_60
      // Corpseflower: block_26:
         // Corpseflower: 164: new java/io/File
         // Corpseflower: 167: dup
         // Corpseflower: 168: new java/io/File
         // Corpseflower: 16b: dup
         // Corpseflower: 16c: aload 0
         // Corpseflower: 16d: invokevirtual net/minecraft/server/MinecraftServer.getDataDirectory ()Ljava/io/File;
         // Corpseflower: 170: ldc_w "crash-reports"
         // Corpseflower: 173: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
         // Corpseflower: 176: new java/lang/StringBuilder
         // Corpseflower: 179: dup
         // Corpseflower: 17a: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 17d: ldc_w "crash-"
         // Corpseflower: 180: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 183: new java/text/SimpleDateFormat
         // Corpseflower: 186: dup
         // Corpseflower: 187: ldc_w "yyyy-MM-dd_HH.mm.ss"
         // Corpseflower: 18a: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;)V
         // Corpseflower: 18d: new java/util/Date
         // Corpseflower: 190: dup
         // Corpseflower: 191: invokespecial java/util/Date.<init> ()V
         // Corpseflower: 194: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
         // Corpseflower: 197: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 19a: ldc_w "-server.txt"
         // Corpseflower: 19d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1a0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 1a3: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
         // Corpseflower: 1a6: astore 3
         // Corpseflower: 1a7: aload 2
         // Corpseflower: 1a8: aload 3
         // Corpseflower: 1a9: invokevirtual net/minecraft/crash/CrashReport.saveToFile (Ljava/io/File;)Z
         // Corpseflower: 1ac: ifeq 1d1
         // Corpseflower: targets: block_28, block_27, exception -> block_60
      // Corpseflower: block_27:
         // Corpseflower: 1af: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 1b2: new java/lang/StringBuilder
         // Corpseflower: 1b5: dup
         // Corpseflower: 1b6: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 1b9: ldc_w "This crash report has been saved to: "
         // Corpseflower: 1bc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1bf: aload 3
         // Corpseflower: 1c0: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
         // Corpseflower: 1c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1c6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 1c9: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;)V 2
         // Corpseflower: targets: block_29, exception -> block_60
      // Corpseflower: block_28:
         // Corpseflower: 1d1: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 1d4: ldc_w "We were unable to save this crash report to disk."
         // Corpseflower: 1d7: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;)V 2
         // Corpseflower: targets: block_29, exception -> block_60
      // Corpseflower: block_29:
         // Corpseflower: 1dc: aload 0
         // Corpseflower: 1dd: aload 2
         // Corpseflower: 1de: invokevirtual net/minecraft/server/MinecraftServer.finalTick (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: targets: block_30, exception -> block_60
      // Corpseflower: block_30:
         // Corpseflower: 1e1: aload 0
         // Corpseflower: 1e2: bipush 1
         // Corpseflower: 1e3: putfield net/minecraft/server/MinecraftServer.serverStopped Z
         // Corpseflower: 1e6: aload 0
         // Corpseflower: 1e7: invokevirtual net/minecraft/server/MinecraftServer.stopServer ()V
         // Corpseflower: targets: block_31, exception -> block_51, exception -> block_53
      // Corpseflower: block_31:
         // Corpseflower: 1ea: aload 0
         // Corpseflower: 1eb: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_74
      // Corpseflower: block_33:
         // Corpseflower: 1fe: aload 0
         // Corpseflower: 1ff: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_74
      // Corpseflower: block_38:
         // Corpseflower: 213: aload 0
         // Corpseflower: 214: bipush 1
         // Corpseflower: 215: putfield net/minecraft/server/MinecraftServer.serverStopped Z
         // Corpseflower: 218: aload 0
         // Corpseflower: 219: invokevirtual net/minecraft/server/MinecraftServer.stopServer ()V
         // Corpseflower: targets: block_73, exception -> block_56, exception -> block_58
      // Corpseflower: block_39:
         // Corpseflower: 21c: aload 0
         // Corpseflower: 21d: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_44
      // Corpseflower: block_41:
         // Corpseflower: 232: aload 0
         // Corpseflower: 233: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: targets: block_44
      // Corpseflower: block_44:
         // Corpseflower: 242: aload 9
         // Corpseflower: 244: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_45:
         // Corpseflower: 245: return
         // Corpseflower: targets: exit
      // Corpseflower: block_47:
         // Corpseflower: 111: astore 1
         // Corpseflower: 112: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 115: ldc_w "Exception stopping the server"
         // Corpseflower: 118: aload 1
         // Corpseflower: 119: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_19, exception -> block_59
      // Corpseflower: block_49:
         // Corpseflower: 125: astore 7
         // Corpseflower: 127: aload 0
         // Corpseflower: 128: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 12b: aload 7
         // Corpseflower: 12d: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_50:
         // Corpseflower: 131: astore 1
         // Corpseflower: 132: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 135: ldc_w "Encountered an unexpected exception"
         // Corpseflower: 138: aload 1
         // Corpseflower: 139: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 13e: aload 1
         // Corpseflower: 13f: instanceof net/minecraft/util/ReportedException
         // Corpseflower: 142: ifeq 154
         // Corpseflower: targets: block_25, block_24, exception -> block_60
      // Corpseflower: block_51:
         // Corpseflower: 1f1: astore 1
         // Corpseflower: 1f2: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 1f5: ldc_w "Exception stopping the server"
         // Corpseflower: 1f8: aload 1
         // Corpseflower: 1f9: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_33, exception -> block_70
      // Corpseflower: block_53:
         // Corpseflower: 205: astore 8
         // Corpseflower: 207: aload 0
         // Corpseflower: 208: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 20b: aload 8
         // Corpseflower: 20d: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_55:
         // Corpseflower: 211: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_56:
         // Corpseflower: 223: astore 10
         // Corpseflower: 225: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 228: ldc_w "Exception stopping the server"
         // Corpseflower: 22b: aload 10
         // Corpseflower: 22d: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_41, exception -> block_65
      // Corpseflower: block_58:
         // Corpseflower: 239: astore 11
         // Corpseflower: 23b: aload 0
         // Corpseflower: 23c: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 23f: aload 11
         // Corpseflower: 241: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_59:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_60:
         // Corpseflower: 0: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_61:
         // Corpseflower: 0: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_62:
         // Corpseflower: 0: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_63:
         // Corpseflower: 0: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_64:
         // Corpseflower: 0: astore 9
         // Corpseflower: targets: block_77
      // Corpseflower: block_65:
         // Corpseflower: 0: astore 11
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_66:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Encountered an unexpected exception"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: instanceof net/minecraft/util/ReportedException
         // Corpseflower: 0: ifeq 12
         // Corpseflower: targets: block_25, block_24, exception -> block_60
      // Corpseflower: block_67:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Encountered an unexpected exception"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: instanceof net/minecraft/util/ReportedException
         // Corpseflower: 0: ifeq 12
         // Corpseflower: targets: block_25, block_24, exception -> block_60
      // Corpseflower: block_68:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Encountered an unexpected exception"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: instanceof net/minecraft/util/ReportedException
         // Corpseflower: 0: ifeq 12
         // Corpseflower: targets: block_25, block_24, exception -> block_60
      // Corpseflower: block_69:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Encountered an unexpected exception"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: instanceof net/minecraft/util/ReportedException
         // Corpseflower: 0: ifeq 12
         // Corpseflower: targets: block_25, block_24, exception -> block_60
      // Corpseflower: block_70:
         // Corpseflower: 0: astore 8
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: invokevirtual net/minecraft/server/MinecraftServer.systemExitNow ()V
         // Corpseflower: 0: aload 8
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_71:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 21
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_72, block_39, block_45
      // Corpseflower: block_72:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_73
      // Corpseflower: block_73:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 21
         // Corpseflower: targets: block_71
      // Corpseflower: block_74:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 21
         // Corpseflower: targets: block_71
      // Corpseflower: block_75:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 29
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_76, block_38, block_39, block_45
      // Corpseflower: block_76:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_77
      // Corpseflower: block_77:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 29
         // Corpseflower: targets: block_75
      // Corpseflower: block_78:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 29
         // Corpseflower: targets: block_75
      // Corpseflower: block_79:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 29
         // Corpseflower: targets: block_75
      // Corpseflower: block_80:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 33
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_81, block_39, block_45
      // Corpseflower: block_81:
         // Corpseflower: 0: nop
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 33
         // Corpseflower: targets: block_80
      // Corpseflower: block_83:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 33
         // Corpseflower: targets: block_80
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private void addFaviconToStatusResponse(ServerStatusResponse param1) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: ldc_w "server-icon.png"
         // Corpseflower: 4: invokevirtual net/minecraft/server/MinecraftServer.getFile (Ljava/lang/String;)Ljava/io/File;
         // Corpseflower: 7: astore 2
         // Corpseflower: 8: aload 2
         // Corpseflower: 9: invokevirtual java/io/File.isFile ()Z
         // Corpseflower: c: ifeq aa
         // Corpseflower: targets: block_29, block_2
      // Corpseflower: block_2:
         // Corpseflower: 0f: invokestatic io/netty/buffer/Unpooled.buffer ()Lio/netty/buffer/ByteBuf;
         // Corpseflower: 12: astore 3
         // Corpseflower: targets: block_3
      // Corpseflower: block_3:
         // Corpseflower: 13: aload 2
         // Corpseflower: 14: invokestatic javax/imageio/ImageIO.read (Ljava/io/File;)Ljava/awt/image/BufferedImage;
         // Corpseflower: 17: astore 4
         // Corpseflower: 19: aload 4
         // Corpseflower: 1b: invokevirtual java/awt/image/BufferedImage.getWidth ()I
         // Corpseflower: 1e: bipush 64
         // Corpseflower: 20: if_icmpne 27
         // Corpseflower: targets: block_5, block_4, exception -> block_24, exception -> block_22
      // Corpseflower: block_4:
         // Corpseflower: 23: bipush 1
         // Corpseflower: targets: block_6
      // Corpseflower: block_5:
         // Corpseflower: 27: bipush 0
         // Corpseflower: targets: block_6
      // Corpseflower: block_6:
         // Corpseflower: 28: ldc_w "Must be 64 pixels wide"
         // Corpseflower: 2b: bipush 0
         // Corpseflower: 2c: anewarray 4
         // Corpseflower: 2f: invokestatic org/apache/commons/lang3/Validate.validState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 32: aload 4
         // Corpseflower: 34: invokevirtual java/awt/image/BufferedImage.getHeight ()I
         // Corpseflower: 37: bipush 64
         // Corpseflower: 39: if_icmpne 40
         // Corpseflower: targets: block_8, block_7, exception -> block_17, exception -> block_19
      // Corpseflower: block_7:
         // Corpseflower: 3c: bipush 1
         // Corpseflower: targets: block_9
      // Corpseflower: block_8:
         // Corpseflower: 40: bipush 0
         // Corpseflower: targets: block_9
      // Corpseflower: block_9:
         // Corpseflower: 41: ldc_w "Must be 64 pixels high"
         // Corpseflower: 44: bipush 0
         // Corpseflower: 45: anewarray 4
         // Corpseflower: 48: invokestatic org/apache/commons/lang3/Validate.validState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 4b: aload 4
         // Corpseflower: 4d: ldc_w "PNG"
         // Corpseflower: 50: new io/netty/buffer/ByteBufOutputStream
         // Corpseflower: 53: dup
         // Corpseflower: 54: aload 3
         // Corpseflower: 55: invokespecial io/netty/buffer/ByteBufOutputStream.<init> (Lio/netty/buffer/ByteBuf;)V
         // Corpseflower: 58: invokestatic javax/imageio/ImageIO.write (Ljava/awt/image/RenderedImage;Ljava/lang/String;Ljava/io/OutputStream;)Z
         // Corpseflower: 5b: pop
         // Corpseflower: 5c: aload 3
         // Corpseflower: 5d: invokestatic io/netty/handler/codec/base64/Base64.encode (Lio/netty/buffer/ByteBuf;)Lio/netty/buffer/ByteBuf;
         // Corpseflower: 60: astore 5
         // Corpseflower: 62: aload 1
         // Corpseflower: 63: new java/lang/StringBuilder
         // Corpseflower: 66: dup
         // Corpseflower: 67: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 6a: ldc_w "data:image/png;base64,"
         // Corpseflower: 6d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 70: aload 5
         // Corpseflower: 72: getstatic com/google/common/base/Charsets.UTF_8 Ljava/nio/charset/Charset;
         // Corpseflower: 75: invokevirtual io/netty/buffer/ByteBuf.toString (Ljava/nio/charset/Charset;)Ljava/lang/String;
         // Corpseflower: 78: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 7b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 7e: invokevirtual net/minecraft/network/ServerStatusResponse.setFavicon (Ljava/lang/String;)V
         // Corpseflower: targets: block_27, exception -> block_23, exception -> block_21
      // Corpseflower: block_10:
         // Corpseflower: 81: aload 3
         // Corpseflower: 82: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 85: pop
         // Corpseflower: targets: block_29
      // Corpseflower: block_12:
         // Corpseflower: 98: aload 3
         // Corpseflower: 99: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 9c: pop
         // Corpseflower: targets: block_29
      // Corpseflower: block_15:
         // Corpseflower: aa: return
         // Corpseflower: targets: exit
      // Corpseflower: block_17:
         // Corpseflower: 89: astore 4
         // Corpseflower: 8b: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 8e: ldc_w "Couldn't load server icon"
         // Corpseflower: 91: aload 4
         // Corpseflower: 93: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_28, exception -> block_20
      // Corpseflower: block_19:
         // Corpseflower: a0: astore 6
         // Corpseflower: a2: aload 3
         // Corpseflower: a3: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: a6: pop
         // Corpseflower: a7: aload 6
         // Corpseflower: a9: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_20:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_21:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_22:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_23:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't load server icon"
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_28, exception -> block_20
      // Corpseflower: block_24:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/server/MinecraftServer.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't load server icon"
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_28, exception -> block_20
      // Corpseflower: block_25:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 7
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_26, block_10, block_12, block_15
      // Corpseflower: block_26:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_27
      // Corpseflower: block_27:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_25
      // Corpseflower: block_28:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_25
      // Corpseflower: block_29:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_25
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public File getDataDirectory() {
      return new File(".");
   }

   protected void finalTick(CrashReport var1) {
   }

   protected void systemExitNow() {
   }

   public void tick() {
      long var1 = System.nanoTime();
      this.tickCounter++;
      if (this.startProfiling) {
         this.startProfiling = false;
         this.theProfiler.profilingEnabled = true;
         this.theProfiler.clearProfiling();
      }

      this.theProfiler.startSection("root");
      this.updateTimeLightAndEntities();
      if (var1 - this.nanoTimeSinceStatusRefresh >= 5000000000L) {
         this.nanoTimeSinceStatusRefresh = var1;
         this.statusResponse.setPlayerCountData(new ServerStatusResponse.PlayerCountData(this.getMaxPlayers(), this.getCurrentPlayerCount()));
         GameProfile[] var3 = new GameProfile[Math.min(this.getCurrentPlayerCount(), 12)];
         int var4 = MathHelper.getRandomIntegerInRange(this.random, 0, this.getCurrentPlayerCount() - var3.length);

         for (int var5 = 0; var5 < var3.length; var5++) {
            var3[var5] = this.serverConfigManager.getPlayerList().get(var4 + var5).getGameProfile();
         }

         Collections.shuffle(Arrays.asList(var3));
         this.statusResponse.getPlayerCountData().setPlayers(var3);
      }

      if (this.tickCounter % 900 == 0) {
         this.theProfiler.startSection("save");
         this.serverConfigManager.saveAllPlayerData();
         this.saveAllWorlds(true);
         this.theProfiler.endSection();
      }

      this.theProfiler.startSection("tallying");
      this.tickTimeArray[this.tickCounter % 100] = System.nanoTime() - var1;
      this.theProfiler.endSection();
      this.theProfiler.startSection("snooper");
      if (!this.usageSnooper.isSnooperRunning() && this.tickCounter > 100) {
         this.usageSnooper.startSnooper();
      }

      if (this.tickCounter % 6000 == 0) {
         this.usageSnooper.addMemoryStatsToSnooper();
      }

      this.theProfiler.endSection();
      this.theProfiler.endSection();
   }

   public void updateTimeLightAndEntities() {
      this.theProfiler.startSection("jobs");
      synchronized (this.futureTaskQueue) {
         while (!this.futureTaskQueue.isEmpty()) {
            Util.runTask(this.futureTaskQueue.poll(), logger);
         }
      }

      this.theProfiler.endStartSection("levels");

      for (int var10 = 0; var10 < this.worldServers.length; var10++) {
         long var2 = System.nanoTime();
         if (var10 == 0 || this.getAllowNether()) {
            WorldServer var4 = this.worldServers[var10];
            this.theProfiler.startSection(var4.getWorldInfo().getWorldName());
            if (this.tickCounter % 20 == 0) {
               this.theProfiler.startSection("timeSync");
               this.serverConfigManager
                  .sendPacketToAllPlayersInDimension(
                     new S03PacketTimeUpdate(var4.getTotalWorldTime(), var4.getWorldTime(), var4.getGameRules().getBoolean("doDaylightCycle")),
                     var4.provider.getDimensionId()
                  );
               this.theProfiler.endSection();
            }

            this.theProfiler.startSection("tick");

            try {
               var4.tick();
            } catch (Throwable var8) {
               CrashReport var6 = CrashReport.makeCrashReport(var8, "Exception ticking world");
               var4.addWorldInfoToCrashReport(var6);
               throw new ReportedException(var6);
            }

            try {
               var4.updateEntities();
            } catch (Throwable var7) {
               CrashReport var12 = CrashReport.makeCrashReport(var7, "Exception ticking world entities");
               var4.addWorldInfoToCrashReport(var12);
               throw new ReportedException(var12);
            }

            this.theProfiler.endSection();
            this.theProfiler.startSection("tracker");
            var4.getEntityTracker().updateTrackedEntities();
            this.theProfiler.endSection();
            this.theProfiler.endSection();
         }

         this.timeOfLastDimensionTick[var10][this.tickCounter % 100] = System.nanoTime() - var2;
      }

      this.theProfiler.endStartSection("connection");
      this.getNetworkSystem().networkTick();
      this.theProfiler.endStartSection("players");
      this.serverConfigManager.onTick();
      this.theProfiler.endStartSection("tickables");

      for (int var11 = 0; var11 < this.playersOnline.size(); var11++) {
         this.playersOnline.get(var11).update();
      }

      this.theProfiler.endSection();
   }

   public boolean getAllowNether() {
      return true;
   }

   public void startServerThread() {
      this.serverThread = new Thread(this, "Server thread");
      this.serverThread.start();
   }

   public File getFile(String var1) {
      return new File(this.getDataDirectory(), var1);
   }

   public void logWarning(String var1) {
      logger.warn(var1);
   }

   public WorldServer worldServerForDimension(int var1) {
      return var1 == -1 ? this.worldServers[1] : (var1 == 1 ? this.worldServers[2] : this.worldServers[0]);
   }

   public String getMinecraftVersion() {
      return "1.8.9";
   }

   public int getCurrentPlayerCount() {
      return this.serverConfigManager.getCurrentPlayerCount();
   }

   public int getMaxPlayers() {
      return this.serverConfigManager.getMaxPlayers();
   }

   public String[] getAllUsernames() {
      return this.serverConfigManager.getAllUsernames();
   }

   public GameProfile[] getGameProfiles() {
      return this.serverConfigManager.getAllProfiles();
   }

   public String getServerModName() {
      return "vanilla";
   }

   public CrashReport addServerInfoToCrashReport(CrashReport var1) {
      var1.getCategory().addCrashSectionCallable("Profiler Position", new Callable<String>() {
         public String call() throws Exception {
            return MinecraftServer.this.theProfiler.profilingEnabled ? MinecraftServer.this.theProfiler.getNameOfLastSection() : "N/A (disabled)";
         }
      });
      if (this.serverConfigManager != null) {
         var1.getCategory()
            .addCrashSectionCallable(
               "Player Count",
               new Callable<String>() {
                  public String call() {
                     return MinecraftServer.this.serverConfigManager.getCurrentPlayerCount()
                        + " / "
                        + MinecraftServer.this.serverConfigManager.getMaxPlayers()
                        + "; "
                        + MinecraftServer.this.serverConfigManager.getPlayerList();
                  }
               }
            );
      }

      return var1;
   }

   public List<String> getTabCompletions(ICommandSender var1, String var2, BlockPos var3) {
      ArrayList var4 = Lists.newArrayList();
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
         boolean var12 = !var2.contains(" ");
         List var13 = this.commandManager.getTabCompletionOptions(var1, var2, var3);
         if (var13 != null) {
            for (String var15 : var13) {
               if (var12) {
                  var4.add("/" + var15);
               } else {
                  var4.add(var15);
               }
            }
         }

         return var4;
      } else {
         String[] var5 = var2.split(" ", -1);
         String var6 = var5[var5.length - 1];

         for (String var10 : this.serverConfigManager.getAllUsernames()) {
            if (CommandBase.doesStringStartWith(var6, var10)) {
               var4.add(var10);
            }
         }

         return var4;
      }
   }

   public static MinecraftServer getServer() {
      return mcServer;
   }

   public boolean isAnvilFileSet() {
      return this.anvilFile != null;
   }

   @Override
   public String getName() {
      return "Server";
   }

   @Override
   public void addChatMessage(IChatComponent var1) {
      logger.info(var1.getUnformattedText());
   }

   @Override
   public boolean canCommandSenderUseCommand(int var1, String var2) {
      return true;
   }

   public ICommandManager getCommandManager() {
      return this.commandManager;
   }

   public KeyPair getKeyPair() {
      return this.serverKeyPair;
   }

   public String getServerOwner() {
      return this.serverOwner;
   }

   public void setServerOwner(String var1) {
      this.serverOwner = var1;
   }

   public boolean isSinglePlayer() {
      return this.serverOwner != null;
   }

   public String getFolderName() {
      return this.folderName;
   }

   public void setFolderName(String var1) {
      this.folderName = var1;
   }

   public void setWorldName(String var1) {
      this.worldName = var1;
   }

   public String getWorldName() {
      return this.worldName;
   }

   public void setKeyPair(KeyPair var1) {
      this.serverKeyPair = var1;
   }

   public void setDifficultyForAllWorlds(EnumDifficulty var1) {
      for (int var2 = 0; var2 < this.worldServers.length; var2++) {
         WorldServer var3 = this.worldServers[var2];
         if (var3 != null) {
            if (var3.getWorldInfo().isHardcoreModeEnabled()) {
               var3.getWorldInfo().setDifficulty(EnumDifficulty.HARD);
               var3.setAllowedSpawnTypes(true, true);
            } else if (this.isSinglePlayer()) {
               var3.getWorldInfo().setDifficulty(var1);
               var3.setAllowedSpawnTypes(var3.getDifficulty() != EnumDifficulty.PEACEFUL, true);
            } else {
               var3.getWorldInfo().setDifficulty(var1);
               var3.setAllowedSpawnTypes(this.allowSpawnMonsters(), this.canSpawnAnimals);
            }
         }
      }
   }

   protected boolean allowSpawnMonsters() {
      return true;
   }

   public boolean isDemo() {
      return this.isDemo;
   }

   public void setDemo(boolean var1) {
      this.isDemo = var1;
   }

   public void canCreateBonusChest(boolean var1) {
      this.enableBonusChest = var1;
   }

   public ISaveFormat getActiveAnvilConverter() {
      return this.anvilConverterForAnvilFile;
   }

   public void deleteWorldAndStopServer() {
      this.worldIsBeingDeleted = true;
      this.getActiveAnvilConverter().flushCache();

      for (int var1 = 0; var1 < this.worldServers.length; var1++) {
         WorldServer var2 = this.worldServers[var1];
         if (var2 != null) {
            var2.flush();
         }
      }

      this.getActiveAnvilConverter().deleteWorldDirectory(this.worldServers[0].getSaveHandler().getWorldDirectoryName());
      this.initiateShutdown();
   }

   public String getResourcePackUrl() {
      return this.resourcePackUrl;
   }

   public String getResourcePackHash() {
      return this.resourcePackHash;
   }

   public void setResourcePack(String var1, String var2) {
      this.resourcePackUrl = var1;
      this.resourcePackHash = var2;
   }

   @Override
   public void addServerStatsToSnooper(PlayerUsageSnooper var1) {
      var1.addClientStat("whitelist_enabled", false);
      var1.addClientStat("whitelist_count", 0);
      if (this.serverConfigManager != null) {
         var1.addClientStat("players_current", this.getCurrentPlayerCount());
         var1.addClientStat("players_max", this.getMaxPlayers());
         var1.addClientStat("players_seen", this.serverConfigManager.getAvailablePlayerDat().length);
      }

      var1.addClientStat("uses_auth", this.onlineMode);
      var1.addClientStat("gui_state", this.getGuiEnabled() ? "enabled" : "disabled");
      var1.addClientStat("run_time", (getCurrentTimeMillis() - var1.getMinecraftStartTimeMillis()) / 60L * 1000L);
      var1.addClientStat("avg_tick_ms", (int)(MathHelper.average(this.tickTimeArray) * 1.0E-6));
      int var2 = 0;
      if (this.worldServers != null) {
         for (int var3 = 0; var3 < this.worldServers.length; var3++) {
            if (this.worldServers[var3] != null) {
               WorldServer var4 = this.worldServers[var3];
               WorldInfo var5 = var4.getWorldInfo();
               var1.addClientStat("world[" + var2 + "][dimension]", var4.provider.getDimensionId());
               var1.addClientStat("world[" + var2 + "][mode]", var5.getGameType());
               var1.addClientStat("world[" + var2 + "][difficulty]", var4.getDifficulty());
               var1.addClientStat("world[" + var2 + "][hardcore]", var5.isHardcoreModeEnabled());
               var1.addClientStat("world[" + var2 + "][generator_name]", var5.getTerrainType().getWorldTypeName());
               var1.addClientStat("world[" + var2 + "][generator_version]", var5.getTerrainType().getGeneratorVersion());
               var1.addClientStat("world[" + var2 + "][height]", this.buildLimit);
               var1.addClientStat("world[" + var2 + "][chunks_loaded]", var4.getChunkProvider().getLoadedChunkCount());
               var2++;
            }
         }
      }

      var1.addClientStat("worlds", var2);
   }

   @Override
   public void addServerTypeToSnooper(PlayerUsageSnooper var1) {
      var1.addStatToSnooper("singleplayer", this.isSinglePlayer());
      var1.addStatToSnooper("server_brand", this.getServerModName());
      var1.addStatToSnooper("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
      var1.addStatToSnooper("dedicated", this.isDedicatedServer());
   }

   @Override
   public boolean isSnooperEnabled() {
      return true;
   }

   public abstract boolean isDedicatedServer();

   public boolean isServerInOnlineMode() {
      return this.onlineMode;
   }

   public void setOnlineMode(boolean var1) {
      this.onlineMode = var1;
   }

   public boolean getCanSpawnAnimals() {
      return this.canSpawnAnimals;
   }

   public void setCanSpawnAnimals(boolean var1) {
      this.canSpawnAnimals = var1;
   }

   public boolean getCanSpawnNPCs() {
      return this.canSpawnNPCs;
   }

   public abstract boolean shouldUseNativeTransport();

   public void setCanSpawnNPCs(boolean var1) {
      this.canSpawnNPCs = var1;
   }

   public boolean isPVPEnabled() {
      return this.pvpEnabled;
   }

   public void setAllowPvp(boolean var1) {
      this.pvpEnabled = var1;
   }

   public boolean isFlightAllowed() {
      return this.allowFlight;
   }

   public void setAllowFlight(boolean var1) {
      this.allowFlight = var1;
   }

   public abstract boolean isCommandBlockEnabled();

   public String getMOTD() {
      return this.motd;
   }

   public void setMOTD(String var1) {
      this.motd = var1;
   }

   public int getBuildLimit() {
      return this.buildLimit;
   }

   public void setBuildLimit(int var1) {
      this.buildLimit = var1;
   }

   public boolean isServerStopped() {
      return this.serverStopped;
   }

   public ServerConfigurationManager getConfigurationManager() {
      return this.serverConfigManager;
   }

   public void setConfigManager(ServerConfigurationManager var1) {
      this.serverConfigManager = var1;
   }

   public void setGameType(WorldSettings.GameType var1) {
      for (int var2 = 0; var2 < this.worldServers.length; var2++) {
         getServer().worldServers[var2].getWorldInfo().setGameType(var1);
      }
   }

   public NetworkSystem getNetworkSystem() {
      return this.networkSystem;
   }

   public boolean serverIsInRunLoop() {
      return this.serverIsRunning;
   }

   public boolean getGuiEnabled() {
      return false;
   }

   public abstract String shareToLAN(WorldSettings.GameType var1, boolean var2);

   public int getTickCounter() {
      return this.tickCounter;
   }

   public void enableProfiling() {
      this.startProfiling = true;
   }

   public PlayerUsageSnooper getPlayerUsageSnooper() {
      return this.usageSnooper;
   }

   @Override
   public BlockPos getPosition() {
      return BlockPos.ORIGIN;
   }

   @Override
   public Vec3 getPositionVector() {
      return new Vec3(0.0, 0.0, 0.0);
   }

   @Override
   public World getEntityWorld() {
      return this.worldServers[0];
   }

   @Override
   public Entity getCommandSenderEntity() {
      return null;
   }

   public int getSpawnProtectionSize() {
      return 16;
   }

   public boolean isBlockProtected(World var1, BlockPos var2, EntityPlayer var3) {
      return false;
   }

   public boolean getForceGamemode() {
      return this.isGamemodeForced;
   }

   public Proxy getServerProxy() {
      return this.serverProxy;
   }

   public static long getCurrentTimeMillis() {
      return System.currentTimeMillis();
   }

   public int getMaxPlayerIdleMinutes() {
      return this.maxPlayerIdleMinutes;
   }

   public void setPlayerIdleTimeout(int var1) {
      this.maxPlayerIdleMinutes = var1;
   }

   @Override
   public IChatComponent getDisplayName() {
      return new ChatComponentText(this.getName());
   }

   public boolean isAnnouncingPlayerAchievements() {
      return true;
   }

   public MinecraftSessionService getMinecraftSessionService() {
      return this.sessionService;
   }

   public GameProfileRepository getGameProfileRepository() {
      return this.profileRepo;
   }

   public PlayerProfileCache getPlayerProfileCache() {
      return this.profileCache;
   }

   public ServerStatusResponse getServerStatusResponse() {
      return this.statusResponse;
   }

   public void refreshStatusNextTick() {
      this.nanoTimeSinceStatusRefresh = 0L;
   }

   public Entity getEntityFromUuid(UUID var1) {
      for (WorldServer var5 : this.worldServers) {
         if (var5 != null) {
            Entity var6 = var5.getEntityFromUuid(var1);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   @Override
   public boolean sendCommandFeedback() {
      return getServer().worldServers[0].getGameRules().getBoolean("sendCommandFeedback");
   }

   @Override
   public void setCommandStat(CommandResultStats.Type var1, int var2) {
   }

   public int getMaxWorldSize() {
      return 29999984;
   }

   public <V> ListenableFuture<V> callFromMainThread(Callable<V> var1) {
      Validate.notNull(var1);
      if (!this.isCallingFromMinecraftThread() && !this.isServerStopped()) {
         ListenableFutureTask var2 = ListenableFutureTask.create(var1);
         synchronized (this.futureTaskQueue) {
            this.futureTaskQueue.add(var2);
            return var2;
         }
      } else {
         try {
            return Futures.immediateFuture(var1.call());
         } catch (Exception var6) {
            return Futures.immediateFailedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> addScheduledTask(Runnable var1) {
      Validate.notNull(var1);
      return this.callFromMainThread(Executors.callable(var1));
   }

   @Override
   public boolean isCallingFromMinecraftThread() {
      return Thread.currentThread() == this.serverThread;
   }

   public int getNetworkCompressionTreshold() {
      return 256;
   }
}
