package net.minecraft.client;

import a.core.event.C102;
import a.core.util.C123;
import a.modules.impl.misc.C136;
import a.core.event.C14;
import a.core.enum.C150;
import a.core.util.C157;
import a.core.event.C170;
import a.modules.impl.render.C224;
import a.core.util.C240;
import a.core.event.C319;
import a.core.event.C320;
import a.modules.impl.render.C345;
import a.core.event.C353;
import a.modules.impl.render.C359;
import a.core.event.C362;
import a.core.util.C443;
import a.modules.impl.combat.C451;
import a.core.util.C47;
import a.modules.impl.render.C48;
import a.modules.impl.render.C57;
import a.core.event.C90;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMemoryErrorScreen;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSleepMP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.achievement.GuiAchievement;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.resources.ResourceIndex;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Bootstrap;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseHelper;
import net.minecraft.util.MovementInputFromOptions;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ScreenShotHelper;
import net.minecraft.util.Session;
import net.minecraft.util.Timer;
import net.minecraft.util.Util;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class Minecraft implements IThreadListener, IPlayerUsage {
   private static final Logger logger = LogManager.getLogger();
   private static final ResourceLocation locationMojangPng = new ResourceLocation("textures/gui/title/mojang.png");
   public static byte[] memoryReserve;
   private static final List<DisplayMode> macDisplayModes;
   private final File fileResourcepacks;
   private final PropertyMap twitchDetails;
   private final PropertyMap profileProperties;
   private ServerData currentServerData;
   private TextureManager renderEngine;
   private static Minecraft theMinecraft;
   public PlayerControllerMP playerController;
   private boolean fullscreen;
   private final boolean enableGLErrorChecking = true;
   private boolean hasCrashed;
   private int ticks = 0;
   private CrashReport crashReporter;
   public int displayWidth;
   public int displayHeight;
   public Timer timer = new Timer(20.0F);
   private final PlayerUsageSnooper usageSnooper = new PlayerUsageSnooper("client", this, MinecraftServer.getCurrentTimeMillis());
   public WorldClient theWorld;
   public RenderGlobal renderGlobal;
   private RenderManager renderManager;
   private RenderItem renderItem;
   private ItemRenderer itemRenderer;
   public EntityPlayerSP thePlayer;
   private Entity renderViewEntity;
   public Entity pointedEntity;
   public EffectRenderer effectRenderer;
   public Session session;
   private boolean isGamePaused;
   public IFontRenderer fontRendererObj;
   public IFontRenderer standardGalacticFontRenderer;
   public GuiScreen currentScreen;
   public LoadingScreenRenderer loadingScreen;
   public EntityRenderer entityRenderer;
   public int leftClickCounter;
   private final int tempDisplayWidth;
   private final int tempDisplayHeight;
   private IntegratedServer theIntegratedServer;
   public GuiAchievement guiAchievement;
   public GuiIngame ingameGUI;
   public boolean skipRenderWorld;
   public MovingObjectPosition objectMouseOver;
   public GameSettings gameSettings;
   public MouseHelper mouseHelper;
   public final File mcDataDir;
   private final File fileAssets;
   private final String launchedVersion;
   private final Proxy proxy;
   private ISaveFormat saveLoader;
   private static int debugFPS;
   public int rightClickDelayTimer;
   private String serverName;
   private int serverPort;
   public boolean inGameHasFocus;
   long systemTime = getSystemTime();
   private int joinPlayerCounter;
   public final FrameTimer frameTimer = new FrameTimer();
   long startNanoTime = System.nanoTime();
   private final boolean jvm64bit;
   private final boolean isDemo;
   private NetworkManager myNetworkManager;
   private boolean integratedServerIsRunning;
   public final Profiler mcProfiler = new Profiler();
   private long debugCrashKeyPressTime = -1L;
   private IReloadableResourceManager mcResourceManager;
   private final IMetadataSerializer metadataSerializer_ = new IMetadataSerializer();
   private final List<IResourcePack> defaultResourcePacks = Lists.newArrayList();
   private final DefaultResourcePack mcDefaultResourcePack;
   private ResourcePackRepository mcResourcePackRepository;
   private LanguageManager mcLanguageManager;
   private Framebuffer framebufferMc;
   private TextureMap textureMapBlocks;
   private SoundHandler mcSoundHandler;
   private MusicTicker mcMusicTicker;
   private ResourceLocation mojangLogo;
   private final MinecraftSessionService sessionService;
   private SkinManager skinManager;
   private final Queue<FutureTask<?>> scheduledTasks = Queues.newArrayDeque();
   private final Thread mcThread = Thread.currentThread();
   private ModelManager modelManager;
   private BlockRendererDispatcher blockRenderDispatcher;
   volatile boolean running = true;
   public String debug = "";
   public boolean renderChunksMany = true;
   long debugUpdateTime = getSystemTime();
   int fpsCounter;
   long prevFrameTime = -1L;
   private String debugProfilerName = "root";

   public Minecraft(GameConfiguration var1) {
      theMinecraft = this;
      this.mcDataDir = var1.folderInfo.mcDataDir;
      this.fileAssets = var1.folderInfo.assetsDir;
      this.fileResourcepacks = var1.folderInfo.resourcePacksDir;
      this.launchedVersion = var1.gameInfo.version;
      this.twitchDetails = var1.userInfo.userProperties;
      this.profileProperties = var1.userInfo.profileProperties;
      this.mcDefaultResourcePack = new DefaultResourcePack(new ResourceIndex(var1.folderInfo.assetsDir, var1.folderInfo.assetIndex).getResourceMap());
      this.proxy = var1.userInfo.proxy == null ? Proxy.NO_PROXY : var1.userInfo.proxy;
      this.sessionService = new YggdrasilAuthenticationService(var1.userInfo.proxy, UUID.randomUUID().toString()).createMinecraftSessionService();
      this.session = var1.userInfo.session;
      logger.info("Setting user: " + this.session.getUsername());
      logger.info("(Session ID is " + this.session.getSessionID() + ")");
      this.isDemo = var1.gameInfo.isDemo;
      this.displayWidth = var1.displayInfo.width > 0 ? var1.displayInfo.width : 1;
      this.displayHeight = var1.displayInfo.height > 0 ? var1.displayInfo.height : 1;
      this.tempDisplayWidth = var1.displayInfo.width;
      this.tempDisplayHeight = var1.displayInfo.height;
      this.fullscreen = var1.displayInfo.fullscreen;
      this.jvm64bit = isJvm64bit();
      this.theIntegratedServer = new IntegratedServer(this);
      if (var1.serverInfo.serverName != null) {
         this.serverName = var1.serverInfo.serverName;
         this.serverPort = var1.serverInfo.serverPort;
      }

      ImageIO.setUseCache(false);
      Bootstrap.register();
   }

   public void run() {
      this.running = true;

      try {
         this.startGame();
      } catch (Throwable var10) {
         CrashReport var2 = CrashReport.makeCrashReport(var10, "Initializing game");
         var2.makeCategory("Initialization");
         this.displayCrashReport(this.addGraphicsAndWorldToCrashReport(var2));
         return;
      }

      try {
         while (this.running) {
            if (this.hasCrashed && this.crashReporter != null) {
               this.displayCrashReport(this.crashReporter);
            } else {
               try {
                  this.runGameLoop();
               } catch (OutOfMemoryError var9) {
                  this.freeMemory();
                  this.displayGuiScreen(new GuiMemoryErrorScreen());
                  System.gc();
               }
            }
         }
      } catch (ReportedException var11) {
         this.addGraphicsAndWorldToCrashReport(var11.getCrashReport());
         this.freeMemory();
         logger.fatal("Reported exception thrown!", var11);
         this.displayCrashReport(var11.getCrashReport());
      } catch (Throwable var12) {
         CrashReport var14 = this.addGraphicsAndWorldToCrashReport(new CrashReport("Unexpected error", var12));
         this.freeMemory();
         logger.fatal("Unreported exception thrown!", var12);
         this.displayCrashReport(var14);
      } finally {
         this.shutdownMinecraftApplet();
      }
   }

   private void startGame() throws LWJGLException {
      this.gameSettings = new GameSettings(this, this.mcDataDir);
      this.defaultResourcePacks.add(this.mcDefaultResourcePack);
      this.startTimerHackThread();
      this.gameSettings.guiScale = 2;
      if (this.gameSettings.overrideHeight > 0 && this.gameSettings.overrideWidth > 0) {
         this.displayWidth = this.gameSettings.overrideWidth;
         this.displayHeight = this.gameSettings.overrideHeight;
      }

      logger.info("LWJGL Version: " + Sys.getVersion());
      this.setWindowIcon();
      this.setInitialDisplayMode();
      this.createDisplay();
      OpenGlHelper.initializeTextures();
      this.framebufferMc = new Framebuffer(this.displayWidth, this.displayHeight, true);
      this.framebufferMc.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
      this.registerMetadataSerializers();
      this.mcResourcePackRepository = new ResourcePackRepository(
         this.fileResourcepacks, new File(this.mcDataDir, "server-resource-packs"), this.mcDefaultResourcePack, this.metadataSerializer_, this.gameSettings
      );
      this.mcResourceManager = new SimpleReloadableResourceManager(this.metadataSerializer_);
      this.mcLanguageManager = new LanguageManager(this.metadataSerializer_, this.gameSettings.language);
      this.mcResourceManager.registerReloadListener(this.mcLanguageManager);
      this.refreshResources();
      this.renderEngine = new TextureManager(this.mcResourceManager);
      this.mcResourceManager.registerReloadListener(this.renderEngine);
      C150.setupFonts();
      C48.continueCount();
      this.skinManager = new SkinManager(this.renderEngine, new File(this.fileAssets, "skins"), this.sessionService);
      this.saveLoader = new AnvilSaveConverter(new File(this.mcDataDir, "saves"));
      this.mcSoundHandler = new SoundHandler(this.mcResourceManager, this.gameSettings);
      this.mcResourceManager.registerReloadListener(this.mcSoundHandler);
      this.mcMusicTicker = new MusicTicker(this);
      C48.continueCount();
      this.fontRendererObj = new IFontRenderer(this.gameSettings, new ResourceLocation("textures/font/ascii.png"), this.renderEngine, false);
      if (this.gameSettings.language != null) {
         this.fontRendererObj.setUnicodeFlag(this.isUnicode());
         this.fontRendererObj.setBidiFlag(this.mcLanguageManager.isCurrentLanguageBidirectional());
      }

      C48.continueCount();
      this.standardGalacticFontRenderer = new IFontRenderer(this.gameSettings, new ResourceLocation("textures/font/ascii_sga.png"), this.renderEngine, false);
      this.mcResourceManager.registerReloadListener(this.fontRendererObj);
      this.mcResourceManager.registerReloadListener(this.standardGalacticFontRenderer);
      this.mcResourceManager.registerReloadListener(new GrassColorReloadListener());
      this.mcResourceManager.registerReloadListener(new FoliageColorReloadListener());
      AchievementList.openInventory.setStatStringFormatter(var1x -> {
         try {
            return String.format(var1x, GameSettings.getKeyDisplayString(this.gameSettings.keyBindInventory.getKeyCode()));
         } catch (Exception var3) {
            return "Error: " + var3.getLocalizedMessage();
         }
      });
      C48.continueCount();
      this.mouseHelper = new MouseHelper();
      this.checkGLError("Pre startup");
      GlStateManager.enableTexture2D();
      GlStateManager.shadeModel(7425);
      GlStateManager.clearDepth(1.0);
      GlStateManager.enableDepth();
      GlStateManager.depthFunc(515);
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.cullFace(1029);
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      GlStateManager.matrixMode(5888);
      this.checkGLError("Startup");
      C48.continueCount();
      this.textureMapBlocks = new TextureMap("textures");
      this.textureMapBlocks.setMipmapLevels(this.gameSettings.mipmapLevels);
      this.renderEngine.loadTickableTexture(TextureMap.locationBlocksTexture, this.textureMapBlocks);
      this.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
      this.textureMapBlocks.setBlurMipmapDirect(false, this.gameSettings.mipmapLevels > 0);
      this.modelManager = new ModelManager(this.textureMapBlocks);
      this.mcResourceManager.registerReloadListener(this.modelManager);
      this.renderItem = new RenderItem(this.renderEngine, this.modelManager);
      this.renderManager = new RenderManager(this.renderEngine, this.renderItem);
      C48.continueCount();
      this.itemRenderer = new ItemRenderer(this);
      this.mcResourceManager.registerReloadListener(this.renderItem);
      this.entityRenderer = new EntityRenderer(this, this.mcResourceManager);
      this.mcResourceManager.registerReloadListener(this.entityRenderer);
      this.blockRenderDispatcher = new BlockRendererDispatcher(this.modelManager.getBlockModelShapes(), this.gameSettings);
      this.mcResourceManager.registerReloadListener(this.blockRenderDispatcher);
      this.renderGlobal = new RenderGlobal(this);
      this.mcResourceManager.registerReloadListener(this.renderGlobal);
      C48.continueCount();
      this.guiAchievement = new GuiAchievement(this);
      GlStateManager.viewport(0, 0, this.displayWidth, this.displayHeight);
      this.effectRenderer = new EffectRenderer(this.theWorld, this.renderEngine);
      this.checkGLError("Post startup");
      this.ingameGUI = new GuiIngame(this);
      C345.start();
      C48.continueCount(false);
      this.gameSettings.guiScale = 2;
      C47.playSound(new ResourceLocation("Tenacity/Sounds/opening.wav"), 0.8F);
      C48.drawScreen();
      if (this.serverName != null) {
         this.displayGuiScreen(new GuiConnecting(new C57(), this, this.serverName, this.serverPort));
      } else {
         this.displayGuiScreen(new C57());
      }

      this.renderEngine.deleteTexture(this.mojangLogo);
      this.mojangLogo = null;
      this.loadingScreen = new LoadingScreenRenderer(this);
      if (this.gameSettings.fullScreen && !this.fullscreen) {
         this.toggleFullscreen();
      }

      try {
         Display.setVSyncEnabled(this.gameSettings.enableVsync);
      } catch (OpenGLException var1) {
         this.gameSettings.enableVsync = false;
         this.gameSettings.saveOptions();
      }

      this.renderGlobal.makeEntityOutlineShader();
   }

   private void registerMetadataSerializers() {
      this.metadataSerializer_.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
      this.metadataSerializer_.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
      this.metadataSerializer_.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
      this.metadataSerializer_.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
      this.metadataSerializer_.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
   }

   private void createDisplay() throws LWJGLException {
      Display.setResizable(true);
      Display.setTitle("Tenacity Client v5.12.4");

      try {
         Display.create(new PixelFormat().withDepthBits(24));
      } catch (LWJGLException var3) {
         logger.error("Couldn't set pixel format", var3);

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var2) {
         }

         if (this.fullscreen) {
            this.updateDisplayMode();
         }

         Display.create();
      }
   }

   private void setInitialDisplayMode() throws LWJGLException {
      if (this.fullscreen) {
         Display.setFullscreen(true);
         DisplayMode var1 = Display.getDisplayMode();
         this.displayWidth = Math.max(1, var1.getWidth());
         this.displayHeight = Math.max(1, var1.getHeight());
      } else {
         this.displayWidth = 1280;
         this.displayHeight = 720;
         Display.setDisplayMode(new DisplayMode(this.displayWidth, this.displayHeight));
      }
   }

   private void setWindowIcon() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: invokestatic net/minecraft/util/Util.getOSType ()Lnet/minecraft/util/Util$EnumOS;
         // Corpseflower: 3: astore 1
         // Corpseflower: 4: aload 1
         // Corpseflower: 5: getstatic net/minecraft/util/Util$EnumOS.OSX Lnet/minecraft/util/Util$EnumOS;
         // Corpseflower: 8: if_acmpeq 85
         // Corpseflower: targets: block_23, block_2
      // Corpseflower: block_2:
         // Corpseflower: b: aconst_null
         // Corpseflower: c: astore 2
         // Corpseflower: d: aconst_null
         // Corpseflower: e: astore 3
         // Corpseflower: targets: block_3
      // Corpseflower: block_3:
         // Corpseflower: 0f: aload 0
         // Corpseflower: 10: getfield net/minecraft/client/Minecraft.mcDefaultResourcePack Lnet/minecraft/client/resources/DefaultResourcePack;
         // Corpseflower: 13: new net/minecraft/util/ResourceLocation
         // Corpseflower: 16: dup
         // Corpseflower: 17: ldc_w "icons/icon_16x16.png"
         // Corpseflower: 1a: invokespecial net/minecraft/util/ResourceLocation.<init> (Ljava/lang/String;)V
         // Corpseflower: 1d: invokevirtual net/minecraft/client/resources/DefaultResourcePack.getInputStreamAssets (Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;
         // Corpseflower: 20: astore 2
         // Corpseflower: 21: aload 0
         // Corpseflower: 22: getfield net/minecraft/client/Minecraft.mcDefaultResourcePack Lnet/minecraft/client/resources/DefaultResourcePack;
         // Corpseflower: 25: new net/minecraft/util/ResourceLocation
         // Corpseflower: 28: dup
         // Corpseflower: 29: ldc_w "icons/icon_32x32.png"
         // Corpseflower: 2c: invokespecial net/minecraft/util/ResourceLocation.<init> (Ljava/lang/String;)V
         // Corpseflower: 2f: invokevirtual net/minecraft/client/resources/DefaultResourcePack.getInputStreamAssets (Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;
         // Corpseflower: 32: astore 3
         // Corpseflower: 33: aload 2
         // Corpseflower: 34: ifnull 53
         // Corpseflower: targets: block_21, block_4, exception -> block_13, exception -> block_15
      // Corpseflower: block_4:
         // Corpseflower: 37: aload 3
         // Corpseflower: 38: ifnull 53
         // Corpseflower: targets: block_21, block_5
      // Corpseflower: block_5:
         // Corpseflower: 3b: bipush 2
         // Corpseflower: 3c: anewarray 1117
         // Corpseflower: 3f: dup
         // Corpseflower: 40: bipush 0
         // Corpseflower: 41: aload 0
         // Corpseflower: 42: aload 2
         // Corpseflower: 43: invokespecial net/minecraft/client/Minecraft.readImageToBuffer (Ljava/io/InputStream;)Ljava/nio/ByteBuffer;
         // Corpseflower: 46: aastore
         // Corpseflower: 47: dup
         // Corpseflower: 48: bipush 1
         // Corpseflower: 49: aload 0
         // Corpseflower: 4a: aload 3
         // Corpseflower: 4b: invokespecial net/minecraft/client/Minecraft.readImageToBuffer (Ljava/io/InputStream;)Ljava/nio/ByteBuffer;
         // Corpseflower: 4e: aastore
         // Corpseflower: 4f: invokestatic org/lwjgl/opengl/Display.setIcon ([Ljava/nio/ByteBuffer;)I
         // Corpseflower: 52: pop
         // Corpseflower: targets: block_21, exception -> block_18, exception -> block_17
      // Corpseflower: block_6:
         // Corpseflower: 53: aload 2
         // Corpseflower: 54: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 57: aload 3
         // Corpseflower: 58: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_23
      // Corpseflower: block_8:
         // Corpseflower: 6d: aload 2
         // Corpseflower: 6e: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 71: aload 3
         // Corpseflower: 72: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_23
      // Corpseflower: block_11:
         // Corpseflower: 85: return
         // Corpseflower: targets: exit
      // Corpseflower: block_13:
         // Corpseflower: 5e: astore 4
         // Corpseflower: 60: getstatic net/minecraft/client/Minecraft.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 63: ldc_w "Couldn't set icon"
         // Corpseflower: 66: aload 4
         // Corpseflower: 68: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_22, exception -> block_16
      // Corpseflower: block_15:
         // Corpseflower: 78: astore 5
         // Corpseflower: 7a: aload 2
         // Corpseflower: 7b: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 7e: aload 3
         // Corpseflower: 7f: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 82: aload 5
         // Corpseflower: 84: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_16:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_17:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_18:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/Minecraft.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't set icon"
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_22, exception -> block_16
      // Corpseflower: block_19:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 6
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_20, block_6, block_8, block_11
      // Corpseflower: block_20:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_21
      // Corpseflower: block_21:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_19
      // Corpseflower: block_22:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_19
      // Corpseflower: block_23:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_19
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private static boolean isJvm64bit() {
      String[] var0 = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String var4 : var0) {
         String var5 = System.getProperty(var4);
         if (var5 != null && var5.contains("64")) {
            return true;
         }
      }

      return false;
   }

   public Framebuffer getFramebuffer() {
      return this.framebufferMc;
   }

   public String getVersion() {
      return this.launchedVersion;
   }

   private void startTimerHackThread() {
      Thread var1 = new Thread("Timer hack thread") {
         @Override
         public void run() {
            while (Minecraft.this.running) {
               try {
                  Thread.sleep(2147483647L);
               } catch (InterruptedException var1x) {
               }
            }
         }
      };
      var1.setDaemon(true);
      var1.start();
   }

   public void crashed(CrashReport var1) {
      this.hasCrashed = true;
      this.crashReporter = var1;
   }

   public void displayCrashReport(CrashReport var1) {
      File var2 = new File(getMinecraft().mcDataDir, "crash-reports");
      File var3 = new File(var2, "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-client.txt");
      Bootstrap.printToSYSOUT(var1.getCompleteReport());
      if (var1.getFile() != null) {
         Bootstrap.printToSYSOUT("#@!@# Game crashed! Crash report saved to: #@!@# " + var1.getFile());
         System.exit(-1);
      } else if (var1.saveToFile(var3)) {
         Bootstrap.printToSYSOUT("#@!@# Game crashed! Crash report saved to: #@!@# " + var3.getAbsolutePath());
         System.exit(-1);
      } else {
         Bootstrap.printToSYSOUT("#@?@# Game crashed! Crash report could not be saved. #@?@#");
         System.exit(-2);
      }
   }

   public boolean isUnicode() {
      return this.mcLanguageManager.isCurrentLocaleUnicode() || this.gameSettings.forceUnicodeFont;
   }

   public void refreshResources() {
      ArrayList var1 = Lists.newArrayList(this.defaultResourcePacks);

      for (ResourcePackRepository.Entry var3 : this.mcResourcePackRepository.getRepositoryEntries()) {
         var1.add(var3.getResourcePack());
      }

      if (this.mcResourcePackRepository.getResourcePackInstance() != null) {
         var1.add(this.mcResourcePackRepository.getResourcePackInstance());
      }

      try {
         this.mcResourceManager.reloadResources(var1);
      } catch (RuntimeException var4) {
         logger.info("Caught error stitching, removing all assigned resourcepacks", var4);
         var1.clear();
         var1.addAll(this.defaultResourcePacks);
         this.mcResourcePackRepository.setRepositories(Collections.emptyList());
         this.mcResourceManager.reloadResources(var1);
         this.gameSettings.resourcePacks.clear();
         this.gameSettings.incompatibleResourcePacks.clear();
         this.gameSettings.saveOptions();
      }

      this.mcLanguageManager.parseLanguageMetadata(var1);
      if (this.renderGlobal != null) {
         this.renderGlobal.loadRenderers();
      }
   }

   private ByteBuffer readImageToBuffer(InputStream var1) throws IOException {
      BufferedImage var2 = ImageIO.read(var1);
      int[] var3 = var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), null, 0, var2.getWidth());
      ByteBuffer var4 = ByteBuffer.allocate(4 * var3.length);

      for (int var8 : var3) {
         var4.putInt(var8 << 8 | var8 >> 24 & 0xFF);
      }

      ((Buffer)var4).flip();
      return var4;
   }

   private void updateDisplayMode() throws LWJGLException {
      HashSet var1 = Sets.newHashSet();
      Collections.addAll(var1, Display.getAvailableDisplayModes());
      DisplayMode var2 = Display.getDesktopDisplayMode();
      if (!var1.contains(var2) && Util.getOSType() == Util.EnumOS.OSX) {
         for (DisplayMode var4 : macDisplayModes) {
            boolean var5 = true;

            for (DisplayMode var7 : var1) {
               if (var7.getBitsPerPixel() == 32 && var7.getWidth() == var4.getWidth() && var7.getHeight() == var4.getHeight()) {
                  var5 = false;
                  break;
               }
            }

            if (!var5) {
               for (DisplayMode var9 : var1) {
                  if (var9.getBitsPerPixel() == 32 && var9.getWidth() == var4.getWidth() / 2 && var9.getHeight() == var4.getHeight() / 2) {
                     var2 = var9;
                     break;
                  }
               }
            }
         }
      }

      Display.setDisplayMode(var2);
      this.displayWidth = var2.getWidth();
      this.displayHeight = var2.getHeight();
   }

   private void drawSplashScreen(TextureManager var1) {
      ScaledResolution var2 = new ScaledResolution(this);
      int var3 = var2.getScaleFactor();
      Framebuffer var4 = new Framebuffer(var2.getScaledWidth() * var3, var2.getScaledHeight() * var3, true);
      var4.bindFramebuffer(false);
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      GlStateManager.ortho(0.0, var2.getScaledWidth(), var2.getScaledHeight(), 0.0, 1000.0, 3000.0);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      GlStateManager.translate(0.0F, 0.0F, -2000.0F);
      GlStateManager.disableLighting();
      GlStateManager.disableFog();
      GlStateManager.disableDepth();
      GlStateManager.enableTexture2D();
      InputStream var5 = null;

      try {
         var5 = this.mcDefaultResourcePack.getInputStream(locationMojangPng);
         this.mojangLogo = var1.getDynamicTextureLocation("logo", new DynamicTexture(ImageIO.read(var5)));
         var1.bindTexture(this.mojangLogo);
      } catch (IOException var10) {
         logger.error("Unable to load logo: " + locationMojangPng, var10);
      } finally {
         IOUtils.closeQuietly(var5);
      }

      Tessellator var6 = Tessellator.getInstance();
      WorldRenderer var7 = var6.getWorldRenderer();
      var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      var7.pos(0.0, this.displayHeight, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
      var7.pos(this.displayWidth, this.displayHeight, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
      var7.pos(this.displayWidth, 0.0, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
      var7.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
      var6.draw();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.draw((var2.getScaledWidth() - 256) / 2, (var2.getScaledHeight() - 256) / 2, 0, 0, 256, 256, 255, 255, 255, 255);
      GlStateManager.disableLighting();
      GlStateManager.disableFog();
      var4.unbindFramebuffer();
      var4.framebufferRender(var2.getScaledWidth() * var3, var2.getScaledHeight() * var3);
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, 0.1F);
      this.updateDisplay();
   }

   public void draw(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      WorldRenderer var13 = Tessellator.getInstance().getWorldRenderer();
      var13.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      var13.pos(var1, var2 + var6, 0.0).tex(var3 * 0.00390625F, (var4 + var6) * 0.00390625F).color(var7, var8, var9, var10).endVertex();
      var13.pos(var1 + var5, var2 + var6, 0.0).tex((var3 + var5) * 0.00390625F, (var4 + var6) * 0.00390625F).color(var7, var8, var9, var10).endVertex();
      var13.pos(var1 + var5, var2, 0.0).tex((var3 + var5) * 0.00390625F, var4 * 0.00390625F).color(var7, var8, var9, var10).endVertex();
      var13.pos(var1, var2, 0.0).tex(var3 * 0.00390625F, var4 * 0.00390625F).color(var7, var8, var9, var10).endVertex();
      Tessellator.getInstance().draw();
   }

   public ISaveFormat getSaveLoader() {
      return this.saveLoader;
   }

   public void displayGuiScreen(GuiScreen var1) {
      if (this.currentScreen != null) {
         this.currentScreen.onGuiClosed();
         C123.flushDirty();
      }

      if (var1 == null && this.theWorld == null) {
         var1 = new GuiMainMenu();
      } else if (var1 == null && this.thePlayer.getHealth() <= 0.0F) {
         var1 = new GuiGameOver();
      }

      if (var1 instanceof GuiMainMenu) {
         this.gameSettings.showDebugInfo = false;
         this.ingameGUI.getChatGUI().clearChatMessages();
      }

      this.currentScreen = (GuiScreen)var1;
      if (var1 != null) {
         this.setIngameNotInFocus();
         ScaledResolution var2 = new ScaledResolution(this);
         int var3 = var2.getScaledWidth();
         int var4 = var2.getScaledHeight();
         ((GuiScreen)var1).setWorldAndResolution(this, var3, var4);
         this.skipRenderWorld = false;
      } else {
         this.mcSoundHandler.resumeSounds();
         this.setIngameFocus();
      }
   }

   private void checkGLError(String var1) {
      this.getClass();
      int var2 = GL11.glGetError();
      if (var2 != 0) {
         String var3 = GLU.gluErrorString(var2);
         logger.error("########## GL ERROR ##########");
         logger.error("@ " + var1);
         logger.error(var2 + ": " + var3);
      }
   }

   public void shutdownMinecraftApplet() {
      label30: {
         logger.info("Stopping!");
         this.loadWorld(null);
         this.mcSoundHandler.unloadSounds();
         Display.destroy();
         if (!this.hasCrashed) {
            System.exit(0);
         }

         System.gc();
         return;
      }
   }

   private void runGameLoop() throws IOException {
      long var1 = System.nanoTime();
      this.mcProfiler.startSection("root");
      if (Display.isCreated() && Display.isCloseRequested()) {
         this.shutdown();
      }

      if (this.isGamePaused && this.theWorld != null) {
         float var3 = this.timer.renderPartialTicks;
         this.timer.updateTimer();
         this.timer.renderPartialTicks = var3;
      } else {
         this.timer.updateTimer();
      }

      this.mcProfiler.startSection("scheduledExecutables");
      synchronized (this.scheduledTasks) {
         while (!this.scheduledTasks.isEmpty()) {
            Util.runTask(this.scheduledTasks.poll(), logger);
         }
      }

      this.mcProfiler.endSection();
      long var11 = System.nanoTime();
      this.mcProfiler.startSection("tick");

      for (int var5 = 0; var5 < this.timer.elapsedTicks; var5++) {
         this.runTick();
      }

      this.mcProfiler.endStartSection("preRenderErrors");
      long var12 = System.nanoTime() - var11;
      this.checkGLError("Pre render");
      this.mcProfiler.endStartSection("sound");
      this.mcSoundHandler.setListener(this.thePlayer, this.timer.renderPartialTicks);
      this.mcProfiler.endSection();
      this.mcProfiler.startSection("render");
      GlStateManager.pushMatrix();
      GlStateManager.clear(16640);
      this.framebufferMc.bindFramebuffer(true);
      this.mcProfiler.startSection("display");
      GlStateManager.enableTexture2D();
      if (this.thePlayer != null && this.thePlayer.isEntityInsideOpaqueBlock()) {
         this.gameSettings.thirdPersonView = 0;
      }

      this.mcProfiler.endSection();
      if (!this.skipRenderWorld) {
         C90 var7 = new C90(this.timer.renderPartialTicks);
         C359.INSTANCE.getEventProtocol().handleEvent(var7);
         this.mcProfiler.endStartSection("gameRenderer");
         this.entityRenderer.updateCameraAndRender(this.timer.renderPartialTicks, var1);
         this.mcProfiler.endSection();
         var7.setPost();
         C359.INSTANCE.getEventProtocol().handleEvent(var7);
      }

      this.mcProfiler.endSection();
      if (this.gameSettings.showDebugInfo && this.gameSettings.showDebugProfilerChart && !this.gameSettings.hideGUI) {
         if (!this.mcProfiler.profilingEnabled) {
            this.mcProfiler.clearProfiling();
         }

         this.mcProfiler.profilingEnabled = true;
         this.displayDebugInfo(var12);
      } else {
         this.mcProfiler.profilingEnabled = false;
         this.prevFrameTime = System.nanoTime();
      }

      this.guiAchievement.updateAchievementWindow();
      this.framebufferMc.unbindFramebuffer();
      GlStateManager.popMatrix();
      GlStateManager.pushMatrix();
      this.framebufferMc.framebufferRender(this.displayWidth, this.displayHeight);
      GlStateManager.popMatrix();
      GlStateManager.pushMatrix();
      GlStateManager.popMatrix();
      this.mcProfiler.startSection("root");
      this.updateDisplay();
      Thread.yield();
      this.mcProfiler.startSection("stream");
      this.mcProfiler.startSection("update");
      this.mcProfiler.endStartSection("submit");
      this.mcProfiler.endSection();
      this.mcProfiler.endSection();
      this.checkGLError("Post render");
      this.fpsCounter++;
      this.isGamePaused = this.isSingleplayer() && this.currentScreen != null && this.currentScreen.doesGuiPauseGame() && !this.theIntegratedServer.getPublic();
      long var13 = System.nanoTime();
      this.frameTimer.addFrame(var13 - this.startNanoTime);
      this.startNanoTime = var13;

      while (getSystemTime() >= this.debugUpdateTime + 1000L) {
         debugFPS = this.fpsCounter;
         this.debug = String.format(
            "%d fps (%d chunk update%s) T: %s%s%s%s%s",
            debugFPS,
            RenderChunk.renderChunksUpdated,
            RenderChunk.renderChunksUpdated != 1 ? "s" : "",
            this.gameSettings.limitFramerate == GameSettings.Options.FRAMERATE_LIMIT.getValueMax() ? "inf" : this.gameSettings.limitFramerate,
            this.gameSettings.enableVsync ? " vsync" : "",
            this.gameSettings.fancyGraphics ? "" : " fast",
            this.gameSettings.clouds == 0 ? "" : (this.gameSettings.clouds == 1 ? " fast-clouds" : " fancy-clouds"),
            OpenGlHelper.useVbo() ? " vbo" : ""
         );
         RenderChunk.renderChunksUpdated = 0;
         this.debugUpdateTime += 1000L;
         this.fpsCounter = 0;
         this.usageSnooper.addMemoryStatsToSnooper();
         if (!this.usageSnooper.isSnooperRunning()) {
            this.usageSnooper.startSnooper();
         }
      }

      if (this.isFramerateLimitBelowMax()) {
         this.mcProfiler.startSection("fpslimit_wait");
         Display.sync(this.getLimitFramerate());
         this.mcProfiler.endSection();
      }

      this.mcProfiler.endSection();
   }

   public void updateDisplay() {
      this.mcProfiler.startSection("display_update");
      Display.update();
      this.mcProfiler.endSection();
      this.checkWindowResize();
   }

   protected void checkWindowResize() {
      if (!this.fullscreen && Display.wasResized()) {
         int var1 = this.displayWidth;
         int var2 = this.displayHeight;
         this.displayWidth = Display.getWidth();
         this.displayHeight = Display.getHeight();
         if (this.displayWidth != var1 || this.displayHeight != var2) {
            if (this.displayWidth <= 0) {
               this.displayWidth = 1;
            }

            if (this.displayHeight <= 0) {
               this.displayHeight = 1;
            }

            this.resize(this.displayWidth, this.displayHeight);
         }
      }
   }

   public int getLimitFramerate() {
      return this.theWorld == null && this.currentScreen != null ? 144 : this.gameSettings.limitFramerate;
   }

   public boolean isFramerateLimitBelowMax() {
      return this.getLimitFramerate() < GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
   }

   public void freeMemory() {
      try {
         memoryReserve = new byte[0];
         this.renderGlobal.deleteAllDisplayLists();
      } catch (Throwable var2) {
      }

      try {
         System.gc();
         this.loadWorld(null);
      } catch (Throwable var1) {
      }

      System.gc();
   }

   private void updateDebugProfilerName(int var1) {
      List var2 = this.mcProfiler.getProfilingData(this.debugProfilerName);
      if (var2 != null && !var2.isEmpty()) {
         Profiler.Result var3 = (Profiler.Result)var2.remove(0);
         if (var1 == 0) {
            if (var3.field_76331_c.length() > 0) {
               int var4 = this.debugProfilerName.lastIndexOf(".");
               if (var4 >= 0) {
                  this.debugProfilerName = this.debugProfilerName.substring(0, var4);
               }
            }
         } else {
            var1--;
            if (var1 < var2.size() && !((Profiler.Result)var2.get(var1)).field_76331_c.equals("unspecified")) {
               if (this.debugProfilerName.length() > 0) {
                  this.debugProfilerName = this.debugProfilerName + ".";
               }

               this.debugProfilerName = this.debugProfilerName + ((Profiler.Result)var2.get(var1)).field_76331_c;
            }
         }
      }
   }

   private void displayDebugInfo(long var1) {
      if (this.mcProfiler.profilingEnabled) {
         List var3 = this.mcProfiler.getProfilingData(this.debugProfilerName);
         Profiler.Result var4 = (Profiler.Result)var3.remove(0);
         GlStateManager.clear(256);
         GlStateManager.matrixMode(5889);
         GlStateManager.enableColorMaterial();
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, this.displayWidth, this.displayHeight, 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.loadIdentity();
         GlStateManager.translate(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         GlStateManager.disableTexture2D();
         Tessellator var5 = Tessellator.getInstance();
         WorldRenderer var6 = var5.getWorldRenderer();
         int var8 = this.displayWidth - 160 - 10;
         int var9 = this.displayHeight - 320;
         GlStateManager.enableBlend();
         var6.begin(7, DefaultVertexFormats.POSITION_COLOR);
         var6.pos(var8 - 176.0F, var9 - 96.0F - 16.0F, 0.0).color(200, 0, 0, 0).endVertex();
         var6.pos(var8 - 176.0F, var9 + 320, 0.0).color(200, 0, 0, 0).endVertex();
         var6.pos(var8 + 176.0F, var9 + 320, 0.0).color(200, 0, 0, 0).endVertex();
         var6.pos(var8 + 176.0F, var9 - 96.0F - 16.0F, 0.0).color(200, 0, 0, 0).endVertex();
         var5.draw();
         GlStateManager.disableBlend();
         double var10 = 0.0;

         for (Profiler.Result var13 : var3) {
            int var14 = MathHelper.floor_double(var13.field_76332_a / 4.0) + 1;
            var6.begin(6, DefaultVertexFormats.POSITION_COLOR);
            int var15 = var13.getColor();
            int var16 = var15 >> 16 & 0xFF;
            int var17 = var15 >> 8 & 0xFF;
            int var18 = var15 & 0xFF;
            var6.pos(var8, var9, 0.0).color(var16, var17, var18, 255).endVertex();

            for (int var19 = var14; var19 >= 0; var19--) {
               float var20 = (float)((var10 + var13.field_76332_a * var19 / var14) * Math.PI * 2.0 / 100.0);
               float var21 = MathHelper.sin(var20) * 160.0F;
               float var22 = MathHelper.cos(var20) * 160.0F * 0.5F;
               var6.pos(var8 + var21, var9 - var22, 0.0).color(var16, var17, var18, 255).endVertex();
            }

            var5.draw();
            var6.begin(5, DefaultVertexFormats.POSITION_COLOR);

            for (int var33 = var14; var33 >= 0; var33--) {
               float var34 = (float)((var10 + var13.field_76332_a * var33 / var14) * Math.PI * 2.0 / 100.0);
               float var35 = MathHelper.sin(var34) * 160.0F;
               float var36 = MathHelper.cos(var34) * 160.0F * 0.5F;
               var6.pos(var8 + var35, var9 - var36, 0.0).color(var16 >> 1, var17 >> 1, var18 >> 1, 255).endVertex();
               var6.pos(var8 + var35, var9 - var36 + 10.0F, 0.0).color(var16 >> 1, var17 >> 1, var18 >> 1, 255).endVertex();
            }

            var5.draw();
            var10 += var13.field_76332_a;
         }

         DecimalFormat var23 = new DecimalFormat("##0.00");
         GlStateManager.enableTexture2D();
         String var24 = "";
         if (!var4.field_76331_c.equals("unspecified")) {
            var24 = "" + "[0] ";
         }

         if (var4.field_76331_c.length() == 0) {
            var24 = var24 + "ROOT ";
         } else {
            var24 = var24 + var4.field_76331_c + " ";
         }

         this.fontRendererObj.drawStringWithShadow(var24, var8 - 160, var9 - 80 - 16, 16777215);
         this.fontRendererObj
            .drawStringWithShadow(
               var24 = var23.format(var4.field_76330_b) + "%", var8 + 160 - this.fontRendererObj.getStringWidth(var24), var9 - 80 - 16, 16777215
            );

         for (int var27 = 0; var27 < var3.size(); var27++) {
            Profiler.Result var28 = (Profiler.Result)var3.get(var27);
            String var29;
            if (var28.field_76331_c.equals("unspecified")) {
               var29 = "" + "[?] ";
            } else {
               var29 = "" + "[" + (var27 + 1) + "] ";
            }

            var29 = var29 + var28.field_76331_c;
            this.fontRendererObj.drawStringWithShadow(var29, var8 - 160, var9 + 80 + var27 * 8 + 20, var28.getColor());
            this.fontRendererObj
               .drawStringWithShadow(
                  var29 = var23.format(var28.field_76332_a) + "%",
                  var8 + 160 - 50 - this.fontRendererObj.getStringWidth(var29),
                  var9 + 80 + var27 * 8 + 20,
                  var28.getColor()
               );
            this.fontRendererObj
               .drawStringWithShadow(
                  var29 = var23.format(var28.field_76330_b) + "%",
                  var8 + 160 - this.fontRendererObj.getStringWidth(var29),
                  var9 + 80 + var27 * 8 + 20,
                  var28.getColor()
               );
         }
      }
   }

   public void shutdown() {
      C359.INSTANCE.getEventProtocol().handleEvent(new C170());
      this.running = false;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public void setIngameFocus() {
      if (Display.isActive() && !this.inGameHasFocus) {
         this.inGameHasFocus = true;
         Iterator var1 = KeyBinding.getKeybindArray().iterator();

         while (true) {
            int var10000;
            boolean var10001;
            while (true) {
               if (!var1.hasNext()) {
                  this.mouseHelper.grabMouseCursor();
                  this.displayGuiScreen(null);
                  this.leftClickCounter = C136.isDelayEnabled("NoInventoryDelay") ? 0 : 10000;
                  return;
               }

               KeyBinding var2 = (KeyBinding)var1.next();

               label39: {
                  try {
                     int var3 = var2.getKeyCode();
                     var10000 = var3;
                     if (var3 < 256 && Keyboard.isKeyDown(var3)) {
                        break label39;
                     }
                  } catch (IndexOutOfBoundsException var5) {
                     continue;
                  }

                  var10001 = false;
                  break;
               }

               var10001 = true;
               break;
            }

            try {
               KeyBinding.setKeyBindState(var10000, var10001);
            } catch (IndexOutOfBoundsException var4) {
            }
         }
      }
   }

   public void setIngameNotInFocus() {
      if (this.inGameHasFocus) {
         if (!C451.walk.isEnabled() || !(this.currentScreen instanceof C224)) {
            KeyBinding.unPressAllKeys();
         }

         this.inGameHasFocus = false;
         this.mouseHelper.ungrabMouseCursor();
      }
   }

   public void displayInGameMenu() {
      if (this.currentScreen == null) {
         this.displayGuiScreen(new GuiIngameMenu());
         if (this.isSingleplayer() && !this.theIntegratedServer.getPublic()) {
            this.mcSoundHandler.pauseSounds();
         }
      }
   }

   private void sendClickBlockToController(boolean var1) {
      if (!var1) {
         this.leftClickCounter = 0;
      }

      if (this.leftClickCounter <= 0 && !this.thePlayer.isUsingItem()) {
         if (var1 && this.objectMouseOver != null && this.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var2 = this.objectMouseOver.getBlockPos();
            if (this.theWorld.getBlockState(var2).getBlock().getMaterial() != Material.air
               && this.playerController.onPlayerDamageBlock(var2, this.objectMouseOver.sideHit)) {
               this.effectRenderer.addBlockHitEffects(var2, this.objectMouseOver.sideHit);
               this.thePlayer.swingItem();
            }
         } else {
            this.playerController.resetBlockRemoving();
         }
      }
   }

   public void clickMouse() {
      if (this.leftClickCounter <= 0) {
         C443.runClick(this.objectMouseOver, this::performLeftClick);
      }
   }

   private void performLeftClick() {
      C157.sendConditionalSwing(this.objectMouseOver);
      if (this.objectMouseOver == null) {
         logger.error("Null returned as 'hitResult', this shouldn't happen!");
         if (this.playerController.isNotCreative()) {
            this.leftClickCounter = 10;
         }
      } else {
         switch (this.objectMouseOver.typeOfHit) {
            case ENTITY:
               C157.sendFixedAttack(this.thePlayer, this.objectMouseOver.entityHit);
               break;
            case BLOCK:
               BlockPos var1 = this.objectMouseOver.getBlockPos();
               if (this.theWorld.getBlockState(var1).getBlock().getMaterial() != Material.air) {
                  this.playerController.clickBlock(var1, this.objectMouseOver.sideHit);
                  break;
               }
            case MISS:
            default:
               if (this.playerController.isNotCreative()) {
                  this.leftClickCounter = 10;
               }
         }
      }
   }

   public void rightClickMouse() {
      C353 var1 = new C353();
      C359.INSTANCE.getEventProtocol().handleEvent(var1);
      if (!var1.isCancelled()) {
         if (!this.playerController.getIsHittingBlock()) {
            this.rightClickDelayTimer = 4;
            boolean var2 = true;
            ItemStack var3 = this.thePlayer.inventory.getCurrentItem();
            if (this.objectMouseOver == null) {
               logger.warn("Null returned as 'hitResult', this shouldn't happen!");
            } else {
               switch (this.objectMouseOver.typeOfHit) {
                  case ENTITY:
                     if (this.playerController.isPlayerRightClickingOnEntity(this.thePlayer, this.objectMouseOver.entityHit, this.objectMouseOver)
                        || this.playerController.interactWithEntitySendPacket(this.thePlayer, this.objectMouseOver.entityHit)) {
                        var2 = false;
                     }
                     break;
                  case BLOCK:
                     BlockPos var4 = this.objectMouseOver.getBlockPos();
                     if (this.theWorld.getBlockState(var4).getBlock().getMaterial() != Material.air) {
                        int var5 = var3 != null ? var3.stackSize : 0;
                        if (this.playerController
                           .onPlayerRightClick(this.thePlayer, this.theWorld, var3, var4, this.objectMouseOver.sideHit, this.objectMouseOver.hitVec)) {
                           var2 = false;
                           this.thePlayer.swingItem();
                        }

                        if (var3 == null) {
                           return;
                        }

                        if (var3.stackSize == 0) {
                           this.thePlayer.inventory.mainInventory[this.thePlayer.inventory.currentItem] = null;
                        } else if (var3.stackSize != var5 || this.playerController.isInCreativeMode()) {
                           this.entityRenderer.itemRenderer.resetEquippedProgress();
                        }
                     }
               }
            }

            if (var2) {
               ItemStack var6 = this.thePlayer.inventory.getCurrentItem();
               if (var6 != null && this.playerController.sendUseItem(this.thePlayer, this.theWorld, var6)) {
                  this.entityRenderer.itemRenderer.resetEquippedProgress2();
               }
            }
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public void toggleFullscreen() {
      if (!this.fullscreen()) {
         Minecraft var10000;
         boolean var10001;
         label42: {
            label41: {
               try {
                  var10000 = this;
                  if (!this.fullscreen) {
                     break label41;
                  }
               } catch (Exception var3) {
                  logger.error("Couldn't toggle fullscreen", var3);
                  return;
               }

               var10001 = false;
               break label42;
            }

            var10001 = true;
         }

         try {
            var10000.fullscreen = var10001;
            this.gameSettings.fullScreen = this.fullscreen;
            if (this.fullscreen) {
               this.updateDisplayMode();
               this.displayWidth = Display.getDisplayMode().getWidth();
               this.displayHeight = Display.getDisplayMode().getHeight();
            } else {
               Display.setDisplayMode(new DisplayMode(this.tempDisplayWidth, this.tempDisplayHeight));
               this.displayWidth = this.tempDisplayWidth;
               this.displayHeight = this.tempDisplayHeight;
            }

            if (this.displayWidth <= 0) {
               this.displayWidth = 1;
            }

            if (this.displayHeight <= 0) {
               this.displayHeight = 1;
            }

            if (this.currentScreen != null) {
               this.resize(this.displayWidth, this.displayHeight);
            } else {
               this.updateFramebufferSize();
            }

            Display.setFullscreen(this.fullscreen);
            Display.setVSyncEnabled(this.gameSettings.enableVsync);
            this.updateDisplay();
         } catch (Exception var2) {
            logger.error("Couldn't toggle fullscreen", var2);
         }
      }
   }

   private boolean fullscreen() {
      if (Util.getOSType() != Util.EnumOS.WINDOWS) {
         return false;
      } else {
         this.fullscreen = !this.fullscreen;
         boolean var1 = Mouse.isGrabbed();
         if (var1) {
            Mouse.setGrabbed(false);
         }

         try {
            DisplayMode var2 = Display.getDesktopDisplayMode();
            if (this.fullscreen) {
               System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
               Display.setDisplayMode(var2);
               Display.setLocation(0, 0);
            } else {
               System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
               var2 = new DisplayMode(this.tempDisplayWidth, this.tempDisplayHeight);
               Display.setDisplayMode(var2);
               this.displayCommon();
            }

            Display.setFullscreen(false);
            this.displayWidth = var2.getWidth();
            this.displayHeight = var2.getHeight();
            if (this.currentScreen != null) {
               this.resize(this.displayWidth, this.displayHeight);
            } else {
               this.updateFramebufferSize();
            }

            this.updateDisplay();
            Mouse.setCursorPosition(Display.getX() + Display.getWidth() >> 1, Display.getY() + Display.getHeight() >> 1);
            if (var1) {
               Mouse.setGrabbed(true);
            }

            Display.setResizable(false);
            Display.setResizable(true);
            return true;
         } catch (LWJGLException var3) {
            logger.error("Couldn't toggle fullscreen", var3);
            return false;
         }
      }
   }

   private void displayCommon() {
      Display.setResizable(false);
      Display.setResizable(true);
      Dimension var1 = Toolkit.getDefaultToolkit().getScreenSize();
      int var2 = (int)((var1.getWidth() - Display.getWidth()) / 2.0);
      int var3 = (int)((var1.getHeight() - Display.getHeight()) / 2.0);
      Display.setLocation(var2, var3);
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private void fix(boolean var1) {
      if (var1) {
         try {
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
            Display.setDisplayMode(Display.getDesktopDisplayMode());
            Display.setLocation(0, 0);
            Display.setFullscreen(false);
         } catch (LWJGLException var5) {
            logger.error("Failed to update screen type", var5);
            return;
         }
      } else {
         try {
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
            Display.setDisplayMode(new DisplayMode(this.displayWidth, this.displayHeight));
            this.displayCommon();
         } catch (LWJGLException var4) {
            logger.error("Failed to update screen type", var4);
            return;
         }
      }

      boolean var10000 = !var1;

      try {
         Display.setResizable(var10000);
      } catch (LWJGLException var3) {
         logger.error("Failed to update screen type", var3);
      }
   }

   public void resize(int var1, int var2) {
      this.displayWidth = Math.max(1, var1);
      this.displayHeight = Math.max(1, var2);
      if (this.currentScreen != null) {
         ScaledResolution var3 = new ScaledResolution(this);
         this.currentScreen.onResize(this, var3.getScaledWidth(), var3.getScaledHeight());
      }

      this.loadingScreen = new LoadingScreenRenderer(this);
      this.updateFramebufferSize();
   }

   private void updateFramebufferSize() {
      this.framebufferMc.createBindFramebuffer(this.displayWidth, this.displayHeight);
      if (this.entityRenderer != null) {
         this.entityRenderer.updateShaderGroupSize(this.displayWidth, this.displayHeight);
      }
   }

   public MusicTicker getMusicTicker() {
      return this.mcMusicTicker;
   }

   public void runTick() throws IOException {
      C240.beginTick();
      if (this.rightClickDelayTimer > 0) {
         this.rightClickDelayTimer--;
      }

      C320 var1 = new C320(this.ticks);
      C359.INSTANCE.getEventProtocol().handleEvent(var1);
      this.mcProfiler.startSection("gui");
      if (!this.isGamePaused) {
         this.ingameGUI.updateTick();
      }

      this.mcProfiler.endSection();
      this.entityRenderer.getMouseOver(1.0F);
      this.mcProfiler.startSection("gameMode");
      if (!this.isGamePaused && this.theWorld != null) {
         this.playerController.updateController();
      }

      this.mcProfiler.endStartSection("textures");
      if (!this.isGamePaused) {
         this.renderEngine.tick();
      }

      if (this.currentScreen == null && this.thePlayer != null) {
         if (this.thePlayer.getHealth() <= 0.0F) {
            this.displayGuiScreen(null);
         } else if (this.thePlayer.isPlayerSleeping() && this.theWorld != null) {
            this.displayGuiScreen(new GuiSleepMP());
         }
      } else if (this.currentScreen != null && this.currentScreen instanceof GuiSleepMP && !this.thePlayer.isPlayerSleeping()) {
         this.displayGuiScreen(null);
      }

      if (this.currentScreen != null) {
         this.leftClickCounter = 10000;
      }

      if (this.currentScreen != null) {
         try {
            this.currentScreen.handleInput();
         } catch (Throwable var8) {
            CrashReport var3 = CrashReport.makeCrashReport(var8, "Updating screen events");
            CrashReportCategory var4 = var3.makeCategory("Affected screen");
            var4.addCrashSectionCallable("Screen name", () -> this.currentScreen.getClass().getCanonicalName());
            throw new ReportedException(var3);
         }

         if (this.currentScreen != null) {
            try {
               this.currentScreen.updateScreen();
            } catch (Throwable var7) {
               CrashReport var13 = CrashReport.makeCrashReport(var7, "Ticking screen");
               CrashReportCategory var19 = var13.makeCategory("Affected screen");
               var19.addCrashSectionCallable("Screen name", () -> this.currentScreen.getClass().getCanonicalName());
               throw new ReportedException(var13);
            }
         }
      }

      if (this.currentScreen == null || this.currentScreen.allowUserInput) {
         this.mcProfiler.endStartSection("mouse");

         while (Mouse.next()) {
            int var2 = Mouse.getEventButton();
            KeyBinding.setKeyBindState(var2 - 100, Mouse.getEventButtonState());
            if (Mouse.getEventButtonState()) {
               if (this.thePlayer.isSpectator() && var2 == 2) {
                  this.ingameGUI.getSpectatorGui().func_175261_b();
               } else {
                  KeyBinding.onTick(var2 - 100);
               }
            }

            long var14 = getSystemTime() - this.systemTime;
            if (var14 <= 200L) {
               int var5 = Mouse.getEventDWheel();
               if (var5 != 0) {
                  if (this.thePlayer.isSpectator()) {
                     var5 = var5 < 0 ? -1 : 1;
                     if (this.ingameGUI.getSpectatorGui().func_175262_a()) {
                        this.ingameGUI.getSpectatorGui().func_175259_b(-var5);
                     } else {
                        float var6 = MathHelper.clamp_float(this.thePlayer.capabilities.getFlySpeed() + var5 * 0.005F, 0.0F, 0.2F);
                        this.thePlayer.capabilities.setFlySpeed(var6);
                     }
                  } else {
                     this.thePlayer.inventory.changeCurrentItem(var5);
                  }
               }

               if (this.currentScreen == null) {
                  if (!this.inGameHasFocus && Mouse.getEventButtonState()) {
                     this.setIngameFocus();
                  }
               } else {
                  this.currentScreen.handleMouseInput();
               }
            }
         }

         if (this.leftClickCounter > 0) {
            this.leftClickCounter--;
         }

         this.mcProfiler.endStartSection("keyboard");

         while (Keyboard.next()) {
            int var10 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            KeyBinding.setKeyBindState(var10, Keyboard.getEventKeyState());
            if (Keyboard.getEventKeyState()) {
               KeyBinding.onTick(var10);
            }

            if (this.debugCrashKeyPressTime > 0L) {
               if (getSystemTime() - this.debugCrashKeyPressTime >= 6000L) {
                  throw new ReportedException(new CrashReport("Manually triggered debug crash", new Throwable()));
               }

               if (!Keyboard.isKeyDown(46) || !Keyboard.isKeyDown(61)) {
                  this.debugCrashKeyPressTime = -1L;
               }
            } else if (Keyboard.isKeyDown(46) && Keyboard.isKeyDown(61)) {
               this.debugCrashKeyPressTime = getSystemTime();
            }

            this.dispatchKeypresses();
            if (Keyboard.getEventKeyState()) {
               if (var10 == 62 && this.entityRenderer != null) {
                  this.entityRenderer.switchUseShader();
               }

               if (this.currentScreen != null) {
                  this.currentScreen.handleKeyboardInput();
               } else {
                  C359.INSTANCE.getEventProtocol().handleEvent(new C319(var10));
                  if (var10 == 1) {
                     this.displayInGameMenu();
                  }

                  if (var10 == 32 && Keyboard.isKeyDown(61) && this.ingameGUI != null) {
                     this.ingameGUI.getChatGUI().clearChatMessages();
                  }

                  if (var10 == 31 && Keyboard.isKeyDown(61)) {
                     this.refreshResources();
                  }

                  if (var10 == 17) {
                     Keyboard.isKeyDown(61);
                  }

                  if (var10 == 18) {
                     Keyboard.isKeyDown(61);
                  }

                  if (var10 == 47) {
                     Keyboard.isKeyDown(61);
                  }

                  if (var10 == 38) {
                     Keyboard.isKeyDown(61);
                  }

                  if (var10 == 22) {
                     Keyboard.isKeyDown(61);
                  }

                  if (var10 == 20 && Keyboard.isKeyDown(61)) {
                     this.refreshResources();
                  }

                  if (var10 == 33 && Keyboard.isKeyDown(61)) {
                     this.gameSettings.setOptionValue(GameSettings.Options.RENDER_DISTANCE, GuiScreen.isShiftKeyDown() ? -1 : 1);
                  }

                  if (var10 == 30 && Keyboard.isKeyDown(61)) {
                     this.renderGlobal.loadRenderers();
                  }

                  if (var10 == 35 && Keyboard.isKeyDown(61)) {
                     this.gameSettings.advancedItemTooltips = !this.gameSettings.advancedItemTooltips;
                     this.gameSettings.saveOptions();
                  }

                  if (var10 == 48 && Keyboard.isKeyDown(61)) {
                     this.renderManager.setDebugBoundingBox(!this.renderManager.isDebugBoundingBox());
                  }

                  if (var10 == 25 && Keyboard.isKeyDown(61)) {
                     this.gameSettings.pauseOnLostFocus = !this.gameSettings.pauseOnLostFocus;
                     this.gameSettings.saveOptions();
                  }

                  if (var10 == 59) {
                     this.gameSettings.hideGUI = !this.gameSettings.hideGUI;
                  }

                  if (var10 == 61) {
                     this.gameSettings.showDebugInfo = !this.gameSettings.showDebugInfo;
                     this.gameSettings.showDebugProfilerChart = GuiScreen.isShiftKeyDown();
                     this.gameSettings.field_181657_aC = GuiScreen.isAltKeyDown();
                  }

                  if (this.gameSettings.keyBindTogglePerspective.isPressed()) {
                     this.gameSettings.thirdPersonView++;
                     if (this.gameSettings.thirdPersonView > 2) {
                        this.gameSettings.thirdPersonView = 0;
                     }

                     if (this.gameSettings.thirdPersonView == 0) {
                        this.entityRenderer.loadEntityShader(this.getRenderViewEntity());
                     } else if (this.gameSettings.thirdPersonView == 1) {
                        this.entityRenderer.loadEntityShader(null);
                     }

                     this.renderGlobal.setDisplayListEntitiesDirty();
                  }

                  if (this.gameSettings.keyBindSmoothCamera.isPressed()) {
                     this.gameSettings.smoothCamera = !this.gameSettings.smoothCamera;
                  }
               }

               if (this.gameSettings.showDebugInfo && this.gameSettings.showDebugProfilerChart) {
                  if (var10 == 11) {
                     this.updateDebugProfilerName(0);
                  }

                  for (int var15 = 0; var15 < 9; var15++) {
                     if (var10 == 2 + var15) {
                        this.updateDebugProfilerName(var15 + 1);
                     }
                  }
               }
            }
         }

         for (int var11 = 0; var11 < 9; var11++) {
            if (this.gameSettings.keyBindsHotbar[var11].isPressed()) {
               if (this.thePlayer.isSpectator()) {
                  this.ingameGUI.getSpectatorGui().func_175260_a(var11);
               } else {
                  this.thePlayer.inventory.currentItem = var11;
               }
            }
         }

         boolean var12 = this.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN;

         while (this.gameSettings.keyBindInventory.isPressed()) {
            if (this.playerController.isRidingHorse()) {
               this.thePlayer.sendHorseInventory();
            } else {
               this.getNetHandler().addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT));
               this.displayGuiScreen(new GuiInventory(this.thePlayer));
            }
         }

         while (this.gameSettings.keyBindDrop.isPressed()) {
            if (!this.thePlayer.isSpectator()) {
               this.thePlayer.dropOneItem(GuiScreen.isCtrlKeyDown());
            }
         }

         while (this.gameSettings.keyBindChat.isPressed() && var12) {
            this.displayGuiScreen(new GuiChat());
         }

         if (this.currentScreen == null && this.gameSettings.keyBindCommand.isPressed() && var12) {
            this.displayGuiScreen(new GuiChat("/"));
         }

         if (this.currentScreen == null && Keyboard.isKeyDown(12) && var12) {
            this.displayGuiScreen(new GuiChat("-"));
         }

         if (this.currentScreen == null && Keyboard.isKeyDown(52) && var12) {
            this.displayGuiScreen(new GuiChat("."));
         }

         if (this.thePlayer.isUsingItem()) {
            C14 var16 = new C14();
            C359.INSTANCE.getEventProtocol().handleEvent(var16);
            boolean var20 = C136.isDelayEnabled("NoSwordBlockDelay")
               && this.thePlayer.isBlocking()
               && !this.gameSettings.keyBindUseItem.isKeyDown()
               && !var16.isCancelled();
            if (!this.gameSettings.keyBindUseItem.isKeyDown() && !var16.isCancelled()) {
               this.playerController.onStoppedUsingItem(this.thePlayer);
               if (var20) {
                  this.leftClickCounter = 0;
               }
            }

            if (var20 && !this.thePlayer.isUsingItem()) {
               while (this.gameSettings.keyBindAttack.isPressed()) {
                  this.clickMouse();
               }

               while (this.gameSettings.keyBindUseItem.isPressed()) {
               }

               while (this.gameSettings.keyBindPickBlock.isPressed()) {
               }
            } else {
               while (this.gameSettings.keyBindAttack.isPressed()) {
               }

               while (this.gameSettings.keyBindUseItem.isPressed()) {
               }

               while (this.gameSettings.keyBindPickBlock.isPressed()) {
               }
            }
         } else {
            while (this.gameSettings.keyBindAttack.isPressed()) {
               this.clickMouse();
            }

            while (this.gameSettings.keyBindUseItem.isPressed()) {
               this.rightClickMouse();
            }

            while (this.gameSettings.keyBindPickBlock.isPressed()) {
               this.middleClickMouse();
            }
         }

         if (this.gameSettings.keyBindUseItem.isKeyDown() && this.rightClickDelayTimer == 0 && !this.thePlayer.isUsingItem()) {
            this.rightClickMouse();
         }

         C362 var17 = new C362();
         C359.INSTANCE.getEventProtocol().handleEvent(var17);
         if (!var17.isCancelled()) {
            this.sendClickBlockToController(this.currentScreen == null && this.gameSettings.keyBindAttack.isKeyDown() && this.inGameHasFocus);
         }
      }

      if (this.theWorld != null) {
         if (this.thePlayer != null) {
            this.joinPlayerCounter++;
            if (this.joinPlayerCounter == 30) {
               this.joinPlayerCounter = 0;
               this.theWorld.joinEntityInSurroundings(this.thePlayer);
            }
         }

         this.mcProfiler.endStartSection("level");
         if (!this.isGamePaused) {
            if (this.theWorld.getLastLightningBolt() > 0) {
               this.theWorld.setLastLightningBolt(this.theWorld.getLastLightningBolt() - 1);
            }

            this.theWorld.updateEntities();
         }

         this.mcProfiler.endStartSection("gameRenderer");
         if (!this.isGamePaused) {
            this.entityRenderer.updateRenderer();
         }

         this.mcProfiler.endStartSection("levelRenderer");
         if (!this.isGamePaused) {
            this.renderGlobal.updateClouds();
         }
      } else if (this.entityRenderer.isShaderActive()) {
         this.entityRenderer.stopUseShader();
      }

      if (!this.isGamePaused) {
         this.mcMusicTicker.update();
         this.mcSoundHandler.update();
      }

      if (this.theWorld != null) {
         if (!this.isGamePaused) {
            this.theWorld.setAllowedSpawnTypes(this.theWorld.getDifficulty() != EnumDifficulty.PEACEFUL, true);

            try {
               this.theWorld.tick();
               this.ticks++;
               if (this.ticks > 20) {
                  this.ticks = 0;
               }
            } catch (Throwable var9) {
               CrashReport var18 = CrashReport.makeCrashReport(var9, "Exception in world tick");
               if (this.theWorld == null) {
                  CrashReportCategory var21 = var18.makeCategory("Affected level");
                  var21.addCrashSection("Problem", "Level is null!");
               } else {
                  this.theWorld.addWorldInfoToCrashReport(var18);
               }

               throw new ReportedException(var18);
            }
         }

         this.mcProfiler.endStartSection("animateTick");
         if (!this.isGamePaused && this.theWorld != null) {
            this.theWorld
               .doVoidFogParticles(
                  MathHelper.floor_double(this.thePlayer.posX), MathHelper.floor_double(this.thePlayer.posY), MathHelper.floor_double(this.thePlayer.posZ)
               );
         }

         this.mcProfiler.endStartSection("particles");
         if (!this.isGamePaused) {
            this.effectRenderer.updateEffects();
         }
      } else if (this.myNetworkManager != null) {
         this.mcProfiler.endStartSection("pendingConnection");
         this.myNetworkManager.processReceivedPackets();
      }

      var1.setPost();
      C359.INSTANCE.getEventProtocol().handleEvent(var1);
      this.mcProfiler.endSection();
      this.systemTime = getSystemTime();
   }

   public void launchIntegratedServer(String var1, String var2, WorldSettings var3) {
      this.loadWorld(null);
      System.gc();
      ISaveHandler var4 = this.saveLoader.getSaveLoader(var1, false);
      WorldInfo var5 = var4.loadWorldInfo();
      if (var5 == null && var3 != null) {
         var5 = new WorldInfo(var3, var1);
         var4.saveWorldInfo(var5);
      }

      if (var3 == null) {
         var3 = new WorldSettings(var5);
      }

      try {
         this.theIntegratedServer = new IntegratedServer(this, var1, var2, var3);
         this.theIntegratedServer.startServerThread();
         this.integratedServerIsRunning = true;
      } catch (Throwable var10) {
         CrashReport var7 = CrashReport.makeCrashReport(var10, "Starting integrated server");
         CrashReportCategory var8 = var7.makeCategory("Starting integrated server");
         var8.addCrashSection("Level ID", var1);
         var8.addCrashSection("Level Name", var2);
         throw new ReportedException(var7);
      }

      this.loadingScreen.displaySavingString(I18n.format("menu.loadingLevel"));

      while (!this.theIntegratedServer.serverIsInRunLoop()) {
         String var6 = this.theIntegratedServer.getUserMessage();
         if (var6 != null) {
            this.loadingScreen.displayLoadingString(I18n.format(var6));
         } else {
            this.loadingScreen.displayLoadingString("");
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var9) {
         }
      }

      this.displayGuiScreen(null);
      SocketAddress var11 = this.theIntegratedServer.getNetworkSystem().addLocalEndpoint();
      NetworkManager var12 = NetworkManager.provideLocalClient(var11);
      var12.setNetHandler(new NetHandlerLoginClient(var12, this, null));
      var12.sendPacket(new C00Handshake(47, var11.toString(), 0, EnumConnectionState.LOGIN));
      var12.sendPacket(new C00PacketLoginStart(this.getSession().getProfile()));
      this.myNetworkManager = var12;
   }

   public void loadWorld(WorldClient var1) {
      this.loadWorld(var1, "");
   }

   public void loadWorld(WorldClient var1, String var2) {
      if (var1 != this.theWorld) {
         this.entityRenderer.getMapItemRenderer().clearLoadedMaps();
      }

      if (this.theWorld != null) {
         C102.Unload var3 = new C102.Unload(this.theWorld);
         C359.INSTANCE.getEventProtocol().handleEvent(var3);
      }

      if (var1 == null) {
         NetHandlerPlayClient var4 = this.getNetHandler();
         if (var4 != null) {
            var4.cleanup();
         }

         if (this.theIntegratedServer != null && this.theIntegratedServer.isAnvilFileSet()) {
            this.theIntegratedServer.initiateShutdown();
            this.theIntegratedServer.setStaticInstance();
         }

         this.theIntegratedServer = null;
         this.guiAchievement.clearAchievements();
         this.entityRenderer.getMapItemRenderer().clearLoadedMaps();
      }

      this.renderViewEntity = null;
      this.myNetworkManager = null;
      if (this.loadingScreen != null) {
         this.loadingScreen.resetProgressAndMessage(var2);
         this.loadingScreen.displayLoadingString("");
      }

      if (var1 == null && this.theWorld != null) {
         this.mcResourcePackRepository.clearResourcePack();
         this.ingameGUI.resetPlayersOverlayFooterHeader();
         this.setServerData(null);
         this.integratedServerIsRunning = false;
      }

      this.mcSoundHandler.stopSounds();
      this.theWorld = var1;
      if (var1 != null) {
         if (this.renderGlobal != null) {
            this.renderGlobal.setWorldAndLoadRenderers(var1);
         }

         if (this.effectRenderer != null) {
            this.effectRenderer.clearEffects(var1);
         }

         if (this.thePlayer == null) {
            this.thePlayer = this.playerController.func_178892_a(var1, new StatFileWriter());
            this.playerController.flipPlayer(this.thePlayer);
         }

         this.thePlayer.preparePlayerToSpawn();
         var1.spawnEntityInWorld(this.thePlayer);
         this.thePlayer.movementInput = new MovementInputFromOptions(this.gameSettings);
         this.playerController.setPlayerCapabilities(this.thePlayer);
         this.renderViewEntity = this.thePlayer;
         C359.INSTANCE.getEventProtocol().handleEvent(new C102.Load(var1));
      } else {
         this.saveLoader.flushCache();
         this.thePlayer = null;
      }

      this.systemTime = 0L;
   }

   public void setDimensionAndSpawnPlayer(int var1) {
      this.theWorld.setInitialSpawnLocation();
      this.theWorld.removeAllEntities();
      int var2 = 0;
      String var3 = null;
      if (this.thePlayer != null) {
         var2 = this.thePlayer.getEntityId();
         this.theWorld.removeEntity(this.thePlayer);
         var3 = this.thePlayer.getClientBrand();
      }

      this.renderViewEntity = null;
      EntityPlayerSP var4 = this.thePlayer;
      this.thePlayer = this.playerController.func_178892_a(this.theWorld, this.thePlayer == null ? new StatFileWriter() : this.thePlayer.getStatFileWriter());
      this.thePlayer.getDataWatcher().updateWatchedObjectsFromList(var4.getDataWatcher().getAllWatched());
      this.thePlayer.dimension = var1;
      this.renderViewEntity = this.thePlayer;
      this.thePlayer.preparePlayerToSpawn();
      this.thePlayer.setClientBrand(var3);
      this.theWorld.spawnEntityInWorld(this.thePlayer);
      this.playerController.flipPlayer(this.thePlayer);
      this.thePlayer.movementInput = new MovementInputFromOptions(this.gameSettings);
      this.thePlayer.setEntityId(var2);
      this.playerController.setPlayerCapabilities(this.thePlayer);
      this.thePlayer.setReducedDebug(var4.hasReducedDebug());
      if (this.currentScreen instanceof GuiGameOver) {
         this.displayGuiScreen(null);
      }
   }

   public final boolean isDemo() {
      return this.isDemo;
   }

   public NetHandlerPlayClient getNetHandler() {
      return this.thePlayer != null ? this.thePlayer.sendQueue : null;
   }

   public static boolean isGuiEnabled() {
      return theMinecraft == null || !theMinecraft.gameSettings.hideGUI;
   }

   public static boolean isFancyGraphicsEnabled() {
      return theMinecraft != null && theMinecraft.gameSettings.fancyGraphics;
   }

   public static boolean isAmbientOcclusionEnabled() {
      return theMinecraft != null && theMinecraft.gameSettings.ambientOcclusion != 0;
   }

   private void middleClickMouse() {
      if (this.objectMouseOver != null) {
         boolean var1 = this.thePlayer.capabilities.isCreativeMode;
         int var2 = 0;
         boolean var3 = false;
         TileEntity var4 = null;
         Object var5;
         if (this.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var6 = this.objectMouseOver.getBlockPos();
            Block var7 = this.theWorld.getBlockState(var6).getBlock();
            if (var7.getMaterial() == Material.air) {
               return;
            }

            var5 = var7.getItem(this.theWorld, var6);
            if (var5 == null) {
               return;
            }

            if (var1 && GuiScreen.isCtrlKeyDown()) {
               var4 = this.theWorld.getTileEntity(var6);
            }

            Block var8 = var5 instanceof ItemBlock && !var7.isFlowerPot() ? Block.getBlockFromItem((Item)var5) : var7;
            var2 = var8.getDamageValue(this.theWorld, var6);
            var3 = ((Item)var5).getHasSubtypes();
         } else {
            if (this.objectMouseOver.typeOfHit != MovingObjectPosition.MovingObjectType.ENTITY || this.objectMouseOver.entityHit == null || !var1) {
               return;
            }

            if (this.objectMouseOver.entityHit instanceof EntityPainting) {
               var5 = Items.painting;
            } else if (this.objectMouseOver.entityHit instanceof EntityLeashKnot) {
               var5 = Items.lead;
            } else if (this.objectMouseOver.entityHit instanceof EntityItemFrame) {
               EntityItemFrame var9 = (EntityItemFrame)this.objectMouseOver.entityHit;
               ItemStack var12 = var9.getDisplayedItem();
               if (var12 == null) {
                  var5 = Items.item_frame;
               } else {
                  var5 = var12.getItem();
                  var2 = var12.getMetadata();
                  var3 = true;
               }
            } else if (this.objectMouseOver.entityHit instanceof EntityMinecart) {
               EntityMinecart var10 = (EntityMinecart)this.objectMouseOver.entityHit;
               switch (var10.getMinecartType()) {
                  case FURNACE:
                     var5 = Items.furnace_minecart;
                     break;
                  case CHEST:
                     var5 = Items.chest_minecart;
                     break;
                  case TNT:
                     var5 = Items.tnt_minecart;
                     break;
                  case HOPPER:
                     var5 = Items.hopper_minecart;
                     break;
                  case COMMAND_BLOCK:
                     var5 = Items.command_block_minecart;
                     break;
                  default:
                     var5 = Items.minecart;
               }
            } else if (this.objectMouseOver.entityHit instanceof EntityBoat) {
               var5 = Items.boat;
            } else if (this.objectMouseOver.entityHit instanceof EntityArmorStand) {
               var5 = Items.armor_stand;
            } else {
               var5 = Items.spawn_egg;
               var2 = EntityList.getEntityID(this.objectMouseOver.entityHit);
               var3 = true;
               if (!EntityList.entityEggs.containsKey(var2)) {
                  return;
               }
            }
         }

         InventoryPlayer var11 = this.thePlayer.inventory;
         if (var4 == null) {
            var11.setCurrentItem((Item)var5, var2, var3, var1);
         } else {
            ItemStack var13 = this.pickBlockWithNBT((Item)var5, var2, var4);
            var11.setInventorySlotContents(var11.currentItem, var13);
         }

         if (var1) {
            int var14 = this.thePlayer.inventoryContainer.inventorySlots.size() - 9 + var11.currentItem;
            this.playerController.sendSlotPacket(var11.getStackInSlot(var11.currentItem), var14);
         }
      }
   }

   private ItemStack pickBlockWithNBT(Item var1, int var2, TileEntity var3) {
      ItemStack var4 = new ItemStack(var1, 1, var2);
      NBTTagCompound var5 = new NBTTagCompound();
      var3.writeToNBT(var5);
      if (var1 == Items.skull && var5.hasKey("Owner")) {
         NBTTagCompound var8 = var5.getCompoundTag("Owner");
         NBTTagCompound var9 = new NBTTagCompound();
         var9.setTag("SkullOwner", var8);
         var4.setTagCompound(var9);
      } else {
         var4.setTagInfo("BlockEntityTag", var5);
         NBTTagCompound var6 = new NBTTagCompound();
         NBTTagList var7 = new NBTTagList();
         var7.appendTag(new NBTTagString("(+NBT)"));
         var6.setTag("Lore", var7);
         var4.setTagInfo("display", var6);
      }

      return var4;
   }

   public CrashReport addGraphicsAndWorldToCrashReport(CrashReport var1) {
      var1.getCategory().addCrashSectionCallable("Launched Version", () -> this.launchedVersion);
      var1.getCategory().addCrashSectionCallable("LWJGL", Sys::getVersion);
      var1.getCategory()
         .addCrashSectionCallable("OpenGL", () -> GL11.glGetString(7937) + " GL version " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936));
      var1.getCategory().addCrashSectionCallable("GL Caps", OpenGlHelper::getLogText);
      var1.getCategory().addCrashSectionCallable("Using VBOs", () -> this.gameSettings.useVbo ? "Yes" : "No");
      var1.getCategory()
         .addCrashSectionCallable(
            "Is Modded",
            () -> {
               String var0 = ClientBrandRetriever.getClientModName();
               return !var0.equals("vanilla")
                  ? "Definitely; Client brand changed to '" + var0 + "'"
                  : (
                     Minecraft.class.getSigners() == null
                        ? "Very likely; Jar signature invalidated"
                        : "Probably not. Jar signature remains and client brand is untouched."
                  );
            }
         );
      var1.getCategory().addCrashSectionCallable("Type", () -> "Client (map_client.txt)");
      var1.getCategory().addCrashSectionCallable("Resource Packs", () -> {
         StringBuilder var1x = new StringBuilder();

         for (String var3 : this.gameSettings.resourcePacks) {
            if (var1x.length() > 0) {
               var1x.append(", ");
            }

            var1x.append(var3);
            if (this.gameSettings.incompatibleResourcePacks.contains(var3)) {
               var1x.append(" (incompatible)");
            }
         }

         return var1x.toString();
      });
      var1.getCategory().addCrashSectionCallable("Current Language", () -> this.mcLanguageManager.getCurrentLanguage().toString());
      var1.getCategory()
         .addCrashSectionCallable("Profiler Position", () -> this.mcProfiler.profilingEnabled ? this.mcProfiler.getNameOfLastSection() : "N/A (disabled)");
      var1.getCategory().addCrashSectionCallable("CPU", OpenGlHelper::getCpu);
      if (this.theWorld != null) {
         this.theWorld.addWorldInfoToCrashReport(var1);
      }

      return var1;
   }

   public static Minecraft getMinecraft() {
      return theMinecraft;
   }

   public ListenableFuture<Object> scheduleResourcesRefresh() {
      return this.addScheduledTask(this::refreshResources);
   }

   @Override
   public void addServerStatsToSnooper(PlayerUsageSnooper var1) {
      var1.addClientStat("fps", debugFPS);
      var1.addClientStat("vsync_enabled", this.gameSettings.enableVsync);
      var1.addClientStat("display_frequency", Display.getDisplayMode().getFrequency());
      var1.addClientStat("display_type", this.fullscreen ? "fullscreen" : "windowed");
      var1.addClientStat("run_time", (MinecraftServer.getCurrentTimeMillis() - var1.getMinecraftStartTimeMillis()) / 60L * 1000L);
      var1.addClientStat("current_action", this.getCurrentAction());
      String var2 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
      var1.addClientStat("endianness", var2);
      var1.addClientStat("resource_packs", this.mcResourcePackRepository.getRepositoryEntries().size());
      int var3 = 0;

      for (ResourcePackRepository.Entry var5 : this.mcResourcePackRepository.getRepositoryEntries()) {
         var1.addClientStat("resource_pack[" + var3++ + "]", var5.getResourcePackName());
      }

      if (this.theIntegratedServer != null && this.theIntegratedServer.getPlayerUsageSnooper() != null) {
         var1.addClientStat("snooper_partner", this.theIntegratedServer.getPlayerUsageSnooper().getUniqueID());
      }
   }

   private String getCurrentAction() {
      return this.theIntegratedServer != null
         ? (this.theIntegratedServer.getPublic() ? "hosting_lan" : "singleplayer")
         : (this.currentServerData != null ? (this.currentServerData.isOnLAN() ? "playing_lan" : "multiplayer") : "out_of_game");
   }

   @Override
   public void addServerTypeToSnooper(PlayerUsageSnooper var1) {
      var1.addStatToSnooper("opengl_version", GL11.glGetString(7938));
      var1.addStatToSnooper("opengl_vendor", GL11.glGetString(7936));
      var1.addStatToSnooper("client_brand", ClientBrandRetriever.getClientModName());
      var1.addStatToSnooper("launched_version", this.launchedVersion);
      ContextCapabilities var2 = GLContext.getCapabilities();
      var1.addStatToSnooper("gl_caps[ARB_arrays_of_arrays]", var2.GL_ARB_arrays_of_arrays);
      var1.addStatToSnooper("gl_caps[ARB_base_instance]", var2.GL_ARB_base_instance);
      var1.addStatToSnooper("gl_caps[ARB_blend_func_extended]", var2.GL_ARB_blend_func_extended);
      var1.addStatToSnooper("gl_caps[ARB_clear_buffer_object]", var2.GL_ARB_clear_buffer_object);
      var1.addStatToSnooper("gl_caps[ARB_color_buffer_float]", var2.GL_ARB_color_buffer_float);
      var1.addStatToSnooper("gl_caps[ARB_compatibility]", var2.GL_ARB_compatibility);
      var1.addStatToSnooper("gl_caps[ARB_compressed_texture_pixel_storage]", var2.GL_ARB_compressed_texture_pixel_storage);
      var1.addStatToSnooper("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.addStatToSnooper("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.addStatToSnooper("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.addStatToSnooper("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.addStatToSnooper("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.addStatToSnooper("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.addStatToSnooper("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.addStatToSnooper("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.addStatToSnooper("gl_caps[ARB_depth_clamp]", var2.GL_ARB_depth_clamp);
      var1.addStatToSnooper("gl_caps[ARB_depth_texture]", var2.GL_ARB_depth_texture);
      var1.addStatToSnooper("gl_caps[ARB_draw_buffers]", var2.GL_ARB_draw_buffers);
      var1.addStatToSnooper("gl_caps[ARB_draw_buffers_blend]", var2.GL_ARB_draw_buffers_blend);
      var1.addStatToSnooper("gl_caps[ARB_draw_elements_base_vertex]", var2.GL_ARB_draw_elements_base_vertex);
      var1.addStatToSnooper("gl_caps[ARB_draw_indirect]", var2.GL_ARB_draw_indirect);
      var1.addStatToSnooper("gl_caps[ARB_draw_instanced]", var2.GL_ARB_draw_instanced);
      var1.addStatToSnooper("gl_caps[ARB_explicit_attrib_location]", var2.GL_ARB_explicit_attrib_location);
      var1.addStatToSnooper("gl_caps[ARB_explicit_uniform_location]", var2.GL_ARB_explicit_uniform_location);
      var1.addStatToSnooper("gl_caps[ARB_fragment_layer_viewport]", var2.GL_ARB_fragment_layer_viewport);
      var1.addStatToSnooper("gl_caps[ARB_fragment_program]", var2.GL_ARB_fragment_program);
      var1.addStatToSnooper("gl_caps[ARB_fragment_shader]", var2.GL_ARB_fragment_shader);
      var1.addStatToSnooper("gl_caps[ARB_fragment_program_shadow]", var2.GL_ARB_fragment_program_shadow);
      var1.addStatToSnooper("gl_caps[ARB_framebuffer_object]", var2.GL_ARB_framebuffer_object);
      var1.addStatToSnooper("gl_caps[ARB_framebuffer_sRGB]", var2.GL_ARB_framebuffer_sRGB);
      var1.addStatToSnooper("gl_caps[ARB_geometry_shader4]", var2.GL_ARB_geometry_shader4);
      var1.addStatToSnooper("gl_caps[ARB_gpu_shader5]", var2.GL_ARB_gpu_shader5);
      var1.addStatToSnooper("gl_caps[ARB_half_float_pixel]", var2.GL_ARB_half_float_pixel);
      var1.addStatToSnooper("gl_caps[ARB_half_float_vertex]", var2.GL_ARB_half_float_vertex);
      var1.addStatToSnooper("gl_caps[ARB_instanced_arrays]", var2.GL_ARB_instanced_arrays);
      var1.addStatToSnooper("gl_caps[ARB_map_buffer_alignment]", var2.GL_ARB_map_buffer_alignment);
      var1.addStatToSnooper("gl_caps[ARB_map_buffer_range]", var2.GL_ARB_map_buffer_range);
      var1.addStatToSnooper("gl_caps[ARB_multisample]", var2.GL_ARB_multisample);
      var1.addStatToSnooper("gl_caps[ARB_multitexture]", var2.GL_ARB_multitexture);
      var1.addStatToSnooper("gl_caps[ARB_occlusion_query2]", var2.GL_ARB_occlusion_query2);
      var1.addStatToSnooper("gl_caps[ARB_pixel_buffer_object]", var2.GL_ARB_pixel_buffer_object);
      var1.addStatToSnooper("gl_caps[ARB_seamless_cube_map]", var2.GL_ARB_seamless_cube_map);
      var1.addStatToSnooper("gl_caps[ARB_shader_objects]", var2.GL_ARB_shader_objects);
      var1.addStatToSnooper("gl_caps[ARB_shader_stencil_export]", var2.GL_ARB_shader_stencil_export);
      var1.addStatToSnooper("gl_caps[ARB_shader_texture_lod]", var2.GL_ARB_shader_texture_lod);
      var1.addStatToSnooper("gl_caps[ARB_shadow]", var2.GL_ARB_shadow);
      var1.addStatToSnooper("gl_caps[ARB_shadow_ambient]", var2.GL_ARB_shadow_ambient);
      var1.addStatToSnooper("gl_caps[ARB_stencil_texturing]", var2.GL_ARB_stencil_texturing);
      var1.addStatToSnooper("gl_caps[ARB_sync]", var2.GL_ARB_sync);
      var1.addStatToSnooper("gl_caps[ARB_tessellation_shader]", var2.GL_ARB_tessellation_shader);
      var1.addStatToSnooper("gl_caps[ARB_texture_border_clamp]", var2.GL_ARB_texture_border_clamp);
      var1.addStatToSnooper("gl_caps[ARB_texture_buffer_object]", var2.GL_ARB_texture_buffer_object);
      var1.addStatToSnooper("gl_caps[ARB_texture_cube_map]", var2.GL_ARB_texture_cube_map);
      var1.addStatToSnooper("gl_caps[ARB_texture_cube_map_array]", var2.GL_ARB_texture_cube_map_array);
      var1.addStatToSnooper("gl_caps[ARB_texture_non_power_of_two]", var2.GL_ARB_texture_non_power_of_two);
      var1.addStatToSnooper("gl_caps[ARB_uniform_buffer_object]", var2.GL_ARB_uniform_buffer_object);
      var1.addStatToSnooper("gl_caps[ARB_vertex_blend]", var2.GL_ARB_vertex_blend);
      var1.addStatToSnooper("gl_caps[ARB_vertex_buffer_object]", var2.GL_ARB_vertex_buffer_object);
      var1.addStatToSnooper("gl_caps[ARB_vertex_program]", var2.GL_ARB_vertex_program);
      var1.addStatToSnooper("gl_caps[ARB_vertex_shader]", var2.GL_ARB_vertex_shader);
      var1.addStatToSnooper("gl_caps[EXT_bindable_uniform]", var2.GL_EXT_bindable_uniform);
      var1.addStatToSnooper("gl_caps[EXT_blend_equation_separate]", var2.GL_EXT_blend_equation_separate);
      var1.addStatToSnooper("gl_caps[EXT_blend_func_separate]", var2.GL_EXT_blend_func_separate);
      var1.addStatToSnooper("gl_caps[EXT_blend_minmax]", var2.GL_EXT_blend_minmax);
      var1.addStatToSnooper("gl_caps[EXT_blend_subtract]", var2.GL_EXT_blend_subtract);
      var1.addStatToSnooper("gl_caps[EXT_draw_instanced]", var2.GL_EXT_draw_instanced);
      var1.addStatToSnooper("gl_caps[EXT_framebuffer_multisample]", var2.GL_EXT_framebuffer_multisample);
      var1.addStatToSnooper("gl_caps[EXT_framebuffer_object]", var2.GL_EXT_framebuffer_object);
      var1.addStatToSnooper("gl_caps[EXT_framebuffer_sRGB]", var2.GL_EXT_framebuffer_sRGB);
      var1.addStatToSnooper("gl_caps[EXT_geometry_shader4]", var2.GL_EXT_geometry_shader4);
      var1.addStatToSnooper("gl_caps[EXT_gpu_program_parameters]", var2.GL_EXT_gpu_program_parameters);
      var1.addStatToSnooper("gl_caps[EXT_gpu_shader4]", var2.GL_EXT_gpu_shader4);
      var1.addStatToSnooper("gl_caps[EXT_multi_draw_arrays]", var2.GL_EXT_multi_draw_arrays);
      var1.addStatToSnooper("gl_caps[EXT_packed_depth_stencil]", var2.GL_EXT_packed_depth_stencil);
      var1.addStatToSnooper("gl_caps[EXT_paletted_texture]", var2.GL_EXT_paletted_texture);
      var1.addStatToSnooper("gl_caps[EXT_rescale_normal]", var2.GL_EXT_rescale_normal);
      var1.addStatToSnooper("gl_caps[EXT_separate_shader_objects]", var2.GL_EXT_separate_shader_objects);
      var1.addStatToSnooper("gl_caps[EXT_shader_image_load_store]", var2.GL_EXT_shader_image_load_store);
      var1.addStatToSnooper("gl_caps[EXT_shadow_funcs]", var2.GL_EXT_shadow_funcs);
      var1.addStatToSnooper("gl_caps[EXT_shared_texture_palette]", var2.GL_EXT_shared_texture_palette);
      var1.addStatToSnooper("gl_caps[EXT_stencil_clear_tag]", var2.GL_EXT_stencil_clear_tag);
      var1.addStatToSnooper("gl_caps[EXT_stencil_two_side]", var2.GL_EXT_stencil_two_side);
      var1.addStatToSnooper("gl_caps[EXT_stencil_wrap]", var2.GL_EXT_stencil_wrap);
      var1.addStatToSnooper("gl_caps[EXT_texture_3d]", var2.GL_EXT_texture_3d);
      var1.addStatToSnooper("gl_caps[EXT_texture_array]", var2.GL_EXT_texture_array);
      var1.addStatToSnooper("gl_caps[EXT_texture_buffer_object]", var2.GL_EXT_texture_buffer_object);
      var1.addStatToSnooper("gl_caps[EXT_texture_integer]", var2.GL_EXT_texture_integer);
      var1.addStatToSnooper("gl_caps[EXT_texture_lod_bias]", var2.GL_EXT_texture_lod_bias);
      var1.addStatToSnooper("gl_caps[EXT_texture_sRGB]", var2.GL_EXT_texture_sRGB);
      var1.addStatToSnooper("gl_caps[EXT_vertex_shader]", var2.GL_EXT_vertex_shader);
      var1.addStatToSnooper("gl_caps[EXT_vertex_weighting]", var2.GL_EXT_vertex_weighting);
      var1.addStatToSnooper("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger(35658));
      GL11.glGetError();
      var1.addStatToSnooper("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger(35657));
      GL11.glGetError();
      var1.addStatToSnooper("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger(34921));
      GL11.glGetError();
      var1.addStatToSnooper("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger(35660));
      GL11.glGetError();
      var1.addStatToSnooper("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(34930));
      GL11.glGetError();
      var1.addStatToSnooper("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(35071));
      GL11.glGetError();
      var1.addStatToSnooper("gl_max_texture_size", getGLMaximumTextureSize());
   }

   public static int getGLMaximumTextureSize() {
      for (short var0 = 16384; var0 > 0; var0 >>= 1) {
         GL11.glTexImage2D(32868, 0, 6408, var0, var0, 0, 6408, 5121, (ByteBuffer)null);
         int var1 = GL11.glGetTexLevelParameteri(32868, 0, 4096);
         if (var1 != 0) {
            return var0;
         }
      }

      return -1;
   }

   @Override
   public boolean isSnooperEnabled() {
      return this.gameSettings.snooperEnabled;
   }

   public void setServerData(ServerData var1) {
      this.currentServerData = var1;
   }

   public ServerData getCurrentServerData() {
      return this.currentServerData;
   }

   public boolean isIntegratedServerRunning() {
      return this.integratedServerIsRunning;
   }

   public boolean isSingleplayer() {
      return this.integratedServerIsRunning && this.theIntegratedServer != null;
   }

   public IntegratedServer getIntegratedServer() {
      return this.theIntegratedServer;
   }

   public static void stopIntegratedServer() {
      if (theMinecraft != null) {
         IntegratedServer var0 = theMinecraft.getIntegratedServer();
         if (var0 != null) {
            var0.stopServer();
         }
      }
   }

   public PlayerUsageSnooper getPlayerUsageSnooper() {
      return this.usageSnooper;
   }

   public static long getSystemTime() {
      return Sys.getTime() * 1000L / Sys.getTimerResolution();
   }

   public boolean isFullScreen() {
      return this.fullscreen;
   }

   public Session getSession() {
      return this.session;
   }

   public PropertyMap getTwitchDetails() {
      return this.twitchDetails;
   }

   public PropertyMap getProfileProperties() {
      if (this.profileProperties.isEmpty()) {
         GameProfile var1 = this.getSessionService().fillProfileProperties(this.session.getProfile(), false);
         this.profileProperties.putAll(var1.getProperties());
      }

      return this.profileProperties;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   public TextureManager getTextureManager() {
      return this.renderEngine;
   }

   public IResourceManager getResourceManager() {
      return this.mcResourceManager;
   }

   public ResourcePackRepository getResourcePackRepository() {
      return this.mcResourcePackRepository;
   }

   public LanguageManager getLanguageManager() {
      return this.mcLanguageManager;
   }

   public TextureMap getTextureMapBlocks() {
      return this.textureMapBlocks;
   }

   public boolean isJava64bit() {
      return this.jvm64bit;
   }

   public boolean isGamePaused() {
      return this.isGamePaused;
   }

   public SoundHandler getSoundHandler() {
      return this.mcSoundHandler;
   }

   public MusicTicker.MusicType getAmbientMusicType() {
      return this.thePlayer != null
         ? (
            this.thePlayer.worldObj.provider instanceof WorldProviderHell
               ? MusicTicker.MusicType.NETHER
               : (
                  this.thePlayer.worldObj.provider instanceof WorldProviderEnd
                     ? (BossStatus.bossName != null && BossStatus.statusBarTime > 0 ? MusicTicker.MusicType.END_BOSS : MusicTicker.MusicType.END)
                     : (
                        this.thePlayer.capabilities.isCreativeMode && this.thePlayer.capabilities.allowFlying
                           ? MusicTicker.MusicType.CREATIVE
                           : MusicTicker.MusicType.GAME
                     )
               )
         )
         : MusicTicker.MusicType.MENU;
   }

   public void dispatchKeypresses() {
      int var1 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() : Keyboard.getEventKey();
      if (var1 != 0
         && !Keyboard.isRepeatEvent()
         && (!(this.currentScreen instanceof GuiControls) || ((GuiControls)this.currentScreen).time <= getSystemTime() - 20L)
         && Keyboard.getEventKeyState()) {
         if (var1 == this.gameSettings.keyBindFullscreen.getKeyCode()) {
            this.toggleFullscreen();
         } else if (var1 == this.gameSettings.keyBindScreenshot.getKeyCode()) {
            this.ingameGUI
               .getChatGUI()
               .printChatMessage(ScreenShotHelper.saveScreenshot(this.mcDataDir, this.displayWidth, this.displayHeight, this.framebufferMc));
         }
      }
   }

   public MinecraftSessionService getSessionService() {
      return this.sessionService;
   }

   public SkinManager getSkinManager() {
      return this.skinManager;
   }

   public Entity getRenderViewEntity() {
      return this.renderViewEntity;
   }

   public void setRenderViewEntity(Entity var1) {
      this.renderViewEntity = var1;
      this.entityRenderer.loadEntityShader(var1);
   }

   public <V> ListenableFuture<V> addScheduledTask(Callable<V> var1) {
      Validate.notNull(var1);
      if (!this.isCallingFromMinecraftThread()) {
         ListenableFutureTask var2 = ListenableFutureTask.create(var1);
         synchronized (this.scheduledTasks) {
            this.scheduledTasks.add(var2);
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
      return this.addScheduledTask(Executors.callable(var1));
   }

   @Override
   public boolean isCallingFromMinecraftThread() {
      return Thread.currentThread() == this.mcThread;
   }

   public BlockRendererDispatcher getBlockRendererDispatcher() {
      return this.blockRenderDispatcher;
   }

   public RenderManager getRenderManager() {
      return this.renderManager;
   }

   public RenderItem getRenderItem() {
      return this.renderItem;
   }

   public ItemRenderer getItemRenderer() {
      return this.itemRenderer;
   }

   public static int getDebugFPS() {
      return debugFPS;
   }

   public FrameTimer getFrameTimer() {
      return this.frameTimer;
   }

   public static Map<String, String> getSessionInfo() {
      HashMap var0 = Maps.newHashMap();
      var0.put("X-Minecraft-Username", getMinecraft().getSession().getUsername());
      var0.put("X-Minecraft-UUID", getMinecraft().getSession().getPlayerID());
      var0.put("X-Minecraft-Version", "1.8.9");
      return var0;
   }

   static {
      if (Util.getOSType() == Util.EnumOS.OSX) {
      }

      memoryReserve = new byte[10485760];
      macDisplayModes = Lists.newArrayList(new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
   }
}
