package net.minecraft.server;

import dev.tenacity.event.impl.player.PushOutOfBlockEvent;
import dev.tenacity.Client;
import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.security.KeyPair;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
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

    public MinecraftServer(Proxy par0, File par1) {
        this.serverProxy = par0;
        mcServer = this;
        this.anvilFile = null;
        this.networkSystem = null;
        this.profileCache = new PlayerProfileCache(this, par1);
        this.commandManager = null;
        this.anvilConverterForAnvilFile = null;
        this.authService = new YggdrasilAuthenticationService(par0, UUID.randomUUID().toString());
        this.sessionService = this.authService.createMinecraftSessionService();
        this.profileRepo = this.authService.createProfileRepository();
    }

    public MinecraftServer(File par0, Proxy par1, File par2) {
        this.serverProxy = par1;
        mcServer = this;
        this.anvilFile = par0;
        this.networkSystem = new NetworkSystem(this);
        this.profileCache = new PlayerProfileCache(this, par2);
        this.commandManager = this.createNewCommandManager();
        this.anvilConverterForAnvilFile = new AnvilSaveConverter(par0);
        this.authService = new YggdrasilAuthenticationService(par1, UUID.randomUUID().toString());
        this.sessionService = this.authService.createMinecraftSessionService();
        this.profileRepo = this.authService.createProfileRepository();
    }

    protected ServerCommandManager createNewCommandManager() {
        return new ServerCommandManager();
    }

    protected abstract boolean startServer() throws IOException;

    protected void convertMapIfNeeded(String par0) {
        if (this.getActiveAnvilConverter().isOldMapFormat(par0)) {
            logger.info("Converting map!");
            this.setUserMessage("menu.convertingLevel");
            this.getActiveAnvilConverter().convertMapFormat(par0, new IProgressUpdate() {
                private long startTime = System.currentTimeMillis();

                @Override
                public void displaySavingString(String par0) {
                }

                @Override
                public void resetProgressAndMessage(String par0) {
                }

                @Override
                public void setLoadingProgress(int par0) {
                    if (System.currentTimeMillis() - this.startTime >= 1000L) {
                        this.startTime = System.currentTimeMillis();
                        MinecraftServer.logger.info("Converting... " + par0 + "%");
                    }
                }

                @Override
                public void setDoneWorking() {
                }

                @Override
                public void displayLoadingString(String par0) {
                }
            });
        }
    }

    protected synchronized void setUserMessage(String par0) {
        this.userMessage = par0;
    }

    public synchronized String getUserMessage() {
        return this.userMessage;
    }

    protected void loadAllWorlds(String par0, String par1, long par2, WorldType par3, String par4) {
        this.convertMapIfNeeded(par0);
        this.setUserMessage("menu.loadingLevel");
        this.worldServers = new WorldServer[3];
        this.timeOfLastDimensionTick = new long[this.worldServers.length][100];
        ISaveHandler var7 = this.anvilConverterForAnvilFile.getSaveLoader(par0, true);
        this.setResourcePackFromWorld(this.getFolderName(), var7);
        WorldInfo var8 = var7.loadWorldInfo();
        WorldSettings var9;
        if (var8 == null) {
            if (this.isDemo()) {
                var9 = DemoWorldServer.demoWorldSettings;
            } else {
                var9 = new WorldSettings(par2, this.getGameType(), this.canStructuresSpawn(), this.isHardcore(), par4);
                var9.setWorldName(par4);
                if (this.enableBonusChest) {
                    var9.enableBonusChest();
                }
            }

            var8 = new WorldInfo(var9, par1);
        } else {
            var8.setWorldName(par1);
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
                    this.worldServers[var10] = (WorldServer)new DemoWorldServer(
                            this, var7, var8, var11, this.theProfiler
                        )
                        .init();
                } else {
                    this.worldServers[var10] = (WorldServer)new WorldServer(this, var7, var8, var11, this.theProfiler)
                        .init();
                }

                this.worldServers[var10].initialize(var9);
            } else {
                this.worldServers[var10] = (WorldServer)new WorldServerMulti(
                        this, var7, var11, this.worldServers[0], this.theProfiler
                    )
                    .init();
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
        byte var1 = 16;
        byte var2 = 4;
        short var3 = 192;
        short var4 = 625;
        int var5 = 0;
        this.setUserMessage("menu.generatingTerrain");
        byte var6 = 0;
        logger.info("Preparing start region for level " + var6);
        WorldServer var7 = this.worldServers[var6];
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

    protected void setResourcePackFromWorld(String par0, ISaveHandler par1) {
        File var3 = new File(par1.getWorldDirectory(), "resources.zip");
        if (var3.isFile()) {
            this.setResourcePack("level://" + par0 + "/" + var3.getName(), "");
        }
    }

    public abstract boolean canStructuresSpawn();

    public abstract WorldSettings.GameType getGameType();

    public abstract EnumDifficulty getDifficulty();

    public abstract boolean isHardcore();

    public abstract int getOpPermissionLevel();

    public abstract boolean shouldBroadcastRconToOps();

    public abstract boolean shouldBroadcastConsoleToOps();

    protected void outputPercentRemaining(String par0, int par1) {
        this.currentTask = par0;
        this.percentDone = par1;
        logger.info(par0 + ": " + par1 + "%");
    }

    protected void clearCurrentTask() {
        this.currentTask = null;
        this.percentDone = 0;
    }

    protected void saveAllWorlds(boolean par0) {
        if (!this.worldIsBeingDeleted) {
            for (WorldServer var5 : this.worldServers) {
                if (var5 != null) {
                    if (!par0) {
                        logger.info(
                            "Saving chunks for level '"
                                + var5.getWorldInfo().getWorldName()
                                + "'/"
                                + var5.provider.getDimensionName()
                        );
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
        try {
            if (!this.worldIsBeingDeleted) {
                logger.info("Stopping server");
                Client.INSTANCE.getEventProtocol().handleEvent(new PushOutOfBlockEvent());
                if (this.getNetworkSystem() != null) {
                    this.getNetworkSystem().terminateEndpoints();
                }

                if (this.serverConfigManager != null) {
                    logger.info("Saving players");
                    this.serverConfigManager.saveAllPlayerData();
                    this.serverConfigManager.removeAllPlayers();
                }

                if (this.worldServers != null) {
                    logger.info("Saving worlds");
                    this.saveAllWorlds(false);

                    for (WorldServer var4 : this.worldServers) {
                        var4.flush();
                    }
                }

                if (this.usageSnooper.isSnooperRunning()) {
                    this.usageSnooper.stopSnooper();
                }
            }
        } finally {
            this.worldServers = null;
            this.timeOfLastDimensionTick = (long[][])null;
            if (mcServer == this) {
                mcServer = null;
            }
        }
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
        try {
            if (this.startServer()) {
                this.currentTime = getCurrentTimeMillis();
                long var1 = 0L;
                this.statusResponse.setServerDescription(new ChatComponentText(this.motd));
                this.statusResponse
                    .setProtocolVersionInfo(new ServerStatusResponse.MinecraftProtocolVersionIdentifier("1.8.9", 47));
                this.addFaviconToStatusResponse(this.statusResponse);

                while (this.serverRunning) {
                    long var49 = getCurrentTimeMillis();
                    long var5 = var49 - this.currentTime;
                    if (var5 > 2000L && this.currentTime - this.timeOfLastWarning >= 15000L) {
                        logger.warn(
                            "Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)",
                            new Object[]{var5, var5 / 50L}
                        );
                        var5 = 2000L;
                        this.timeOfLastWarning = this.currentTime;
                    }

                    if (var5 < 0L) {
                        logger.warn("Time ran backwards! Did the system time change?");
                        var5 = 0L;
                    }

                    var1 += var5;
                    this.currentTime = var49;
                    if (this.worldServers[0].areAllPlayersAsleep()) {
                        this.tick();
                        var1 = 0L;
                    } else {
                        while (var1 > 50L) {
                            var1 -= 50L;
                            this.tick();
                        }
                    }

                    Thread.sleep(Math.max(1L, 50L - var1));
                    this.serverIsRunning = true;
                }
            } else {
                this.finalTick((CrashReport)null);
            }
        } catch (Throwable var46) {
            logger.error("Encountered an unexpected exception", var46);
            CrashReport var2 = null;
            if (var46 instanceof ReportedException) {
                var2 = this.addServerInfoToCrashReport(((ReportedException)var46).getCrashReport());
            } else {
                var2 = this.addServerInfoToCrashReport(new CrashReport("Exception in server tick loop", var46));
            }

            File var3 = new File(
                new File(this.getDataDirectory(), "crash-reports"),
                "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-server.txt"
            );
            if (var2.saveToFile(var3)) {
                logger.error("This crash report has been saved to: " + var3.getAbsolutePath());
            } else {
                logger.error("We were unable to save this crash report to disk.");
            }

            this.finalTick(var2);
        } finally {
            try {
                this.serverStopped = true;
                this.stopServer();
            } catch (Throwable var44) {
                logger.error("Exception stopping the server", var44);
            } finally {
                this.systemExitNow();
            }
        }
    }

    private void addFaviconToStatusResponse(ServerStatusResponse par0) {
        File var2 = this.getFile("server-icon.png");
        if (var2.isFile()) {
            ByteBuf var3 = Unpooled.buffer();

            try {
                BufferedImage var4 = ImageIO.read(var2);
                Validate.validState(var4.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
                Validate.validState(var4.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
                ImageIO.write(var4, "PNG", new ByteBufOutputStream(var3));
                ByteBuf var5 = Base64.encode(var3);
                par0.setFavicon("data:image/png;base64," + var5.toString(Charsets.UTF_8));
            } catch (Exception var9) {
                logger.error("Couldn't load server icon", var9);
            } finally {
                var3.release();
            }
        }
    }

    public File getDataDirectory() {
        return new File(".");
    }

    protected void finalTick(CrashReport par0) {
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
            this.statusResponse
                .setPlayerCountData(
                    new ServerStatusResponse.PlayerCountData(this.getMaxPlayers(), this.getCurrentPlayerCount())
                );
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
                            new S03PacketTimeUpdate(
                                var4.getTotalWorldTime(),
                                var4.getWorldTime(),
                                var4.getGameRules().getBoolean("doDaylightCycle")
                            ),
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

    public File getFile(String par0) {
        return new File(this.getDataDirectory(), par0);
    }

    public void logWarning(String par0) {
        logger.warn(par0);
    }

    public WorldServer worldServerForDimension(int par0) {
        return par0 == -1 ? this.worldServers[1] : (par0 == 1 ? this.worldServers[2] : this.worldServers[0]);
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

    public CrashReport addServerInfoToCrashReport(CrashReport par0) {
        par0.getCategory()
            .addCrashSectionCallable(
                "Profiler Position",
                new Callable<String>() {
                    public String call() throws Exception {
                        return MinecraftServer.this.theProfiler.profilingEnabled
                            ? MinecraftServer.this.theProfiler.getNameOfLastSection()
                            : "N/A (disabled)";
                    }
                }
            );
        if (this.serverConfigManager != null) {
            par0.getCategory()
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

        return par0;
    }

    public List<String> getTabCompletions(ICommandSender par0, String par1, BlockPos par2) {
        ArrayList var4 = Lists.newArrayList();
        if (par1.startsWith("/")) {
            par1 = par1.substring(1);
            boolean var12 = !par1.contains(" ");
            List var13 = this.commandManager.getTabCompletionOptions(par0, par1, par2);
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
            String[] var5 = par1.split(" ", -1);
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
    public void addChatMessage(IChatComponent par0) {
        logger.info(par0.getUnformattedText());
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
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

    public void setServerOwner(String par0) {
        this.serverOwner = par0;
    }

    public boolean isSinglePlayer() {
        return this.serverOwner != null;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public void setFolderName(String par0) {
        this.folderName = par0;
    }

    public void setWorldName(String par0) {
        this.worldName = par0;
    }

    public String getWorldName() {
        return this.worldName;
    }

    public void setKeyPair(KeyPair par0) {
        this.serverKeyPair = par0;
    }

    public void setDifficultyForAllWorlds(EnumDifficulty par0) {
        for (int var2 = 0; var2 < this.worldServers.length; var2++) {
            WorldServer var3 = this.worldServers[var2];
            if (var3 != null) {
                if (var3.getWorldInfo().isHardcoreModeEnabled()) {
                    var3.getWorldInfo().setDifficulty(EnumDifficulty.HARD);
                    var3.setAllowedSpawnTypes(true, true);
                } else if (this.isSinglePlayer()) {
                    var3.getWorldInfo().setDifficulty(par0);
                    var3.setAllowedSpawnTypes(var3.getDifficulty() != EnumDifficulty.PEACEFUL, true);
                } else {
                    var3.getWorldInfo().setDifficulty(par0);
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

    public void setDemo(boolean par0) {
        this.isDemo = par0;
    }

    public void canCreateBonusChest(boolean par0) {
        this.enableBonusChest = par0;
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

        this.getActiveAnvilConverter()
            .deleteWorldDirectory(this.worldServers[0].getSaveHandler().getWorldDirectoryName());
        this.initiateShutdown();
    }

    public String getResourcePackUrl() {
        return this.resourcePackUrl;
    }

    public String getResourcePackHash() {
        return this.resourcePackHash;
    }

    public void setResourcePack(String par0, String par1) {
        this.resourcePackUrl = par0;
        this.resourcePackHash = par1;
    }

    @Override
    public void addServerStatsToSnooper(PlayerUsageSnooper par0) {
        par0.addClientStat("whitelist_enabled", false);
        par0.addClientStat("whitelist_count", 0);
        if (this.serverConfigManager != null) {
            par0.addClientStat("players_current", this.getCurrentPlayerCount());
            par0.addClientStat("players_max", this.getMaxPlayers());
            par0.addClientStat("players_seen", this.serverConfigManager.getAvailablePlayerDat().length);
        }

        par0.addClientStat("uses_auth", this.onlineMode);
        par0.addClientStat("gui_state", this.getGuiEnabled() ? "enabled" : "disabled");
        par0.addClientStat("run_time", (getCurrentTimeMillis() - par0.getMinecraftStartTimeMillis()) / 60L * 1000L);
        par0.addClientStat("avg_tick_ms", (int)(MathHelper.average(this.tickTimeArray) * 1.0E-6));
        int var2 = 0;
        if (this.worldServers != null) {
            for (int var3 = 0; var3 < this.worldServers.length; var3++) {
                if (this.worldServers[var3] != null) {
                    WorldServer var4 = this.worldServers[var3];
                    WorldInfo var5 = var4.getWorldInfo();
                    par0.addClientStat("world[" + var2 + "][dimension]", var4.provider.getDimensionId());
                    par0.addClientStat("world[" + var2 + "][mode]", var5.getGameType());
                    par0.addClientStat("world[" + var2 + "][difficulty]", var4.getDifficulty());
                    par0.addClientStat("world[" + var2 + "][hardcore]", var5.isHardcoreModeEnabled());
                    par0.addClientStat("world[" + var2 + "][generator_name]", var5.getTerrainType().getWorldTypeName());
                    par0.addClientStat(
                        "world[" + var2 + "][generator_version]", var5.getTerrainType().getGeneratorVersion()
                    );
                    par0.addClientStat("world[" + var2 + "][height]", this.buildLimit);
                    par0.addClientStat(
                        "world[" + var2 + "][chunks_loaded]", var4.getChunkProvider().getLoadedChunkCount()
                    );
                    var2++;
                }
            }
        }

        par0.addClientStat("worlds", var2);
    }

    @Override
    public void addServerTypeToSnooper(PlayerUsageSnooper par0) {
        par0.addStatToSnooper("singleplayer", this.isSinglePlayer());
        par0.addStatToSnooper("server_brand", this.getServerModName());
        par0.addStatToSnooper("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
        par0.addStatToSnooper("dedicated", this.isDedicatedServer());
    }

    @Override
    public boolean isSnooperEnabled() {
        return true;
    }

    public abstract boolean isDedicatedServer();

    public boolean isServerInOnlineMode() {
        return this.onlineMode;
    }

    public void setOnlineMode(boolean par0) {
        this.onlineMode = par0;
    }

    public boolean getCanSpawnAnimals() {
        return this.canSpawnAnimals;
    }

    public void setCanSpawnAnimals(boolean par0) {
        this.canSpawnAnimals = par0;
    }

    public boolean getCanSpawnNPCs() {
        return this.canSpawnNPCs;
    }

    public abstract boolean shouldUseNativeTransport();

    public void setCanSpawnNPCs(boolean par0) {
        this.canSpawnNPCs = par0;
    }

    public boolean isPVPEnabled() {
        return this.pvpEnabled;
    }

    public void setAllowPvp(boolean par0) {
        this.pvpEnabled = par0;
    }

    public boolean isFlightAllowed() {
        return this.allowFlight;
    }

    public void setAllowFlight(boolean par0) {
        this.allowFlight = par0;
    }

    public abstract boolean isCommandBlockEnabled();

    public String getMOTD() {
        return this.motd;
    }

    public void setMOTD(String par0) {
        this.motd = par0;
    }

    public int getBuildLimit() {
        return this.buildLimit;
    }

    public void setBuildLimit(int par0) {
        this.buildLimit = par0;
    }

    public boolean isServerStopped() {
        return this.serverStopped;
    }

    public ServerConfigurationManager getConfigurationManager() {
        return this.serverConfigManager;
    }

    public void setConfigManager(ServerConfigurationManager par0) {
        this.serverConfigManager = par0;
    }

    public void setGameType(WorldSettings.GameType par0) {
        for (int var2 = 0; var2 < this.worldServers.length; var2++) {
            getServer().worldServers[var2].getWorldInfo().setGameType(par0);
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

    public abstract String shareToLAN(WorldSettings.GameType par0, boolean par1);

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

    public boolean isBlockProtected(World par0, BlockPos par1, EntityPlayer par2) {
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

    public void setPlayerIdleTimeout(int par0) {
        this.maxPlayerIdleMinutes = par0;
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

    public Entity getEntityFromUuid(UUID par0) {
        for (WorldServer var5 : this.worldServers) {
            if (var5 != null) {
                Entity var6 = var5.getEntityFromUuid(par0);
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
    public void setCommandStat(CommandResultStats.Type par0, int par1) {
    }

    public int getMaxWorldSize() {
        return 29999984;
    }

    public <V> ListenableFuture<V> callFromMainThread(Callable<V> par0) {
        Validate.notNull(par0);
        if (!this.isCallingFromMinecraftThread() && !this.isServerStopped()) {
            ListenableFutureTask var2 = ListenableFutureTask.create(par0);
            synchronized (this.futureTaskQueue) {
                this.futureTaskQueue.add(var2);
                return var2;
            }
        } else {
            try {
                return Futures.immediateFuture(par0.call());
            } catch (Exception var6) {
                return Futures.immediateFailedFuture(var6);
            }
        }
    }

    @Override
    public ListenableFuture<Object> addScheduledTask(Runnable par0) {
        Validate.notNull(par0);
        return this.callFromMainThread(Executors.callable(par0));
    }

    @Override
    public boolean isCallingFromMinecraftThread() {
        return Thread.currentThread() == this.serverThread;
    }

    public int getNetworkCompressionTreshold() {
        return 256;
    }
}
