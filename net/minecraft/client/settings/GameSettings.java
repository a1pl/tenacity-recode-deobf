package net.minecraft.client.settings;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.optifine.ClearWater;
import net.optifine.CustomColors;
import net.optifine.CustomGuis;
import net.optifine.CustomSky;
import net.optifine.DynamicLights;
import net.optifine.Lang;
import net.optifine.NaturalTextures;
import net.optifine.RandomEntities;
import net.optifine.shaders.Shaders;
import net.optifine.util.KeyUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

public class GameSettings {
   private static final Logger logger = LogManager.getLogger();
   private static final Gson gson = new Gson();
   private static final ParameterizedType typeListString = new ParameterizedType() {
      @Override
      public Type[] getActualTypeArguments() {
         return new Type[]{String.class};
      }

      @Override
      public Type getRawType() {
         return List.class;
      }

      @Override
      public Type getOwnerType() {
         return null;
      }
   };
   private static final String[] GUISCALES = new String[]{
      "options.guiScale.auto", "options.guiScale.small", "options.guiScale.normal", "options.guiScale.large"
   };
   private static final String[] PARTICLES = new String[]{"options.particles.all", "options.particles.decreased", "options.particles.minimal"};
   private static final String[] AMBIENT_OCCLUSIONS = new String[]{"options.ao.off", "options.ao.min", "options.ao.max"};
   private static final String[] STREAM_COMPRESSIONS = new String[]{
      "options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high"
   };
   private static final String[] STREAM_CHAT_MODES = new String[]{
      "options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never"
   };
   private static final String[] STREAM_CHAT_FILTER_MODES = new String[]{
      "options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods"
   };
   private static final String[] STREAM_MIC_MODES = new String[]{"options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"};
   private static final String[] field_181149_aW = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public float mouseSensitivity = 0.5F;
   public boolean invertMouse;
   public int renderDistanceChunks = -1;
   public boolean viewBobbing = true;
   public boolean anaglyph;
   public boolean fboEnable = true;
   public int limitFramerate = 120;
   public int clouds = 2;
   public boolean fancyGraphics = true;
   public int ambientOcclusion = 2;
   public List<String> resourcePacks = Lists.newArrayList();
   public List<String> incompatibleResourcePacks = Lists.newArrayList();
   public EntityPlayer.EnumChatVisibility chatVisibility = EntityPlayer.EnumChatVisibility.FULL;
   public boolean chatColours = true;
   public boolean chatLinks = true;
   public boolean chatLinksPrompt = true;
   public float chatOpacity = 1.0F;
   public boolean snooperEnabled = true;
   public boolean fullScreen;
   public boolean enableVsync = true;
   public boolean useVbo = true;
   public boolean allowBlockAlternatives = true;
   public boolean reducedDebugInfo = false;
   public boolean hideServerAddress;
   public boolean advancedItemTooltips;
   public boolean pauseOnLostFocus = true;
   private final Set<EnumPlayerModelParts> setModelParts = Sets.newHashSet(EnumPlayerModelParts.values());
   public boolean touchscreen;
   public int overrideWidth;
   public int overrideHeight;
   public boolean heldItemTooltips = true;
   public float chatScale = 1.0F;
   public float chatWidth = 1.0F;
   public float chatHeightUnfocused = 0.44366196F;
   public float chatHeightFocused = 1.0F;
   public boolean showInventoryAchievementHint = true;
   public int mipmapLevels = 4;
   private Map<SoundCategory, Float> mapSoundLevels = Maps.newEnumMap(SoundCategory.class);
   public float streamBytesPerPixel = 0.5F;
   public float streamMicVolume = 1.0F;
   public float streamGameVolume = 1.0F;
   public float streamKbps = 0.5412844F;
   public float streamFps = 0.31690142F;
   public int streamCompression = 1;
   public boolean streamSendMetadata = true;
   public String streamPreferredServer = "";
   public int streamChatEnabled = 0;
   public int streamChatUserFilter = 0;
   public int streamMicToggleBehavior = 0;
   public boolean useNativeTransport = true;
   public boolean entityShadows = true;
   public KeyBinding keyBindForward = new KeyBinding("key.forward", 17, "key.categories.movement");
   public KeyBinding keyBindLeft = new KeyBinding("key.left", 30, "key.categories.movement");
   public KeyBinding keyBindBack = new KeyBinding("key.back", 31, "key.categories.movement");
   public KeyBinding keyBindRight = new KeyBinding("key.right", 32, "key.categories.movement");
   public KeyBinding keyBindJump = new KeyBinding("key.jump", 57, "key.categories.movement");
   public KeyBinding keyBindSneak = new KeyBinding("key.sneak", 42, "key.categories.movement");
   public KeyBinding keyBindSprint = new KeyBinding("key.sprint", 29, "key.categories.movement");
   public KeyBinding keyBindInventory = new KeyBinding("key.inventory", 18, "key.categories.inventory");
   public KeyBinding keyBindUseItem = new KeyBinding("key.use", -99, "key.categories.gameplay");
   public KeyBinding keyBindDrop = new KeyBinding("key.drop", 16, "key.categories.gameplay");
   public KeyBinding keyBindAttack = new KeyBinding("key.attack", -100, "key.categories.gameplay");
   public KeyBinding keyBindPickBlock = new KeyBinding("key.pickItem", -98, "key.categories.gameplay");
   public KeyBinding keyBindChat = new KeyBinding("key.chat", 20, "key.categories.multiplayer");
   public KeyBinding keyBindPlayerList = new KeyBinding("key.playerlist", 15, "key.categories.multiplayer");
   public KeyBinding keyBindCommand = new KeyBinding("key.command", 53, "key.categories.multiplayer");
   public KeyBinding keyBindScreenshot = new KeyBinding("key.screenshot", 60, "key.categories.misc");
   public KeyBinding keyBindTogglePerspective = new KeyBinding("key.togglePerspective", 63, "key.categories.misc");
   public KeyBinding keyBindSmoothCamera = new KeyBinding("key.smoothCamera", 0, "key.categories.misc");
   public KeyBinding keyBindFullscreen = new KeyBinding("key.fullscreen", 87, "key.categories.misc");
   public KeyBinding keyBindSpectatorOutlines = new KeyBinding("key.spectatorOutlines", 0, "key.categories.misc");
   public KeyBinding keyBindStreamStartStop = new KeyBinding("key.streamStartStop", 64, "key.categories.stream");
   public KeyBinding keyBindStreamPauseUnpause = new KeyBinding("key.streamPauseUnpause", 65, "key.categories.stream");
   public KeyBinding keyBindStreamCommercials = new KeyBinding("key.streamCommercial", 0, "key.categories.stream");
   public KeyBinding keyBindStreamToggleMic = new KeyBinding("key.streamToggleMic", 0, "key.categories.stream");
   public KeyBinding[] keyBindsHotbar = new KeyBinding[]{
      new KeyBinding("key.hotbar.1", 2, "key.categories.inventory"),
      new KeyBinding("key.hotbar.2", 3, "key.categories.inventory"),
      new KeyBinding("key.hotbar.3", 4, "key.categories.inventory"),
      new KeyBinding("key.hotbar.4", 5, "key.categories.inventory"),
      new KeyBinding("key.hotbar.5", 6, "key.categories.inventory"),
      new KeyBinding("key.hotbar.6", 7, "key.categories.inventory"),
      new KeyBinding("key.hotbar.7", 8, "key.categories.inventory"),
      new KeyBinding("key.hotbar.8", 9, "key.categories.inventory"),
      new KeyBinding("key.hotbar.9", 10, "key.categories.inventory")
   };
   public KeyBinding[] keyBindings;
   protected Minecraft mc;
   private File optionsFile;
   public EnumDifficulty difficulty;
   public boolean hideGUI;
   public int thirdPersonView;
   public boolean showDebugInfo;
   public boolean showDebugProfilerChart;
   public boolean field_181657_aC;
   public String lastServer;
   public boolean smoothCamera;
   public boolean debugCamEnable;
   public float fovSetting;
   public float gammaSetting;
   public float saturation;
   public int guiScale;
   public int particleSetting;
   public String language;
   public boolean forceUnicodeFont;
   public int ofFogType = 1;
   public float ofFogStart = 0.8F;
   public int ofMipmapType = 0;
   public boolean ofOcclusionFancy = false;
   public boolean ofSmoothFps = false;
   public boolean ofSmoothWorld = Config.isSingleProcessor();
   public boolean ofLazyChunkLoading = Config.isSingleProcessor();
   public boolean ofRenderRegions = true;
   public String ofChunkRenderer = "Nothirium";
   public String ofNothiriumBackend = "auto";
   public boolean ofSmartAnimations = false;
   public float ofAoLevel = 1.0F;
   public int ofAaLevel = 0;
   public int ofAfLevel = 1;
   public int ofClouds = 0;
   public float ofCloudsHeight = 0.0F;
   public int ofTrees = 0;
   public int ofRain = 0;
   public int ofDroppedItems = 0;
   public int ofBetterGrass = 3;
   public int ofAutoSaveTicks = 4000;
   public boolean ofLagometer = false;
   public boolean ofProfiler = false;
   public boolean ofShowFps = false;
   public boolean ofWeather = true;
   public boolean ofSky = true;
   public boolean ofStars = true;
   public boolean ofSunMoon = true;
   public int ofVignette = 0;
   public int ofChunkUpdates = 1;
   public boolean ofChunkUpdatesDynamic = false;
   public int ofTime = 0;
   public boolean ofClearWater = false;
   public boolean ofBetterSnow = false;
   public String ofFullscreenMode = "Default";
   public boolean ofSwampColors = true;
   public boolean ofRandomEntities = true;
   public boolean ofSmoothBiomes = true;
   public boolean ofCustomFonts = true;
   public boolean ofCustomColors = true;
   public boolean ofCustomSky = true;
   public boolean ofShowCapes = true;
   public int ofConnectedTextures = 2;
   public boolean ofCustomItems = true;
   public boolean ofNaturalTextures = false;
   public boolean ofEmissiveTextures = true;
   public boolean ofFastMath = false;
   public int ofTranslucentBlocks = 0;
   public boolean ofDynamicFov = true;
   public boolean ofAlternateBlocks = true;
   public int ofDynamicLights = 3;
   public boolean ofCustomEntityModels = true;
   public boolean ofCustomGuis = true;
   public boolean ofShowGlErrors = true;
   public int ofScreenshotSize = 1;
   public int ofAnimatedWater = 0;
   public int ofAnimatedLava = 0;
   public boolean ofAnimatedFire = true;
   public boolean ofAnimatedPortal = true;
   public boolean ofAnimatedRedstone = true;
   public boolean ofAnimatedExplosion = true;
   public boolean ofAnimatedFlame = true;
   public boolean ofAnimatedSmoke = true;
   public boolean ofVoidParticles = true;
   public boolean ofWaterParticles = true;
   public boolean ofRainSplash = true;
   public boolean ofPortalParticles = true;
   public boolean ofPotionParticles = true;
   public boolean ofFireworkParticles = true;
   public boolean ofDrippingWaterLava = true;
   public boolean ofAnimatedTerrain = true;
   public boolean ofAnimatedTextures = true;
   public static final int DEFAULT = 0;
   public static final int FAST = 1;
   public static final int FANCY = 2;
   public static final int OFF = 3;
   public static final int SMART = 4;
   public static final int ANIM_ON = 0;
   public static final int ANIM_GENERATED = 1;
   public static final int ANIM_OFF = 2;
   public static final String DEFAULT_STR = "Default";
   private static final int[] OF_TREES_VALUES = new int[]{0, 1, 4, 2};
   private static final int[] OF_DYNAMIC_LIGHTS = new int[]{3, 1, 2};
   private static final String[] KEYS_DYNAMIC_LIGHTS = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public KeyBinding ofKeyBindZoom;
   private File optionsFileOF;

   public GameSettings(Minecraft var1, File var2) {
      this.keyBindings = (KeyBinding[])ArrayUtils.addAll(
         new KeyBinding[]{
            this.keyBindAttack,
            this.keyBindUseItem,
            this.keyBindForward,
            this.keyBindLeft,
            this.keyBindBack,
            this.keyBindRight,
            this.keyBindJump,
            this.keyBindSneak,
            this.keyBindSprint,
            this.keyBindDrop,
            this.keyBindInventory,
            this.keyBindChat,
            this.keyBindPlayerList,
            this.keyBindPickBlock,
            this.keyBindCommand,
            this.keyBindScreenshot,
            this.keyBindTogglePerspective,
            this.keyBindSmoothCamera,
            this.keyBindStreamStartStop,
            this.keyBindStreamPauseUnpause,
            this.keyBindStreamCommercials,
            this.keyBindStreamToggleMic,
            this.keyBindFullscreen,
            this.keyBindSpectatorOutlines
         },
         this.keyBindsHotbar
      );
      this.difficulty = EnumDifficulty.NORMAL;
      this.lastServer = "";
      this.fovSetting = 70.0F;
      this.language = "en_US";
      this.forceUnicodeFont = false;
      this.mc = var1;
      this.optionsFile = new File(var2, "options.txt");
      if (var1.isJava64bit() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         GameSettings.Options.RENDER_DISTANCE.setValueMax(32.0F);
         if (Runtime.getRuntime().maxMemory() >= 1500000000L) {
            GameSettings.Options.RENDER_DISTANCE.setValueMax(48.0F);
         }

         if (Runtime.getRuntime().maxMemory() >= 2500000000L) {
            GameSettings.Options.RENDER_DISTANCE.setValueMax(64.0F);
         }
      } else {
         GameSettings.Options.RENDER_DISTANCE.setValueMax(16.0F);
      }

      this.renderDistanceChunks = var1.isJava64bit() ? 12 : 8;
      this.optionsFileOF = new File(var2, "optionsof.txt");
      this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
      this.ofKeyBindZoom = new KeyBinding("of.key.zoom", 46, "key.categories.misc");
      this.keyBindings = (KeyBinding[])ArrayUtils.add(this.keyBindings, this.ofKeyBindZoom);
      KeyUtils.fixKeyConflicts(this.keyBindings, new KeyBinding[]{this.ofKeyBindZoom});
      this.renderDistanceChunks = 8;
      this.loadOptions();
      Config.initGameSettings(this);
   }

   public GameSettings() {
      this.keyBindings = (KeyBinding[])ArrayUtils.addAll(
         new KeyBinding[]{
            this.keyBindAttack,
            this.keyBindUseItem,
            this.keyBindForward,
            this.keyBindLeft,
            this.keyBindBack,
            this.keyBindRight,
            this.keyBindJump,
            this.keyBindSneak,
            this.keyBindSprint,
            this.keyBindDrop,
            this.keyBindInventory,
            this.keyBindChat,
            this.keyBindPlayerList,
            this.keyBindPickBlock,
            this.keyBindCommand,
            this.keyBindScreenshot,
            this.keyBindTogglePerspective,
            this.keyBindSmoothCamera,
            this.keyBindStreamStartStop,
            this.keyBindStreamPauseUnpause,
            this.keyBindStreamCommercials,
            this.keyBindStreamToggleMic,
            this.keyBindFullscreen,
            this.keyBindSpectatorOutlines
         },
         this.keyBindsHotbar
      );
      this.difficulty = EnumDifficulty.NORMAL;
      this.lastServer = "";
      this.fovSetting = 70.0F;
      this.language = "en_US";
      this.forceUnicodeFont = false;
   }

   public static String getKeyDisplayString(int var0) {
      return var0 < 0
         ? I18n.format("key.mouseButton", var0 + 101)
         : (var0 < 256 ? Keyboard.getKeyName(var0) : String.format("%c", (char)(var0 - 256)).toUpperCase());
   }

   public static boolean isKeyDown(KeyBinding var0) {
      return var0.getKeyCode() != 0 && (var0.getKeyCode() < 0 ? Mouse.isButtonDown(var0.getKeyCode() + 100) : Keyboard.isKeyDown(var0.getKeyCode()));
   }

   public void setOptionKeyBinding(KeyBinding var1, int var2) {
      var1.setKeyCode(var2);
      this.saveOptions();
   }

   public void setOptionFloatValue(GameSettings.Options var1, float var2) {
      this.setOptionFloatValueOF(var1, var2);
      if (var1 == GameSettings.Options.SENSITIVITY) {
         this.mouseSensitivity = var2;
      }

      if (var1 == GameSettings.Options.FOV) {
         this.fovSetting = var2;
      }

      if (var1 == GameSettings.Options.GAMMA) {
         this.gammaSetting = var2;
      }

      if (var1 == GameSettings.Options.FRAMERATE_LIMIT) {
         this.limitFramerate = (int)var2;
         this.enableVsync = false;
         if (this.limitFramerate <= 0) {
            this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
            this.enableVsync = true;
         }

         this.updateVSync();
      }

      if (var1 == GameSettings.Options.CHAT_OPACITY) {
         this.chatOpacity = var2;
         this.mc.ingameGUI.getChatGUI().refreshChat();
      }

      if (var1 == GameSettings.Options.CHAT_HEIGHT_FOCUSED) {
         this.chatHeightFocused = var2;
         this.mc.ingameGUI.getChatGUI().refreshChat();
      }

      if (var1 == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED) {
         this.chatHeightUnfocused = var2;
         this.mc.ingameGUI.getChatGUI().refreshChat();
      }

      if (var1 == GameSettings.Options.CHAT_WIDTH) {
         this.chatWidth = var2;
         this.mc.ingameGUI.getChatGUI().refreshChat();
      }

      if (var1 == GameSettings.Options.CHAT_SCALE) {
         this.chatScale = var2;
         this.mc.ingameGUI.getChatGUI().refreshChat();
      }

      if (var1 == GameSettings.Options.MIPMAP_LEVELS) {
         int var3 = this.mipmapLevels;
         this.mipmapLevels = (int)var2;
         if (var3 != var2) {
            this.mc.getTextureMapBlocks().setMipmapLevels(this.mipmapLevels);
            this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            this.mc.getTextureMapBlocks().setBlurMipmapDirect(false, this.mipmapLevels > 0);
            this.mc.scheduleResourcesRefresh();
         }
      }

      if (var1 == GameSettings.Options.BLOCK_ALTERNATIVES) {
         this.allowBlockAlternatives = !this.allowBlockAlternatives;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.RENDER_DISTANCE) {
         this.renderDistanceChunks = (int)var2;
         this.mc.renderGlobal.setDisplayListEntitiesDirty();
      }
   }

   public void setOptionValue(GameSettings.Options var1, int var2) {
      this.setOptionValueOF(var1, var2);
      if (var1 == GameSettings.Options.INVERT_MOUSE) {
         this.invertMouse = !this.invertMouse;
      }

      if (var1 == GameSettings.Options.GUI_SCALE) {
         this.guiScale += var2;
         if (GuiScreen.isShiftKeyDown()) {
            this.guiScale = 0;
         }

         DisplayMode var3 = Config.getLargestDisplayMode();
         int var4 = var3.getWidth() / 320;
         int var5 = var3.getHeight() / 240;
         int var6 = Math.min(var4, var5);
         if (this.guiScale < 0) {
            this.guiScale = var6 - 1;
         }

         if (this.mc.isUnicode() && this.guiScale % 2 != 0) {
            this.guiScale += var2;
         }

         if (this.guiScale < 0 || this.guiScale >= var6) {
            this.guiScale = 0;
         }
      }

      if (var1 == GameSettings.Options.PARTICLES) {
         this.particleSetting = (this.particleSetting + var2) % 3;
      }

      if (var1 == GameSettings.Options.VIEW_BOBBING) {
         this.viewBobbing = !this.viewBobbing;
      }

      if (var1 == GameSettings.Options.RENDER_CLOUDS) {
         this.clouds = (this.clouds + var2) % 3;
      }

      if (var1 == GameSettings.Options.FORCE_UNICODE_FONT) {
         this.forceUnicodeFont = !this.forceUnicodeFont;
         this.mc.fontRendererObj.setUnicodeFlag(this.mc.getLanguageManager().isCurrentLocaleUnicode() || this.forceUnicodeFont);
      }

      if (var1 == GameSettings.Options.FBO_ENABLE) {
         this.fboEnable = !this.fboEnable;
      }

      if (var1 == GameSettings.Options.ANAGLYPH) {
         if (!this.anaglyph && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.an.shaders1"), Lang.get("of.message.an.shaders2"));
            return;
         }

         this.anaglyph = !this.anaglyph;
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.GRAPHICS) {
         this.fancyGraphics = !this.fancyGraphics;
         this.updateRenderClouds();
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.AMBIENT_OCCLUSION) {
         this.ambientOcclusion = (this.ambientOcclusion + var2) % 3;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.CHAT_VISIBILITY) {
         this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility((this.chatVisibility.getChatVisibility() + var2) % 3);
      }

      if (var1 == GameSettings.Options.STREAM_COMPRESSION) {
         this.streamCompression = (this.streamCompression + var2) % 3;
      }

      if (var1 == GameSettings.Options.STREAM_SEND_METADATA) {
         this.streamSendMetadata = !this.streamSendMetadata;
      }

      if (var1 == GameSettings.Options.STREAM_CHAT_ENABLED) {
         this.streamChatEnabled = (this.streamChatEnabled + var2) % 3;
      }

      if (var1 == GameSettings.Options.STREAM_CHAT_USER_FILTER) {
         this.streamChatUserFilter = (this.streamChatUserFilter + var2) % 3;
      }

      if (var1 == GameSettings.Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
         this.streamMicToggleBehavior = (this.streamMicToggleBehavior + var2) % 2;
      }

      if (var1 == GameSettings.Options.CHAT_COLOR) {
         this.chatColours = !this.chatColours;
      }

      if (var1 == GameSettings.Options.CHAT_LINKS) {
         this.chatLinks = !this.chatLinks;
      }

      if (var1 == GameSettings.Options.CHAT_LINKS_PROMPT) {
         this.chatLinksPrompt = !this.chatLinksPrompt;
      }

      if (var1 == GameSettings.Options.SNOOPER_ENABLED) {
         this.snooperEnabled = !this.snooperEnabled;
      }

      if (var1 == GameSettings.Options.TOUCHSCREEN) {
         this.touchscreen = !this.touchscreen;
      }

      if (var1 == GameSettings.Options.USE_FULLSCREEN) {
         this.fullScreen = !this.fullScreen;
         if (this.mc.isFullScreen() != this.fullScreen) {
            this.mc.toggleFullscreen();
         }
      }

      if (var1 == GameSettings.Options.ENABLE_VSYNC) {
         this.enableVsync = !this.enableVsync;
         Display.setVSyncEnabled(this.enableVsync);
      }

      if (var1 == GameSettings.Options.USE_VBO) {
         this.useVbo = !this.useVbo;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.BLOCK_ALTERNATIVES) {
         this.allowBlockAlternatives = !this.allowBlockAlternatives;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.REDUCED_DEBUG_INFO) {
         this.reducedDebugInfo = !this.reducedDebugInfo;
      }

      if (var1 == GameSettings.Options.ENTITY_SHADOWS) {
         this.entityShadows = !this.entityShadows;
      }

      this.saveOptions();
   }

   public float getOptionFloatValue(GameSettings.Options var1) {
      float var2 = this.getOptionFloatValueOF(var1);
      return var2 != Float.MAX_VALUE
         ? var2
         : (
            var1 == GameSettings.Options.FOV
               ? this.fovSetting
               : (
                  var1 == GameSettings.Options.GAMMA
                     ? this.gammaSetting
                     : (
                        var1 == GameSettings.Options.SATURATION
                           ? this.saturation
                           : (
                              var1 == GameSettings.Options.SENSITIVITY
                                 ? this.mouseSensitivity
                                 : (
                                    var1 == GameSettings.Options.CHAT_OPACITY
                                       ? this.chatOpacity
                                       : (
                                          var1 == GameSettings.Options.CHAT_HEIGHT_FOCUSED
                                             ? this.chatHeightFocused
                                             : (
                                                var1 == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED
                                                   ? this.chatHeightUnfocused
                                                   : (
                                                      var1 == GameSettings.Options.CHAT_SCALE
                                                         ? this.chatScale
                                                         : (
                                                            var1 == GameSettings.Options.CHAT_WIDTH
                                                               ? this.chatWidth
                                                               : (
                                                                  var1 == GameSettings.Options.FRAMERATE_LIMIT
                                                                     ? this.limitFramerate
                                                                     : (
                                                                        var1 == GameSettings.Options.MIPMAP_LEVELS
                                                                           ? this.mipmapLevels
                                                                           : (
                                                                              var1 == GameSettings.Options.RENDER_DISTANCE
                                                                                 ? this.renderDistanceChunks
                                                                                 : (
                                                                                    var1 == GameSettings.Options.STREAM_BYTES_PER_PIXEL
                                                                                       ? this.streamBytesPerPixel
                                                                                       : (
                                                                                          var1 == GameSettings.Options.STREAM_VOLUME_MIC
                                                                                             ? this.streamMicVolume
                                                                                             : (
                                                                                                var1 == GameSettings.Options.STREAM_VOLUME_SYSTEM
                                                                                                   ? this.streamGameVolume
                                                                                                   : (
                                                                                                      var1 == GameSettings.Options.STREAM_KBPS
                                                                                                         ? this.streamKbps
                                                                                                         : (
                                                                                                            var1 == GameSettings.Options.STREAM_FPS
                                                                                                               ? this.streamFps
                                                                                                               : 0.0F
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public boolean getOptionOrdinalValue(GameSettings.Options var1) {
      switch (var1) {
         case INVERT_MOUSE:
            return this.invertMouse;
         case VIEW_BOBBING:
            return this.viewBobbing;
         case ANAGLYPH:
            return this.anaglyph;
         case FBO_ENABLE:
            return this.fboEnable;
         case CHAT_COLOR:
            return this.chatColours;
         case CHAT_LINKS:
            return this.chatLinks;
         case CHAT_LINKS_PROMPT:
            return this.chatLinksPrompt;
         case SNOOPER_ENABLED:
            return this.snooperEnabled;
         case USE_FULLSCREEN:
            return this.fullScreen;
         case ENABLE_VSYNC:
            return this.enableVsync;
         case USE_VBO:
            return this.useVbo;
         case TOUCHSCREEN:
            return this.touchscreen;
         case STREAM_SEND_METADATA:
            return this.streamSendMetadata;
         case FORCE_UNICODE_FONT:
            return this.forceUnicodeFont;
         case BLOCK_ALTERNATIVES:
            return this.allowBlockAlternatives;
         case REDUCED_DEBUG_INFO:
            return this.reducedDebugInfo;
         case ENTITY_SHADOWS:
            return this.entityShadows;
         default:
            return false;
      }
   }

   private static String getTranslation(String[] var0, int var1) {
      if (var1 < 0 || var1 >= var0.length) {
         var1 = 0;
      }

      return I18n.format(var0[var1]);
   }

   public String getKeyBinding(GameSettings.Options var1) {
      String var2 = this.getKeyBindingOF(var1);
      if (var2 != null) {
         return var2;
      } else {
         String var3 = I18n.format(var1.getEnumString()) + ": ";
         if (!var1.getEnumFloat()) {
            if (var1.getEnumBoolean()) {
               boolean var6 = this.getOptionOrdinalValue(var1);
               return var6 ? var3 + I18n.format("options.on") : var3 + I18n.format("options.off");
            } else if (var1 == GameSettings.Options.GUI_SCALE) {
               return this.guiScale >= GUISCALES.length ? var3 + this.guiScale + "x" : var3 + getTranslation(GUISCALES, this.guiScale);
            } else if (var1 == GameSettings.Options.CHAT_VISIBILITY) {
               return var3 + I18n.format(this.chatVisibility.getResourceKey());
            } else if (var1 == GameSettings.Options.PARTICLES) {
               return var3 + getTranslation(PARTICLES, this.particleSetting);
            } else if (var1 == GameSettings.Options.AMBIENT_OCCLUSION) {
               return var3 + getTranslation(AMBIENT_OCCLUSIONS, this.ambientOcclusion);
            } else if (var1 == GameSettings.Options.STREAM_COMPRESSION) {
               return var3 + getTranslation(STREAM_COMPRESSIONS, this.streamCompression);
            } else if (var1 == GameSettings.Options.STREAM_CHAT_ENABLED) {
               return var3 + getTranslation(STREAM_CHAT_MODES, this.streamChatEnabled);
            } else if (var1 == GameSettings.Options.STREAM_CHAT_USER_FILTER) {
               return var3 + getTranslation(STREAM_CHAT_FILTER_MODES, this.streamChatUserFilter);
            } else if (var1 == GameSettings.Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
               return var3 + getTranslation(STREAM_MIC_MODES, this.streamMicToggleBehavior);
            } else if (var1 == GameSettings.Options.RENDER_CLOUDS) {
               return var3 + getTranslation(field_181149_aW, this.clouds);
            } else if (var1 == GameSettings.Options.GRAPHICS) {
               return this.fancyGraphics ? var3 + I18n.format("options.graphics.fancy") : var3 + I18n.format("options.graphics.fast");
            } else {
               return var3;
            }
         } else {
            float var4 = this.getOptionFloatValue(var1);
            float var5 = var1.normalizeValue(var4);
            return var1 == GameSettings.Options.MIPMAP_LEVELS && var4 >= 4.0
               ? var3 + Lang.get("of.general.max")
               : (
                  var1 == GameSettings.Options.SENSITIVITY
                     ? (
                        var5 == 0.0F
                           ? var3 + I18n.format("options.sensitivity.min")
                           : (var5 == 1.0F ? var3 + I18n.format("options.sensitivity.max") : var3 + (int)(var5 * 200.0F) + "%")
                     )
                     : (
                        var1 == GameSettings.Options.FOV
                           ? (
                              var4 == 70.0F
                                 ? var3 + I18n.format("options.fov.min")
                                 : (var4 == 110.0F ? var3 + I18n.format("options.fov.max") : var3 + (int)var4)
                           )
                           : (
                              var1 == GameSettings.Options.FRAMERATE_LIMIT
                                 ? (var4 == var1.$VALUES ? var3 + I18n.format("options.framerateLimit.max") : var3 + (int)var4 + " fps")
                                 : (
                                    var1 == GameSettings.Options.RENDER_CLOUDS
                                       ? (var4 == var1.valueMax ? var3 + I18n.format("options.cloudHeight.min") : var3 + ((int)var4 + 128))
                                       : (
                                          var1 == GameSettings.Options.GAMMA
                                             ? (
                                                var5 == 0.0F
                                                   ? var3 + I18n.format("options.gamma.min")
                                                   : (var5 == 1.0F ? var3 + I18n.format("options.gamma.max") : var3 + "+" + (int)(var5 * 100.0F) + "%")
                                             )
                                             : (
                                                var1 == GameSettings.Options.SATURATION
                                                   ? var3 + (int)(var5 * 400.0F) + "%"
                                                   : (
                                                      var1 == GameSettings.Options.CHAT_OPACITY
                                                         ? var3 + (int)(var5 * 90.0F + 10.0F) + "%"
                                                         : (
                                                            var1 == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED
                                                               ? var3 + GuiNewChat.calculateChatboxHeight(var5) + "px"
                                                               : (
                                                                  var1 == GameSettings.Options.CHAT_HEIGHT_FOCUSED
                                                                     ? var3 + GuiNewChat.calculateChatboxHeight(var5) + "px"
                                                                     : (
                                                                        var1 == GameSettings.Options.CHAT_WIDTH
                                                                           ? var3 + GuiNewChat.calculateChatboxWidth(var5) + "px"
                                                                           : (
                                                                              var1 == GameSettings.Options.RENDER_DISTANCE
                                                                                 ? var3 + (int)var4 + " chunks"
                                                                                 : (
                                                                                    var1 == GameSettings.Options.MIPMAP_LEVELS
                                                                                       ? (var4 == 0.0F ? var3 + I18n.format("options.off") : var3 + (int)var4)
                                                                                       : var3 + (int)(var5 * 100.0F) + "%"
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               );
         }
      }
   }

   public void loadOptions() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aconst_null
         // Corpseflower: 1: astore 1
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 2: aload 0
         // Corpseflower: 3: getfield net/minecraft/client/settings/GameSettings.optionsFile Ljava/io/File;
         // Corpseflower: 6: invokevirtual java/io/File.exists ()Z
         // Corpseflower: 9: ifeq 83e
         // Corpseflower: targets: block_201, block_3, exception -> block_174, exception -> block_186
      // Corpseflower: block_3:
         // Corpseflower: 0c: new java/io/BufferedReader
         // Corpseflower: 0f: dup
         // Corpseflower: 10: new java/io/InputStreamReader
         // Corpseflower: 13: dup
         // Corpseflower: 14: new java/io/FileInputStream
         // Corpseflower: 17: dup
         // Corpseflower: 18: aload 0
         // Corpseflower: 19: getfield net/minecraft/client/settings/GameSettings.optionsFile Ljava/io/File;
         // Corpseflower: 1c: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
         // Corpseflower: 1f: dup
         // Corpseflower: 20: astore 1
         // Corpseflower: 21: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
         // Corpseflower: 24: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
         // Corpseflower: 27: astore 2
         // Corpseflower: 28: aload 0
         // Corpseflower: 29: getfield net/minecraft/client/settings/GameSettings.mapSoundLevels Ljava/util/Map;
         // Corpseflower: 2c: invokeinterface java/util/Map.clear ()V 1
         // Corpseflower: targets: block_4, exception -> block_174, exception -> block_186
      // Corpseflower: block_4:
         // Corpseflower: 31: aload 2
         // Corpseflower: 32: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
         // Corpseflower: 35: dup
         // Corpseflower: 36: astore 3
         // Corpseflower: 37: ifnull 830
         // Corpseflower: targets: block_157, block_5, exception -> block_173, exception -> block_185
      // Corpseflower: block_5:
         // Corpseflower: 3a: aload 3
         // Corpseflower: 3b: ldc_w ":"
         // Corpseflower: 3e: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
         // Corpseflower: 41: astore 4
         // Corpseflower: 43: aload 4
         // Corpseflower: 45: bipush 0
         // Corpseflower: 46: aaload
         // Corpseflower: 47: ldc_w "mouseSensitivity"
         // Corpseflower: 4a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4d: ifeq 5c
         // Corpseflower: targets: block_7, block_6, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_6:
         // Corpseflower: 50: aload 0
         // Corpseflower: 51: aload 0
         // Corpseflower: 52: aload 4
         // Corpseflower: 54: bipush 1
         // Corpseflower: 55: aaload
         // Corpseflower: 56: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 59: putfield net/minecraft/client/settings/GameSettings.mouseSensitivity F
         // Corpseflower: targets: block_7, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_7:
         // Corpseflower: 5c: aload 4
         // Corpseflower: 5e: bipush 0
         // Corpseflower: 5f: aaload
         // Corpseflower: 60: ldc_w "fov"
         // Corpseflower: 63: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 66: ifeq 7d
         // Corpseflower: targets: block_9, block_8, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_8:
         // Corpseflower: 69: aload 0
         // Corpseflower: 6a: aload 0
         // Corpseflower: 6b: aload 4
         // Corpseflower: 6d: bipush 1
         // Corpseflower: 6e: aaload
         // Corpseflower: 6f: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 72: ldc_w 40.0
         // Corpseflower: 75: fmul
         // Corpseflower: 76: ldc_w 70.0
         // Corpseflower: 79: fadd
         // Corpseflower: 7a: putfield net/minecraft/client/settings/GameSettings.fovSetting F
         // Corpseflower: targets: block_9, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_9:
         // Corpseflower: 7d: aload 4
         // Corpseflower: 7f: bipush 0
         // Corpseflower: 80: aaload
         // Corpseflower: 81: ldc_w "gamma"
         // Corpseflower: 84: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 87: ifeq 96
         // Corpseflower: targets: block_11, block_10, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_10:
         // Corpseflower: 8a: aload 0
         // Corpseflower: 8b: aload 0
         // Corpseflower: 8c: aload 4
         // Corpseflower: 8e: bipush 1
         // Corpseflower: 8f: aaload
         // Corpseflower: 90: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 93: putfield net/minecraft/client/settings/GameSettings.gammaSetting F
         // Corpseflower: targets: block_11, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_11:
         // Corpseflower: 96: aload 4
         // Corpseflower: 98: bipush 0
         // Corpseflower: 99: aaload
         // Corpseflower: 9a: ldc_w "saturation"
         // Corpseflower: 9d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: a0: ifeq af
         // Corpseflower: targets: block_13, block_12, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_12:
         // Corpseflower: a3: aload 0
         // Corpseflower: a4: aload 0
         // Corpseflower: a5: aload 4
         // Corpseflower: a7: bipush 1
         // Corpseflower: a8: aaload
         // Corpseflower: a9: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: ac: putfield net/minecraft/client/settings/GameSettings.saturation F
         // Corpseflower: targets: block_13, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_13:
         // Corpseflower: af: aload 4
         // Corpseflower: b1: bipush 0
         // Corpseflower: b2: aaload
         // Corpseflower: b3: ldc_w "invertYMouse"
         // Corpseflower: b6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: b9: ifeq ca
         // Corpseflower: targets: block_15, block_14, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_14:
         // Corpseflower: bc: aload 0
         // Corpseflower: bd: aload 4
         // Corpseflower: bf: bipush 1
         // Corpseflower: c0: aaload
         // Corpseflower: c1: ldc_w "true"
         // Corpseflower: c4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: c7: putfield net/minecraft/client/settings/GameSettings.invertMouse Z
         // Corpseflower: targets: block_15, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_15:
         // Corpseflower: ca: aload 4
         // Corpseflower: cc: bipush 0
         // Corpseflower: cd: aaload
         // Corpseflower: ce: ldc_w "renderDistance"
         // Corpseflower: d1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: d4: ifeq e2
         // Corpseflower: targets: block_17, block_16, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_16:
         // Corpseflower: d7: aload 0
         // Corpseflower: d8: aload 4
         // Corpseflower: da: bipush 1
         // Corpseflower: db: aaload
         // Corpseflower: dc: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: df: putfield net/minecraft/client/settings/GameSettings.renderDistanceChunks I
         // Corpseflower: targets: block_17, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_17:
         // Corpseflower: e2: aload 4
         // Corpseflower: e4: bipush 0
         // Corpseflower: e5: aaload
         // Corpseflower: e6: ldc_w "guiScale"
         // Corpseflower: e9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: ec: ifeq fa
         // Corpseflower: targets: block_19, block_18, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_18:
         // Corpseflower: ef: aload 0
         // Corpseflower: f0: aload 4
         // Corpseflower: f2: bipush 1
         // Corpseflower: f3: aaload
         // Corpseflower: f4: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: f7: putfield net/minecraft/client/settings/GameSettings.guiScale I
         // Corpseflower: targets: block_19, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_19:
         // Corpseflower: 0fa: aload 4
         // Corpseflower: 0fc: bipush 0
         // Corpseflower: 0fd: aaload
         // Corpseflower: 0fe: ldc_w "particles"
         // Corpseflower: 101: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 104: ifeq 112
         // Corpseflower: targets: block_21, block_20, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_20:
         // Corpseflower: 107: aload 0
         // Corpseflower: 108: aload 4
         // Corpseflower: 10a: bipush 1
         // Corpseflower: 10b: aaload
         // Corpseflower: 10c: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 10f: putfield net/minecraft/client/settings/GameSettings.particleSetting I
         // Corpseflower: targets: block_21, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_21:
         // Corpseflower: 112: aload 4
         // Corpseflower: 114: bipush 0
         // Corpseflower: 115: aaload
         // Corpseflower: 116: ldc_w "bobView"
         // Corpseflower: 119: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 11c: ifeq 12d
         // Corpseflower: targets: block_23, block_22, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_22:
         // Corpseflower: 11f: aload 0
         // Corpseflower: 120: aload 4
         // Corpseflower: 122: bipush 1
         // Corpseflower: 123: aaload
         // Corpseflower: 124: ldc_w "true"
         // Corpseflower: 127: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 12a: putfield net/minecraft/client/settings/GameSettings.viewBobbing Z
         // Corpseflower: targets: block_23, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_23:
         // Corpseflower: 12d: aload 4
         // Corpseflower: 12f: bipush 0
         // Corpseflower: 130: aaload
         // Corpseflower: 131: ldc_w "anaglyph3d"
         // Corpseflower: 134: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 137: ifeq 148
         // Corpseflower: targets: block_25, block_24, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_24:
         // Corpseflower: 13a: aload 0
         // Corpseflower: 13b: aload 4
         // Corpseflower: 13d: bipush 1
         // Corpseflower: 13e: aaload
         // Corpseflower: 13f: ldc_w "true"
         // Corpseflower: 142: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 145: putfield net/minecraft/client/settings/GameSettings.anaglyph Z
         // Corpseflower: targets: block_25, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_25:
         // Corpseflower: 148: aload 4
         // Corpseflower: 14a: bipush 0
         // Corpseflower: 14b: aaload
         // Corpseflower: 14c: ldc_w "maxFps"
         // Corpseflower: 14f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 152: ifeq 184
         // Corpseflower: targets: block_30, block_26, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_26:
         // Corpseflower: 155: aload 0
         // Corpseflower: 156: aload 4
         // Corpseflower: 158: bipush 1
         // Corpseflower: 159: aaload
         // Corpseflower: 15a: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 15d: putfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: 160: aload 0
         // Corpseflower: 161: getfield net/minecraft/client/settings/GameSettings.enableVsync Z
         // Corpseflower: 164: ifeq 172
         // Corpseflower: targets: block_28, block_27, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_27:
         // Corpseflower: 167: aload 0
         // Corpseflower: 168: getstatic net/minecraft/client/settings/GameSettings$Options.FRAMERATE_LIMIT Lnet/minecraft/client/settings/GameSettings$Options;
         // Corpseflower: 16b: invokevirtual net/minecraft/client/settings/GameSettings$Options.getValueMax ()F
         // Corpseflower: 16e: f2i
         // Corpseflower: 16f: putfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: targets: block_28, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_28:
         // Corpseflower: 172: aload 0
         // Corpseflower: 173: getfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: 176: ifgt 184
         // Corpseflower: targets: block_30, block_29, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_29:
         // Corpseflower: 179: aload 0
         // Corpseflower: 17a: getstatic net/minecraft/client/settings/GameSettings$Options.FRAMERATE_LIMIT Lnet/minecraft/client/settings/GameSettings$Options;
         // Corpseflower: 17d: invokevirtual net/minecraft/client/settings/GameSettings$Options.getValueMax ()F
         // Corpseflower: 180: f2i
         // Corpseflower: 181: putfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: targets: block_30, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_30:
         // Corpseflower: 184: aload 4
         // Corpseflower: 186: bipush 0
         // Corpseflower: 187: aaload
         // Corpseflower: 188: ldc_w "fboEnable"
         // Corpseflower: 18b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 18e: ifeq 19f
         // Corpseflower: targets: block_32, block_31, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_31:
         // Corpseflower: 191: aload 0
         // Corpseflower: 192: aload 4
         // Corpseflower: 194: bipush 1
         // Corpseflower: 195: aaload
         // Corpseflower: 196: ldc_w "true"
         // Corpseflower: 199: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 19c: putfield net/minecraft/client/settings/GameSettings.fboEnable Z
         // Corpseflower: targets: block_32, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_32:
         // Corpseflower: 19f: aload 4
         // Corpseflower: 1a1: bipush 0
         // Corpseflower: 1a2: aaload
         // Corpseflower: 1a3: ldc_w "difficulty"
         // Corpseflower: 1a6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1a9: ifeq 1ba
         // Corpseflower: targets: block_34, block_33, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_33:
         // Corpseflower: 1ac: aload 0
         // Corpseflower: 1ad: aload 4
         // Corpseflower: 1af: bipush 1
         // Corpseflower: 1b0: aaload
         // Corpseflower: 1b1: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 1b4: invokestatic net/minecraft/world/EnumDifficulty.getDifficultyEnum (I)Lnet/minecraft/world/EnumDifficulty;
         // Corpseflower: 1b7: putfield net/minecraft/client/settings/GameSettings.difficulty Lnet/minecraft/world/EnumDifficulty;
         // Corpseflower: targets: block_34, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_34:
         // Corpseflower: 1ba: aload 4
         // Corpseflower: 1bc: bipush 0
         // Corpseflower: 1bd: aaload
         // Corpseflower: 1be: ldc_w "fancyGraphics"
         // Corpseflower: 1c1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1c4: ifeq 1d9
         // Corpseflower: targets: block_36, block_35, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_35:
         // Corpseflower: 1c7: aload 0
         // Corpseflower: 1c8: aload 4
         // Corpseflower: 1ca: bipush 1
         // Corpseflower: 1cb: aaload
         // Corpseflower: 1cc: ldc_w "true"
         // Corpseflower: 1cf: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1d2: putfield net/minecraft/client/settings/GameSettings.fancyGraphics Z
         // Corpseflower: 1d5: aload 0
         // Corpseflower: 1d6: invokespecial net/minecraft/client/settings/GameSettings.updateRenderClouds ()V
         // Corpseflower: targets: block_36, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_36:
         // Corpseflower: 1d9: aload 4
         // Corpseflower: 1db: bipush 0
         // Corpseflower: 1dc: aaload
         // Corpseflower: 1dd: ldc_w "ao"
         // Corpseflower: 1e0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1e3: ifeq 21b
         // Corpseflower: targets: block_193, block_37, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_37:
         // Corpseflower: 1e6: aload 4
         // Corpseflower: 1e8: bipush 1
         // Corpseflower: 1e9: aaload
         // Corpseflower: 1ea: ldc_w "true"
         // Corpseflower: 1ed: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1f0: ifeq 1fb
         // Corpseflower: targets: block_192, block_38, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_38:
         // Corpseflower: 1f3: aload 0
         // Corpseflower: 1f4: bipush 2
         // Corpseflower: 1f5: putfield net/minecraft/client/settings/GameSettings.ambientOcclusion I
         // Corpseflower: targets: block_193, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_39:
         // Corpseflower: 1fb: aload 4
         // Corpseflower: 1fd: bipush 1
         // Corpseflower: 1fe: aaload
         // Corpseflower: 1ff: ldc_w "false"
         // Corpseflower: 202: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 205: ifeq 210
         // Corpseflower: targets: block_41, block_40, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_40:
         // Corpseflower: 208: aload 0
         // Corpseflower: 209: bipush 0
         // Corpseflower: 20a: putfield net/minecraft/client/settings/GameSettings.ambientOcclusion I
         // Corpseflower: targets: block_193, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_41:
         // Corpseflower: 210: aload 0
         // Corpseflower: 211: aload 4
         // Corpseflower: 213: bipush 1
         // Corpseflower: 214: aaload
         // Corpseflower: 215: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 218: putfield net/minecraft/client/settings/GameSettings.ambientOcclusion I
         // Corpseflower: targets: block_193, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_42:
         // Corpseflower: 21b: aload 4
         // Corpseflower: 21d: bipush 0
         // Corpseflower: 21e: aaload
         // Corpseflower: 21f: ldc_w "renderClouds"
         // Corpseflower: 222: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 225: ifeq 264
         // Corpseflower: targets: block_197, block_43, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_43:
         // Corpseflower: 228: aload 4
         // Corpseflower: 22a: bipush 1
         // Corpseflower: 22b: aaload
         // Corpseflower: 22c: ldc_w "true"
         // Corpseflower: 22f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 232: ifeq 23d
         // Corpseflower: targets: block_196, block_44, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_44:
         // Corpseflower: 235: aload 0
         // Corpseflower: 236: bipush 2
         // Corpseflower: 237: putfield net/minecraft/client/settings/GameSettings.clouds I
         // Corpseflower: targets: block_197, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_45:
         // Corpseflower: 23d: aload 4
         // Corpseflower: 23f: bipush 1
         // Corpseflower: 240: aaload
         // Corpseflower: 241: ldc_w "false"
         // Corpseflower: 244: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 247: ifeq 252
         // Corpseflower: targets: block_47, block_46, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_46:
         // Corpseflower: 24a: aload 0
         // Corpseflower: 24b: bipush 0
         // Corpseflower: 24c: putfield net/minecraft/client/settings/GameSettings.clouds I
         // Corpseflower: targets: block_197, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_47:
         // Corpseflower: 252: aload 4
         // Corpseflower: 254: bipush 1
         // Corpseflower: 255: aaload
         // Corpseflower: 256: ldc_w "fast"
         // Corpseflower: 259: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 25c: ifeq 264
         // Corpseflower: targets: block_197, block_48, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_48:
         // Corpseflower: 25f: aload 0
         // Corpseflower: 260: bipush 1
         // Corpseflower: 261: putfield net/minecraft/client/settings/GameSettings.clouds I
         // Corpseflower: targets: block_197, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_49:
         // Corpseflower: 264: aload 4
         // Corpseflower: 266: bipush 0
         // Corpseflower: 267: aaload
         // Corpseflower: 268: ldc_w "resourcePacks"
         // Corpseflower: 26b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 26e: ifeq 29b
         // Corpseflower: targets: block_52, block_50, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_50:
         // Corpseflower: 271: aload 0
         // Corpseflower: 272: getstatic net/minecraft/client/settings/GameSettings.gson Lcom/google/gson/Gson;
         // Corpseflower: 275: aload 3
         // Corpseflower: 276: aload 3
         // Corpseflower: 277: bipush 58
         // Corpseflower: 279: invokevirtual java/lang/String.indexOf (I)I
         // Corpseflower: 27c: bipush 1
         // Corpseflower: 27d: iadd
         // Corpseflower: 27e: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
         // Corpseflower: 281: getstatic net/minecraft/client/settings/GameSettings.typeListString Ljava/lang/reflect/ParameterizedType;
         // Corpseflower: 284: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;
         // Corpseflower: 287: checkcast java/util/List
         // Corpseflower: 28a: putfield net/minecraft/client/settings/GameSettings.resourcePacks Ljava/util/List;
         // Corpseflower: 28d: aload 0
         // Corpseflower: 28e: getfield net/minecraft/client/settings/GameSettings.resourcePacks Ljava/util/List;
         // Corpseflower: 291: ifnonnull 29b
         // Corpseflower: targets: block_52, block_51, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_51:
         // Corpseflower: 294: aload 0
         // Corpseflower: 295: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 298: putfield net/minecraft/client/settings/GameSettings.resourcePacks Ljava/util/List;
         // Corpseflower: targets: block_52, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_52:
         // Corpseflower: 29b: aload 4
         // Corpseflower: 29d: bipush 0
         // Corpseflower: 29e: aaload
         // Corpseflower: 29f: ldc_w "incompatibleResourcePacks"
         // Corpseflower: 2a2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 2a5: ifeq 2d2
         // Corpseflower: targets: block_55, block_53, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_53:
         // Corpseflower: 2a8: aload 0
         // Corpseflower: 2a9: getstatic net/minecraft/client/settings/GameSettings.gson Lcom/google/gson/Gson;
         // Corpseflower: 2ac: aload 3
         // Corpseflower: 2ad: aload 3
         // Corpseflower: 2ae: bipush 58
         // Corpseflower: 2b0: invokevirtual java/lang/String.indexOf (I)I
         // Corpseflower: 2b3: bipush 1
         // Corpseflower: 2b4: iadd
         // Corpseflower: 2b5: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
         // Corpseflower: 2b8: getstatic net/minecraft/client/settings/GameSettings.typeListString Ljava/lang/reflect/ParameterizedType;
         // Corpseflower: 2bb: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;
         // Corpseflower: 2be: checkcast java/util/List
         // Corpseflower: 2c1: putfield net/minecraft/client/settings/GameSettings.incompatibleResourcePacks Ljava/util/List;
         // Corpseflower: 2c4: aload 0
         // Corpseflower: 2c5: getfield net/minecraft/client/settings/GameSettings.incompatibleResourcePacks Ljava/util/List;
         // Corpseflower: 2c8: ifnonnull 2d2
         // Corpseflower: targets: block_55, block_54, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_54:
         // Corpseflower: 2cb: aload 0
         // Corpseflower: 2cc: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 2cf: putfield net/minecraft/client/settings/GameSettings.incompatibleResourcePacks Ljava/util/List;
         // Corpseflower: targets: block_55, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_55:
         // Corpseflower: 2d2: aload 4
         // Corpseflower: 2d4: bipush 0
         // Corpseflower: 2d5: aaload
         // Corpseflower: 2d6: ldc_w "lastServer"
         // Corpseflower: 2d9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 2dc: ifeq 2f6
         // Corpseflower: targets: block_58, block_56, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_56:
         // Corpseflower: 2df: aload 4
         // Corpseflower: 2e1: arraylength
         // Corpseflower: 2e2: bipush 2
         // Corpseflower: 2e3: if_icmplt 2f6
         // Corpseflower: targets: block_58, block_57, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_57:
         // Corpseflower: 2e6: aload 0
         // Corpseflower: 2e7: aload 3
         // Corpseflower: 2e8: aload 3
         // Corpseflower: 2e9: bipush 58
         // Corpseflower: 2eb: invokevirtual java/lang/String.indexOf (I)I
         // Corpseflower: 2ee: bipush 1
         // Corpseflower: 2ef: iadd
         // Corpseflower: 2f0: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
         // Corpseflower: 2f3: putfield net/minecraft/client/settings/GameSettings.lastServer Ljava/lang/String;
         // Corpseflower: targets: block_58, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_58:
         // Corpseflower: 2f6: aload 4
         // Corpseflower: 2f8: bipush 0
         // Corpseflower: 2f9: aaload
         // Corpseflower: 2fa: ldc_w "lang"
         // Corpseflower: 2fd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 300: ifeq 312
         // Corpseflower: targets: block_61, block_59, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_59:
         // Corpseflower: 303: aload 4
         // Corpseflower: 305: arraylength
         // Corpseflower: 306: bipush 2
         // Corpseflower: 307: if_icmplt 312
         // Corpseflower: targets: block_61, block_60, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_60:
         // Corpseflower: 30a: aload 0
         // Corpseflower: 30b: aload 4
         // Corpseflower: 30d: bipush 1
         // Corpseflower: 30e: aaload
         // Corpseflower: 30f: putfield net/minecraft/client/settings/GameSettings.language Ljava/lang/String;
         // Corpseflower: targets: block_61, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_61:
         // Corpseflower: 312: aload 4
         // Corpseflower: 314: bipush 0
         // Corpseflower: 315: aaload
         // Corpseflower: 316: ldc_w "chatVisibility"
         // Corpseflower: 319: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 31c: ifeq 32d
         // Corpseflower: targets: block_63, block_62, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_62:
         // Corpseflower: 31f: aload 0
         // Corpseflower: 320: aload 4
         // Corpseflower: 322: bipush 1
         // Corpseflower: 323: aaload
         // Corpseflower: 324: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 327: invokestatic net/minecraft/entity/player/EntityPlayer$EnumChatVisibility.getEnumChatVisibility (I)Lnet/minecraft/entity/player/EntityPlayer$EnumChatVisibility;
         // Corpseflower: 32a: putfield net/minecraft/client/settings/GameSettings.chatVisibility Lnet/minecraft/entity/player/EntityPlayer$EnumChatVisibility;
         // Corpseflower: targets: block_63, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_63:
         // Corpseflower: 32d: aload 4
         // Corpseflower: 32f: bipush 0
         // Corpseflower: 330: aaload
         // Corpseflower: 331: ldc_w "chatColors"
         // Corpseflower: 334: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 337: ifeq 348
         // Corpseflower: targets: block_65, block_64, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_64:
         // Corpseflower: 33a: aload 0
         // Corpseflower: 33b: aload 4
         // Corpseflower: 33d: bipush 1
         // Corpseflower: 33e: aaload
         // Corpseflower: 33f: ldc_w "true"
         // Corpseflower: 342: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 345: putfield net/minecraft/client/settings/GameSettings.chatColours Z
         // Corpseflower: targets: block_65, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_65:
         // Corpseflower: 348: aload 4
         // Corpseflower: 34a: bipush 0
         // Corpseflower: 34b: aaload
         // Corpseflower: 34c: ldc_w "chatLinks"
         // Corpseflower: 34f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 352: ifeq 363
         // Corpseflower: targets: block_67, block_66, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_66:
         // Corpseflower: 355: aload 0
         // Corpseflower: 356: aload 4
         // Corpseflower: 358: bipush 1
         // Corpseflower: 359: aaload
         // Corpseflower: 35a: ldc_w "true"
         // Corpseflower: 35d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 360: putfield net/minecraft/client/settings/GameSettings.chatLinks Z
         // Corpseflower: targets: block_67, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_67:
         // Corpseflower: 363: aload 4
         // Corpseflower: 365: bipush 0
         // Corpseflower: 366: aaload
         // Corpseflower: 367: ldc_w "chatLinksPrompt"
         // Corpseflower: 36a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 36d: ifeq 37e
         // Corpseflower: targets: block_69, block_68, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_68:
         // Corpseflower: 370: aload 0
         // Corpseflower: 371: aload 4
         // Corpseflower: 373: bipush 1
         // Corpseflower: 374: aaload
         // Corpseflower: 375: ldc_w "true"
         // Corpseflower: 378: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 37b: putfield net/minecraft/client/settings/GameSettings.chatLinksPrompt Z
         // Corpseflower: targets: block_69, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_69:
         // Corpseflower: 37e: aload 4
         // Corpseflower: 380: bipush 0
         // Corpseflower: 381: aaload
         // Corpseflower: 382: ldc_w "chatOpacity"
         // Corpseflower: 385: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 388: ifeq 397
         // Corpseflower: targets: block_71, block_70, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_70:
         // Corpseflower: 38b: aload 0
         // Corpseflower: 38c: aload 0
         // Corpseflower: 38d: aload 4
         // Corpseflower: 38f: bipush 1
         // Corpseflower: 390: aaload
         // Corpseflower: 391: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 394: putfield net/minecraft/client/settings/GameSettings.chatOpacity F
         // Corpseflower: targets: block_71, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_71:
         // Corpseflower: 397: aload 4
         // Corpseflower: 399: bipush 0
         // Corpseflower: 39a: aaload
         // Corpseflower: 39b: ldc_w "snooperEnabled"
         // Corpseflower: 39e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3a1: ifeq 3b2
         // Corpseflower: targets: block_73, block_72, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_72:
         // Corpseflower: 3a4: aload 0
         // Corpseflower: 3a5: aload 4
         // Corpseflower: 3a7: bipush 1
         // Corpseflower: 3a8: aaload
         // Corpseflower: 3a9: ldc_w "true"
         // Corpseflower: 3ac: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3af: putfield net/minecraft/client/settings/GameSettings.snooperEnabled Z
         // Corpseflower: targets: block_73, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_73:
         // Corpseflower: 3b2: aload 4
         // Corpseflower: 3b4: bipush 0
         // Corpseflower: 3b5: aaload
         // Corpseflower: 3b6: ldc_w "fullscreen"
         // Corpseflower: 3b9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3bc: ifeq 3cd
         // Corpseflower: targets: block_75, block_74, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_74:
         // Corpseflower: 3bf: aload 0
         // Corpseflower: 3c0: aload 4
         // Corpseflower: 3c2: bipush 1
         // Corpseflower: 3c3: aaload
         // Corpseflower: 3c4: ldc_w "true"
         // Corpseflower: 3c7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3ca: putfield net/minecraft/client/settings/GameSettings.fullScreen Z
         // Corpseflower: targets: block_75, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_75:
         // Corpseflower: 3cd: aload 4
         // Corpseflower: 3cf: bipush 0
         // Corpseflower: 3d0: aaload
         // Corpseflower: 3d1: ldc_w "enableVsync"
         // Corpseflower: 3d4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3d7: ifeq 3fe
         // Corpseflower: targets: block_79, block_76, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_76:
         // Corpseflower: 3da: aload 0
         // Corpseflower: 3db: aload 4
         // Corpseflower: 3dd: bipush 1
         // Corpseflower: 3de: aaload
         // Corpseflower: 3df: ldc_w "true"
         // Corpseflower: 3e2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3e5: putfield net/minecraft/client/settings/GameSettings.enableVsync Z
         // Corpseflower: 3e8: aload 0
         // Corpseflower: 3e9: getfield net/minecraft/client/settings/GameSettings.enableVsync Z
         // Corpseflower: 3ec: ifeq 3fa
         // Corpseflower: targets: block_78, block_77, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_77:
         // Corpseflower: 3ef: aload 0
         // Corpseflower: 3f0: getstatic net/minecraft/client/settings/GameSettings$Options.FRAMERATE_LIMIT Lnet/minecraft/client/settings/GameSettings$Options;
         // Corpseflower: 3f3: invokevirtual net/minecraft/client/settings/GameSettings$Options.getValueMax ()F
         // Corpseflower: 3f6: f2i
         // Corpseflower: 3f7: putfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: targets: block_78, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_78:
         // Corpseflower: 3fa: aload 0
         // Corpseflower: 3fb: invokevirtual net/minecraft/client/settings/GameSettings.updateVSync ()V
         // Corpseflower: targets: block_79, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_79:
         // Corpseflower: 3fe: aload 4
         // Corpseflower: 400: bipush 0
         // Corpseflower: 401: aaload
         // Corpseflower: 402: ldc_w "useVbo"
         // Corpseflower: 405: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 408: ifeq 419
         // Corpseflower: targets: block_81, block_80, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_80:
         // Corpseflower: 40b: aload 0
         // Corpseflower: 40c: aload 4
         // Corpseflower: 40e: bipush 1
         // Corpseflower: 40f: aaload
         // Corpseflower: 410: ldc_w "true"
         // Corpseflower: 413: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 416: putfield net/minecraft/client/settings/GameSettings.useVbo Z
         // Corpseflower: targets: block_81, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_81:
         // Corpseflower: 419: aload 4
         // Corpseflower: 41b: bipush 0
         // Corpseflower: 41c: aaload
         // Corpseflower: 41d: ldc_w "hideServerAddress"
         // Corpseflower: 420: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 423: ifeq 434
         // Corpseflower: targets: block_83, block_82, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_82:
         // Corpseflower: 426: aload 0
         // Corpseflower: 427: aload 4
         // Corpseflower: 429: bipush 1
         // Corpseflower: 42a: aaload
         // Corpseflower: 42b: ldc_w "true"
         // Corpseflower: 42e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 431: putfield net/minecraft/client/settings/GameSettings.hideServerAddress Z
         // Corpseflower: targets: block_83, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_83:
         // Corpseflower: 434: aload 4
         // Corpseflower: 436: bipush 0
         // Corpseflower: 437: aaload
         // Corpseflower: 438: ldc_w "advancedItemTooltips"
         // Corpseflower: 43b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 43e: ifeq 44f
         // Corpseflower: targets: block_85, block_84, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_84:
         // Corpseflower: 441: aload 0
         // Corpseflower: 442: aload 4
         // Corpseflower: 444: bipush 1
         // Corpseflower: 445: aaload
         // Corpseflower: 446: ldc_w "true"
         // Corpseflower: 449: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 44c: putfield net/minecraft/client/settings/GameSettings.advancedItemTooltips Z
         // Corpseflower: targets: block_85, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_85:
         // Corpseflower: 44f: aload 4
         // Corpseflower: 451: bipush 0
         // Corpseflower: 452: aaload
         // Corpseflower: 453: ldc_w "pauseOnLostFocus"
         // Corpseflower: 456: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 459: ifeq 46a
         // Corpseflower: targets: block_87, block_86, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_86:
         // Corpseflower: 45c: aload 0
         // Corpseflower: 45d: aload 4
         // Corpseflower: 45f: bipush 1
         // Corpseflower: 460: aaload
         // Corpseflower: 461: ldc_w "true"
         // Corpseflower: 464: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 467: putfield net/minecraft/client/settings/GameSettings.pauseOnLostFocus Z
         // Corpseflower: targets: block_87, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_87:
         // Corpseflower: 46a: aload 4
         // Corpseflower: 46c: bipush 0
         // Corpseflower: 46d: aaload
         // Corpseflower: 46e: ldc_w "touchscreen"
         // Corpseflower: 471: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 474: ifeq 485
         // Corpseflower: targets: block_89, block_88, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_88:
         // Corpseflower: 477: aload 0
         // Corpseflower: 478: aload 4
         // Corpseflower: 47a: bipush 1
         // Corpseflower: 47b: aaload
         // Corpseflower: 47c: ldc_w "true"
         // Corpseflower: 47f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 482: putfield net/minecraft/client/settings/GameSettings.touchscreen Z
         // Corpseflower: targets: block_89, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_89:
         // Corpseflower: 485: aload 4
         // Corpseflower: 487: bipush 0
         // Corpseflower: 488: aaload
         // Corpseflower: 489: ldc_w "overrideHeight"
         // Corpseflower: 48c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 48f: ifeq 49d
         // Corpseflower: targets: block_91, block_90, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_90:
         // Corpseflower: 492: aload 0
         // Corpseflower: 493: aload 4
         // Corpseflower: 495: bipush 1
         // Corpseflower: 496: aaload
         // Corpseflower: 497: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 49a: putfield net/minecraft/client/settings/GameSettings.overrideHeight I
         // Corpseflower: targets: block_91, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_91:
         // Corpseflower: 49d: aload 4
         // Corpseflower: 49f: bipush 0
         // Corpseflower: 4a0: aaload
         // Corpseflower: 4a1: ldc_w "overrideWidth"
         // Corpseflower: 4a4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4a7: ifeq 4b5
         // Corpseflower: targets: block_93, block_92, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_92:
         // Corpseflower: 4aa: aload 0
         // Corpseflower: 4ab: aload 4
         // Corpseflower: 4ad: bipush 1
         // Corpseflower: 4ae: aaload
         // Corpseflower: 4af: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 4b2: putfield net/minecraft/client/settings/GameSettings.overrideWidth I
         // Corpseflower: targets: block_93, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_93:
         // Corpseflower: 4b5: aload 4
         // Corpseflower: 4b7: bipush 0
         // Corpseflower: 4b8: aaload
         // Corpseflower: 4b9: ldc_w "heldItemTooltips"
         // Corpseflower: 4bc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4bf: ifeq 4d0
         // Corpseflower: targets: block_95, block_94, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_94:
         // Corpseflower: 4c2: aload 0
         // Corpseflower: 4c3: aload 4
         // Corpseflower: 4c5: bipush 1
         // Corpseflower: 4c6: aaload
         // Corpseflower: 4c7: ldc_w "true"
         // Corpseflower: 4ca: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4cd: putfield net/minecraft/client/settings/GameSettings.heldItemTooltips Z
         // Corpseflower: targets: block_95, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_95:
         // Corpseflower: 4d0: aload 4
         // Corpseflower: 4d2: bipush 0
         // Corpseflower: 4d3: aaload
         // Corpseflower: 4d4: ldc_w "chatHeightFocused"
         // Corpseflower: 4d7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4da: ifeq 4e9
         // Corpseflower: targets: block_97, block_96, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_96:
         // Corpseflower: 4dd: aload 0
         // Corpseflower: 4de: aload 0
         // Corpseflower: 4df: aload 4
         // Corpseflower: 4e1: bipush 1
         // Corpseflower: 4e2: aaload
         // Corpseflower: 4e3: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 4e6: putfield net/minecraft/client/settings/GameSettings.chatHeightFocused F
         // Corpseflower: targets: block_97, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_97:
         // Corpseflower: 4e9: aload 4
         // Corpseflower: 4eb: bipush 0
         // Corpseflower: 4ec: aaload
         // Corpseflower: 4ed: ldc_w "chatHeightUnfocused"
         // Corpseflower: 4f0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4f3: ifeq 502
         // Corpseflower: targets: block_99, block_98, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_98:
         // Corpseflower: 4f6: aload 0
         // Corpseflower: 4f7: aload 0
         // Corpseflower: 4f8: aload 4
         // Corpseflower: 4fa: bipush 1
         // Corpseflower: 4fb: aaload
         // Corpseflower: 4fc: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 4ff: putfield net/minecraft/client/settings/GameSettings.chatHeightUnfocused F
         // Corpseflower: targets: block_99, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_99:
         // Corpseflower: 502: aload 4
         // Corpseflower: 504: bipush 0
         // Corpseflower: 505: aaload
         // Corpseflower: 506: ldc_w "chatScale"
         // Corpseflower: 509: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 50c: ifeq 51b
         // Corpseflower: targets: block_101, block_100, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_100:
         // Corpseflower: 50f: aload 0
         // Corpseflower: 510: aload 0
         // Corpseflower: 511: aload 4
         // Corpseflower: 513: bipush 1
         // Corpseflower: 514: aaload
         // Corpseflower: 515: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 518: putfield net/minecraft/client/settings/GameSettings.chatScale F
         // Corpseflower: targets: block_101, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_101:
         // Corpseflower: 51b: aload 4
         // Corpseflower: 51d: bipush 0
         // Corpseflower: 51e: aaload
         // Corpseflower: 51f: ldc_w "chatWidth"
         // Corpseflower: 522: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 525: ifeq 534
         // Corpseflower: targets: block_103, block_102, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_102:
         // Corpseflower: 528: aload 0
         // Corpseflower: 529: aload 0
         // Corpseflower: 52a: aload 4
         // Corpseflower: 52c: bipush 1
         // Corpseflower: 52d: aaload
         // Corpseflower: 52e: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 531: putfield net/minecraft/client/settings/GameSettings.chatWidth F
         // Corpseflower: targets: block_103, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_103:
         // Corpseflower: 534: aload 4
         // Corpseflower: 536: bipush 0
         // Corpseflower: 537: aaload
         // Corpseflower: 538: ldc_w "showInventoryAchievementHint"
         // Corpseflower: 53b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 53e: ifeq 54f
         // Corpseflower: targets: block_105, block_104, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_104:
         // Corpseflower: 541: aload 0
         // Corpseflower: 542: aload 4
         // Corpseflower: 544: bipush 1
         // Corpseflower: 545: aaload
         // Corpseflower: 546: ldc_w "true"
         // Corpseflower: 549: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 54c: putfield net/minecraft/client/settings/GameSettings.showInventoryAchievementHint Z
         // Corpseflower: targets: block_105, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_105:
         // Corpseflower: 54f: aload 4
         // Corpseflower: 551: bipush 0
         // Corpseflower: 552: aaload
         // Corpseflower: 553: ldc_w "mipmapLevels"
         // Corpseflower: 556: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 559: ifeq 567
         // Corpseflower: targets: block_107, block_106, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_106:
         // Corpseflower: 55c: aload 0
         // Corpseflower: 55d: aload 4
         // Corpseflower: 55f: bipush 1
         // Corpseflower: 560: aaload
         // Corpseflower: 561: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 564: putfield net/minecraft/client/settings/GameSettings.mipmapLevels I
         // Corpseflower: targets: block_107, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_107:
         // Corpseflower: 567: aload 4
         // Corpseflower: 569: bipush 0
         // Corpseflower: 56a: aaload
         // Corpseflower: 56b: ldc_w "streamBytesPerPixel"
         // Corpseflower: 56e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 571: ifeq 580
         // Corpseflower: targets: block_109, block_108, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_108:
         // Corpseflower: 574: aload 0
         // Corpseflower: 575: aload 0
         // Corpseflower: 576: aload 4
         // Corpseflower: 578: bipush 1
         // Corpseflower: 579: aaload
         // Corpseflower: 57a: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 57d: putfield net/minecraft/client/settings/GameSettings.streamBytesPerPixel F
         // Corpseflower: targets: block_109, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_109:
         // Corpseflower: 580: aload 4
         // Corpseflower: 582: bipush 0
         // Corpseflower: 583: aaload
         // Corpseflower: 584: ldc_w "streamMicVolume"
         // Corpseflower: 587: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 58a: ifeq 599
         // Corpseflower: targets: block_111, block_110, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_110:
         // Corpseflower: 58d: aload 0
         // Corpseflower: 58e: aload 0
         // Corpseflower: 58f: aload 4
         // Corpseflower: 591: bipush 1
         // Corpseflower: 592: aaload
         // Corpseflower: 593: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 596: putfield net/minecraft/client/settings/GameSettings.streamMicVolume F
         // Corpseflower: targets: block_111, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_111:
         // Corpseflower: 599: aload 4
         // Corpseflower: 59b: bipush 0
         // Corpseflower: 59c: aaload
         // Corpseflower: 59d: ldc_w "streamSystemVolume"
         // Corpseflower: 5a0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5a3: ifeq 5b2
         // Corpseflower: targets: block_113, block_112, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_112:
         // Corpseflower: 5a6: aload 0
         // Corpseflower: 5a7: aload 0
         // Corpseflower: 5a8: aload 4
         // Corpseflower: 5aa: bipush 1
         // Corpseflower: 5ab: aaload
         // Corpseflower: 5ac: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 5af: putfield net/minecraft/client/settings/GameSettings.streamGameVolume F
         // Corpseflower: targets: block_113, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_113:
         // Corpseflower: 5b2: aload 4
         // Corpseflower: 5b4: bipush 0
         // Corpseflower: 5b5: aaload
         // Corpseflower: 5b6: ldc_w "streamKbps"
         // Corpseflower: 5b9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5bc: ifeq 5cb
         // Corpseflower: targets: block_115, block_114, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_114:
         // Corpseflower: 5bf: aload 0
         // Corpseflower: 5c0: aload 0
         // Corpseflower: 5c1: aload 4
         // Corpseflower: 5c3: bipush 1
         // Corpseflower: 5c4: aaload
         // Corpseflower: 5c5: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 5c8: putfield net/minecraft/client/settings/GameSettings.streamKbps F
         // Corpseflower: targets: block_115, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_115:
         // Corpseflower: 5cb: aload 4
         // Corpseflower: 5cd: bipush 0
         // Corpseflower: 5ce: aaload
         // Corpseflower: 5cf: ldc_w "streamFps"
         // Corpseflower: 5d2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5d5: ifeq 5e4
         // Corpseflower: targets: block_117, block_116, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_116:
         // Corpseflower: 5d8: aload 0
         // Corpseflower: 5d9: aload 0
         // Corpseflower: 5da: aload 4
         // Corpseflower: 5dc: bipush 1
         // Corpseflower: 5dd: aaload
         // Corpseflower: 5de: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 5e1: putfield net/minecraft/client/settings/GameSettings.streamFps F
         // Corpseflower: targets: block_117, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_117:
         // Corpseflower: 5e4: aload 4
         // Corpseflower: 5e6: bipush 0
         // Corpseflower: 5e7: aaload
         // Corpseflower: 5e8: ldc_w "streamCompression"
         // Corpseflower: 5eb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5ee: ifeq 5fc
         // Corpseflower: targets: block_119, block_118, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_118:
         // Corpseflower: 5f1: aload 0
         // Corpseflower: 5f2: aload 4
         // Corpseflower: 5f4: bipush 1
         // Corpseflower: 5f5: aaload
         // Corpseflower: 5f6: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 5f9: putfield net/minecraft/client/settings/GameSettings.streamCompression I
         // Corpseflower: targets: block_119, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_119:
         // Corpseflower: 5fc: aload 4
         // Corpseflower: 5fe: bipush 0
         // Corpseflower: 5ff: aaload
         // Corpseflower: 600: ldc_w "streamSendMetadata"
         // Corpseflower: 603: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 606: ifeq 617
         // Corpseflower: targets: block_121, block_120, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_120:
         // Corpseflower: 609: aload 0
         // Corpseflower: 60a: aload 4
         // Corpseflower: 60c: bipush 1
         // Corpseflower: 60d: aaload
         // Corpseflower: 60e: ldc_w "true"
         // Corpseflower: 611: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 614: putfield net/minecraft/client/settings/GameSettings.streamSendMetadata Z
         // Corpseflower: targets: block_121, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_121:
         // Corpseflower: 617: aload 4
         // Corpseflower: 619: bipush 0
         // Corpseflower: 61a: aaload
         // Corpseflower: 61b: ldc_w "streamPreferredServer"
         // Corpseflower: 61e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 621: ifeq 63b
         // Corpseflower: targets: block_124, block_122, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_122:
         // Corpseflower: 624: aload 4
         // Corpseflower: 626: arraylength
         // Corpseflower: 627: bipush 2
         // Corpseflower: 628: if_icmplt 63b
         // Corpseflower: targets: block_124, block_123, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_123:
         // Corpseflower: 62b: aload 0
         // Corpseflower: 62c: aload 3
         // Corpseflower: 62d: aload 3
         // Corpseflower: 62e: bipush 58
         // Corpseflower: 630: invokevirtual java/lang/String.indexOf (I)I
         // Corpseflower: 633: bipush 1
         // Corpseflower: 634: iadd
         // Corpseflower: 635: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
         // Corpseflower: 638: putfield net/minecraft/client/settings/GameSettings.streamPreferredServer Ljava/lang/String;
         // Corpseflower: targets: block_124, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_124:
         // Corpseflower: 63b: aload 4
         // Corpseflower: 63d: bipush 0
         // Corpseflower: 63e: aaload
         // Corpseflower: 63f: ldc_w "streamChatEnabled"
         // Corpseflower: 642: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 645: ifeq 653
         // Corpseflower: targets: block_126, block_125, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_125:
         // Corpseflower: 648: aload 0
         // Corpseflower: 649: aload 4
         // Corpseflower: 64b: bipush 1
         // Corpseflower: 64c: aaload
         // Corpseflower: 64d: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 650: putfield net/minecraft/client/settings/GameSettings.streamChatEnabled I
         // Corpseflower: targets: block_126, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_126:
         // Corpseflower: 653: aload 4
         // Corpseflower: 655: bipush 0
         // Corpseflower: 656: aaload
         // Corpseflower: 657: ldc_w "streamChatUserFilter"
         // Corpseflower: 65a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 65d: ifeq 66b
         // Corpseflower: targets: block_128, block_127, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_127:
         // Corpseflower: 660: aload 0
         // Corpseflower: 661: aload 4
         // Corpseflower: 663: bipush 1
         // Corpseflower: 664: aaload
         // Corpseflower: 665: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 668: putfield net/minecraft/client/settings/GameSettings.streamChatUserFilter I
         // Corpseflower: targets: block_128, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_128:
         // Corpseflower: 66b: aload 4
         // Corpseflower: 66d: bipush 0
         // Corpseflower: 66e: aaload
         // Corpseflower: 66f: ldc_w "streamMicToggleBehavior"
         // Corpseflower: 672: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 675: ifeq 683
         // Corpseflower: targets: block_130, block_129, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_129:
         // Corpseflower: 678: aload 0
         // Corpseflower: 679: aload 4
         // Corpseflower: 67b: bipush 1
         // Corpseflower: 67c: aaload
         // Corpseflower: 67d: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 680: putfield net/minecraft/client/settings/GameSettings.streamMicToggleBehavior I
         // Corpseflower: targets: block_130, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_130:
         // Corpseflower: 683: aload 4
         // Corpseflower: 685: bipush 0
         // Corpseflower: 686: aaload
         // Corpseflower: 687: ldc_w "forceUnicodeFont"
         // Corpseflower: 68a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 68d: ifeq 69e
         // Corpseflower: targets: block_132, block_131, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_131:
         // Corpseflower: 690: aload 0
         // Corpseflower: 691: aload 4
         // Corpseflower: 693: bipush 1
         // Corpseflower: 694: aaload
         // Corpseflower: 695: ldc_w "true"
         // Corpseflower: 698: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 69b: putfield net/minecraft/client/settings/GameSettings.forceUnicodeFont Z
         // Corpseflower: targets: block_132, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_132:
         // Corpseflower: 69e: aload 4
         // Corpseflower: 6a0: bipush 0
         // Corpseflower: 6a1: aaload
         // Corpseflower: 6a2: ldc_w "allowBlockAlternatives"
         // Corpseflower: 6a5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6a8: ifeq 6b9
         // Corpseflower: targets: block_134, block_133, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_133:
         // Corpseflower: 6ab: aload 0
         // Corpseflower: 6ac: aload 4
         // Corpseflower: 6ae: bipush 1
         // Corpseflower: 6af: aaload
         // Corpseflower: 6b0: ldc_w "true"
         // Corpseflower: 6b3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6b6: putfield net/minecraft/client/settings/GameSettings.allowBlockAlternatives Z
         // Corpseflower: targets: block_134, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_134:
         // Corpseflower: 6b9: aload 4
         // Corpseflower: 6bb: bipush 0
         // Corpseflower: 6bc: aaload
         // Corpseflower: 6bd: ldc_w "reducedDebugInfo"
         // Corpseflower: 6c0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6c3: ifeq 6d4
         // Corpseflower: targets: block_136, block_135, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_135:
         // Corpseflower: 6c6: aload 0
         // Corpseflower: 6c7: aload 4
         // Corpseflower: 6c9: bipush 1
         // Corpseflower: 6ca: aaload
         // Corpseflower: 6cb: ldc_w "true"
         // Corpseflower: 6ce: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6d1: putfield net/minecraft/client/settings/GameSettings.reducedDebugInfo Z
         // Corpseflower: targets: block_136, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_136:
         // Corpseflower: 6d4: aload 4
         // Corpseflower: 6d6: bipush 0
         // Corpseflower: 6d7: aaload
         // Corpseflower: 6d8: ldc_w "useNativeTransport"
         // Corpseflower: 6db: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6de: ifeq 6ef
         // Corpseflower: targets: block_138, block_137, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_137:
         // Corpseflower: 6e1: aload 0
         // Corpseflower: 6e2: aload 4
         // Corpseflower: 6e4: bipush 1
         // Corpseflower: 6e5: aaload
         // Corpseflower: 6e6: ldc_w "true"
         // Corpseflower: 6e9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6ec: putfield net/minecraft/client/settings/GameSettings.useNativeTransport Z
         // Corpseflower: targets: block_138, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_138:
         // Corpseflower: 6ef: aload 4
         // Corpseflower: 6f1: bipush 0
         // Corpseflower: 6f2: aaload
         // Corpseflower: 6f3: ldc_w "entityShadows"
         // Corpseflower: 6f6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6f9: ifeq 70a
         // Corpseflower: targets: block_140, block_139, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_139:
         // Corpseflower: 6fc: aload 0
         // Corpseflower: 6fd: aload 4
         // Corpseflower: 6ff: bipush 1
         // Corpseflower: 700: aaload
         // Corpseflower: 701: ldc_w "true"
         // Corpseflower: 704: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 707: putfield net/minecraft/client/settings/GameSettings.entityShadows Z
         // Corpseflower: targets: block_140, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_140:
         // Corpseflower: 70a: aload 0
         // Corpseflower: 70b: getfield net/minecraft/client/settings/GameSettings.keyBindings [Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: 70e: astore 5
         // Corpseflower: 710: aload 5
         // Corpseflower: 712: arraylength
         // Corpseflower: 713: istore 6
         // Corpseflower: 715: bipush 0
         // Corpseflower: 716: istore 7
         // Corpseflower: targets: block_141, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_141:
         // Corpseflower: 718: iload 7
         // Corpseflower: 71a: iload 6
         // Corpseflower: 71c: if_icmpge 75a
         // Corpseflower: targets: block_145, block_142
      // Corpseflower: block_142:
         // Corpseflower: 71f: aload 5
         // Corpseflower: 721: iload 7
         // Corpseflower: 723: aaload
         // Corpseflower: 724: astore 8
         // Corpseflower: 726: aload 4
         // Corpseflower: 728: bipush 0
         // Corpseflower: 729: aaload
         // Corpseflower: 72a: new java/lang/StringBuilder
         // Corpseflower: 72d: dup
         // Corpseflower: 72e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 731: ldc_w "key_"
         // Corpseflower: 734: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 737: aload 8
         // Corpseflower: 739: invokevirtual net/minecraft/client/settings/KeyBinding.getKeyDescription ()Ljava/lang/String;
         // Corpseflower: 73c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 73f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 742: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 745: ifeq 754
         // Corpseflower: targets: block_144, block_143, exception -> block_182, exception -> block_168, exception -> block_170
      // Corpseflower: block_143:
         // Corpseflower: 748: aload 8
         // Corpseflower: 74a: aload 4
         // Corpseflower: 74c: bipush 1
         // Corpseflower: 74d: aaload
         // Corpseflower: 74e: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: 751: invokevirtual net/minecraft/client/settings/KeyBinding.setKeyCode (I)V
         // Corpseflower: targets: block_144, exception -> block_182, exception -> block_168, exception -> block_170
      // Corpseflower: block_144:
         // Corpseflower: 754: iinc 7 1
         // Corpseflower: targets: block_141
      // Corpseflower: block_145:
         // Corpseflower: 75a: invokestatic net/minecraft/client/audio/SoundCategory.values ()[Lnet/minecraft/client/audio/SoundCategory;
         // Corpseflower: 75d: astore 5
         // Corpseflower: 75f: aload 5
         // Corpseflower: 761: arraylength
         // Corpseflower: 762: istore 6
         // Corpseflower: 764: bipush 0
         // Corpseflower: 765: istore 7
         // Corpseflower: targets: block_146, exception -> block_179, exception -> block_175, exception -> block_187
      // Corpseflower: block_146:
         // Corpseflower: 767: iload 7
         // Corpseflower: 769: iload 6
         // Corpseflower: 76b: if_icmpge 7b4
         // Corpseflower: targets: block_150, block_147
      // Corpseflower: block_147:
         // Corpseflower: 76e: aload 5
         // Corpseflower: 770: iload 7
         // Corpseflower: 772: aaload
         // Corpseflower: 773: astore 8
         // Corpseflower: 775: aload 4
         // Corpseflower: 777: bipush 0
         // Corpseflower: 778: aaload
         // Corpseflower: 779: new java/lang/StringBuilder
         // Corpseflower: 77c: dup
         // Corpseflower: 77d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 780: ldc_w "soundCategory_"
         // Corpseflower: 783: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 786: aload 8
         // Corpseflower: 788: invokevirtual net/minecraft/client/audio/SoundCategory.getCategoryName ()Ljava/lang/String;
         // Corpseflower: 78b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 78e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 791: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 794: ifeq 7ae
         // Corpseflower: targets: block_149, block_148, exception -> block_180, exception -> block_176, exception -> block_188
      // Corpseflower: block_148:
         // Corpseflower: 797: aload 0
         // Corpseflower: 798: getfield net/minecraft/client/settings/GameSettings.mapSoundLevels Ljava/util/Map;
         // Corpseflower: 79b: aload 8
         // Corpseflower: 79d: aload 0
         // Corpseflower: 79e: aload 4
         // Corpseflower: 7a0: bipush 1
         // Corpseflower: 7a1: aaload
         // Corpseflower: 7a2: invokespecial net/minecraft/client/settings/GameSettings.parseFloat (Ljava/lang/String;)F
         // Corpseflower: 7a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 7a8: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // Corpseflower: 7ad: pop
         // Corpseflower: targets: block_149, exception -> block_180, exception -> block_176, exception -> block_188
      // Corpseflower: block_149:
         // Corpseflower: 7ae: iinc 7 1
         // Corpseflower: targets: block_146
      // Corpseflower: block_150:
         // Corpseflower: 7b4: invokestatic net/minecraft/entity/player/EnumPlayerModelParts.values ()[Lnet/minecraft/entity/player/EnumPlayerModelParts;
         // Corpseflower: 7b7: astore 5
         // Corpseflower: 7b9: aload 5
         // Corpseflower: 7bb: arraylength
         // Corpseflower: 7bc: istore 6
         // Corpseflower: 7be: bipush 0
         // Corpseflower: 7bf: istore 7
         // Corpseflower: targets: block_151, exception -> block_181, exception -> block_177, exception -> block_189
      // Corpseflower: block_151:
         // Corpseflower: 7c1: iload 7
         // Corpseflower: 7c3: iload 6
         // Corpseflower: 7c5: if_icmpge 807
         // Corpseflower: targets: block_4, block_152
      // Corpseflower: block_152:
         // Corpseflower: 7c8: aload 5
         // Corpseflower: 7ca: iload 7
         // Corpseflower: 7cc: aaload
         // Corpseflower: 7cd: astore 8
         // Corpseflower: 7cf: aload 4
         // Corpseflower: 7d1: bipush 0
         // Corpseflower: 7d2: aaload
         // Corpseflower: 7d3: new java/lang/StringBuilder
         // Corpseflower: 7d6: dup
         // Corpseflower: 7d7: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 7da: ldc_w "modelPart_"
         // Corpseflower: 7dd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 7e0: aload 8
         // Corpseflower: 7e2: invokevirtual net/minecraft/entity/player/EnumPlayerModelParts.getPartName ()Ljava/lang/String;
         // Corpseflower: 7e5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 7e8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 7eb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 7ee: ifeq 801
         // Corpseflower: targets: block_154, block_153, exception -> block_178, exception -> block_172, exception -> block_184
      // Corpseflower: block_153:
         // Corpseflower: 7f1: aload 0
         // Corpseflower: 7f2: aload 8
         // Corpseflower: 7f4: aload 4
         // Corpseflower: 7f6: bipush 1
         // Corpseflower: 7f7: aaload
         // Corpseflower: 7f8: ldc_w "true"
         // Corpseflower: 7fb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 7fe: invokevirtual net/minecraft/client/settings/GameSettings.setModelPartEnabled (Lnet/minecraft/entity/player/EnumPlayerModelParts;Z)V
         // Corpseflower: targets: block_154, exception -> block_178, exception -> block_172, exception -> block_184
      // Corpseflower: block_154:
         // Corpseflower: 801: iinc 7 1
         // Corpseflower: targets: block_151
      // Corpseflower: block_157:
         // Corpseflower: 830: invokestatic net/minecraft/client/settings/KeyBinding.resetKeyBindingArrayAndHash ()V
         // Corpseflower: 833: aload 2
         // Corpseflower: 834: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: targets: block_200, exception -> block_173, exception -> block_185
      // Corpseflower: block_158:
         // Corpseflower: 837: aload 1
         // Corpseflower: 838: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_165
      // Corpseflower: block_159:
         // Corpseflower: 83e: aconst_null
         // Corpseflower: 83f: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 842: return
         // Corpseflower: targets: exit
      // Corpseflower: block_161:
         // Corpseflower: 852: aload 1
         // Corpseflower: 853: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_165
      // Corpseflower: block_165:
         // Corpseflower: 863: aload 0
         // Corpseflower: 864: invokevirtual net/minecraft/client/settings/GameSettings.loadOfOptions ()V
         // Corpseflower: 867: return
         // Corpseflower: targets: exit
      // Corpseflower: block_167:
         // Corpseflower: 80a: astore 4
         // Corpseflower: 80c: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 80f: new java/lang/StringBuilder
         // Corpseflower: 812: dup
         // Corpseflower: 813: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 816: ldc_w "Skipping bad option: "
         // Corpseflower: 819: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 81c: aload 3
         // Corpseflower: 81d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 820: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 823: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 828: aload 4
         // Corpseflower: 82a: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_185
      // Corpseflower: block_168:
         // Corpseflower: 845: astore 2
         // Corpseflower: 846: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 849: ldc_w "Failed to load options"
         // Corpseflower: 84c: aload 2
         // Corpseflower: 84d: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_183
      // Corpseflower: block_170:
         // Corpseflower: 859: astore 9
         // Corpseflower: 85b: aload 1
         // Corpseflower: 85c: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 85f: aload 9
         // Corpseflower: 861: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_172:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_173:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_174:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_175:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_176:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_177:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_202, exception -> block_170
      // Corpseflower: block_178:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_170
      // Corpseflower: block_179:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_170
      // Corpseflower: block_180:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_170
      // Corpseflower: block_181:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_170
      // Corpseflower: block_182:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_4, exception -> block_173, exception -> block_170
      // Corpseflower: block_183:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_184:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_185:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_186:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_187:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_188:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_189:
         // Corpseflower: 0: astore 9
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 9
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_190:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 12
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_191, block_39, block_42, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_191:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_192, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_192:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 12
         // Corpseflower: targets: block_190, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_193:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 12
         // Corpseflower: targets: block_190, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_194:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 13
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_195, block_45, block_49, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_195:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_196, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_196:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_194, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_197:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_194, exception -> block_167, exception -> block_173, exception -> block_185
      // Corpseflower: block_198:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 14
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_199, block_158, block_159, block_161
      // Corpseflower: block_199:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_200
      // Corpseflower: block_200:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 14
         // Corpseflower: targets: block_198
      // Corpseflower: block_201:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 14
         // Corpseflower: targets: block_198
      // Corpseflower: block_202:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 14
         // Corpseflower: targets: block_198
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private float parseFloat(String var1) {
      return var1.equals("true") ? 1.0F : (var1.equals("false") ? 0.0F : Float.parseFloat(var1));
   }

   public void saveOptions() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 000: new java/io/PrintWriter
         // Corpseflower: 003: dup
         // Corpseflower: 004: new java/io/FileWriter
         // Corpseflower: 007: dup
         // Corpseflower: 008: aload 0
         // Corpseflower: 009: getfield net/minecraft/client/settings/GameSettings.optionsFile Ljava/io/File;
         // Corpseflower: 00c: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
         // Corpseflower: 00f: invokespecial java/io/PrintWriter.<init> (Ljava/io/Writer;)V
         // Corpseflower: 012: astore 1
         // Corpseflower: 013: aload 1
         // Corpseflower: 014: new java/lang/StringBuilder
         // Corpseflower: 017: dup
         // Corpseflower: 018: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 01b: ldc_w "invertYMouse:"
         // Corpseflower: 01e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 021: aload 0
         // Corpseflower: 022: getfield net/minecraft/client/settings/GameSettings.invertMouse Z
         // Corpseflower: 025: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 028: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 02b: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 02e: aload 1
         // Corpseflower: 02f: new java/lang/StringBuilder
         // Corpseflower: 032: dup
         // Corpseflower: 033: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 036: ldc_w "mouseSensitivity:"
         // Corpseflower: 039: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 03c: aload 0
         // Corpseflower: 03d: getfield net/minecraft/client/settings/GameSettings.mouseSensitivity F
         // Corpseflower: 040: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 043: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 046: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 049: aload 1
         // Corpseflower: 04a: new java/lang/StringBuilder
         // Corpseflower: 04d: dup
         // Corpseflower: 04e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 051: ldc_w "fov:"
         // Corpseflower: 054: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 057: aload 0
         // Corpseflower: 058: getfield net/minecraft/client/settings/GameSettings.fovSetting F
         // Corpseflower: 05b: ldc_w 70.0
         // Corpseflower: 05e: fsub
         // Corpseflower: 05f: ldc_w 40.0
         // Corpseflower: 062: fdiv
         // Corpseflower: 063: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 066: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 069: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 06c: aload 1
         // Corpseflower: 06d: new java/lang/StringBuilder
         // Corpseflower: 070: dup
         // Corpseflower: 071: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 074: ldc_w "gamma:"
         // Corpseflower: 077: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 07a: aload 0
         // Corpseflower: 07b: getfield net/minecraft/client/settings/GameSettings.gammaSetting F
         // Corpseflower: 07e: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 081: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 084: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 087: aload 1
         // Corpseflower: 088: new java/lang/StringBuilder
         // Corpseflower: 08b: dup
         // Corpseflower: 08c: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 08f: ldc_w "saturation:"
         // Corpseflower: 092: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 095: aload 0
         // Corpseflower: 096: getfield net/minecraft/client/settings/GameSettings.saturation F
         // Corpseflower: 099: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 09c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 09f: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 0a2: aload 1
         // Corpseflower: 0a3: new java/lang/StringBuilder
         // Corpseflower: 0a6: dup
         // Corpseflower: 0a7: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0aa: ldc_w "renderDistance:"
         // Corpseflower: 0ad: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0b0: aload 0
         // Corpseflower: 0b1: getfield net/minecraft/client/settings/GameSettings.renderDistanceChunks I
         // Corpseflower: 0b4: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 0b7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0ba: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 0bd: aload 1
         // Corpseflower: 0be: new java/lang/StringBuilder
         // Corpseflower: 0c1: dup
         // Corpseflower: 0c2: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0c5: ldc_w "guiScale:"
         // Corpseflower: 0c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0cb: aload 0
         // Corpseflower: 0cc: getfield net/minecraft/client/settings/GameSettings.guiScale I
         // Corpseflower: 0cf: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 0d2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0d5: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 0d8: aload 1
         // Corpseflower: 0d9: new java/lang/StringBuilder
         // Corpseflower: 0dc: dup
         // Corpseflower: 0dd: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0e0: ldc_w "particles:"
         // Corpseflower: 0e3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0e6: aload 0
         // Corpseflower: 0e7: getfield net/minecraft/client/settings/GameSettings.particleSetting I
         // Corpseflower: 0ea: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 0ed: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0f0: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 0f3: aload 1
         // Corpseflower: 0f4: new java/lang/StringBuilder
         // Corpseflower: 0f7: dup
         // Corpseflower: 0f8: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0fb: ldc_w "bobView:"
         // Corpseflower: 0fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 101: aload 0
         // Corpseflower: 102: getfield net/minecraft/client/settings/GameSettings.viewBobbing Z
         // Corpseflower: 105: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 108: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 10b: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 10e: aload 1
         // Corpseflower: 10f: new java/lang/StringBuilder
         // Corpseflower: 112: dup
         // Corpseflower: 113: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 116: ldc_w "anaglyph3d:"
         // Corpseflower: 119: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 11c: aload 0
         // Corpseflower: 11d: getfield net/minecraft/client/settings/GameSettings.anaglyph Z
         // Corpseflower: 120: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 123: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 126: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 129: aload 1
         // Corpseflower: 12a: new java/lang/StringBuilder
         // Corpseflower: 12d: dup
         // Corpseflower: 12e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 131: ldc_w "maxFps:"
         // Corpseflower: 134: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 137: aload 0
         // Corpseflower: 138: getfield net/minecraft/client/settings/GameSettings.limitFramerate I
         // Corpseflower: 13b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 13e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 141: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 144: aload 1
         // Corpseflower: 145: new java/lang/StringBuilder
         // Corpseflower: 148: dup
         // Corpseflower: 149: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 14c: ldc_w "fboEnable:"
         // Corpseflower: 14f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 152: aload 0
         // Corpseflower: 153: getfield net/minecraft/client/settings/GameSettings.fboEnable Z
         // Corpseflower: 156: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 159: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 15c: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 15f: aload 1
         // Corpseflower: 160: new java/lang/StringBuilder
         // Corpseflower: 163: dup
         // Corpseflower: 164: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 167: ldc_w "difficulty:"
         // Corpseflower: 16a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 16d: aload 0
         // Corpseflower: 16e: getfield net/minecraft/client/settings/GameSettings.difficulty Lnet/minecraft/world/EnumDifficulty;
         // Corpseflower: 171: invokevirtual net/minecraft/world/EnumDifficulty.getDifficultyId ()I
         // Corpseflower: 174: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 177: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 17a: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 17d: aload 1
         // Corpseflower: 17e: new java/lang/StringBuilder
         // Corpseflower: 181: dup
         // Corpseflower: 182: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 185: ldc_w "fancyGraphics:"
         // Corpseflower: 188: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 18b: aload 0
         // Corpseflower: 18c: getfield net/minecraft/client/settings/GameSettings.fancyGraphics Z
         // Corpseflower: 18f: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 192: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 195: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 198: aload 1
         // Corpseflower: 199: new java/lang/StringBuilder
         // Corpseflower: 19c: dup
         // Corpseflower: 19d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 1a0: ldc_w "ao:"
         // Corpseflower: 1a3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1a6: aload 0
         // Corpseflower: 1a7: getfield net/minecraft/client/settings/GameSettings.ambientOcclusion I
         // Corpseflower: 1aa: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 1ad: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 1b0: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 1b3: aload 0
         // Corpseflower: 1b4: getfield net/minecraft/client/settings/GameSettings.clouds I
         // Corpseflower: 1b7: tableswitch 52 0 2 25 35 45
         // Corpseflower: targets: block_5, block_2, block_3, block_4, exception -> block_19
      // Corpseflower: block_2:
         // Corpseflower: 1d0: aload 1
         // Corpseflower: 1d1: ldc_w "renderClouds:false"
         // Corpseflower: 1d4: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: targets: block_5, exception -> block_19
      // Corpseflower: block_3:
         // Corpseflower: 1da: aload 1
         // Corpseflower: 1db: ldc_w "renderClouds:fast"
         // Corpseflower: 1de: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: targets: block_5, exception -> block_19
      // Corpseflower: block_4:
         // Corpseflower: 1e4: aload 1
         // Corpseflower: 1e5: ldc_w "renderClouds:true"
         // Corpseflower: 1e8: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: targets: block_5, exception -> block_19
      // Corpseflower: block_5:
         // Corpseflower: 1eb: aload 1
         // Corpseflower: 1ec: new java/lang/StringBuilder
         // Corpseflower: 1ef: dup
         // Corpseflower: 1f0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 1f3: ldc_w "resourcePacks:"
         // Corpseflower: 1f6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1f9: getstatic net/minecraft/client/settings/GameSettings.gson Lcom/google/gson/Gson;
         // Corpseflower: 1fc: aload 0
         // Corpseflower: 1fd: getfield net/minecraft/client/settings/GameSettings.resourcePacks Ljava/util/List;
         // Corpseflower: 200: invokevirtual com/google/gson/Gson.toJson (Ljava/lang/Object;)Ljava/lang/String;
         // Corpseflower: 203: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 206: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 209: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 20c: aload 1
         // Corpseflower: 20d: new java/lang/StringBuilder
         // Corpseflower: 210: dup
         // Corpseflower: 211: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 214: ldc_w "incompatibleResourcePacks:"
         // Corpseflower: 217: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 21a: getstatic net/minecraft/client/settings/GameSettings.gson Lcom/google/gson/Gson;
         // Corpseflower: 21d: aload 0
         // Corpseflower: 21e: getfield net/minecraft/client/settings/GameSettings.incompatibleResourcePacks Ljava/util/List;
         // Corpseflower: 221: invokevirtual com/google/gson/Gson.toJson (Ljava/lang/Object;)Ljava/lang/String;
         // Corpseflower: 224: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 227: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 22a: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 22d: aload 1
         // Corpseflower: 22e: new java/lang/StringBuilder
         // Corpseflower: 231: dup
         // Corpseflower: 232: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 235: ldc_w "lastServer:"
         // Corpseflower: 238: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 23b: aload 0
         // Corpseflower: 23c: getfield net/minecraft/client/settings/GameSettings.lastServer Ljava/lang/String;
         // Corpseflower: 23f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 242: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 245: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 248: aload 1
         // Corpseflower: 249: new java/lang/StringBuilder
         // Corpseflower: 24c: dup
         // Corpseflower: 24d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 250: ldc_w "lang:"
         // Corpseflower: 253: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 256: aload 0
         // Corpseflower: 257: getfield net/minecraft/client/settings/GameSettings.language Ljava/lang/String;
         // Corpseflower: 25a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 25d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 260: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 263: aload 1
         // Corpseflower: 264: new java/lang/StringBuilder
         // Corpseflower: 267: dup
         // Corpseflower: 268: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 26b: ldc_w "chatVisibility:"
         // Corpseflower: 26e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 271: aload 0
         // Corpseflower: 272: getfield net/minecraft/client/settings/GameSettings.chatVisibility Lnet/minecraft/entity/player/EntityPlayer$EnumChatVisibility;
         // Corpseflower: 275: invokevirtual net/minecraft/entity/player/EntityPlayer$EnumChatVisibility.getChatVisibility ()I
         // Corpseflower: 278: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 27b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 27e: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 281: aload 1
         // Corpseflower: 282: new java/lang/StringBuilder
         // Corpseflower: 285: dup
         // Corpseflower: 286: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 289: ldc_w "chatColors:"
         // Corpseflower: 28c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 28f: aload 0
         // Corpseflower: 290: getfield net/minecraft/client/settings/GameSettings.chatColours Z
         // Corpseflower: 293: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 296: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 299: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 29c: aload 1
         // Corpseflower: 29d: new java/lang/StringBuilder
         // Corpseflower: 2a0: dup
         // Corpseflower: 2a1: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 2a4: ldc_w "chatLinks:"
         // Corpseflower: 2a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 2aa: aload 0
         // Corpseflower: 2ab: getfield net/minecraft/client/settings/GameSettings.chatLinks Z
         // Corpseflower: 2ae: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 2b1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 2b4: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 2b7: aload 1
         // Corpseflower: 2b8: new java/lang/StringBuilder
         // Corpseflower: 2bb: dup
         // Corpseflower: 2bc: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 2bf: ldc_w "chatLinksPrompt:"
         // Corpseflower: 2c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 2c5: aload 0
         // Corpseflower: 2c6: getfield net/minecraft/client/settings/GameSettings.chatLinksPrompt Z
         // Corpseflower: 2c9: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 2cc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 2cf: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 2d2: aload 1
         // Corpseflower: 2d3: new java/lang/StringBuilder
         // Corpseflower: 2d6: dup
         // Corpseflower: 2d7: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 2da: ldc_w "chatOpacity:"
         // Corpseflower: 2dd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 2e0: aload 0
         // Corpseflower: 2e1: getfield net/minecraft/client/settings/GameSettings.chatOpacity F
         // Corpseflower: 2e4: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 2e7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 2ea: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 2ed: aload 1
         // Corpseflower: 2ee: new java/lang/StringBuilder
         // Corpseflower: 2f1: dup
         // Corpseflower: 2f2: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 2f5: ldc_w "snooperEnabled:"
         // Corpseflower: 2f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 2fb: aload 0
         // Corpseflower: 2fc: getfield net/minecraft/client/settings/GameSettings.snooperEnabled Z
         // Corpseflower: 2ff: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 302: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 305: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 308: aload 1
         // Corpseflower: 309: new java/lang/StringBuilder
         // Corpseflower: 30c: dup
         // Corpseflower: 30d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 310: ldc_w "fullscreen:"
         // Corpseflower: 313: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 316: aload 0
         // Corpseflower: 317: getfield net/minecraft/client/settings/GameSettings.fullScreen Z
         // Corpseflower: 31a: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 31d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 320: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 323: aload 1
         // Corpseflower: 324: new java/lang/StringBuilder
         // Corpseflower: 327: dup
         // Corpseflower: 328: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 32b: ldc_w "enableVsync:"
         // Corpseflower: 32e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 331: aload 0
         // Corpseflower: 332: getfield net/minecraft/client/settings/GameSettings.enableVsync Z
         // Corpseflower: 335: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 338: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 33b: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 33e: aload 1
         // Corpseflower: 33f: new java/lang/StringBuilder
         // Corpseflower: 342: dup
         // Corpseflower: 343: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 346: ldc_w "useVbo:"
         // Corpseflower: 349: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 34c: aload 0
         // Corpseflower: 34d: getfield net/minecraft/client/settings/GameSettings.useVbo Z
         // Corpseflower: 350: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 353: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 356: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 359: aload 1
         // Corpseflower: 35a: new java/lang/StringBuilder
         // Corpseflower: 35d: dup
         // Corpseflower: 35e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 361: ldc_w "hideServerAddress:"
         // Corpseflower: 364: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 367: aload 0
         // Corpseflower: 368: getfield net/minecraft/client/settings/GameSettings.hideServerAddress Z
         // Corpseflower: 36b: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 36e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 371: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 374: aload 1
         // Corpseflower: 375: new java/lang/StringBuilder
         // Corpseflower: 378: dup
         // Corpseflower: 379: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 37c: ldc_w "advancedItemTooltips:"
         // Corpseflower: 37f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 382: aload 0
         // Corpseflower: 383: getfield net/minecraft/client/settings/GameSettings.advancedItemTooltips Z
         // Corpseflower: 386: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 389: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 38c: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 38f: aload 1
         // Corpseflower: 390: new java/lang/StringBuilder
         // Corpseflower: 393: dup
         // Corpseflower: 394: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 397: ldc_w "pauseOnLostFocus:"
         // Corpseflower: 39a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 39d: aload 0
         // Corpseflower: 39e: getfield net/minecraft/client/settings/GameSettings.pauseOnLostFocus Z
         // Corpseflower: 3a1: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 3a4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 3a7: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 3aa: aload 1
         // Corpseflower: 3ab: new java/lang/StringBuilder
         // Corpseflower: 3ae: dup
         // Corpseflower: 3af: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 3b2: ldc_w "touchscreen:"
         // Corpseflower: 3b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 3b8: aload 0
         // Corpseflower: 3b9: getfield net/minecraft/client/settings/GameSettings.touchscreen Z
         // Corpseflower: 3bc: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 3bf: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 3c2: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 3c5: aload 1
         // Corpseflower: 3c6: new java/lang/StringBuilder
         // Corpseflower: 3c9: dup
         // Corpseflower: 3ca: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 3cd: ldc_w "overrideWidth:"
         // Corpseflower: 3d0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 3d3: aload 0
         // Corpseflower: 3d4: getfield net/minecraft/client/settings/GameSettings.overrideWidth I
         // Corpseflower: 3d7: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 3da: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 3dd: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 3e0: aload 1
         // Corpseflower: 3e1: new java/lang/StringBuilder
         // Corpseflower: 3e4: dup
         // Corpseflower: 3e5: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 3e8: ldc_w "overrideHeight:"
         // Corpseflower: 3eb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 3ee: aload 0
         // Corpseflower: 3ef: getfield net/minecraft/client/settings/GameSettings.overrideHeight I
         // Corpseflower: 3f2: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 3f5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 3f8: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 3fb: aload 1
         // Corpseflower: 3fc: new java/lang/StringBuilder
         // Corpseflower: 3ff: dup
         // Corpseflower: 400: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 403: ldc_w "heldItemTooltips:"
         // Corpseflower: 406: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 409: aload 0
         // Corpseflower: 40a: getfield net/minecraft/client/settings/GameSettings.heldItemTooltips Z
         // Corpseflower: 40d: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 410: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 413: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 416: aload 1
         // Corpseflower: 417: new java/lang/StringBuilder
         // Corpseflower: 41a: dup
         // Corpseflower: 41b: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 41e: ldc_w "chatHeightFocused:"
         // Corpseflower: 421: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 424: aload 0
         // Corpseflower: 425: getfield net/minecraft/client/settings/GameSettings.chatHeightFocused F
         // Corpseflower: 428: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 42b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 42e: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 431: aload 1
         // Corpseflower: 432: new java/lang/StringBuilder
         // Corpseflower: 435: dup
         // Corpseflower: 436: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 439: ldc_w "chatHeightUnfocused:"
         // Corpseflower: 43c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 43f: aload 0
         // Corpseflower: 440: getfield net/minecraft/client/settings/GameSettings.chatHeightUnfocused F
         // Corpseflower: 443: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 446: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 449: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 44c: aload 1
         // Corpseflower: 44d: new java/lang/StringBuilder
         // Corpseflower: 450: dup
         // Corpseflower: 451: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 454: ldc_w "chatScale:"
         // Corpseflower: 457: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 45a: aload 0
         // Corpseflower: 45b: getfield net/minecraft/client/settings/GameSettings.chatScale F
         // Corpseflower: 45e: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 461: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 464: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 467: aload 1
         // Corpseflower: 468: new java/lang/StringBuilder
         // Corpseflower: 46b: dup
         // Corpseflower: 46c: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 46f: ldc_w "chatWidth:"
         // Corpseflower: 472: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 475: aload 0
         // Corpseflower: 476: getfield net/minecraft/client/settings/GameSettings.chatWidth F
         // Corpseflower: 479: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 47c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 47f: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 482: aload 1
         // Corpseflower: 483: new java/lang/StringBuilder
         // Corpseflower: 486: dup
         // Corpseflower: 487: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 48a: ldc_w "showInventoryAchievementHint:"
         // Corpseflower: 48d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 490: aload 0
         // Corpseflower: 491: getfield net/minecraft/client/settings/GameSettings.showInventoryAchievementHint Z
         // Corpseflower: 494: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 497: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 49a: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 49d: aload 1
         // Corpseflower: 49e: new java/lang/StringBuilder
         // Corpseflower: 4a1: dup
         // Corpseflower: 4a2: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 4a5: ldc_w "mipmapLevels:"
         // Corpseflower: 4a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4ab: aload 0
         // Corpseflower: 4ac: getfield net/minecraft/client/settings/GameSettings.mipmapLevels I
         // Corpseflower: 4af: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 4b2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 4b5: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 4b8: aload 1
         // Corpseflower: 4b9: new java/lang/StringBuilder
         // Corpseflower: 4bc: dup
         // Corpseflower: 4bd: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 4c0: ldc_w "streamBytesPerPixel:"
         // Corpseflower: 4c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4c6: aload 0
         // Corpseflower: 4c7: getfield net/minecraft/client/settings/GameSettings.streamBytesPerPixel F
         // Corpseflower: 4ca: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 4cd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 4d0: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 4d3: aload 1
         // Corpseflower: 4d4: new java/lang/StringBuilder
         // Corpseflower: 4d7: dup
         // Corpseflower: 4d8: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 4db: ldc_w "streamMicVolume:"
         // Corpseflower: 4de: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4e1: aload 0
         // Corpseflower: 4e2: getfield net/minecraft/client/settings/GameSettings.streamMicVolume F
         // Corpseflower: 4e5: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 4e8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 4eb: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 4ee: aload 1
         // Corpseflower: 4ef: new java/lang/StringBuilder
         // Corpseflower: 4f2: dup
         // Corpseflower: 4f3: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 4f6: ldc_w "streamSystemVolume:"
         // Corpseflower: 4f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4fc: aload 0
         // Corpseflower: 4fd: getfield net/minecraft/client/settings/GameSettings.streamGameVolume F
         // Corpseflower: 500: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 503: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 506: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 509: aload 1
         // Corpseflower: 50a: new java/lang/StringBuilder
         // Corpseflower: 50d: dup
         // Corpseflower: 50e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 511: ldc_w "streamKbps:"
         // Corpseflower: 514: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 517: aload 0
         // Corpseflower: 518: getfield net/minecraft/client/settings/GameSettings.streamKbps F
         // Corpseflower: 51b: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 51e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 521: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 524: aload 1
         // Corpseflower: 525: new java/lang/StringBuilder
         // Corpseflower: 528: dup
         // Corpseflower: 529: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 52c: ldc_w "streamFps:"
         // Corpseflower: 52f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 532: aload 0
         // Corpseflower: 533: getfield net/minecraft/client/settings/GameSettings.streamFps F
         // Corpseflower: 536: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 539: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 53c: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 53f: aload 1
         // Corpseflower: 540: new java/lang/StringBuilder
         // Corpseflower: 543: dup
         // Corpseflower: 544: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 547: ldc_w "streamCompression:"
         // Corpseflower: 54a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 54d: aload 0
         // Corpseflower: 54e: getfield net/minecraft/client/settings/GameSettings.streamCompression I
         // Corpseflower: 551: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 554: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 557: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 55a: aload 1
         // Corpseflower: 55b: new java/lang/StringBuilder
         // Corpseflower: 55e: dup
         // Corpseflower: 55f: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 562: ldc_w "streamSendMetadata:"
         // Corpseflower: 565: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 568: aload 0
         // Corpseflower: 569: getfield net/minecraft/client/settings/GameSettings.streamSendMetadata Z
         // Corpseflower: 56c: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 56f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 572: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 575: aload 1
         // Corpseflower: 576: new java/lang/StringBuilder
         // Corpseflower: 579: dup
         // Corpseflower: 57a: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 57d: ldc_w "streamPreferredServer:"
         // Corpseflower: 580: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 583: aload 0
         // Corpseflower: 584: getfield net/minecraft/client/settings/GameSettings.streamPreferredServer Ljava/lang/String;
         // Corpseflower: 587: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 58a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 58d: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 590: aload 1
         // Corpseflower: 591: new java/lang/StringBuilder
         // Corpseflower: 594: dup
         // Corpseflower: 595: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 598: ldc_w "streamChatEnabled:"
         // Corpseflower: 59b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 59e: aload 0
         // Corpseflower: 59f: getfield net/minecraft/client/settings/GameSettings.streamChatEnabled I
         // Corpseflower: 5a2: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 5a5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 5a8: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 5ab: aload 1
         // Corpseflower: 5ac: new java/lang/StringBuilder
         // Corpseflower: 5af: dup
         // Corpseflower: 5b0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 5b3: ldc_w "streamChatUserFilter:"
         // Corpseflower: 5b6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 5b9: aload 0
         // Corpseflower: 5ba: getfield net/minecraft/client/settings/GameSettings.streamChatUserFilter I
         // Corpseflower: 5bd: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 5c0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 5c3: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 5c6: aload 1
         // Corpseflower: 5c7: new java/lang/StringBuilder
         // Corpseflower: 5ca: dup
         // Corpseflower: 5cb: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 5ce: ldc_w "streamMicToggleBehavior:"
         // Corpseflower: 5d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 5d4: aload 0
         // Corpseflower: 5d5: getfield net/minecraft/client/settings/GameSettings.streamMicToggleBehavior I
         // Corpseflower: 5d8: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 5db: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 5de: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 5e1: aload 1
         // Corpseflower: 5e2: new java/lang/StringBuilder
         // Corpseflower: 5e5: dup
         // Corpseflower: 5e6: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 5e9: ldc_w "forceUnicodeFont:"
         // Corpseflower: 5ec: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 5ef: aload 0
         // Corpseflower: 5f0: getfield net/minecraft/client/settings/GameSettings.forceUnicodeFont Z
         // Corpseflower: 5f3: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 5f6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 5f9: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 5fc: aload 1
         // Corpseflower: 5fd: new java/lang/StringBuilder
         // Corpseflower: 600: dup
         // Corpseflower: 601: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 604: ldc_w "allowBlockAlternatives:"
         // Corpseflower: 607: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 60a: aload 0
         // Corpseflower: 60b: getfield net/minecraft/client/settings/GameSettings.allowBlockAlternatives Z
         // Corpseflower: 60e: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 611: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 614: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 617: aload 1
         // Corpseflower: 618: new java/lang/StringBuilder
         // Corpseflower: 61b: dup
         // Corpseflower: 61c: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 61f: ldc_w "reducedDebugInfo:"
         // Corpseflower: 622: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 625: aload 0
         // Corpseflower: 626: getfield net/minecraft/client/settings/GameSettings.reducedDebugInfo Z
         // Corpseflower: 629: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 62c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 62f: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 632: aload 1
         // Corpseflower: 633: new java/lang/StringBuilder
         // Corpseflower: 636: dup
         // Corpseflower: 637: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 63a: ldc_w "useNativeTransport:"
         // Corpseflower: 63d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 640: aload 0
         // Corpseflower: 641: getfield net/minecraft/client/settings/GameSettings.useNativeTransport Z
         // Corpseflower: 644: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 647: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 64a: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 64d: aload 1
         // Corpseflower: 64e: new java/lang/StringBuilder
         // Corpseflower: 651: dup
         // Corpseflower: 652: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 655: ldc_w "entityShadows:"
         // Corpseflower: 658: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 65b: aload 0
         // Corpseflower: 65c: getfield net/minecraft/client/settings/GameSettings.entityShadows Z
         // Corpseflower: 65f: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 662: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 665: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 668: aload 0
         // Corpseflower: 669: getfield net/minecraft/client/settings/GameSettings.keyBindings [Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: 66c: astore 2
         // Corpseflower: 66d: aload 2
         // Corpseflower: 66e: arraylength
         // Corpseflower: 66f: istore 3
         // Corpseflower: 670: bipush 0
         // Corpseflower: 671: istore 4
         // Corpseflower: targets: block_6, exception -> block_19
      // Corpseflower: block_6:
         // Corpseflower: 673: iload 4
         // Corpseflower: 675: iload 3
         // Corpseflower: 676: if_icmpge 6af
         // Corpseflower: targets: block_8, block_7
      // Corpseflower: block_7:
         // Corpseflower: 679: aload 2
         // Corpseflower: 67a: iload 4
         // Corpseflower: 67c: aaload
         // Corpseflower: 67d: astore 5
         // Corpseflower: 67f: aload 1
         // Corpseflower: 680: new java/lang/StringBuilder
         // Corpseflower: 683: dup
         // Corpseflower: 684: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 687: ldc_w "key_"
         // Corpseflower: 68a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 68d: aload 5
         // Corpseflower: 68f: invokevirtual net/minecraft/client/settings/KeyBinding.getKeyDescription ()Ljava/lang/String;
         // Corpseflower: 692: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 695: ldc_w ":"
         // Corpseflower: 698: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 69b: aload 5
         // Corpseflower: 69d: invokevirtual net/minecraft/client/settings/KeyBinding.getKeyCode ()I
         // Corpseflower: 6a0: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 6a3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 6a6: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 6a9: iinc 4 1
         // Corpseflower: targets: block_6, exception -> block_19
      // Corpseflower: block_8:
         // Corpseflower: 6af: invokestatic net/minecraft/client/audio/SoundCategory.values ()[Lnet/minecraft/client/audio/SoundCategory;
         // Corpseflower: 6b2: astore 2
         // Corpseflower: 6b3: aload 2
         // Corpseflower: 6b4: arraylength
         // Corpseflower: 6b5: istore 3
         // Corpseflower: 6b6: bipush 0
         // Corpseflower: 6b7: istore 4
         // Corpseflower: targets: block_9, exception -> block_23
      // Corpseflower: block_9:
         // Corpseflower: 6b9: iload 4
         // Corpseflower: 6bb: iload 3
         // Corpseflower: 6bc: if_icmpge 6f6
         // Corpseflower: targets: block_11, block_10
      // Corpseflower: block_10:
         // Corpseflower: 6bf: aload 2
         // Corpseflower: 6c0: iload 4
         // Corpseflower: 6c2: aaload
         // Corpseflower: 6c3: astore 5
         // Corpseflower: 6c5: aload 1
         // Corpseflower: 6c6: new java/lang/StringBuilder
         // Corpseflower: 6c9: dup
         // Corpseflower: 6ca: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 6cd: ldc_w "soundCategory_"
         // Corpseflower: 6d0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 6d3: aload 5
         // Corpseflower: 6d5: invokevirtual net/minecraft/client/audio/SoundCategory.getCategoryName ()Ljava/lang/String;
         // Corpseflower: 6d8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 6db: ldc_w ":"
         // Corpseflower: 6de: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 6e1: aload 0
         // Corpseflower: 6e2: aload 5
         // Corpseflower: 6e4: invokevirtual net/minecraft/client/settings/GameSettings.getSoundLevel (Lnet/minecraft/client/audio/SoundCategory;)F
         // Corpseflower: 6e7: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
         // Corpseflower: 6ea: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 6ed: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 6f0: iinc 4 1
         // Corpseflower: targets: block_9, exception -> block_22
      // Corpseflower: block_11:
         // Corpseflower: 6f6: invokestatic net/minecraft/entity/player/EnumPlayerModelParts.values ()[Lnet/minecraft/entity/player/EnumPlayerModelParts;
         // Corpseflower: 6f9: astore 2
         // Corpseflower: 6fa: aload 2
         // Corpseflower: 6fb: arraylength
         // Corpseflower: 6fc: istore 3
         // Corpseflower: 6fd: bipush 0
         // Corpseflower: 6fe: istore 4
         // Corpseflower: targets: block_12, exception -> block_20
      // Corpseflower: block_12:
         // Corpseflower: 700: iload 4
         // Corpseflower: 702: iload 3
         // Corpseflower: 703: if_icmpge 742
         // Corpseflower: targets: block_14, block_13
      // Corpseflower: block_13:
         // Corpseflower: 706: aload 2
         // Corpseflower: 707: iload 4
         // Corpseflower: 709: aaload
         // Corpseflower: 70a: astore 5
         // Corpseflower: 70c: aload 1
         // Corpseflower: 70d: new java/lang/StringBuilder
         // Corpseflower: 710: dup
         // Corpseflower: 711: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 714: ldc_w "modelPart_"
         // Corpseflower: 717: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 71a: aload 5
         // Corpseflower: 71c: invokevirtual net/minecraft/entity/player/EnumPlayerModelParts.getPartName ()Ljava/lang/String;
         // Corpseflower: 71f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 722: ldc_w ":"
         // Corpseflower: 725: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 728: aload 0
         // Corpseflower: 729: getfield net/minecraft/client/settings/GameSettings.setModelParts Ljava/util/Set;
         // Corpseflower: 72c: aload 5
         // Corpseflower: 72e: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
         // Corpseflower: 733: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
         // Corpseflower: 736: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 739: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
         // Corpseflower: 73c: iinc 4 1
         // Corpseflower: targets: block_12, exception -> block_21
      // Corpseflower: block_14:
         // Corpseflower: 742: aload 1
         // Corpseflower: 743: invokevirtual java/io/PrintWriter.close ()V
         // Corpseflower: targets: block_17
      // Corpseflower: block_17:
         // Corpseflower: 756: aload 0
         // Corpseflower: 757: invokevirtual net/minecraft/client/settings/GameSettings.saveOfOptions ()V
         // Corpseflower: 75a: aload 0
         // Corpseflower: 75b: invokevirtual net/minecraft/client/settings/GameSettings.sendSettingsToServer ()V
         // Corpseflower: 75e: return
         // Corpseflower: targets: exit
      // Corpseflower: block_19:
         // Corpseflower: 749: astore 1
         // Corpseflower: 74a: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 74d: ldc_w "Failed to save options"
         // Corpseflower: 750: aload 1
         // Corpseflower: 751: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_17
      // Corpseflower: block_20:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to save options"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_17
      // Corpseflower: block_21:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to save options"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_17
      // Corpseflower: block_22:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to save options"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_17
      // Corpseflower: block_23:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: getstatic net/minecraft/client/settings/GameSettings.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Failed to save options"
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_17
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public float getSoundLevel(SoundCategory var1) {
      return this.mapSoundLevels.containsKey(var1) ? this.mapSoundLevels.get(var1) : 1.0F;
   }

   public void setSoundLevel(SoundCategory var1, float var2) {
      this.mc.getSoundHandler().setSoundLevel(var1, var2);
      this.mapSoundLevels.put(var1, var2);
   }

   public void sendSettingsToServer() {
      if (this.mc.thePlayer != null) {
         int var1 = 0;

         for (EnumPlayerModelParts var3 : this.setModelParts) {
            var1 |= var3.getPartMask();
         }

         this.mc
            .thePlayer
            .sendQueue
            .addToSendQueue(new C15PacketClientSettings(this.language, this.renderDistanceChunks, this.chatVisibility, this.chatColours, var1));
      }
   }

   public Set<EnumPlayerModelParts> getModelParts() {
      return ImmutableSet.copyOf(this.setModelParts);
   }

   public void setModelPartEnabled(EnumPlayerModelParts var1, boolean var2) {
      if (var2) {
         this.setModelParts.add(var1);
      } else {
         this.setModelParts.remove(var1);
      }

      this.sendSettingsToServer();
   }

   public void switchModelPartEnabled(EnumPlayerModelParts var1) {
      if (!this.getModelParts().contains(var1)) {
         this.setModelParts.add(var1);
      } else {
         this.setModelParts.remove(var1);
      }

      this.sendSettingsToServer();
   }

   public int shouldRenderClouds() {
      return this.renderDistanceChunks >= 4 ? this.clouds : 0;
   }

   public boolean isUsingNativeTransport() {
      return this.useNativeTransport;
   }

   private void setOptionFloatValueOF(GameSettings.Options var1, float var2) {
      if (var1 == GameSettings.Options.CLOUD_HEIGHT) {
         this.ofCloudsHeight = var2;
         this.mc.renderGlobal.resetClouds();
      }

      if (var1 == GameSettings.Options.AO_LEVEL) {
         this.ofAoLevel = var2;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.AA_LEVEL) {
         int var3 = (int)var2;
         if (var3 > 0 && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.aa.shaders1"), Lang.get("of.message.aa.shaders2"));
            return;
         }

         int[] var4 = new int[]{0, 2, 4, 6, 8, 12, 16};
         this.ofAaLevel = 0;

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var3 >= var4[var5]) {
               this.ofAaLevel = var4[var5];
            }
         }

         this.ofAaLevel = Config.limit(this.ofAaLevel, 0, 16);
      }

      if (var1 == GameSettings.Options.AF_LEVEL) {
         int var6 = (int)var2;
         if (var6 > 1 && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.af.shaders1"), Lang.get("of.message.af.shaders2"));
            return;
         }

         this.ofAfLevel = 1;

         while (this.ofAfLevel * 2 <= var6) {
            this.ofAfLevel *= 2;
         }

         this.ofAfLevel = Config.limit(this.ofAfLevel, 1, 16);
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.MIPMAP_TYPE) {
         int var7 = (int)var2;
         this.ofMipmapType = Config.limit(var7, 0, 3);
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.FULLSCREEN_MODE) {
         int var8 = (int)var2 - 1;
         String[] var9 = Config.getDisplayModeNames();
         if (var8 < 0 || var8 >= var9.length) {
            this.ofFullscreenMode = "Default";
            return;
         }

         this.ofFullscreenMode = var9[var8];
      }
   }

   private float getOptionFloatValueOF(GameSettings.Options var1) {
      if (var1 == GameSettings.Options.CLOUD_HEIGHT) {
         return this.ofCloudsHeight;
      } else if (var1 == GameSettings.Options.AO_LEVEL) {
         return this.ofAoLevel;
      } else if (var1 == GameSettings.Options.AA_LEVEL) {
         return this.ofAaLevel;
      } else if (var1 == GameSettings.Options.AF_LEVEL) {
         return this.ofAfLevel;
      } else if (var1 == GameSettings.Options.MIPMAP_TYPE) {
         return this.ofMipmapType;
      } else if (var1 != GameSettings.Options.FRAMERATE_LIMIT) {
         if (var1 == GameSettings.Options.FULLSCREEN_MODE) {
            if (this.ofFullscreenMode.equals("Default")) {
               return 0.0F;
            } else {
               List var2 = Arrays.asList(Config.getDisplayModeNames());
               int var3 = var2.indexOf(this.ofFullscreenMode);
               return var3 < 0 ? 0.0F : var3 + 1;
            }
         } else {
            return Float.MAX_VALUE;
         }
      } else {
         return this.limitFramerate == GameSettings.Options.FRAMERATE_LIMIT.getValueMax() && this.enableVsync ? 0.0F : this.limitFramerate;
      }
   }

   private void setOptionValueOF(GameSettings.Options var1, int var2) {
      if (var1 == GameSettings.Options.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               this.ofFogType = 2;
               if (!Config.isFancyFogAvailable()) {
                  this.ofFogType = 3;
               }
               break;
            case 2:
               this.ofFogType = 3;
               break;
            case 3:
               this.ofFogType = 1;
               break;
            default:
               this.ofFogType = 1;
         }
      }

      if (var1 == GameSettings.Options.FOG_START) {
         this.ofFogStart += 0.2F;
         if (this.ofFogStart > 0.81F) {
            this.ofFogStart = 0.2F;
         }
      }

      if (var1 == GameSettings.Options.SMOOTH_FPS) {
         this.ofSmoothFps = !this.ofSmoothFps;
      }

      if (var1 == GameSettings.Options.SMOOTH_WORLD) {
         this.ofSmoothWorld = !this.ofSmoothWorld;
         Config.updateThreadPriorities();
      }

      if (var1 == GameSettings.Options.CLOUDS) {
         this.ofClouds++;
         if (this.ofClouds > 3) {
            this.ofClouds = 0;
         }

         this.updateRenderClouds();
         this.mc.renderGlobal.resetClouds();
      }

      if (var1 == GameSettings.Options.TREES) {
         this.ofTrees = nextValue(this.ofTrees, OF_TREES_VALUES);
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.DROPPED_ITEMS) {
         this.ofDroppedItems++;
         if (this.ofDroppedItems > 2) {
            this.ofDroppedItems = 0;
         }
      }

      if (var1 == GameSettings.Options.RAIN) {
         this.ofRain++;
         if (this.ofRain > 3) {
            this.ofRain = 0;
         }
      }

      if (var1 == GameSettings.Options.ANIMATED_WATER) {
         this.ofAnimatedWater++;
         if (this.ofAnimatedWater == 1) {
            this.ofAnimatedWater++;
         }

         if (this.ofAnimatedWater > 2) {
            this.ofAnimatedWater = 0;
         }
      }

      if (var1 == GameSettings.Options.ANIMATED_LAVA) {
         this.ofAnimatedLava++;
         if (this.ofAnimatedLava == 1) {
            this.ofAnimatedLava++;
         }

         if (this.ofAnimatedLava > 2) {
            this.ofAnimatedLava = 0;
         }
      }

      if (var1 == GameSettings.Options.ANIMATED_FIRE) {
         this.ofAnimatedFire = !this.ofAnimatedFire;
      }

      if (var1 == GameSettings.Options.ANIMATED_PORTAL) {
         this.ofAnimatedPortal = !this.ofAnimatedPortal;
      }

      if (var1 == GameSettings.Options.ANIMATED_REDSTONE) {
         this.ofAnimatedRedstone = !this.ofAnimatedRedstone;
      }

      if (var1 == GameSettings.Options.ANIMATED_EXPLOSION) {
         this.ofAnimatedExplosion = !this.ofAnimatedExplosion;
      }

      if (var1 == GameSettings.Options.ANIMATED_FLAME) {
         this.ofAnimatedFlame = !this.ofAnimatedFlame;
      }

      if (var1 == GameSettings.Options.ANIMATED_SMOKE) {
         this.ofAnimatedSmoke = !this.ofAnimatedSmoke;
      }

      if (var1 == GameSettings.Options.VOID_PARTICLES) {
         this.ofVoidParticles = !this.ofVoidParticles;
      }

      if (var1 == GameSettings.Options.WATER_PARTICLES) {
         this.ofWaterParticles = !this.ofWaterParticles;
      }

      if (var1 == GameSettings.Options.PORTAL_PARTICLES) {
         this.ofPortalParticles = !this.ofPortalParticles;
      }

      if (var1 == GameSettings.Options.POTION_PARTICLES) {
         this.ofPotionParticles = !this.ofPotionParticles;
      }

      if (var1 == GameSettings.Options.FIREWORK_PARTICLES) {
         this.ofFireworkParticles = !this.ofFireworkParticles;
      }

      if (var1 == GameSettings.Options.DRIPPING_WATER_LAVA) {
         this.ofDrippingWaterLava = !this.ofDrippingWaterLava;
      }

      if (var1 == GameSettings.Options.ANIMATED_TERRAIN) {
         this.ofAnimatedTerrain = !this.ofAnimatedTerrain;
      }

      if (var1 == GameSettings.Options.ANIMATED_TEXTURES) {
         this.ofAnimatedTextures = !this.ofAnimatedTextures;
      }

      if (var1 == GameSettings.Options.RAIN_SPLASH) {
         this.ofRainSplash = !this.ofRainSplash;
      }

      if (var1 == GameSettings.Options.LAGOMETER) {
         this.ofLagometer = !this.ofLagometer;
      }

      if (var1 == GameSettings.Options.SHOW_FPS) {
         this.ofShowFps = !this.ofShowFps;
      }

      if (var1 == GameSettings.Options.AUTOSAVE_TICKS) {
         this.ofAutoSaveTicks = Math.max(this.ofAutoSaveTicks / 900 * 900, 900);
         this.ofAutoSaveTicks *= 2;
         if (this.ofAutoSaveTicks > 28800) {
            this.ofAutoSaveTicks = 900;
         }
      }

      if (var1 == GameSettings.Options.BETTER_GRASS) {
         this.ofBetterGrass++;
         if (this.ofBetterGrass > 3) {
            this.ofBetterGrass = 1;
         }

         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.CONNECTED_TEXTURES) {
         this.ofConnectedTextures++;
         if (this.ofConnectedTextures > 3) {
            this.ofConnectedTextures = 1;
         }

         if (this.ofConnectedTextures == 2) {
            this.mc.renderGlobal.loadRenderers();
         } else {
            this.mc.refreshResources();
         }
      }

      if (var1 == GameSettings.Options.WEATHER) {
         this.ofWeather = !this.ofWeather;
      }

      if (var1 == GameSettings.Options.SKY) {
         this.ofSky = !this.ofSky;
      }

      if (var1 == GameSettings.Options.STARS) {
         this.ofStars = !this.ofStars;
      }

      if (var1 == GameSettings.Options.SUN_MOON) {
         this.ofSunMoon = !this.ofSunMoon;
      }

      if (var1 == GameSettings.Options.VIGNETTE) {
         this.ofVignette++;
         if (this.ofVignette > 2) {
            this.ofVignette = 0;
         }
      }

      if (var1 == GameSettings.Options.CHUNK_UPDATES) {
         this.ofChunkUpdates++;
         if (this.ofChunkUpdates > 5) {
            this.ofChunkUpdates = 1;
         }
      }

      if (var1 == GameSettings.Options.CHUNK_UPDATES_DYNAMIC) {
         this.ofChunkUpdatesDynamic = !this.ofChunkUpdatesDynamic;
      }

      if (var1 == GameSettings.Options.TIME) {
         this.ofTime++;
         if (this.ofTime > 2) {
            this.ofTime = 0;
         }
      }

      if (var1 == GameSettings.Options.CLEAR_WATER) {
         this.ofClearWater = !this.ofClearWater;
         this.updateWaterOpacity();
      }

      if (var1 == GameSettings.Options.PROFILER) {
         this.ofProfiler = !this.ofProfiler;
      }

      if (var1 == GameSettings.Options.BETTER_SNOW) {
         this.ofBetterSnow = !this.ofBetterSnow;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.SWAMP_COLORS) {
         this.ofSwampColors = !this.ofSwampColors;
         CustomColors.updateUseDefaultGrassFoliageColors();
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.RANDOM_ENTITIES) {
         this.ofRandomEntities = !this.ofRandomEntities;
         RandomEntities.update();
      }

      if (var1 == GameSettings.Options.SMOOTH_BIOMES) {
         this.ofSmoothBiomes = !this.ofSmoothBiomes;
         CustomColors.updateUseDefaultGrassFoliageColors();
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.CUSTOM_FONTS) {
         this.ofCustomFonts = !this.ofCustomFonts;
         this.mc.fontRendererObj.onResourceManagerReload(Config.getResourceManager());
         this.mc.standardGalacticFontRenderer.onResourceManagerReload(Config.getResourceManager());
      }

      if (var1 == GameSettings.Options.CUSTOM_COLORS) {
         this.ofCustomColors = !this.ofCustomColors;
         CustomColors.update();
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.CUSTOM_ITEMS) {
         this.ofCustomItems = !this.ofCustomItems;
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.CUSTOM_SKY) {
         this.ofCustomSky = !this.ofCustomSky;
         CustomSky.update();
      }

      if (var1 == GameSettings.Options.SHOW_CAPES) {
         this.ofShowCapes = !this.ofShowCapes;
      }

      if (var1 == GameSettings.Options.NATURAL_TEXTURES) {
         this.ofNaturalTextures = !this.ofNaturalTextures;
         NaturalTextures.update();
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.EMISSIVE_TEXTURES) {
         this.ofEmissiveTextures = !this.ofEmissiveTextures;
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.FAST_MATH) {
         this.ofFastMath = !this.ofFastMath;
         MathHelper.fastMath = this.ofFastMath;
      }

      if (var1 == GameSettings.Options.TRANSLUCENT_BLOCKS) {
         if (this.ofTranslucentBlocks == 0) {
            this.ofTranslucentBlocks = 1;
         } else if (this.ofTranslucentBlocks == 1) {
            this.ofTranslucentBlocks = 2;
         } else if (this.ofTranslucentBlocks == 2) {
            this.ofTranslucentBlocks = 0;
         } else {
            this.ofTranslucentBlocks = 0;
         }

         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.LAZY_CHUNK_LOADING) {
         this.ofLazyChunkLoading = !this.ofLazyChunkLoading;
      }

      if (var1 == GameSettings.Options.RENDER_REGIONS) {
         this.ofRenderRegions = !this.ofRenderRegions;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.SMART_ANIMATIONS) {
         this.ofSmartAnimations = !this.ofSmartAnimations;
         this.mc.renderGlobal.loadRenderers();
      }

      if (var1 == GameSettings.Options.DYNAMIC_FOV) {
         this.ofDynamicFov = !this.ofDynamicFov;
      }

      if (var1 == GameSettings.Options.ALTERNATE_BLOCKS) {
         this.ofAlternateBlocks = !this.ofAlternateBlocks;
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.DYNAMIC_LIGHTS) {
         this.ofDynamicLights = nextValue(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         DynamicLights.removeLights(this.mc.renderGlobal);
      }

      if (var1 == GameSettings.Options.SCREENSHOT_SIZE) {
         this.ofScreenshotSize++;
         if (this.ofScreenshotSize > 4) {
            this.ofScreenshotSize = 1;
         }

         if (!OpenGlHelper.isFramebufferEnabled()) {
            this.ofScreenshotSize = 1;
         }
      }

      if (var1 == GameSettings.Options.CUSTOM_ENTITY_MODELS) {
         this.ofCustomEntityModels = !this.ofCustomEntityModels;
         this.mc.refreshResources();
      }

      if (var1 == GameSettings.Options.CUSTOM_GUIS) {
         this.ofCustomGuis = !this.ofCustomGuis;
         CustomGuis.update();
      }

      if (var1 == GameSettings.Options.SHOW_GL_ERRORS) {
         this.ofShowGlErrors = !this.ofShowGlErrors;
      }

      if (var1 == GameSettings.Options.HELD_ITEM_TOOLTIPS) {
         this.heldItemTooltips = !this.heldItemTooltips;
      }

      if (var1 == GameSettings.Options.ADVANCED_TOOLTIPS) {
         this.advancedItemTooltips = !this.advancedItemTooltips;
      }
   }

   private String getKeyBindingOF(GameSettings.Options var1) {
      String var2 = I18n.format(var1.getEnumString()) + ": ";
      if (var2 == null) {
         var2 = var1.getEnumString();
      }

      if (var1 == GameSettings.Options.RENDER_DISTANCE) {
         int var10 = (int)this.getOptionFloatValue(var1);
         String var4 = I18n.format("options.renderDistance.tiny");
         byte var5 = 2;
         if (var10 >= 4) {
            var4 = I18n.format("options.renderDistance.short");
            var5 = 4;
         }

         if (var10 >= 8) {
            var4 = I18n.format("options.renderDistance.normal");
            var5 = 8;
         }

         if (var10 >= 16) {
            var4 = I18n.format("options.renderDistance.far");
            var5 = 16;
         }

         if (var10 >= 32) {
            var4 = Lang.get("of.options.renderDistance.extreme");
            var5 = 32;
         }

         if (var10 >= 48) {
            var4 = Lang.get("of.options.renderDistance.insane");
            var5 = 48;
         }

         if (var10 >= 64) {
            var4 = Lang.get("of.options.renderDistance.ludicrous");
            var5 = 64;
         }

         int var6 = this.renderDistanceChunks - var5;
         String var7 = var4;
         if (var6 > 0) {
            var7 = var4 + "+";
         }

         return var2 + var10 + " " + var7 + "";
      } else if (var1 == GameSettings.Options.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == GameSettings.Options.FOG_START) {
         return var2 + this.ofFogStart;
      } else if (var1 == GameSettings.Options.MIPMAP_TYPE) {
         switch (this.ofMipmapType) {
            case 0:
               return var2 + Lang.get("of.options.mipmap.nearest");
            case 1:
               return var2 + Lang.get("of.options.mipmap.linear");
            case 2:
               return var2 + Lang.get("of.options.mipmap.bilinear");
            case 3:
               return var2 + Lang.get("of.options.mipmap.trilinear");
            default:
               return var2 + "of.options.mipmap.nearest";
         }
      } else if (var1 == GameSettings.Options.SMOOTH_FPS) {
         return this.ofSmoothFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SMOOTH_WORLD) {
         return this.ofSmoothWorld ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CLOUDS) {
         switch (this.ofClouds) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == GameSettings.Options.TREES) {
         switch (this.ofTrees) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
            default:
               return var2 + Lang.getDefault();
            case 4:
               return var2 + Lang.get("of.general.smart");
         }
      } else if (var1 == GameSettings.Options.DROPPED_ITEMS) {
         switch (this.ofDroppedItems) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == GameSettings.Options.RAIN) {
         switch (this.ofRain) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == GameSettings.Options.ANIMATED_WATER) {
         switch (this.ofAnimatedWater) {
            case 1:
               return var2 + Lang.get("of.options.animation.dynamic");
            case 2:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOn();
         }
      } else if (var1 == GameSettings.Options.ANIMATED_LAVA) {
         switch (this.ofAnimatedLava) {
            case 1:
               return var2 + Lang.get("of.options.animation.dynamic");
            case 2:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOn();
         }
      } else if (var1 == GameSettings.Options.ANIMATED_FIRE) {
         return this.ofAnimatedFire ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_PORTAL) {
         return this.ofAnimatedPortal ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_REDSTONE) {
         return this.ofAnimatedRedstone ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_EXPLOSION) {
         return this.ofAnimatedExplosion ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_FLAME) {
         return this.ofAnimatedFlame ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_SMOKE) {
         return this.ofAnimatedSmoke ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.VOID_PARTICLES) {
         return this.ofVoidParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.WATER_PARTICLES) {
         return this.ofWaterParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.PORTAL_PARTICLES) {
         return this.ofPortalParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.POTION_PARTICLES) {
         return this.ofPotionParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.FIREWORK_PARTICLES) {
         return this.ofFireworkParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.DRIPPING_WATER_LAVA) {
         return this.ofDrippingWaterLava ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_TERRAIN) {
         return this.ofAnimatedTerrain ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ANIMATED_TEXTURES) {
         return this.ofAnimatedTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.RAIN_SPLASH) {
         return this.ofRainSplash ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.LAGOMETER) {
         return this.ofLagometer ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SHOW_FPS) {
         return this.ofShowFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.AUTOSAVE_TICKS) {
         return this.ofAutoSaveTicks <= 900
            ? var2 + Lang.get("of.options.save.45s")
            : (
               this.ofAutoSaveTicks <= 1800
                  ? var2 + Lang.get("of.options.save.90s")
                  : (
                     this.ofAutoSaveTicks <= 3600
                        ? var2 + Lang.get("of.options.save.3min")
                        : (
                           this.ofAutoSaveTicks <= 7200
                              ? var2 + Lang.get("of.options.save.6min")
                              : (this.ofAutoSaveTicks <= 14400 ? var2 + Lang.get("of.options.save.12min") : var2 + Lang.get("of.options.save.24min"))
                        )
                  )
            );
      } else if (var1 == GameSettings.Options.BETTER_GRASS) {
         switch (this.ofBetterGrass) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == GameSettings.Options.CONNECTED_TEXTURES) {
         switch (this.ofConnectedTextures) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == GameSettings.Options.WEATHER) {
         return this.ofWeather ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SKY) {
         return this.ofSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.STARS) {
         return this.ofStars ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SUN_MOON) {
         return this.ofSunMoon ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.VIGNETTE) {
         switch (this.ofVignette) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == GameSettings.Options.CHUNK_UPDATES) {
         return var2 + this.ofChunkUpdates;
      } else if (var1 == GameSettings.Options.CHUNK_UPDATES_DYNAMIC) {
         return this.ofChunkUpdatesDynamic ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.TIME) {
         return this.ofTime == 1
            ? var2 + Lang.get("of.options.time.dayOnly")
            : (this.ofTime == 2 ? var2 + Lang.get("of.options.time.nightOnly") : var2 + Lang.getDefault());
      } else if (var1 == GameSettings.Options.CLEAR_WATER) {
         return this.ofClearWater ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.AA_LEVEL) {
         String var9 = "";
         if (this.ofAaLevel != Config.getAntialiasingLevel()) {
            var9 = " (" + Lang.get("of.general.restart") + ")";
         }

         return this.ofAaLevel == 0 ? var2 + Lang.getOff() + var9 : var2 + this.ofAaLevel + var9;
      } else if (var1 == GameSettings.Options.AF_LEVEL) {
         return this.ofAfLevel == 1 ? var2 + Lang.getOff() : var2 + this.ofAfLevel;
      } else if (var1 == GameSettings.Options.PROFILER) {
         return this.ofProfiler ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.BETTER_SNOW) {
         return this.ofBetterSnow ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SWAMP_COLORS) {
         return this.ofSwampColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.RANDOM_ENTITIES) {
         return this.ofRandomEntities ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SMOOTH_BIOMES) {
         return this.ofSmoothBiomes ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CUSTOM_FONTS) {
         return this.ofCustomFonts ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CUSTOM_COLORS) {
         return this.ofCustomColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CUSTOM_SKY) {
         return this.ofCustomSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SHOW_CAPES) {
         return this.ofShowCapes ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CUSTOM_ITEMS) {
         return this.ofCustomItems ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.NATURAL_TEXTURES) {
         return this.ofNaturalTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.EMISSIVE_TEXTURES) {
         return this.ofEmissiveTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.FAST_MATH) {
         return this.ofFastMath ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.TRANSLUCENT_BLOCKS) {
         return this.ofTranslucentBlocks == 1 ? var2 + Lang.getFast() : (this.ofTranslucentBlocks == 2 ? var2 + Lang.getFancy() : var2 + Lang.getDefault());
      } else if (var1 == GameSettings.Options.LAZY_CHUNK_LOADING) {
         return this.ofLazyChunkLoading ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.RENDER_REGIONS) {
         return this.ofRenderRegions ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SMART_ANIMATIONS) {
         return this.ofSmartAnimations ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.DYNAMIC_FOV) {
         return this.ofDynamicFov ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ALTERNATE_BLOCKS) {
         return this.ofAlternateBlocks ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.DYNAMIC_LIGHTS) {
         int var8 = indexOf(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         return var2 + getTranslation(KEYS_DYNAMIC_LIGHTS, var8);
      } else if (var1 == GameSettings.Options.SCREENSHOT_SIZE) {
         return this.ofScreenshotSize <= 1 ? var2 + Lang.getDefault() : var2 + this.ofScreenshotSize + "x";
      } else if (var1 == GameSettings.Options.CUSTOM_ENTITY_MODELS) {
         return this.ofCustomEntityModels ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.CUSTOM_GUIS) {
         return this.ofCustomGuis ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.SHOW_GL_ERRORS) {
         return this.ofShowGlErrors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.FULLSCREEN_MODE) {
         return this.ofFullscreenMode.equals("Default") ? var2 + Lang.getDefault() : var2 + this.ofFullscreenMode;
      } else if (var1 == GameSettings.Options.HELD_ITEM_TOOLTIPS) {
         return this.heldItemTooltips ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.ADVANCED_TOOLTIPS) {
         return this.advancedItemTooltips ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == GameSettings.Options.FRAMERATE_LIMIT) {
         float var3 = this.getOptionFloatValue(var1);
         return var3 == 0.0F
            ? var2 + Lang.get("of.options.framerateLimit.vsync")
            : (var3 == var1.$VALUES ? var2 + I18n.format("options.framerateLimit.max") : var2 + (int)var3 + " fps");
      } else {
         return null;
      }
   }

   public void loadOfOptions() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: getfield net/minecraft/client/settings/GameSettings.optionsFileOF Ljava/io/File;
         // Corpseflower: 4: astore 1
         // Corpseflower: 5: aload 1
         // Corpseflower: 6: invokevirtual java/io/File.exists ()Z
         // Corpseflower: 9: ifne 11
         // Corpseflower: targets: block_3, block_2, exception -> block_243
      // Corpseflower: block_2:
         // Corpseflower: 0c: aload 0
         // Corpseflower: 0d: getfield net/minecraft/client/settings/GameSettings.optionsFile Ljava/io/File;
         // Corpseflower: 10: astore 1
         // Corpseflower: targets: block_3, exception -> block_243
      // Corpseflower: block_3:
         // Corpseflower: 11: aload 1
         // Corpseflower: 12: invokevirtual java/io/File.exists ()Z
         // Corpseflower: 15: ifne 19
         // Corpseflower: targets: block_5, block_4, exception -> block_243
      // Corpseflower: block_4:
         // Corpseflower: 18: return
         // Corpseflower: targets: exit
      // Corpseflower: block_5:
         // Corpseflower: 19: new java/io/BufferedReader
         // Corpseflower: 1c: dup
         // Corpseflower: 1d: new java/io/InputStreamReader
         // Corpseflower: 20: dup
         // Corpseflower: 21: new java/io/FileInputStream
         // Corpseflower: 24: dup
         // Corpseflower: 25: aload 1
         // Corpseflower: 26: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
         // Corpseflower: 29: ldc_w "UTF-8"
         // Corpseflower: 2c: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
         // Corpseflower: 2f: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
         // Corpseflower: 32: astore 2
         // Corpseflower: targets: block_6, exception -> block_247
      // Corpseflower: block_6:
         // Corpseflower: 33: aload 2
         // Corpseflower: 34: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
         // Corpseflower: 37: dup
         // Corpseflower: 38: astore 3
         // Corpseflower: 39: ifnull ba7
         // Corpseflower: targets: block_252, block_7, exception -> block_247
      // Corpseflower: block_7:
         // Corpseflower: 3c: aload 3
         // Corpseflower: 3d: ldc_w ":"
         // Corpseflower: 40: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
         // Corpseflower: 43: astore 4
         // Corpseflower: 45: aload 4
         // Corpseflower: 47: bipush 0
         // Corpseflower: 48: aaload
         // Corpseflower: 49: ldc_w "ofRenderDistanceChunks"
         // Corpseflower: 4c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4f: ifeq 76
         // Corpseflower: targets: block_10, block_8, exception -> block_241, exception -> block_247
      // Corpseflower: block_8:
         // Corpseflower: 52: aload 4
         // Corpseflower: 54: arraylength
         // Corpseflower: 55: bipush 2
         // Corpseflower: 56: if_icmplt 76
         // Corpseflower: targets: block_10, block_9, exception -> block_241, exception -> block_247
      // Corpseflower: block_9:
         // Corpseflower: 59: aload 0
         // Corpseflower: 5a: aload 4
         // Corpseflower: 5c: bipush 1
         // Corpseflower: 5d: aaload
         // Corpseflower: 5e: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 61: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 64: putfield net/minecraft/client/settings/GameSettings.renderDistanceChunks I
         // Corpseflower: 67: aload 0
         // Corpseflower: 68: aload 0
         // Corpseflower: 69: getfield net/minecraft/client/settings/GameSettings.renderDistanceChunks I
         // Corpseflower: 6c: bipush 2
         // Corpseflower: 6d: sipush 1024
         // Corpseflower: 70: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 73: putfield net/minecraft/client/settings/GameSettings.renderDistanceChunks I
         // Corpseflower: targets: block_10, exception -> block_241, exception -> block_247
      // Corpseflower: block_10:
         // Corpseflower: 76: aload 4
         // Corpseflower: 78: bipush 0
         // Corpseflower: 79: aaload
         // Corpseflower: 7a: ldc_w "ofFogType"
         // Corpseflower: 7d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 80: ifeq a5
         // Corpseflower: targets: block_13, block_11, exception -> block_241, exception -> block_247
      // Corpseflower: block_11:
         // Corpseflower: 83: aload 4
         // Corpseflower: 85: arraylength
         // Corpseflower: 86: bipush 2
         // Corpseflower: 87: if_icmplt a5
         // Corpseflower: targets: block_13, block_12, exception -> block_241, exception -> block_247
      // Corpseflower: block_12:
         // Corpseflower: 8a: aload 0
         // Corpseflower: 8b: aload 4
         // Corpseflower: 8d: bipush 1
         // Corpseflower: 8e: aaload
         // Corpseflower: 8f: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 92: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 95: putfield net/minecraft/client/settings/GameSettings.ofFogType I
         // Corpseflower: 98: aload 0
         // Corpseflower: 99: aload 0
         // Corpseflower: 9a: getfield net/minecraft/client/settings/GameSettings.ofFogType I
         // Corpseflower: 9d: bipush 1
         // Corpseflower: 9e: bipush 3
         // Corpseflower: 9f: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: a2: putfield net/minecraft/client/settings/GameSettings.ofFogType I
         // Corpseflower: targets: block_13, exception -> block_241, exception -> block_247
      // Corpseflower: block_13:
         // Corpseflower: a5: aload 4
         // Corpseflower: a7: bipush 0
         // Corpseflower: a8: aaload
         // Corpseflower: a9: ldc_w "ofFogStart"
         // Corpseflower: ac: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: af: ifeq eb
         // Corpseflower: targets: block_19, block_14, exception -> block_241, exception -> block_247
      // Corpseflower: block_14:
         // Corpseflower: b2: aload 4
         // Corpseflower: b4: arraylength
         // Corpseflower: b5: bipush 2
         // Corpseflower: b6: if_icmplt eb
         // Corpseflower: targets: block_19, block_15, exception -> block_241, exception -> block_247
      // Corpseflower: block_15:
         // Corpseflower: b9: aload 0
         // Corpseflower: ba: aload 4
         // Corpseflower: bc: bipush 1
         // Corpseflower: bd: aaload
         // Corpseflower: be: invokestatic java/lang/Float.valueOf (Ljava/lang/String;)Ljava/lang/Float;
         // Corpseflower: c1: invokevirtual java/lang/Float.floatValue ()F
         // Corpseflower: c4: putfield net/minecraft/client/settings/GameSettings.ofFogStart F
         // Corpseflower: c7: aload 0
         // Corpseflower: c8: getfield net/minecraft/client/settings/GameSettings.ofFogStart F
         // Corpseflower: cb: ldc_w 0.2
         // Corpseflower: ce: fcmpg
         // Corpseflower: cf: ifge d9
         // Corpseflower: targets: block_17, block_16, exception -> block_241, exception -> block_247
      // Corpseflower: block_16:
         // Corpseflower: d2: aload 0
         // Corpseflower: d3: ldc_w 0.2
         // Corpseflower: d6: putfield net/minecraft/client/settings/GameSettings.ofFogStart F
         // Corpseflower: targets: block_17, exception -> block_241, exception -> block_247
      // Corpseflower: block_17:
         // Corpseflower: d9: aload 0
         // Corpseflower: da: getfield net/minecraft/client/settings/GameSettings.ofFogStart F
         // Corpseflower: dd: ldc_w 0.81
         // Corpseflower: e0: fcmpl
         // Corpseflower: e1: ifle eb
         // Corpseflower: targets: block_19, block_18, exception -> block_241, exception -> block_247
      // Corpseflower: block_18:
         // Corpseflower: e4: aload 0
         // Corpseflower: e5: ldc_w 0.8
         // Corpseflower: e8: putfield net/minecraft/client/settings/GameSettings.ofFogStart F
         // Corpseflower: targets: block_19, exception -> block_241, exception -> block_247
      // Corpseflower: block_19:
         // Corpseflower: eb: aload 4
         // Corpseflower: ed: bipush 0
         // Corpseflower: ee: aaload
         // Corpseflower: ef: ldc_w "ofMipmapType"
         // Corpseflower: f2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: f5: ifeq 11a
         // Corpseflower: targets: block_22, block_20, exception -> block_241, exception -> block_247
      // Corpseflower: block_20:
         // Corpseflower: f8: aload 4
         // Corpseflower: fa: arraylength
         // Corpseflower: fb: bipush 2
         // Corpseflower: fc: if_icmplt 11a
         // Corpseflower: targets: block_22, block_21, exception -> block_241, exception -> block_247
      // Corpseflower: block_21:
         // Corpseflower: 0ff: aload 0
         // Corpseflower: 100: aload 4
         // Corpseflower: 102: bipush 1
         // Corpseflower: 103: aaload
         // Corpseflower: 104: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 107: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 10a: putfield net/minecraft/client/settings/GameSettings.ofMipmapType I
         // Corpseflower: 10d: aload 0
         // Corpseflower: 10e: aload 0
         // Corpseflower: 10f: getfield net/minecraft/client/settings/GameSettings.ofMipmapType I
         // Corpseflower: 112: bipush 0
         // Corpseflower: 113: bipush 3
         // Corpseflower: 114: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 117: putfield net/minecraft/client/settings/GameSettings.ofMipmapType I
         // Corpseflower: targets: block_22, exception -> block_241, exception -> block_247
      // Corpseflower: block_22:
         // Corpseflower: 11a: aload 4
         // Corpseflower: 11c: bipush 0
         // Corpseflower: 11d: aaload
         // Corpseflower: 11e: ldc_w "ofOcclusionFancy"
         // Corpseflower: 121: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 124: ifeq 13c
         // Corpseflower: targets: block_25, block_23, exception -> block_241, exception -> block_247
      // Corpseflower: block_23:
         // Corpseflower: 127: aload 4
         // Corpseflower: 129: arraylength
         // Corpseflower: 12a: bipush 2
         // Corpseflower: 12b: if_icmplt 13c
         // Corpseflower: targets: block_25, block_24, exception -> block_241, exception -> block_247
      // Corpseflower: block_24:
         // Corpseflower: 12e: aload 0
         // Corpseflower: 12f: aload 4
         // Corpseflower: 131: bipush 1
         // Corpseflower: 132: aaload
         // Corpseflower: 133: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 136: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 139: putfield net/minecraft/client/settings/GameSettings.ofOcclusionFancy Z
         // Corpseflower: targets: block_25, exception -> block_241, exception -> block_247
      // Corpseflower: block_25:
         // Corpseflower: 13c: aload 4
         // Corpseflower: 13e: bipush 0
         // Corpseflower: 13f: aaload
         // Corpseflower: 140: ldc_w "ofSmoothFps"
         // Corpseflower: 143: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 146: ifeq 15e
         // Corpseflower: targets: block_28, block_26, exception -> block_241, exception -> block_247
      // Corpseflower: block_26:
         // Corpseflower: 149: aload 4
         // Corpseflower: 14b: arraylength
         // Corpseflower: 14c: bipush 2
         // Corpseflower: 14d: if_icmplt 15e
         // Corpseflower: targets: block_28, block_27, exception -> block_241, exception -> block_247
      // Corpseflower: block_27:
         // Corpseflower: 150: aload 0
         // Corpseflower: 151: aload 4
         // Corpseflower: 153: bipush 1
         // Corpseflower: 154: aaload
         // Corpseflower: 155: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 158: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 15b: putfield net/minecraft/client/settings/GameSettings.ofSmoothFps Z
         // Corpseflower: targets: block_28, exception -> block_241, exception -> block_247
      // Corpseflower: block_28:
         // Corpseflower: 15e: aload 4
         // Corpseflower: 160: bipush 0
         // Corpseflower: 161: aaload
         // Corpseflower: 162: ldc_w "ofSmoothWorld"
         // Corpseflower: 165: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 168: ifeq 180
         // Corpseflower: targets: block_31, block_29, exception -> block_241, exception -> block_247
      // Corpseflower: block_29:
         // Corpseflower: 16b: aload 4
         // Corpseflower: 16d: arraylength
         // Corpseflower: 16e: bipush 2
         // Corpseflower: 16f: if_icmplt 180
         // Corpseflower: targets: block_31, block_30, exception -> block_241, exception -> block_247
      // Corpseflower: block_30:
         // Corpseflower: 172: aload 0
         // Corpseflower: 173: aload 4
         // Corpseflower: 175: bipush 1
         // Corpseflower: 176: aaload
         // Corpseflower: 177: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 17a: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 17d: putfield net/minecraft/client/settings/GameSettings.ofSmoothWorld Z
         // Corpseflower: targets: block_31, exception -> block_241, exception -> block_247
      // Corpseflower: block_31:
         // Corpseflower: 180: aload 4
         // Corpseflower: 182: bipush 0
         // Corpseflower: 183: aaload
         // Corpseflower: 184: ldc_w "ofAoLevel"
         // Corpseflower: 187: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 18a: ifeq 1af
         // Corpseflower: targets: block_34, block_32, exception -> block_241, exception -> block_247
      // Corpseflower: block_32:
         // Corpseflower: 18d: aload 4
         // Corpseflower: 18f: arraylength
         // Corpseflower: 190: bipush 2
         // Corpseflower: 191: if_icmplt 1af
         // Corpseflower: targets: block_34, block_33, exception -> block_241, exception -> block_247
      // Corpseflower: block_33:
         // Corpseflower: 194: aload 0
         // Corpseflower: 195: aload 4
         // Corpseflower: 197: bipush 1
         // Corpseflower: 198: aaload
         // Corpseflower: 199: invokestatic java/lang/Float.valueOf (Ljava/lang/String;)Ljava/lang/Float;
         // Corpseflower: 19c: invokevirtual java/lang/Float.floatValue ()F
         // Corpseflower: 19f: putfield net/minecraft/client/settings/GameSettings.ofAoLevel F
         // Corpseflower: 1a2: aload 0
         // Corpseflower: 1a3: aload 0
         // Corpseflower: 1a4: getfield net/minecraft/client/settings/GameSettings.ofAoLevel F
         // Corpseflower: 1a7: fconst_0
         // Corpseflower: 1a8: fconst_1
         // Corpseflower: 1a9: invokestatic net/minecraft/src/Config.limit (FFF)F
         // Corpseflower: 1ac: putfield net/minecraft/client/settings/GameSettings.ofAoLevel F
         // Corpseflower: targets: block_34, exception -> block_241, exception -> block_247
      // Corpseflower: block_34:
         // Corpseflower: 1af: aload 4
         // Corpseflower: 1b1: bipush 0
         // Corpseflower: 1b2: aaload
         // Corpseflower: 1b3: ldc_w "ofClouds"
         // Corpseflower: 1b6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1b9: ifeq 1e2
         // Corpseflower: targets: block_37, block_35, exception -> block_241, exception -> block_247
      // Corpseflower: block_35:
         // Corpseflower: 1bc: aload 4
         // Corpseflower: 1be: arraylength
         // Corpseflower: 1bf: bipush 2
         // Corpseflower: 1c0: if_icmplt 1e2
         // Corpseflower: targets: block_37, block_36, exception -> block_241, exception -> block_247
      // Corpseflower: block_36:
         // Corpseflower: 1c3: aload 0
         // Corpseflower: 1c4: aload 4
         // Corpseflower: 1c6: bipush 1
         // Corpseflower: 1c7: aaload
         // Corpseflower: 1c8: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 1cb: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 1ce: putfield net/minecraft/client/settings/GameSettings.ofClouds I
         // Corpseflower: 1d1: aload 0
         // Corpseflower: 1d2: aload 0
         // Corpseflower: 1d3: getfield net/minecraft/client/settings/GameSettings.ofClouds I
         // Corpseflower: 1d6: bipush 0
         // Corpseflower: 1d7: bipush 3
         // Corpseflower: 1d8: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 1db: putfield net/minecraft/client/settings/GameSettings.ofClouds I
         // Corpseflower: 1de: aload 0
         // Corpseflower: 1df: invokespecial net/minecraft/client/settings/GameSettings.updateRenderClouds ()V
         // Corpseflower: targets: block_37, exception -> block_241, exception -> block_247
      // Corpseflower: block_37:
         // Corpseflower: 1e2: aload 4
         // Corpseflower: 1e4: bipush 0
         // Corpseflower: 1e5: aaload
         // Corpseflower: 1e6: ldc_w "ofCloudsHeight"
         // Corpseflower: 1e9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 1ec: ifeq 211
         // Corpseflower: targets: block_40, block_38, exception -> block_241, exception -> block_247
      // Corpseflower: block_38:
         // Corpseflower: 1ef: aload 4
         // Corpseflower: 1f1: arraylength
         // Corpseflower: 1f2: bipush 2
         // Corpseflower: 1f3: if_icmplt 211
         // Corpseflower: targets: block_40, block_39, exception -> block_241, exception -> block_247
      // Corpseflower: block_39:
         // Corpseflower: 1f6: aload 0
         // Corpseflower: 1f7: aload 4
         // Corpseflower: 1f9: bipush 1
         // Corpseflower: 1fa: aaload
         // Corpseflower: 1fb: invokestatic java/lang/Float.valueOf (Ljava/lang/String;)Ljava/lang/Float;
         // Corpseflower: 1fe: invokevirtual java/lang/Float.floatValue ()F
         // Corpseflower: 201: putfield net/minecraft/client/settings/GameSettings.ofCloudsHeight F
         // Corpseflower: 204: aload 0
         // Corpseflower: 205: aload 0
         // Corpseflower: 206: getfield net/minecraft/client/settings/GameSettings.ofCloudsHeight F
         // Corpseflower: 209: fconst_0
         // Corpseflower: 20a: fconst_1
         // Corpseflower: 20b: invokestatic net/minecraft/src/Config.limit (FFF)F
         // Corpseflower: 20e: putfield net/minecraft/client/settings/GameSettings.ofCloudsHeight F
         // Corpseflower: targets: block_40, exception -> block_241, exception -> block_247
      // Corpseflower: block_40:
         // Corpseflower: 211: aload 4
         // Corpseflower: 213: bipush 0
         // Corpseflower: 214: aaload
         // Corpseflower: 215: ldc_w "ofTrees"
         // Corpseflower: 218: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 21b: ifeq 241
         // Corpseflower: targets: block_43, block_41, exception -> block_241, exception -> block_247
      // Corpseflower: block_41:
         // Corpseflower: 21e: aload 4
         // Corpseflower: 220: arraylength
         // Corpseflower: 221: bipush 2
         // Corpseflower: 222: if_icmplt 241
         // Corpseflower: targets: block_43, block_42, exception -> block_241, exception -> block_247
      // Corpseflower: block_42:
         // Corpseflower: 225: aload 0
         // Corpseflower: 226: aload 4
         // Corpseflower: 228: bipush 1
         // Corpseflower: 229: aaload
         // Corpseflower: 22a: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 22d: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 230: putfield net/minecraft/client/settings/GameSettings.ofTrees I
         // Corpseflower: 233: aload 0
         // Corpseflower: 234: aload 0
         // Corpseflower: 235: getfield net/minecraft/client/settings/GameSettings.ofTrees I
         // Corpseflower: 238: getstatic net/minecraft/client/settings/GameSettings.OF_TREES_VALUES [I
         // Corpseflower: 23b: invokestatic net/minecraft/client/settings/GameSettings.limit (I[I)I
         // Corpseflower: 23e: putfield net/minecraft/client/settings/GameSettings.ofTrees I
         // Corpseflower: targets: block_43, exception -> block_241, exception -> block_247
      // Corpseflower: block_43:
         // Corpseflower: 241: aload 4
         // Corpseflower: 243: bipush 0
         // Corpseflower: 244: aaload
         // Corpseflower: 245: ldc_w "ofDroppedItems"
         // Corpseflower: 248: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 24b: ifeq 270
         // Corpseflower: targets: block_46, block_44, exception -> block_241, exception -> block_247
      // Corpseflower: block_44:
         // Corpseflower: 24e: aload 4
         // Corpseflower: 250: arraylength
         // Corpseflower: 251: bipush 2
         // Corpseflower: 252: if_icmplt 270
         // Corpseflower: targets: block_46, block_45, exception -> block_241, exception -> block_247
      // Corpseflower: block_45:
         // Corpseflower: 255: aload 0
         // Corpseflower: 256: aload 4
         // Corpseflower: 258: bipush 1
         // Corpseflower: 259: aaload
         // Corpseflower: 25a: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 25d: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 260: putfield net/minecraft/client/settings/GameSettings.ofDroppedItems I
         // Corpseflower: 263: aload 0
         // Corpseflower: 264: aload 0
         // Corpseflower: 265: getfield net/minecraft/client/settings/GameSettings.ofDroppedItems I
         // Corpseflower: 268: bipush 0
         // Corpseflower: 269: bipush 2
         // Corpseflower: 26a: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 26d: putfield net/minecraft/client/settings/GameSettings.ofDroppedItems I
         // Corpseflower: targets: block_46, exception -> block_241, exception -> block_247
      // Corpseflower: block_46:
         // Corpseflower: 270: aload 4
         // Corpseflower: 272: bipush 0
         // Corpseflower: 273: aaload
         // Corpseflower: 274: ldc_w "ofRain"
         // Corpseflower: 277: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 27a: ifeq 29f
         // Corpseflower: targets: block_49, block_47, exception -> block_241, exception -> block_247
      // Corpseflower: block_47:
         // Corpseflower: 27d: aload 4
         // Corpseflower: 27f: arraylength
         // Corpseflower: 280: bipush 2
         // Corpseflower: 281: if_icmplt 29f
         // Corpseflower: targets: block_49, block_48, exception -> block_241, exception -> block_247
      // Corpseflower: block_48:
         // Corpseflower: 284: aload 0
         // Corpseflower: 285: aload 4
         // Corpseflower: 287: bipush 1
         // Corpseflower: 288: aaload
         // Corpseflower: 289: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 28c: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 28f: putfield net/minecraft/client/settings/GameSettings.ofRain I
         // Corpseflower: 292: aload 0
         // Corpseflower: 293: aload 0
         // Corpseflower: 294: getfield net/minecraft/client/settings/GameSettings.ofRain I
         // Corpseflower: 297: bipush 0
         // Corpseflower: 298: bipush 3
         // Corpseflower: 299: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 29c: putfield net/minecraft/client/settings/GameSettings.ofRain I
         // Corpseflower: targets: block_49, exception -> block_241, exception -> block_247
      // Corpseflower: block_49:
         // Corpseflower: 29f: aload 4
         // Corpseflower: 2a1: bipush 0
         // Corpseflower: 2a2: aaload
         // Corpseflower: 2a3: ldc_w "ofAnimatedWater"
         // Corpseflower: 2a6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 2a9: ifeq 2ce
         // Corpseflower: targets: block_52, block_50, exception -> block_241, exception -> block_247
      // Corpseflower: block_50:
         // Corpseflower: 2ac: aload 4
         // Corpseflower: 2ae: arraylength
         // Corpseflower: 2af: bipush 2
         // Corpseflower: 2b0: if_icmplt 2ce
         // Corpseflower: targets: block_52, block_51, exception -> block_241, exception -> block_247
      // Corpseflower: block_51:
         // Corpseflower: 2b3: aload 0
         // Corpseflower: 2b4: aload 4
         // Corpseflower: 2b6: bipush 1
         // Corpseflower: 2b7: aaload
         // Corpseflower: 2b8: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 2bb: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 2be: putfield net/minecraft/client/settings/GameSettings.ofAnimatedWater I
         // Corpseflower: 2c1: aload 0
         // Corpseflower: 2c2: aload 0
         // Corpseflower: 2c3: getfield net/minecraft/client/settings/GameSettings.ofAnimatedWater I
         // Corpseflower: 2c6: bipush 0
         // Corpseflower: 2c7: bipush 2
         // Corpseflower: 2c8: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 2cb: putfield net/minecraft/client/settings/GameSettings.ofAnimatedWater I
         // Corpseflower: targets: block_52, exception -> block_241, exception -> block_247
      // Corpseflower: block_52:
         // Corpseflower: 2ce: aload 4
         // Corpseflower: 2d0: bipush 0
         // Corpseflower: 2d1: aaload
         // Corpseflower: 2d2: ldc_w "ofAnimatedLava"
         // Corpseflower: 2d5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 2d8: ifeq 2fd
         // Corpseflower: targets: block_55, block_53, exception -> block_241, exception -> block_247
      // Corpseflower: block_53:
         // Corpseflower: 2db: aload 4
         // Corpseflower: 2dd: arraylength
         // Corpseflower: 2de: bipush 2
         // Corpseflower: 2df: if_icmplt 2fd
         // Corpseflower: targets: block_55, block_54, exception -> block_241, exception -> block_247
      // Corpseflower: block_54:
         // Corpseflower: 2e2: aload 0
         // Corpseflower: 2e3: aload 4
         // Corpseflower: 2e5: bipush 1
         // Corpseflower: 2e6: aaload
         // Corpseflower: 2e7: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 2ea: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 2ed: putfield net/minecraft/client/settings/GameSettings.ofAnimatedLava I
         // Corpseflower: 2f0: aload 0
         // Corpseflower: 2f1: aload 0
         // Corpseflower: 2f2: getfield net/minecraft/client/settings/GameSettings.ofAnimatedLava I
         // Corpseflower: 2f5: bipush 0
         // Corpseflower: 2f6: bipush 2
         // Corpseflower: 2f7: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 2fa: putfield net/minecraft/client/settings/GameSettings.ofAnimatedLava I
         // Corpseflower: targets: block_55, exception -> block_241, exception -> block_247
      // Corpseflower: block_55:
         // Corpseflower: 2fd: aload 4
         // Corpseflower: 2ff: bipush 0
         // Corpseflower: 300: aaload
         // Corpseflower: 301: ldc_w "ofAnimatedFire"
         // Corpseflower: 304: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 307: ifeq 31f
         // Corpseflower: targets: block_58, block_56, exception -> block_241, exception -> block_247
      // Corpseflower: block_56:
         // Corpseflower: 30a: aload 4
         // Corpseflower: 30c: arraylength
         // Corpseflower: 30d: bipush 2
         // Corpseflower: 30e: if_icmplt 31f
         // Corpseflower: targets: block_58, block_57, exception -> block_241, exception -> block_247
      // Corpseflower: block_57:
         // Corpseflower: 311: aload 0
         // Corpseflower: 312: aload 4
         // Corpseflower: 314: bipush 1
         // Corpseflower: 315: aaload
         // Corpseflower: 316: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 319: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 31c: putfield net/minecraft/client/settings/GameSettings.ofAnimatedFire Z
         // Corpseflower: targets: block_58, exception -> block_241, exception -> block_247
      // Corpseflower: block_58:
         // Corpseflower: 31f: aload 4
         // Corpseflower: 321: bipush 0
         // Corpseflower: 322: aaload
         // Corpseflower: 323: ldc_w "ofAnimatedPortal"
         // Corpseflower: 326: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 329: ifeq 341
         // Corpseflower: targets: block_61, block_59, exception -> block_241, exception -> block_247
      // Corpseflower: block_59:
         // Corpseflower: 32c: aload 4
         // Corpseflower: 32e: arraylength
         // Corpseflower: 32f: bipush 2
         // Corpseflower: 330: if_icmplt 341
         // Corpseflower: targets: block_61, block_60, exception -> block_241, exception -> block_247
      // Corpseflower: block_60:
         // Corpseflower: 333: aload 0
         // Corpseflower: 334: aload 4
         // Corpseflower: 336: bipush 1
         // Corpseflower: 337: aaload
         // Corpseflower: 338: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 33b: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 33e: putfield net/minecraft/client/settings/GameSettings.ofAnimatedPortal Z
         // Corpseflower: targets: block_61, exception -> block_241, exception -> block_247
      // Corpseflower: block_61:
         // Corpseflower: 341: aload 4
         // Corpseflower: 343: bipush 0
         // Corpseflower: 344: aaload
         // Corpseflower: 345: ldc_w "ofAnimatedRedstone"
         // Corpseflower: 348: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 34b: ifeq 363
         // Corpseflower: targets: block_64, block_62, exception -> block_241, exception -> block_247
      // Corpseflower: block_62:
         // Corpseflower: 34e: aload 4
         // Corpseflower: 350: arraylength
         // Corpseflower: 351: bipush 2
         // Corpseflower: 352: if_icmplt 363
         // Corpseflower: targets: block_64, block_63, exception -> block_241, exception -> block_247
      // Corpseflower: block_63:
         // Corpseflower: 355: aload 0
         // Corpseflower: 356: aload 4
         // Corpseflower: 358: bipush 1
         // Corpseflower: 359: aaload
         // Corpseflower: 35a: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 35d: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 360: putfield net/minecraft/client/settings/GameSettings.ofAnimatedRedstone Z
         // Corpseflower: targets: block_64, exception -> block_241, exception -> block_247
      // Corpseflower: block_64:
         // Corpseflower: 363: aload 4
         // Corpseflower: 365: bipush 0
         // Corpseflower: 366: aaload
         // Corpseflower: 367: ldc_w "ofAnimatedExplosion"
         // Corpseflower: 36a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 36d: ifeq 385
         // Corpseflower: targets: block_67, block_65, exception -> block_241, exception -> block_247
      // Corpseflower: block_65:
         // Corpseflower: 370: aload 4
         // Corpseflower: 372: arraylength
         // Corpseflower: 373: bipush 2
         // Corpseflower: 374: if_icmplt 385
         // Corpseflower: targets: block_67, block_66, exception -> block_241, exception -> block_247
      // Corpseflower: block_66:
         // Corpseflower: 377: aload 0
         // Corpseflower: 378: aload 4
         // Corpseflower: 37a: bipush 1
         // Corpseflower: 37b: aaload
         // Corpseflower: 37c: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 37f: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 382: putfield net/minecraft/client/settings/GameSettings.ofAnimatedExplosion Z
         // Corpseflower: targets: block_67, exception -> block_241, exception -> block_247
      // Corpseflower: block_67:
         // Corpseflower: 385: aload 4
         // Corpseflower: 387: bipush 0
         // Corpseflower: 388: aaload
         // Corpseflower: 389: ldc_w "ofAnimatedFlame"
         // Corpseflower: 38c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 38f: ifeq 3a7
         // Corpseflower: targets: block_70, block_68, exception -> block_241, exception -> block_247
      // Corpseflower: block_68:
         // Corpseflower: 392: aload 4
         // Corpseflower: 394: arraylength
         // Corpseflower: 395: bipush 2
         // Corpseflower: 396: if_icmplt 3a7
         // Corpseflower: targets: block_70, block_69, exception -> block_241, exception -> block_247
      // Corpseflower: block_69:
         // Corpseflower: 399: aload 0
         // Corpseflower: 39a: aload 4
         // Corpseflower: 39c: bipush 1
         // Corpseflower: 39d: aaload
         // Corpseflower: 39e: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 3a1: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 3a4: putfield net/minecraft/client/settings/GameSettings.ofAnimatedFlame Z
         // Corpseflower: targets: block_70, exception -> block_241, exception -> block_247
      // Corpseflower: block_70:
         // Corpseflower: 3a7: aload 4
         // Corpseflower: 3a9: bipush 0
         // Corpseflower: 3aa: aaload
         // Corpseflower: 3ab: ldc_w "ofAnimatedSmoke"
         // Corpseflower: 3ae: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3b1: ifeq 3c9
         // Corpseflower: targets: block_73, block_71, exception -> block_241, exception -> block_247
      // Corpseflower: block_71:
         // Corpseflower: 3b4: aload 4
         // Corpseflower: 3b6: arraylength
         // Corpseflower: 3b7: bipush 2
         // Corpseflower: 3b8: if_icmplt 3c9
         // Corpseflower: targets: block_73, block_72, exception -> block_241, exception -> block_247
      // Corpseflower: block_72:
         // Corpseflower: 3bb: aload 0
         // Corpseflower: 3bc: aload 4
         // Corpseflower: 3be: bipush 1
         // Corpseflower: 3bf: aaload
         // Corpseflower: 3c0: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 3c3: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 3c6: putfield net/minecraft/client/settings/GameSettings.ofAnimatedSmoke Z
         // Corpseflower: targets: block_73, exception -> block_241, exception -> block_247
      // Corpseflower: block_73:
         // Corpseflower: 3c9: aload 4
         // Corpseflower: 3cb: bipush 0
         // Corpseflower: 3cc: aaload
         // Corpseflower: 3cd: ldc_w "ofVoidParticles"
         // Corpseflower: 3d0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3d3: ifeq 3eb
         // Corpseflower: targets: block_76, block_74, exception -> block_241, exception -> block_247
      // Corpseflower: block_74:
         // Corpseflower: 3d6: aload 4
         // Corpseflower: 3d8: arraylength
         // Corpseflower: 3d9: bipush 2
         // Corpseflower: 3da: if_icmplt 3eb
         // Corpseflower: targets: block_76, block_75, exception -> block_241, exception -> block_247
      // Corpseflower: block_75:
         // Corpseflower: 3dd: aload 0
         // Corpseflower: 3de: aload 4
         // Corpseflower: 3e0: bipush 1
         // Corpseflower: 3e1: aaload
         // Corpseflower: 3e2: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 3e5: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 3e8: putfield net/minecraft/client/settings/GameSettings.ofVoidParticles Z
         // Corpseflower: targets: block_76, exception -> block_241, exception -> block_247
      // Corpseflower: block_76:
         // Corpseflower: 3eb: aload 4
         // Corpseflower: 3ed: bipush 0
         // Corpseflower: 3ee: aaload
         // Corpseflower: 3ef: ldc_w "ofWaterParticles"
         // Corpseflower: 3f2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 3f5: ifeq 40d
         // Corpseflower: targets: block_79, block_77, exception -> block_241, exception -> block_247
      // Corpseflower: block_77:
         // Corpseflower: 3f8: aload 4
         // Corpseflower: 3fa: arraylength
         // Corpseflower: 3fb: bipush 2
         // Corpseflower: 3fc: if_icmplt 40d
         // Corpseflower: targets: block_79, block_78, exception -> block_241, exception -> block_247
      // Corpseflower: block_78:
         // Corpseflower: 3ff: aload 0
         // Corpseflower: 400: aload 4
         // Corpseflower: 402: bipush 1
         // Corpseflower: 403: aaload
         // Corpseflower: 404: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 407: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 40a: putfield net/minecraft/client/settings/GameSettings.ofWaterParticles Z
         // Corpseflower: targets: block_79, exception -> block_241, exception -> block_247
      // Corpseflower: block_79:
         // Corpseflower: 40d: aload 4
         // Corpseflower: 40f: bipush 0
         // Corpseflower: 410: aaload
         // Corpseflower: 411: ldc_w "ofPortalParticles"
         // Corpseflower: 414: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 417: ifeq 42f
         // Corpseflower: targets: block_82, block_80, exception -> block_241, exception -> block_247
      // Corpseflower: block_80:
         // Corpseflower: 41a: aload 4
         // Corpseflower: 41c: arraylength
         // Corpseflower: 41d: bipush 2
         // Corpseflower: 41e: if_icmplt 42f
         // Corpseflower: targets: block_82, block_81, exception -> block_241, exception -> block_247
      // Corpseflower: block_81:
         // Corpseflower: 421: aload 0
         // Corpseflower: 422: aload 4
         // Corpseflower: 424: bipush 1
         // Corpseflower: 425: aaload
         // Corpseflower: 426: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 429: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 42c: putfield net/minecraft/client/settings/GameSettings.ofPortalParticles Z
         // Corpseflower: targets: block_82, exception -> block_241, exception -> block_247
      // Corpseflower: block_82:
         // Corpseflower: 42f: aload 4
         // Corpseflower: 431: bipush 0
         // Corpseflower: 432: aaload
         // Corpseflower: 433: ldc_w "ofPotionParticles"
         // Corpseflower: 436: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 439: ifeq 451
         // Corpseflower: targets: block_85, block_83, exception -> block_241, exception -> block_247
      // Corpseflower: block_83:
         // Corpseflower: 43c: aload 4
         // Corpseflower: 43e: arraylength
         // Corpseflower: 43f: bipush 2
         // Corpseflower: 440: if_icmplt 451
         // Corpseflower: targets: block_85, block_84, exception -> block_241, exception -> block_247
      // Corpseflower: block_84:
         // Corpseflower: 443: aload 0
         // Corpseflower: 444: aload 4
         // Corpseflower: 446: bipush 1
         // Corpseflower: 447: aaload
         // Corpseflower: 448: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 44b: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 44e: putfield net/minecraft/client/settings/GameSettings.ofPotionParticles Z
         // Corpseflower: targets: block_85, exception -> block_241, exception -> block_247
      // Corpseflower: block_85:
         // Corpseflower: 451: aload 4
         // Corpseflower: 453: bipush 0
         // Corpseflower: 454: aaload
         // Corpseflower: 455: ldc_w "ofFireworkParticles"
         // Corpseflower: 458: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 45b: ifeq 473
         // Corpseflower: targets: block_88, block_86, exception -> block_241, exception -> block_247
      // Corpseflower: block_86:
         // Corpseflower: 45e: aload 4
         // Corpseflower: 460: arraylength
         // Corpseflower: 461: bipush 2
         // Corpseflower: 462: if_icmplt 473
         // Corpseflower: targets: block_88, block_87, exception -> block_241, exception -> block_247
      // Corpseflower: block_87:
         // Corpseflower: 465: aload 0
         // Corpseflower: 466: aload 4
         // Corpseflower: 468: bipush 1
         // Corpseflower: 469: aaload
         // Corpseflower: 46a: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 46d: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 470: putfield net/minecraft/client/settings/GameSettings.ofFireworkParticles Z
         // Corpseflower: targets: block_88, exception -> block_241, exception -> block_247
      // Corpseflower: block_88:
         // Corpseflower: 473: aload 4
         // Corpseflower: 475: bipush 0
         // Corpseflower: 476: aaload
         // Corpseflower: 477: ldc_w "ofDrippingWaterLava"
         // Corpseflower: 47a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 47d: ifeq 495
         // Corpseflower: targets: block_91, block_89, exception -> block_241, exception -> block_247
      // Corpseflower: block_89:
         // Corpseflower: 480: aload 4
         // Corpseflower: 482: arraylength
         // Corpseflower: 483: bipush 2
         // Corpseflower: 484: if_icmplt 495
         // Corpseflower: targets: block_91, block_90, exception -> block_241, exception -> block_247
      // Corpseflower: block_90:
         // Corpseflower: 487: aload 0
         // Corpseflower: 488: aload 4
         // Corpseflower: 48a: bipush 1
         // Corpseflower: 48b: aaload
         // Corpseflower: 48c: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 48f: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 492: putfield net/minecraft/client/settings/GameSettings.ofDrippingWaterLava Z
         // Corpseflower: targets: block_91, exception -> block_241, exception -> block_247
      // Corpseflower: block_91:
         // Corpseflower: 495: aload 4
         // Corpseflower: 497: bipush 0
         // Corpseflower: 498: aaload
         // Corpseflower: 499: ldc_w "ofAnimatedTerrain"
         // Corpseflower: 49c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 49f: ifeq 4b7
         // Corpseflower: targets: block_94, block_92, exception -> block_241, exception -> block_247
      // Corpseflower: block_92:
         // Corpseflower: 4a2: aload 4
         // Corpseflower: 4a4: arraylength
         // Corpseflower: 4a5: bipush 2
         // Corpseflower: 4a6: if_icmplt 4b7
         // Corpseflower: targets: block_94, block_93, exception -> block_241, exception -> block_247
      // Corpseflower: block_93:
         // Corpseflower: 4a9: aload 0
         // Corpseflower: 4aa: aload 4
         // Corpseflower: 4ac: bipush 1
         // Corpseflower: 4ad: aaload
         // Corpseflower: 4ae: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 4b1: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 4b4: putfield net/minecraft/client/settings/GameSettings.ofAnimatedTerrain Z
         // Corpseflower: targets: block_94, exception -> block_241, exception -> block_247
      // Corpseflower: block_94:
         // Corpseflower: 4b7: aload 4
         // Corpseflower: 4b9: bipush 0
         // Corpseflower: 4ba: aaload
         // Corpseflower: 4bb: ldc_w "ofAnimatedTextures"
         // Corpseflower: 4be: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4c1: ifeq 4d9
         // Corpseflower: targets: block_97, block_95, exception -> block_241, exception -> block_247
      // Corpseflower: block_95:
         // Corpseflower: 4c4: aload 4
         // Corpseflower: 4c6: arraylength
         // Corpseflower: 4c7: bipush 2
         // Corpseflower: 4c8: if_icmplt 4d9
         // Corpseflower: targets: block_97, block_96, exception -> block_241, exception -> block_247
      // Corpseflower: block_96:
         // Corpseflower: 4cb: aload 0
         // Corpseflower: 4cc: aload 4
         // Corpseflower: 4ce: bipush 1
         // Corpseflower: 4cf: aaload
         // Corpseflower: 4d0: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 4d3: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 4d6: putfield net/minecraft/client/settings/GameSettings.ofAnimatedTextures Z
         // Corpseflower: targets: block_97, exception -> block_241, exception -> block_247
      // Corpseflower: block_97:
         // Corpseflower: 4d9: aload 4
         // Corpseflower: 4db: bipush 0
         // Corpseflower: 4dc: aaload
         // Corpseflower: 4dd: ldc_w "ofRainSplash"
         // Corpseflower: 4e0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 4e3: ifeq 4fb
         // Corpseflower: targets: block_100, block_98, exception -> block_241, exception -> block_247
      // Corpseflower: block_98:
         // Corpseflower: 4e6: aload 4
         // Corpseflower: 4e8: arraylength
         // Corpseflower: 4e9: bipush 2
         // Corpseflower: 4ea: if_icmplt 4fb
         // Corpseflower: targets: block_100, block_99, exception -> block_241, exception -> block_247
      // Corpseflower: block_99:
         // Corpseflower: 4ed: aload 0
         // Corpseflower: 4ee: aload 4
         // Corpseflower: 4f0: bipush 1
         // Corpseflower: 4f1: aaload
         // Corpseflower: 4f2: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 4f5: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 4f8: putfield net/minecraft/client/settings/GameSettings.ofRainSplash Z
         // Corpseflower: targets: block_100, exception -> block_241, exception -> block_247
      // Corpseflower: block_100:
         // Corpseflower: 4fb: aload 4
         // Corpseflower: 4fd: bipush 0
         // Corpseflower: 4fe: aaload
         // Corpseflower: 4ff: ldc_w "ofLagometer"
         // Corpseflower: 502: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 505: ifeq 51d
         // Corpseflower: targets: block_103, block_101, exception -> block_241, exception -> block_247
      // Corpseflower: block_101:
         // Corpseflower: 508: aload 4
         // Corpseflower: 50a: arraylength
         // Corpseflower: 50b: bipush 2
         // Corpseflower: 50c: if_icmplt 51d
         // Corpseflower: targets: block_103, block_102, exception -> block_241, exception -> block_247
      // Corpseflower: block_102:
         // Corpseflower: 50f: aload 0
         // Corpseflower: 510: aload 4
         // Corpseflower: 512: bipush 1
         // Corpseflower: 513: aaload
         // Corpseflower: 514: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 517: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 51a: putfield net/minecraft/client/settings/GameSettings.ofLagometer Z
         // Corpseflower: targets: block_103, exception -> block_241, exception -> block_247
      // Corpseflower: block_103:
         // Corpseflower: 51d: aload 4
         // Corpseflower: 51f: bipush 0
         // Corpseflower: 520: aaload
         // Corpseflower: 521: ldc_w "ofShowFps"
         // Corpseflower: 524: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 527: ifeq 53f
         // Corpseflower: targets: block_106, block_104, exception -> block_241, exception -> block_247
      // Corpseflower: block_104:
         // Corpseflower: 52a: aload 4
         // Corpseflower: 52c: arraylength
         // Corpseflower: 52d: bipush 2
         // Corpseflower: 52e: if_icmplt 53f
         // Corpseflower: targets: block_106, block_105, exception -> block_241, exception -> block_247
      // Corpseflower: block_105:
         // Corpseflower: 531: aload 0
         // Corpseflower: 532: aload 4
         // Corpseflower: 534: bipush 1
         // Corpseflower: 535: aaload
         // Corpseflower: 536: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 539: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 53c: putfield net/minecraft/client/settings/GameSettings.ofShowFps Z
         // Corpseflower: targets: block_106, exception -> block_241, exception -> block_247
      // Corpseflower: block_106:
         // Corpseflower: 53f: aload 4
         // Corpseflower: 541: bipush 0
         // Corpseflower: 542: aaload
         // Corpseflower: 543: ldc_w "ofAutoSaveTicks"
         // Corpseflower: 546: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 549: ifeq 571
         // Corpseflower: targets: block_109, block_107, exception -> block_241, exception -> block_247
      // Corpseflower: block_107:
         // Corpseflower: 54c: aload 4
         // Corpseflower: 54e: arraylength
         // Corpseflower: 54f: bipush 2
         // Corpseflower: 550: if_icmplt 571
         // Corpseflower: targets: block_109, block_108, exception -> block_241, exception -> block_247
      // Corpseflower: block_108:
         // Corpseflower: 553: aload 0
         // Corpseflower: 554: aload 4
         // Corpseflower: 556: bipush 1
         // Corpseflower: 557: aaload
         // Corpseflower: 558: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 55b: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 55e: putfield net/minecraft/client/settings/GameSettings.ofAutoSaveTicks I
         // Corpseflower: 561: aload 0
         // Corpseflower: 562: aload 0
         // Corpseflower: 563: getfield net/minecraft/client/settings/GameSettings.ofAutoSaveTicks I
         // Corpseflower: 566: bipush 40
         // Corpseflower: 568: ldc_w 40000
         // Corpseflower: 56b: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 56e: putfield net/minecraft/client/settings/GameSettings.ofAutoSaveTicks I
         // Corpseflower: targets: block_109, exception -> block_241, exception -> block_247
      // Corpseflower: block_109:
         // Corpseflower: 571: aload 4
         // Corpseflower: 573: bipush 0
         // Corpseflower: 574: aaload
         // Corpseflower: 575: ldc_w "ofBetterGrass"
         // Corpseflower: 578: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 57b: ifeq 5a0
         // Corpseflower: targets: block_112, block_110, exception -> block_241, exception -> block_247
      // Corpseflower: block_110:
         // Corpseflower: 57e: aload 4
         // Corpseflower: 580: arraylength
         // Corpseflower: 581: bipush 2
         // Corpseflower: 582: if_icmplt 5a0
         // Corpseflower: targets: block_112, block_111, exception -> block_241, exception -> block_247
      // Corpseflower: block_111:
         // Corpseflower: 585: aload 0
         // Corpseflower: 586: aload 4
         // Corpseflower: 588: bipush 1
         // Corpseflower: 589: aaload
         // Corpseflower: 58a: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 58d: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 590: putfield net/minecraft/client/settings/GameSettings.ofBetterGrass I
         // Corpseflower: 593: aload 0
         // Corpseflower: 594: aload 0
         // Corpseflower: 595: getfield net/minecraft/client/settings/GameSettings.ofBetterGrass I
         // Corpseflower: 598: bipush 1
         // Corpseflower: 599: bipush 3
         // Corpseflower: 59a: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 59d: putfield net/minecraft/client/settings/GameSettings.ofBetterGrass I
         // Corpseflower: targets: block_112, exception -> block_241, exception -> block_247
      // Corpseflower: block_112:
         // Corpseflower: 5a0: aload 4
         // Corpseflower: 5a2: bipush 0
         // Corpseflower: 5a3: aaload
         // Corpseflower: 5a4: ldc_w "ofConnectedTextures"
         // Corpseflower: 5a7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5aa: ifeq 5cf
         // Corpseflower: targets: block_115, block_113, exception -> block_241, exception -> block_247
      // Corpseflower: block_113:
         // Corpseflower: 5ad: aload 4
         // Corpseflower: 5af: arraylength
         // Corpseflower: 5b0: bipush 2
         // Corpseflower: 5b1: if_icmplt 5cf
         // Corpseflower: targets: block_115, block_114, exception -> block_241, exception -> block_247
      // Corpseflower: block_114:
         // Corpseflower: 5b4: aload 0
         // Corpseflower: 5b5: aload 4
         // Corpseflower: 5b7: bipush 1
         // Corpseflower: 5b8: aaload
         // Corpseflower: 5b9: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 5bc: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 5bf: putfield net/minecraft/client/settings/GameSettings.ofConnectedTextures I
         // Corpseflower: 5c2: aload 0
         // Corpseflower: 5c3: aload 0
         // Corpseflower: 5c4: getfield net/minecraft/client/settings/GameSettings.ofConnectedTextures I
         // Corpseflower: 5c7: bipush 1
         // Corpseflower: 5c8: bipush 3
         // Corpseflower: 5c9: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 5cc: putfield net/minecraft/client/settings/GameSettings.ofConnectedTextures I
         // Corpseflower: targets: block_115, exception -> block_241, exception -> block_247
      // Corpseflower: block_115:
         // Corpseflower: 5cf: aload 4
         // Corpseflower: 5d1: bipush 0
         // Corpseflower: 5d2: aaload
         // Corpseflower: 5d3: ldc_w "ofWeather"
         // Corpseflower: 5d6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5d9: ifeq 5f1
         // Corpseflower: targets: block_118, block_116, exception -> block_241, exception -> block_247
      // Corpseflower: block_116:
         // Corpseflower: 5dc: aload 4
         // Corpseflower: 5de: arraylength
         // Corpseflower: 5df: bipush 2
         // Corpseflower: 5e0: if_icmplt 5f1
         // Corpseflower: targets: block_118, block_117, exception -> block_241, exception -> block_247
      // Corpseflower: block_117:
         // Corpseflower: 5e3: aload 0
         // Corpseflower: 5e4: aload 4
         // Corpseflower: 5e6: bipush 1
         // Corpseflower: 5e7: aaload
         // Corpseflower: 5e8: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 5eb: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 5ee: putfield net/minecraft/client/settings/GameSettings.ofWeather Z
         // Corpseflower: targets: block_118, exception -> block_241, exception -> block_247
      // Corpseflower: block_118:
         // Corpseflower: 5f1: aload 4
         // Corpseflower: 5f3: bipush 0
         // Corpseflower: 5f4: aaload
         // Corpseflower: 5f5: ldc_w "ofSky"
         // Corpseflower: 5f8: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 5fb: ifeq 613
         // Corpseflower: targets: block_121, block_119, exception -> block_241, exception -> block_247
      // Corpseflower: block_119:
         // Corpseflower: 5fe: aload 4
         // Corpseflower: 600: arraylength
         // Corpseflower: 601: bipush 2
         // Corpseflower: 602: if_icmplt 613
         // Corpseflower: targets: block_121, block_120, exception -> block_241, exception -> block_247
      // Corpseflower: block_120:
         // Corpseflower: 605: aload 0
         // Corpseflower: 606: aload 4
         // Corpseflower: 608: bipush 1
         // Corpseflower: 609: aaload
         // Corpseflower: 60a: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 60d: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 610: putfield net/minecraft/client/settings/GameSettings.ofSky Z
         // Corpseflower: targets: block_121, exception -> block_241, exception -> block_247
      // Corpseflower: block_121:
         // Corpseflower: 613: aload 4
         // Corpseflower: 615: bipush 0
         // Corpseflower: 616: aaload
         // Corpseflower: 617: ldc_w "ofStars"
         // Corpseflower: 61a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 61d: ifeq 635
         // Corpseflower: targets: block_124, block_122, exception -> block_241, exception -> block_247
      // Corpseflower: block_122:
         // Corpseflower: 620: aload 4
         // Corpseflower: 622: arraylength
         // Corpseflower: 623: bipush 2
         // Corpseflower: 624: if_icmplt 635
         // Corpseflower: targets: block_124, block_123, exception -> block_241, exception -> block_247
      // Corpseflower: block_123:
         // Corpseflower: 627: aload 0
         // Corpseflower: 628: aload 4
         // Corpseflower: 62a: bipush 1
         // Corpseflower: 62b: aaload
         // Corpseflower: 62c: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 62f: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 632: putfield net/minecraft/client/settings/GameSettings.ofStars Z
         // Corpseflower: targets: block_124, exception -> block_241, exception -> block_247
      // Corpseflower: block_124:
         // Corpseflower: 635: aload 4
         // Corpseflower: 637: bipush 0
         // Corpseflower: 638: aaload
         // Corpseflower: 639: ldc_w "ofSunMoon"
         // Corpseflower: 63c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 63f: ifeq 657
         // Corpseflower: targets: block_127, block_125, exception -> block_241, exception -> block_247
      // Corpseflower: block_125:
         // Corpseflower: 642: aload 4
         // Corpseflower: 644: arraylength
         // Corpseflower: 645: bipush 2
         // Corpseflower: 646: if_icmplt 657
         // Corpseflower: targets: block_127, block_126, exception -> block_241, exception -> block_247
      // Corpseflower: block_126:
         // Corpseflower: 649: aload 0
         // Corpseflower: 64a: aload 4
         // Corpseflower: 64c: bipush 1
         // Corpseflower: 64d: aaload
         // Corpseflower: 64e: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 651: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 654: putfield net/minecraft/client/settings/GameSettings.ofSunMoon Z
         // Corpseflower: targets: block_127, exception -> block_241, exception -> block_247
      // Corpseflower: block_127:
         // Corpseflower: 657: aload 4
         // Corpseflower: 659: bipush 0
         // Corpseflower: 65a: aaload
         // Corpseflower: 65b: ldc_w "ofVignette"
         // Corpseflower: 65e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 661: ifeq 686
         // Corpseflower: targets: block_130, block_128, exception -> block_241, exception -> block_247
      // Corpseflower: block_128:
         // Corpseflower: 664: aload 4
         // Corpseflower: 666: arraylength
         // Corpseflower: 667: bipush 2
         // Corpseflower: 668: if_icmplt 686
         // Corpseflower: targets: block_130, block_129, exception -> block_241, exception -> block_247
      // Corpseflower: block_129:
         // Corpseflower: 66b: aload 0
         // Corpseflower: 66c: aload 4
         // Corpseflower: 66e: bipush 1
         // Corpseflower: 66f: aaload
         // Corpseflower: 670: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 673: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 676: putfield net/minecraft/client/settings/GameSettings.ofVignette I
         // Corpseflower: 679: aload 0
         // Corpseflower: 67a: aload 0
         // Corpseflower: 67b: getfield net/minecraft/client/settings/GameSettings.ofVignette I
         // Corpseflower: 67e: bipush 0
         // Corpseflower: 67f: bipush 2
         // Corpseflower: 680: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 683: putfield net/minecraft/client/settings/GameSettings.ofVignette I
         // Corpseflower: targets: block_130, exception -> block_241, exception -> block_247
      // Corpseflower: block_130:
         // Corpseflower: 686: aload 4
         // Corpseflower: 688: bipush 0
         // Corpseflower: 689: aaload
         // Corpseflower: 68a: ldc_w "ofChunkUpdates"
         // Corpseflower: 68d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 690: ifeq 6b5
         // Corpseflower: targets: block_133, block_131, exception -> block_241, exception -> block_247
      // Corpseflower: block_131:
         // Corpseflower: 693: aload 4
         // Corpseflower: 695: arraylength
         // Corpseflower: 696: bipush 2
         // Corpseflower: 697: if_icmplt 6b5
         // Corpseflower: targets: block_133, block_132, exception -> block_241, exception -> block_247
      // Corpseflower: block_132:
         // Corpseflower: 69a: aload 0
         // Corpseflower: 69b: aload 4
         // Corpseflower: 69d: bipush 1
         // Corpseflower: 69e: aaload
         // Corpseflower: 69f: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 6a2: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 6a5: putfield net/minecraft/client/settings/GameSettings.ofChunkUpdates I
         // Corpseflower: 6a8: aload 0
         // Corpseflower: 6a9: aload 0
         // Corpseflower: 6aa: getfield net/minecraft/client/settings/GameSettings.ofChunkUpdates I
         // Corpseflower: 6ad: bipush 1
         // Corpseflower: 6ae: bipush 5
         // Corpseflower: 6af: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 6b2: putfield net/minecraft/client/settings/GameSettings.ofChunkUpdates I
         // Corpseflower: targets: block_133, exception -> block_241, exception -> block_247
      // Corpseflower: block_133:
         // Corpseflower: 6b5: aload 4
         // Corpseflower: 6b7: bipush 0
         // Corpseflower: 6b8: aaload
         // Corpseflower: 6b9: ldc_w "ofChunkUpdatesDynamic"
         // Corpseflower: 6bc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6bf: ifeq 6d7
         // Corpseflower: targets: block_136, block_134, exception -> block_241, exception -> block_247
      // Corpseflower: block_134:
         // Corpseflower: 6c2: aload 4
         // Corpseflower: 6c4: arraylength
         // Corpseflower: 6c5: bipush 2
         // Corpseflower: 6c6: if_icmplt 6d7
         // Corpseflower: targets: block_136, block_135, exception -> block_241, exception -> block_247
      // Corpseflower: block_135:
         // Corpseflower: 6c9: aload 0
         // Corpseflower: 6ca: aload 4
         // Corpseflower: 6cc: bipush 1
         // Corpseflower: 6cd: aaload
         // Corpseflower: 6ce: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 6d1: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 6d4: putfield net/minecraft/client/settings/GameSettings.ofChunkUpdatesDynamic Z
         // Corpseflower: targets: block_136, exception -> block_241, exception -> block_247
      // Corpseflower: block_136:
         // Corpseflower: 6d7: aload 4
         // Corpseflower: 6d9: bipush 0
         // Corpseflower: 6da: aaload
         // Corpseflower: 6db: ldc_w "ofTime"
         // Corpseflower: 6de: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6e1: ifeq 706
         // Corpseflower: targets: block_139, block_137, exception -> block_241, exception -> block_247
      // Corpseflower: block_137:
         // Corpseflower: 6e4: aload 4
         // Corpseflower: 6e6: arraylength
         // Corpseflower: 6e7: bipush 2
         // Corpseflower: 6e8: if_icmplt 706
         // Corpseflower: targets: block_139, block_138, exception -> block_241, exception -> block_247
      // Corpseflower: block_138:
         // Corpseflower: 6eb: aload 0
         // Corpseflower: 6ec: aload 4
         // Corpseflower: 6ee: bipush 1
         // Corpseflower: 6ef: aaload
         // Corpseflower: 6f0: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 6f3: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 6f6: putfield net/minecraft/client/settings/GameSettings.ofTime I
         // Corpseflower: 6f9: aload 0
         // Corpseflower: 6fa: aload 0
         // Corpseflower: 6fb: getfield net/minecraft/client/settings/GameSettings.ofTime I
         // Corpseflower: 6fe: bipush 0
         // Corpseflower: 6ff: bipush 2
         // Corpseflower: 700: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 703: putfield net/minecraft/client/settings/GameSettings.ofTime I
         // Corpseflower: targets: block_139, exception -> block_241, exception -> block_247
      // Corpseflower: block_139:
         // Corpseflower: 706: aload 4
         // Corpseflower: 708: bipush 0
         // Corpseflower: 709: aaload
         // Corpseflower: 70a: ldc_w "ofClearWater"
         // Corpseflower: 70d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 710: ifeq 72c
         // Corpseflower: targets: block_142, block_140, exception -> block_241, exception -> block_247
      // Corpseflower: block_140:
         // Corpseflower: 713: aload 4
         // Corpseflower: 715: arraylength
         // Corpseflower: 716: bipush 2
         // Corpseflower: 717: if_icmplt 72c
         // Corpseflower: targets: block_142, block_141, exception -> block_241, exception -> block_247
      // Corpseflower: block_141:
         // Corpseflower: 71a: aload 0
         // Corpseflower: 71b: aload 4
         // Corpseflower: 71d: bipush 1
         // Corpseflower: 71e: aaload
         // Corpseflower: 71f: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 722: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 725: putfield net/minecraft/client/settings/GameSettings.ofClearWater Z
         // Corpseflower: 728: aload 0
         // Corpseflower: 729: invokespecial net/minecraft/client/settings/GameSettings.updateWaterOpacity ()V
         // Corpseflower: targets: block_142, exception -> block_241, exception -> block_247
      // Corpseflower: block_142:
         // Corpseflower: 72c: aload 4
         // Corpseflower: 72e: bipush 0
         // Corpseflower: 72f: aaload
         // Corpseflower: 730: ldc_w "ofAaLevel"
         // Corpseflower: 733: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 736: ifeq 75c
         // Corpseflower: targets: block_145, block_143, exception -> block_241, exception -> block_247
      // Corpseflower: block_143:
         // Corpseflower: 739: aload 4
         // Corpseflower: 73b: arraylength
         // Corpseflower: 73c: bipush 2
         // Corpseflower: 73d: if_icmplt 75c
         // Corpseflower: targets: block_145, block_144, exception -> block_241, exception -> block_247
      // Corpseflower: block_144:
         // Corpseflower: 740: aload 0
         // Corpseflower: 741: aload 4
         // Corpseflower: 743: bipush 1
         // Corpseflower: 744: aaload
         // Corpseflower: 745: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 748: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 74b: putfield net/minecraft/client/settings/GameSettings.ofAaLevel I
         // Corpseflower: 74e: aload 0
         // Corpseflower: 74f: aload 0
         // Corpseflower: 750: getfield net/minecraft/client/settings/GameSettings.ofAaLevel I
         // Corpseflower: 753: bipush 0
         // Corpseflower: 754: bipush 16
         // Corpseflower: 756: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 759: putfield net/minecraft/client/settings/GameSettings.ofAaLevel I
         // Corpseflower: targets: block_145, exception -> block_241, exception -> block_247
      // Corpseflower: block_145:
         // Corpseflower: 75c: aload 4
         // Corpseflower: 75e: bipush 0
         // Corpseflower: 75f: aaload
         // Corpseflower: 760: ldc_w "ofAfLevel"
         // Corpseflower: 763: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 766: ifeq 78c
         // Corpseflower: targets: block_148, block_146, exception -> block_241, exception -> block_247
      // Corpseflower: block_146:
         // Corpseflower: 769: aload 4
         // Corpseflower: 76b: arraylength
         // Corpseflower: 76c: bipush 2
         // Corpseflower: 76d: if_icmplt 78c
         // Corpseflower: targets: block_148, block_147, exception -> block_241, exception -> block_247
      // Corpseflower: block_147:
         // Corpseflower: 770: aload 0
         // Corpseflower: 771: aload 4
         // Corpseflower: 773: bipush 1
         // Corpseflower: 774: aaload
         // Corpseflower: 775: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: 778: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: 77b: putfield net/minecraft/client/settings/GameSettings.ofAfLevel I
         // Corpseflower: 77e: aload 0
         // Corpseflower: 77f: aload 0
         // Corpseflower: 780: getfield net/minecraft/client/settings/GameSettings.ofAfLevel I
         // Corpseflower: 783: bipush 1
         // Corpseflower: 784: bipush 16
         // Corpseflower: 786: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: 789: putfield net/minecraft/client/settings/GameSettings.ofAfLevel I
         // Corpseflower: targets: block_148, exception -> block_241, exception -> block_247
      // Corpseflower: block_148:
         // Corpseflower: 78c: aload 4
         // Corpseflower: 78e: bipush 0
         // Corpseflower: 78f: aaload
         // Corpseflower: 790: ldc_w "ofProfiler"
         // Corpseflower: 793: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 796: ifeq 7ae
         // Corpseflower: targets: block_151, block_149, exception -> block_241, exception -> block_247
      // Corpseflower: block_149:
         // Corpseflower: 799: aload 4
         // Corpseflower: 79b: arraylength
         // Corpseflower: 79c: bipush 2
         // Corpseflower: 79d: if_icmplt 7ae
         // Corpseflower: targets: block_151, block_150, exception -> block_241, exception -> block_247
      // Corpseflower: block_150:
         // Corpseflower: 7a0: aload 0
         // Corpseflower: 7a1: aload 4
         // Corpseflower: 7a3: bipush 1
         // Corpseflower: 7a4: aaload
         // Corpseflower: 7a5: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 7a8: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 7ab: putfield net/minecraft/client/settings/GameSettings.ofProfiler Z
         // Corpseflower: targets: block_151, exception -> block_241, exception -> block_247
      // Corpseflower: block_151:
         // Corpseflower: 7ae: aload 4
         // Corpseflower: 7b0: bipush 0
         // Corpseflower: 7b1: aaload
         // Corpseflower: 7b2: ldc_w "ofBetterSnow"
         // Corpseflower: 7b5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 7b8: ifeq 7d0
         // Corpseflower: targets: block_154, block_152, exception -> block_241, exception -> block_247
      // Corpseflower: block_152:
         // Corpseflower: 7bb: aload 4
         // Corpseflower: 7bd: arraylength
         // Corpseflower: 7be: bipush 2
         // Corpseflower: 7bf: if_icmplt 7d0
         // Corpseflower: targets: block_154, block_153, exception -> block_241, exception -> block_247
      // Corpseflower: block_153:
         // Corpseflower: 7c2: aload 0
         // Corpseflower: 7c3: aload 4
         // Corpseflower: 7c5: bipush 1
         // Corpseflower: 7c6: aaload
         // Corpseflower: 7c7: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 7ca: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 7cd: putfield net/minecraft/client/settings/GameSettings.ofBetterSnow Z
         // Corpseflower: targets: block_154, exception -> block_241, exception -> block_247
      // Corpseflower: block_154:
         // Corpseflower: 7d0: aload 4
         // Corpseflower: 7d2: bipush 0
         // Corpseflower: 7d3: aaload
         // Corpseflower: 7d4: ldc_w "ofSwampColors"
         // Corpseflower: 7d7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 7da: ifeq 7f2
         // Corpseflower: targets: block_157, block_155, exception -> block_241, exception -> block_247
      // Corpseflower: block_155:
         // Corpseflower: 7dd: aload 4
         // Corpseflower: 7df: arraylength
         // Corpseflower: 7e0: bipush 2
         // Corpseflower: 7e1: if_icmplt 7f2
         // Corpseflower: targets: block_157, block_156, exception -> block_241, exception -> block_247
      // Corpseflower: block_156:
         // Corpseflower: 7e4: aload 0
         // Corpseflower: 7e5: aload 4
         // Corpseflower: 7e7: bipush 1
         // Corpseflower: 7e8: aaload
         // Corpseflower: 7e9: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 7ec: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 7ef: putfield net/minecraft/client/settings/GameSettings.ofSwampColors Z
         // Corpseflower: targets: block_157, exception -> block_241, exception -> block_247
      // Corpseflower: block_157:
         // Corpseflower: 7f2: aload 4
         // Corpseflower: 7f4: bipush 0
         // Corpseflower: 7f5: aaload
         // Corpseflower: 7f6: ldc_w "ofRandomEntities"
         // Corpseflower: 7f9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 7fc: ifeq 814
         // Corpseflower: targets: block_160, block_158, exception -> block_241, exception -> block_247
      // Corpseflower: block_158:
         // Corpseflower: 7ff: aload 4
         // Corpseflower: 801: arraylength
         // Corpseflower: 802: bipush 2
         // Corpseflower: 803: if_icmplt 814
         // Corpseflower: targets: block_160, block_159, exception -> block_241, exception -> block_247
      // Corpseflower: block_159:
         // Corpseflower: 806: aload 0
         // Corpseflower: 807: aload 4
         // Corpseflower: 809: bipush 1
         // Corpseflower: 80a: aaload
         // Corpseflower: 80b: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 80e: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 811: putfield net/minecraft/client/settings/GameSettings.ofRandomEntities Z
         // Corpseflower: targets: block_160, exception -> block_241, exception -> block_247
      // Corpseflower: block_160:
         // Corpseflower: 814: aload 4
         // Corpseflower: 816: bipush 0
         // Corpseflower: 817: aaload
         // Corpseflower: 818: ldc_w "ofSmoothBiomes"
         // Corpseflower: 81b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 81e: ifeq 836
         // Corpseflower: targets: block_163, block_161, exception -> block_241, exception -> block_247
      // Corpseflower: block_161:
         // Corpseflower: 821: aload 4
         // Corpseflower: 823: arraylength
         // Corpseflower: 824: bipush 2
         // Corpseflower: 825: if_icmplt 836
         // Corpseflower: targets: block_163, block_162, exception -> block_241, exception -> block_247
      // Corpseflower: block_162:
         // Corpseflower: 828: aload 0
         // Corpseflower: 829: aload 4
         // Corpseflower: 82b: bipush 1
         // Corpseflower: 82c: aaload
         // Corpseflower: 82d: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 830: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 833: putfield net/minecraft/client/settings/GameSettings.ofSmoothBiomes Z
         // Corpseflower: targets: block_163, exception -> block_241, exception -> block_247
      // Corpseflower: block_163:
         // Corpseflower: 836: aload 4
         // Corpseflower: 838: bipush 0
         // Corpseflower: 839: aaload
         // Corpseflower: 83a: ldc_w "ofCustomFonts"
         // Corpseflower: 83d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 840: ifeq 858
         // Corpseflower: targets: block_166, block_164, exception -> block_241, exception -> block_247
      // Corpseflower: block_164:
         // Corpseflower: 843: aload 4
         // Corpseflower: 845: arraylength
         // Corpseflower: 846: bipush 2
         // Corpseflower: 847: if_icmplt 858
         // Corpseflower: targets: block_166, block_165, exception -> block_241, exception -> block_247
      // Corpseflower: block_165:
         // Corpseflower: 84a: aload 0
         // Corpseflower: 84b: aload 4
         // Corpseflower: 84d: bipush 1
         // Corpseflower: 84e: aaload
         // Corpseflower: 84f: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 852: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 855: putfield net/minecraft/client/settings/GameSettings.ofCustomFonts Z
         // Corpseflower: targets: block_166, exception -> block_241, exception -> block_247
      // Corpseflower: block_166:
         // Corpseflower: 858: aload 4
         // Corpseflower: 85a: bipush 0
         // Corpseflower: 85b: aaload
         // Corpseflower: 85c: ldc_w "ofCustomColors"
         // Corpseflower: 85f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 862: ifeq 87a
         // Corpseflower: targets: block_169, block_167, exception -> block_241, exception -> block_247
      // Corpseflower: block_167:
         // Corpseflower: 865: aload 4
         // Corpseflower: 867: arraylength
         // Corpseflower: 868: bipush 2
         // Corpseflower: 869: if_icmplt 87a
         // Corpseflower: targets: block_169, block_168, exception -> block_241, exception -> block_247
      // Corpseflower: block_168:
         // Corpseflower: 86c: aload 0
         // Corpseflower: 86d: aload 4
         // Corpseflower: 86f: bipush 1
         // Corpseflower: 870: aaload
         // Corpseflower: 871: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 874: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 877: putfield net/minecraft/client/settings/GameSettings.ofCustomColors Z
         // Corpseflower: targets: block_169, exception -> block_241, exception -> block_247
      // Corpseflower: block_169:
         // Corpseflower: 87a: aload 4
         // Corpseflower: 87c: bipush 0
         // Corpseflower: 87d: aaload
         // Corpseflower: 87e: ldc_w "ofCustomItems"
         // Corpseflower: 881: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 884: ifeq 89c
         // Corpseflower: targets: block_172, block_170, exception -> block_241, exception -> block_247
      // Corpseflower: block_170:
         // Corpseflower: 887: aload 4
         // Corpseflower: 889: arraylength
         // Corpseflower: 88a: bipush 2
         // Corpseflower: 88b: if_icmplt 89c
         // Corpseflower: targets: block_172, block_171, exception -> block_241, exception -> block_247
      // Corpseflower: block_171:
         // Corpseflower: 88e: aload 0
         // Corpseflower: 88f: aload 4
         // Corpseflower: 891: bipush 1
         // Corpseflower: 892: aaload
         // Corpseflower: 893: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 896: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 899: putfield net/minecraft/client/settings/GameSettings.ofCustomItems Z
         // Corpseflower: targets: block_172, exception -> block_241, exception -> block_247
      // Corpseflower: block_172:
         // Corpseflower: 89c: aload 4
         // Corpseflower: 89e: bipush 0
         // Corpseflower: 89f: aaload
         // Corpseflower: 8a0: ldc_w "ofCustomSky"
         // Corpseflower: 8a3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 8a6: ifeq 8be
         // Corpseflower: targets: block_175, block_173, exception -> block_241, exception -> block_247
      // Corpseflower: block_173:
         // Corpseflower: 8a9: aload 4
         // Corpseflower: 8ab: arraylength
         // Corpseflower: 8ac: bipush 2
         // Corpseflower: 8ad: if_icmplt 8be
         // Corpseflower: targets: block_175, block_174, exception -> block_241, exception -> block_247
      // Corpseflower: block_174:
         // Corpseflower: 8b0: aload 0
         // Corpseflower: 8b1: aload 4
         // Corpseflower: 8b3: bipush 1
         // Corpseflower: 8b4: aaload
         // Corpseflower: 8b5: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 8b8: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 8bb: putfield net/minecraft/client/settings/GameSettings.ofCustomSky Z
         // Corpseflower: targets: block_175, exception -> block_241, exception -> block_247
      // Corpseflower: block_175:
         // Corpseflower: 8be: aload 4
         // Corpseflower: 8c0: bipush 0
         // Corpseflower: 8c1: aaload
         // Corpseflower: 8c2: ldc_w "ofShowCapes"
         // Corpseflower: 8c5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 8c8: ifeq 8e0
         // Corpseflower: targets: block_178, block_176, exception -> block_241, exception -> block_247
      // Corpseflower: block_176:
         // Corpseflower: 8cb: aload 4
         // Corpseflower: 8cd: arraylength
         // Corpseflower: 8ce: bipush 2
         // Corpseflower: 8cf: if_icmplt 8e0
         // Corpseflower: targets: block_178, block_177, exception -> block_241, exception -> block_247
      // Corpseflower: block_177:
         // Corpseflower: 8d2: aload 0
         // Corpseflower: 8d3: aload 4
         // Corpseflower: 8d5: bipush 1
         // Corpseflower: 8d6: aaload
         // Corpseflower: 8d7: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 8da: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 8dd: putfield net/minecraft/client/settings/GameSettings.ofShowCapes Z
         // Corpseflower: targets: block_178, exception -> block_241, exception -> block_247
      // Corpseflower: block_178:
         // Corpseflower: 8e0: aload 4
         // Corpseflower: 8e2: bipush 0
         // Corpseflower: 8e3: aaload
         // Corpseflower: 8e4: ldc_w "ofNaturalTextures"
         // Corpseflower: 8e7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 8ea: ifeq 902
         // Corpseflower: targets: block_181, block_179, exception -> block_241, exception -> block_247
      // Corpseflower: block_179:
         // Corpseflower: 8ed: aload 4
         // Corpseflower: 8ef: arraylength
         // Corpseflower: 8f0: bipush 2
         // Corpseflower: 8f1: if_icmplt 902
         // Corpseflower: targets: block_181, block_180, exception -> block_241, exception -> block_247
      // Corpseflower: block_180:
         // Corpseflower: 8f4: aload 0
         // Corpseflower: 8f5: aload 4
         // Corpseflower: 8f7: bipush 1
         // Corpseflower: 8f8: aaload
         // Corpseflower: 8f9: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 8fc: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 8ff: putfield net/minecraft/client/settings/GameSettings.ofNaturalTextures Z
         // Corpseflower: targets: block_181, exception -> block_241, exception -> block_247
      // Corpseflower: block_181:
         // Corpseflower: 902: aload 4
         // Corpseflower: 904: bipush 0
         // Corpseflower: 905: aaload
         // Corpseflower: 906: ldc_w "ofEmissiveTextures"
         // Corpseflower: 909: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 90c: ifeq 924
         // Corpseflower: targets: block_184, block_182, exception -> block_241, exception -> block_247
      // Corpseflower: block_182:
         // Corpseflower: 90f: aload 4
         // Corpseflower: 911: arraylength
         // Corpseflower: 912: bipush 2
         // Corpseflower: 913: if_icmplt 924
         // Corpseflower: targets: block_184, block_183, exception -> block_241, exception -> block_247
      // Corpseflower: block_183:
         // Corpseflower: 916: aload 0
         // Corpseflower: 917: aload 4
         // Corpseflower: 919: bipush 1
         // Corpseflower: 91a: aaload
         // Corpseflower: 91b: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 91e: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 921: putfield net/minecraft/client/settings/GameSettings.ofEmissiveTextures Z
         // Corpseflower: targets: block_184, exception -> block_241, exception -> block_247
      // Corpseflower: block_184:
         // Corpseflower: 924: aload 4
         // Corpseflower: 926: bipush 0
         // Corpseflower: 927: aaload
         // Corpseflower: 928: ldc_w "ofLazyChunkLoading"
         // Corpseflower: 92b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 92e: ifeq 946
         // Corpseflower: targets: block_187, block_185, exception -> block_241, exception -> block_247
      // Corpseflower: block_185:
         // Corpseflower: 931: aload 4
         // Corpseflower: 933: arraylength
         // Corpseflower: 934: bipush 2
         // Corpseflower: 935: if_icmplt 946
         // Corpseflower: targets: block_187, block_186, exception -> block_241, exception -> block_247
      // Corpseflower: block_186:
         // Corpseflower: 938: aload 0
         // Corpseflower: 939: aload 4
         // Corpseflower: 93b: bipush 1
         // Corpseflower: 93c: aaload
         // Corpseflower: 93d: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 940: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 943: putfield net/minecraft/client/settings/GameSettings.ofLazyChunkLoading Z
         // Corpseflower: targets: block_187, exception -> block_241, exception -> block_247
      // Corpseflower: block_187:
         // Corpseflower: 946: aload 4
         // Corpseflower: 948: bipush 0
         // Corpseflower: 949: aaload
         // Corpseflower: 94a: ldc_w "ofRenderRegions"
         // Corpseflower: 94d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 950: ifeq 968
         // Corpseflower: targets: block_190, block_188, exception -> block_241, exception -> block_247
      // Corpseflower: block_188:
         // Corpseflower: 953: aload 4
         // Corpseflower: 955: arraylength
         // Corpseflower: 956: bipush 2
         // Corpseflower: 957: if_icmplt 968
         // Corpseflower: targets: block_190, block_189, exception -> block_241, exception -> block_247
      // Corpseflower: block_189:
         // Corpseflower: 95a: aload 0
         // Corpseflower: 95b: aload 4
         // Corpseflower: 95d: bipush 1
         // Corpseflower: 95e: aaload
         // Corpseflower: 95f: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 962: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 965: putfield net/minecraft/client/settings/GameSettings.ofRenderRegions Z
         // Corpseflower: targets: block_190, exception -> block_241, exception -> block_247
      // Corpseflower: block_190:
         // Corpseflower: 968: aload 4
         // Corpseflower: 96a: bipush 0
         // Corpseflower: 96b: aaload
         // Corpseflower: 96c: ldc_w "ofChunkRenderer"
         // Corpseflower: 96f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 972: ifeq 996
         // Corpseflower: targets: block_196, block_191, exception -> block_241, exception -> block_247
      // Corpseflower: block_191:
         // Corpseflower: 975: aload 4
         // Corpseflower: 977: arraylength
         // Corpseflower: 978: bipush 2
         // Corpseflower: 979: if_icmplt 996
         // Corpseflower: targets: block_196, block_192, exception -> block_241, exception -> block_247
      // Corpseflower: block_192:
         // Corpseflower: 97c: aload 0
         // Corpseflower: 97d: ldc_w "legacy_optifine"
         // Corpseflower: 980: aload 4
         // Corpseflower: 982: bipush 1
         // Corpseflower: 983: aaload
         // Corpseflower: 984: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
         // Corpseflower: 987: ifeq 990
         // Corpseflower: targets: block_194, block_193, exception -> block_241, exception -> block_247
      // Corpseflower: block_193:
         // Corpseflower: 98a: ldc_w "legacy_optifine"
         // Corpseflower: targets: block_195
      // Corpseflower: block_194:
         // Corpseflower: 990: ldc_w "Nothirium"
         // Corpseflower: targets: block_195
      // Corpseflower: block_195:
         // Corpseflower: 993: putfield net/minecraft/client/settings/GameSettings.ofChunkRenderer Ljava/lang/String;
         // Corpseflower: targets: block_196, exception -> block_245, exception -> block_248
      // Corpseflower: block_196:
         // Corpseflower: 996: aload 4
         // Corpseflower: 998: bipush 0
         // Corpseflower: 999: aaload
         // Corpseflower: 99a: ldc_w "ofNothiriumBackend"
         // Corpseflower: 99d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 9a0: ifeq 9b2
         // Corpseflower: targets: block_199, block_197, exception -> block_246, exception -> block_249
      // Corpseflower: block_197:
         // Corpseflower: 9a3: aload 4
         // Corpseflower: 9a5: arraylength
         // Corpseflower: 9a6: bipush 2
         // Corpseflower: 9a7: if_icmplt 9b2
         // Corpseflower: targets: block_199, block_198, exception -> block_246, exception -> block_249
      // Corpseflower: block_198:
         // Corpseflower: 9aa: aload 0
         // Corpseflower: 9ab: aload 4
         // Corpseflower: 9ad: bipush 1
         // Corpseflower: 9ae: aaload
         // Corpseflower: 9af: putfield net/minecraft/client/settings/GameSettings.ofNothiriumBackend Ljava/lang/String;
         // Corpseflower: targets: block_199, exception -> block_246, exception -> block_249
      // Corpseflower: block_199:
         // Corpseflower: 9b2: aload 4
         // Corpseflower: 9b4: bipush 0
         // Corpseflower: 9b5: aaload
         // Corpseflower: 9b6: ldc_w "ofSmartAnimations"
         // Corpseflower: 9b9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 9bc: ifeq 9d4
         // Corpseflower: targets: block_202, block_200, exception -> block_246, exception -> block_249
      // Corpseflower: block_200:
         // Corpseflower: 9bf: aload 4
         // Corpseflower: 9c1: arraylength
         // Corpseflower: 9c2: bipush 2
         // Corpseflower: 9c3: if_icmplt 9d4
         // Corpseflower: targets: block_202, block_201, exception -> block_246, exception -> block_249
      // Corpseflower: block_201:
         // Corpseflower: 9c6: aload 0
         // Corpseflower: 9c7: aload 4
         // Corpseflower: 9c9: bipush 1
         // Corpseflower: 9ca: aaload
         // Corpseflower: 9cb: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 9ce: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 9d1: putfield net/minecraft/client/settings/GameSettings.ofSmartAnimations Z
         // Corpseflower: targets: block_202, exception -> block_246, exception -> block_249
      // Corpseflower: block_202:
         // Corpseflower: 9d4: aload 4
         // Corpseflower: 9d6: bipush 0
         // Corpseflower: 9d7: aaload
         // Corpseflower: 9d8: ldc_w "ofDynamicFov"
         // Corpseflower: 9db: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: 9de: ifeq 9f6
         // Corpseflower: targets: block_205, block_203, exception -> block_246, exception -> block_249
      // Corpseflower: block_203:
         // Corpseflower: 9e1: aload 4
         // Corpseflower: 9e3: arraylength
         // Corpseflower: 9e4: bipush 2
         // Corpseflower: 9e5: if_icmplt 9f6
         // Corpseflower: targets: block_205, block_204, exception -> block_246, exception -> block_249
      // Corpseflower: block_204:
         // Corpseflower: 9e8: aload 0
         // Corpseflower: 9e9: aload 4
         // Corpseflower: 9eb: bipush 1
         // Corpseflower: 9ec: aaload
         // Corpseflower: 9ed: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: 9f0: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 9f3: putfield net/minecraft/client/settings/GameSettings.ofDynamicFov Z
         // Corpseflower: targets: block_205, exception -> block_246, exception -> block_249
      // Corpseflower: block_205:
         // Corpseflower: 9f6: aload 4
         // Corpseflower: 9f8: bipush 0
         // Corpseflower: 9f9: aaload
         // Corpseflower: 9fa: ldc_w "ofAlternateBlocks"
         // Corpseflower: 9fd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: a00: ifeq a18
         // Corpseflower: targets: block_208, block_206, exception -> block_246, exception -> block_249
      // Corpseflower: block_206:
         // Corpseflower: a03: aload 4
         // Corpseflower: a05: arraylength
         // Corpseflower: a06: bipush 2
         // Corpseflower: a07: if_icmplt a18
         // Corpseflower: targets: block_208, block_207, exception -> block_246, exception -> block_249
      // Corpseflower: block_207:
         // Corpseflower: a0a: aload 0
         // Corpseflower: a0b: aload 4
         // Corpseflower: a0d: bipush 1
         // Corpseflower: a0e: aaload
         // Corpseflower: a0f: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: a12: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: a15: putfield net/minecraft/client/settings/GameSettings.ofAlternateBlocks Z
         // Corpseflower: targets: block_208, exception -> block_246, exception -> block_249
      // Corpseflower: block_208:
         // Corpseflower: a18: aload 4
         // Corpseflower: a1a: bipush 0
         // Corpseflower: a1b: aaload
         // Corpseflower: a1c: ldc_w "ofDynamicLights"
         // Corpseflower: a1f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: a22: ifeq a48
         // Corpseflower: targets: block_211, block_209, exception -> block_246, exception -> block_249
      // Corpseflower: block_209:
         // Corpseflower: a25: aload 4
         // Corpseflower: a27: arraylength
         // Corpseflower: a28: bipush 2
         // Corpseflower: a29: if_icmplt a48
         // Corpseflower: targets: block_211, block_210, exception -> block_246, exception -> block_249
      // Corpseflower: block_210:
         // Corpseflower: a2c: aload 0
         // Corpseflower: a2d: aload 4
         // Corpseflower: a2f: bipush 1
         // Corpseflower: a30: aaload
         // Corpseflower: a31: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: a34: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: a37: putfield net/minecraft/client/settings/GameSettings.ofDynamicLights I
         // Corpseflower: a3a: aload 0
         // Corpseflower: a3b: aload 0
         // Corpseflower: a3c: getfield net/minecraft/client/settings/GameSettings.ofDynamicLights I
         // Corpseflower: a3f: getstatic net/minecraft/client/settings/GameSettings.OF_DYNAMIC_LIGHTS [I
         // Corpseflower: a42: invokestatic net/minecraft/client/settings/GameSettings.limit (I[I)I
         // Corpseflower: a45: putfield net/minecraft/client/settings/GameSettings.ofDynamicLights I
         // Corpseflower: targets: block_211, exception -> block_246, exception -> block_249
      // Corpseflower: block_211:
         // Corpseflower: a48: aload 4
         // Corpseflower: a4a: bipush 0
         // Corpseflower: a4b: aaload
         // Corpseflower: a4c: ldc_w "ofScreenshotSize"
         // Corpseflower: a4f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: a52: ifeq a77
         // Corpseflower: targets: block_214, block_212, exception -> block_246, exception -> block_249
      // Corpseflower: block_212:
         // Corpseflower: a55: aload 4
         // Corpseflower: a57: arraylength
         // Corpseflower: a58: bipush 2
         // Corpseflower: a59: if_icmplt a77
         // Corpseflower: targets: block_214, block_213, exception -> block_246, exception -> block_249
      // Corpseflower: block_213:
         // Corpseflower: a5c: aload 0
         // Corpseflower: a5d: aload 4
         // Corpseflower: a5f: bipush 1
         // Corpseflower: a60: aaload
         // Corpseflower: a61: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: a64: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: a67: putfield net/minecraft/client/settings/GameSettings.ofScreenshotSize I
         // Corpseflower: a6a: aload 0
         // Corpseflower: a6b: aload 0
         // Corpseflower: a6c: getfield net/minecraft/client/settings/GameSettings.ofScreenshotSize I
         // Corpseflower: a6f: bipush 1
         // Corpseflower: a70: bipush 4
         // Corpseflower: a71: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: a74: putfield net/minecraft/client/settings/GameSettings.ofScreenshotSize I
         // Corpseflower: targets: block_214, exception -> block_246, exception -> block_249
      // Corpseflower: block_214:
         // Corpseflower: a77: aload 4
         // Corpseflower: a79: bipush 0
         // Corpseflower: a7a: aaload
         // Corpseflower: a7b: ldc_w "ofCustomEntityModels"
         // Corpseflower: a7e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: a81: ifeq a99
         // Corpseflower: targets: block_217, block_215, exception -> block_246, exception -> block_249
      // Corpseflower: block_215:
         // Corpseflower: a84: aload 4
         // Corpseflower: a86: arraylength
         // Corpseflower: a87: bipush 2
         // Corpseflower: a88: if_icmplt a99
         // Corpseflower: targets: block_217, block_216, exception -> block_246, exception -> block_249
      // Corpseflower: block_216:
         // Corpseflower: a8b: aload 0
         // Corpseflower: a8c: aload 4
         // Corpseflower: a8e: bipush 1
         // Corpseflower: a8f: aaload
         // Corpseflower: a90: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: a93: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: a96: putfield net/minecraft/client/settings/GameSettings.ofCustomEntityModels Z
         // Corpseflower: targets: block_217, exception -> block_246, exception -> block_249
      // Corpseflower: block_217:
         // Corpseflower: a99: aload 4
         // Corpseflower: a9b: bipush 0
         // Corpseflower: a9c: aaload
         // Corpseflower: a9d: ldc_w "ofCustomGuis"
         // Corpseflower: aa0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: aa3: ifeq abb
         // Corpseflower: targets: block_220, block_218, exception -> block_246, exception -> block_249
      // Corpseflower: block_218:
         // Corpseflower: aa6: aload 4
         // Corpseflower: aa8: arraylength
         // Corpseflower: aa9: bipush 2
         // Corpseflower: aaa: if_icmplt abb
         // Corpseflower: targets: block_220, block_219, exception -> block_246, exception -> block_249
      // Corpseflower: block_219:
         // Corpseflower: aad: aload 0
         // Corpseflower: aae: aload 4
         // Corpseflower: ab0: bipush 1
         // Corpseflower: ab1: aaload
         // Corpseflower: ab2: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: ab5: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: ab8: putfield net/minecraft/client/settings/GameSettings.ofCustomGuis Z
         // Corpseflower: targets: block_220, exception -> block_246, exception -> block_249
      // Corpseflower: block_220:
         // Corpseflower: abb: aload 4
         // Corpseflower: abd: bipush 0
         // Corpseflower: abe: aaload
         // Corpseflower: abf: ldc_w "ofShowGlErrors"
         // Corpseflower: ac2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: ac5: ifeq add
         // Corpseflower: targets: block_223, block_221, exception -> block_246, exception -> block_249
      // Corpseflower: block_221:
         // Corpseflower: ac8: aload 4
         // Corpseflower: aca: arraylength
         // Corpseflower: acb: bipush 2
         // Corpseflower: acc: if_icmplt add
         // Corpseflower: targets: block_223, block_222, exception -> block_246, exception -> block_249
      // Corpseflower: block_222:
         // Corpseflower: acf: aload 0
         // Corpseflower: ad0: aload 4
         // Corpseflower: ad2: bipush 1
         // Corpseflower: ad3: aaload
         // Corpseflower: ad4: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: ad7: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: ada: putfield net/minecraft/client/settings/GameSettings.ofShowGlErrors Z
         // Corpseflower: targets: block_223, exception -> block_246, exception -> block_249
      // Corpseflower: block_223:
         // Corpseflower: add: aload 4
         // Corpseflower: adf: bipush 0
         // Corpseflower: ae0: aaload
         // Corpseflower: ae1: ldc_w "ofFullscreenMode"
         // Corpseflower: ae4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: ae7: ifeq af9
         // Corpseflower: targets: block_226, block_224, exception -> block_246, exception -> block_249
      // Corpseflower: block_224:
         // Corpseflower: aea: aload 4
         // Corpseflower: aec: arraylength
         // Corpseflower: aed: bipush 2
         // Corpseflower: aee: if_icmplt af9
         // Corpseflower: targets: block_226, block_225, exception -> block_246, exception -> block_249
      // Corpseflower: block_225:
         // Corpseflower: af1: aload 0
         // Corpseflower: af2: aload 4
         // Corpseflower: af4: bipush 1
         // Corpseflower: af5: aaload
         // Corpseflower: af6: putfield net/minecraft/client/settings/GameSettings.ofFullscreenMode Ljava/lang/String;
         // Corpseflower: targets: block_226, exception -> block_246, exception -> block_249
      // Corpseflower: block_226:
         // Corpseflower: af9: aload 4
         // Corpseflower: afb: bipush 0
         // Corpseflower: afc: aaload
         // Corpseflower: afd: ldc_w "ofFastMath"
         // Corpseflower: b00: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: b03: ifeq b22
         // Corpseflower: targets: block_229, block_227, exception -> block_246, exception -> block_249
      // Corpseflower: block_227:
         // Corpseflower: b06: aload 4
         // Corpseflower: b08: arraylength
         // Corpseflower: b09: bipush 2
         // Corpseflower: b0a: if_icmplt b22
         // Corpseflower: targets: block_229, block_228, exception -> block_246, exception -> block_249
      // Corpseflower: block_228:
         // Corpseflower: b0d: aload 0
         // Corpseflower: b0e: aload 4
         // Corpseflower: b10: bipush 1
         // Corpseflower: b11: aaload
         // Corpseflower: b12: invokestatic java/lang/Boolean.valueOf (Ljava/lang/String;)Ljava/lang/Boolean;
         // Corpseflower: b15: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: b18: putfield net/minecraft/client/settings/GameSettings.ofFastMath Z
         // Corpseflower: b1b: aload 0
         // Corpseflower: b1c: getfield net/minecraft/client/settings/GameSettings.ofFastMath Z
         // Corpseflower: b1f: putstatic net/minecraft/util/MathHelper.fastMath Z
         // Corpseflower: targets: block_229, exception -> block_246, exception -> block_249
      // Corpseflower: block_229:
         // Corpseflower: b22: aload 4
         // Corpseflower: b24: bipush 0
         // Corpseflower: b25: aaload
         // Corpseflower: b26: ldc_w "ofTranslucentBlocks"
         // Corpseflower: b29: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: b2c: ifeq b51
         // Corpseflower: targets: block_232, block_230, exception -> block_246, exception -> block_249
      // Corpseflower: block_230:
         // Corpseflower: b2f: aload 4
         // Corpseflower: b31: arraylength
         // Corpseflower: b32: bipush 2
         // Corpseflower: b33: if_icmplt b51
         // Corpseflower: targets: block_232, block_231, exception -> block_246, exception -> block_249
      // Corpseflower: block_231:
         // Corpseflower: b36: aload 0
         // Corpseflower: b37: aload 4
         // Corpseflower: b39: bipush 1
         // Corpseflower: b3a: aaload
         // Corpseflower: b3b: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
         // Corpseflower: b3e: invokevirtual java/lang/Integer.intValue ()I
         // Corpseflower: b41: putfield net/minecraft/client/settings/GameSettings.ofTranslucentBlocks I
         // Corpseflower: b44: aload 0
         // Corpseflower: b45: aload 0
         // Corpseflower: b46: getfield net/minecraft/client/settings/GameSettings.ofTranslucentBlocks I
         // Corpseflower: b49: bipush 0
         // Corpseflower: b4a: bipush 2
         // Corpseflower: b4b: invokestatic net/minecraft/src/Config.limit (III)I
         // Corpseflower: b4e: putfield net/minecraft/client/settings/GameSettings.ofTranslucentBlocks I
         // Corpseflower: targets: block_232, exception -> block_246, exception -> block_249
      // Corpseflower: block_232:
         // Corpseflower: b51: aload 4
         // Corpseflower: b53: bipush 0
         // Corpseflower: b54: aaload
         // Corpseflower: b55: new java/lang/StringBuilder
         // Corpseflower: b58: dup
         // Corpseflower: b59: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: b5c: ldc_w "key_"
         // Corpseflower: b5f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: b62: aload 0
         // Corpseflower: b63: getfield net/minecraft/client/settings/GameSettings.ofKeyBindZoom Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: b66: invokevirtual net/minecraft/client/settings/KeyBinding.getKeyDescription ()Ljava/lang/String;
         // Corpseflower: b69: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: b6c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: b6f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // Corpseflower: b72: ifeq b83
         // Corpseflower: targets: block_6, block_233, exception -> block_246, exception -> block_249
      // Corpseflower: block_233:
         // Corpseflower: b75: aload 0
         // Corpseflower: b76: getfield net/minecraft/client/settings/GameSettings.ofKeyBindZoom Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: b79: aload 4
         // Corpseflower: b7b: bipush 1
         // Corpseflower: b7c: aaload
         // Corpseflower: b7d: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
         // Corpseflower: b80: invokevirtual net/minecraft/client/settings/KeyBinding.setKeyCode (I)V
         // Corpseflower: targets: block_6, exception -> block_246, exception -> block_249
      // Corpseflower: block_236:
         // Corpseflower: ba7: aload 0
         // Corpseflower: ba8: getfield net/minecraft/client/settings/GameSettings.keyBindings [Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: bab: bipush 1
         // Corpseflower: bac: anewarray 364
         // Corpseflower: baf: dup
         // Corpseflower: bb0: bipush 0
         // Corpseflower: bb1: aload 0
         // Corpseflower: bb2: getfield net/minecraft/client/settings/GameSettings.ofKeyBindZoom Lnet/minecraft/client/settings/KeyBinding;
         // Corpseflower: bb5: aastore
         // Corpseflower: bb6: invokestatic net/optifine/util/KeyUtils.fixKeyConflicts ([Lnet/minecraft/client/settings/KeyBinding;[Lnet/minecraft/client/settings/KeyBinding;)V
         // Corpseflower: bb9: invokestatic net/minecraft/client/settings/KeyBinding.resetKeyBindingArrayAndHash ()V
         // Corpseflower: targets: block_244, exception -> block_247
      // Corpseflower: block_239:
         // Corpseflower: bce: return
         // Corpseflower: targets: exit
      // Corpseflower: block_241:
         // Corpseflower: b86: astore 4
         // Corpseflower: b88: new java/lang/StringBuilder
         // Corpseflower: b8b: dup
         // Corpseflower: b8c: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: b8f: ldc_w "Skipping bad option: "
         // Corpseflower: b92: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: b95: aload 3
         // Corpseflower: b96: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: b99: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: b9c: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: b9f: aload 4
         // Corpseflower: ba1: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_6, exception -> block_247
      // Corpseflower: block_243:
         // Corpseflower: bc3: astore 1
         // Corpseflower: bc4: ldc_w "Failed to load options"
         // Corpseflower: bc7: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: bca: aload 1
         // Corpseflower: bcb: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_253
      // Corpseflower: block_244:
         // Corpseflower: bbc: aload 2
         // Corpseflower: bbd: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: targets: block_253
      // Corpseflower: block_245:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_6, exception -> block_243
      // Corpseflower: block_246:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Skipping bad option: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_6, exception -> block_243
      // Corpseflower: block_247:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_253
      // Corpseflower: block_248:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_253
      // Corpseflower: block_249:
         // Corpseflower: 0: astore 1
         // Corpseflower: 0: ldc_w "Failed to load options"
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual java/lang/Exception.printStackTrace ()V
         // Corpseflower: targets: block_253
      // Corpseflower: block_250:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 5
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_251, block_236, block_239
      // Corpseflower: block_251:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_252
      // Corpseflower: block_252:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 5
         // Corpseflower: targets: block_250
      // Corpseflower: block_253:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 5
         // Corpseflower: targets: block_250
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public void saveOfOptions() {
      PrintWriter var1;
      try {
         var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.optionsFileOF), "UTF-8"));
         var1.println("ofFogType:" + this.ofFogType);
         var1.println("ofFogStart:" + this.ofFogStart);
         var1.println("ofMipmapType:" + this.ofMipmapType);
         var1.println("ofOcclusionFancy:" + this.ofOcclusionFancy);
         var1.println("ofSmoothFps:" + this.ofSmoothFps);
         var1.println("ofSmoothWorld:" + this.ofSmoothWorld);
         var1.println("ofAoLevel:" + this.ofAoLevel);
         var1.println("ofClouds:" + this.ofClouds);
         var1.println("ofCloudsHeight:" + this.ofCloudsHeight);
         var1.println("ofTrees:" + this.ofTrees);
         var1.println("ofDroppedItems:" + this.ofDroppedItems);
         var1.println("ofRain:" + this.ofRain);
         var1.println("ofAnimatedWater:" + this.ofAnimatedWater);
         var1.println("ofAnimatedLava:" + this.ofAnimatedLava);
         var1.println("ofAnimatedFire:" + this.ofAnimatedFire);
         var1.println("ofAnimatedPortal:" + this.ofAnimatedPortal);
         var1.println("ofAnimatedRedstone:" + this.ofAnimatedRedstone);
         var1.println("ofAnimatedExplosion:" + this.ofAnimatedExplosion);
         var1.println("ofAnimatedFlame:" + this.ofAnimatedFlame);
         var1.println("ofAnimatedSmoke:" + this.ofAnimatedSmoke);
         var1.println("ofVoidParticles:" + this.ofVoidParticles);
         var1.println("ofWaterParticles:" + this.ofWaterParticles);
         var1.println("ofPortalParticles:" + this.ofPortalParticles);
         var1.println("ofPotionParticles:" + this.ofPotionParticles);
         var1.println("ofFireworkParticles:" + this.ofFireworkParticles);
         var1.println("ofDrippingWaterLava:" + this.ofDrippingWaterLava);
         var1.println("ofAnimatedTerrain:" + this.ofAnimatedTerrain);
         var1.println("ofAnimatedTextures:" + this.ofAnimatedTextures);
         var1.println("ofRainSplash:" + this.ofRainSplash);
         var1.println("ofLagometer:" + this.ofLagometer);
         var1.println("ofShowFps:" + this.ofShowFps);
         var1.println("ofAutoSaveTicks:" + this.ofAutoSaveTicks);
         var1.println("ofBetterGrass:" + this.ofBetterGrass);
         var1.println("ofConnectedTextures:" + this.ofConnectedTextures);
         var1.println("ofWeather:" + this.ofWeather);
         var1.println("ofSky:" + this.ofSky);
         var1.println("ofStars:" + this.ofStars);
         var1.println("ofSunMoon:" + this.ofSunMoon);
         var1.println("ofVignette:" + this.ofVignette);
         var1.println("ofChunkUpdates:" + this.ofChunkUpdates);
         var1.println("ofChunkUpdatesDynamic:" + this.ofChunkUpdatesDynamic);
         var1.println("ofTime:" + this.ofTime);
         var1.println("ofClearWater:" + this.ofClearWater);
         var1.println("ofAaLevel:" + this.ofAaLevel);
         var1.println("ofAfLevel:" + this.ofAfLevel);
         var1.println("ofProfiler:" + this.ofProfiler);
         var1.println("ofBetterSnow:" + this.ofBetterSnow);
         var1.println("ofSwampColors:" + this.ofSwampColors);
         var1.println("ofRandomEntities:" + this.ofRandomEntities);
         var1.println("ofSmoothBiomes:" + this.ofSmoothBiomes);
         var1.println("ofCustomFonts:" + this.ofCustomFonts);
         var1.println("ofCustomColors:" + this.ofCustomColors);
         var1.println("ofCustomItems:" + this.ofCustomItems);
         var1.println("ofCustomSky:" + this.ofCustomSky);
         var1.println("ofShowCapes:" + this.ofShowCapes);
         var1.println("ofNaturalTextures:" + this.ofNaturalTextures);
         var1.println("ofEmissiveTextures:" + this.ofEmissiveTextures);
         var1.println("ofLazyChunkLoading:" + this.ofLazyChunkLoading);
         var1.println("ofRenderRegions:" + this.ofRenderRegions);
         var1.println("ofChunkRenderer:" + this.ofChunkRenderer);
         var1.println("ofNothiriumBackend:" + this.ofNothiriumBackend);
         var1.println("ofSmartAnimations:" + this.ofSmartAnimations);
         var1.println("ofDynamicFov:" + this.ofDynamicFov);
         var1.println("ofAlternateBlocks:" + this.ofAlternateBlocks);
         var1.println("ofDynamicLights:" + this.ofDynamicLights);
         var1.println("ofScreenshotSize:" + this.ofScreenshotSize);
         var1.println("ofCustomEntityModels:" + this.ofCustomEntityModels);
         var1.println("ofCustomGuis:" + this.ofCustomGuis);
         var1.println("ofShowGlErrors:" + this.ofShowGlErrors);
         var1.println("ofFullscreenMode:" + this.ofFullscreenMode);
         var1.println("ofFastMath:" + this.ofFastMath);
         var1.println("ofTranslucentBlocks:" + this.ofTranslucentBlocks);
         var1.println("key_" + this.ofKeyBindZoom.getKeyDescription() + ":" + this.ofKeyBindZoom.getKeyCode());
      } catch (Exception var2) {
         Config.warn("Failed to save options");
         var2.printStackTrace();
         return;
      }

      var1.close();
   }

   private void updateRenderClouds() {
      switch (this.ofClouds) {
         case 1:
            this.clouds = 1;
            break;
         case 2:
            this.clouds = 2;
            break;
         case 3:
            this.clouds = 0;
            break;
         default:
            if (this.fancyGraphics) {
               this.clouds = 2;
            } else {
               this.clouds = 1;
            }
      }
   }

   public void resetSettings() {
      this.renderDistanceChunks = 8;
      this.viewBobbing = true;
      this.anaglyph = false;
      this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
      this.enableVsync = false;
      this.updateVSync();
      this.mipmapLevels = 4;
      this.fancyGraphics = true;
      this.ambientOcclusion = 2;
      this.clouds = 2;
      this.fovSetting = 70.0F;
      this.gammaSetting = 0.0F;
      this.guiScale = 0;
      this.particleSetting = 0;
      this.heldItemTooltips = true;
      this.useVbo = true;
      this.forceUnicodeFont = false;
      this.ofFogType = 1;
      this.ofFogStart = 0.8F;
      this.ofMipmapType = 0;
      this.ofOcclusionFancy = false;
      this.ofSmartAnimations = false;
      this.ofSmoothFps = false;
      Config.updateAvailableProcessors();
      this.ofSmoothWorld = Config.isSingleProcessor();
      this.ofLazyChunkLoading = false;
      this.ofRenderRegions = true;
      this.ofChunkRenderer = "Nothirium";
      this.ofNothiriumBackend = "auto";
      this.ofFastMath = false;
      this.ofTranslucentBlocks = 0;
      this.ofDynamicFov = true;
      this.ofAlternateBlocks = true;
      this.ofDynamicLights = 3;
      this.ofScreenshotSize = 1;
      this.ofCustomEntityModels = true;
      this.ofCustomGuis = true;
      this.ofShowGlErrors = true;
      this.ofAoLevel = 1.0F;
      this.ofAaLevel = 0;
      this.ofAfLevel = 1;
      this.ofClouds = 0;
      this.ofCloudsHeight = 0.0F;
      this.ofTrees = 0;
      this.ofRain = 0;
      this.ofBetterGrass = 3;
      this.ofAutoSaveTicks = 4000;
      this.ofLagometer = false;
      this.ofShowFps = false;
      this.ofProfiler = false;
      this.ofWeather = true;
      this.ofSky = true;
      this.ofStars = true;
      this.ofSunMoon = true;
      this.ofVignette = 0;
      this.ofChunkUpdates = 1;
      this.ofChunkUpdatesDynamic = false;
      this.ofTime = 0;
      this.ofClearWater = false;
      this.ofBetterSnow = false;
      this.ofFullscreenMode = "Default";
      this.ofSwampColors = true;
      this.ofRandomEntities = true;
      this.ofSmoothBiomes = true;
      this.ofCustomFonts = true;
      this.ofCustomColors = true;
      this.ofCustomItems = true;
      this.ofCustomSky = true;
      this.ofShowCapes = true;
      this.ofConnectedTextures = 2;
      this.ofNaturalTextures = false;
      this.ofEmissiveTextures = true;
      this.ofAnimatedWater = 0;
      this.ofAnimatedLava = 0;
      this.ofAnimatedFire = true;
      this.ofAnimatedPortal = true;
      this.ofAnimatedRedstone = true;
      this.ofAnimatedExplosion = true;
      this.ofAnimatedFlame = true;
      this.ofAnimatedSmoke = true;
      this.ofVoidParticles = true;
      this.ofWaterParticles = true;
      this.ofRainSplash = true;
      this.ofPortalParticles = true;
      this.ofPotionParticles = true;
      this.ofFireworkParticles = true;
      this.ofDrippingWaterLava = true;
      this.ofAnimatedTerrain = true;
      this.ofAnimatedTextures = true;
      Shaders.setShaderPack("OFF");
      Shaders.configAntialiasingLevel = 0;
      Shaders.uninit();
      Shaders.storeConfig();
      this.updateWaterOpacity();
      this.mc.refreshResources();
      this.saveOptions();
   }

   public void updateVSync() {
      Display.setVSyncEnabled(this.enableVsync);
   }

   private void updateWaterOpacity() {
      if (Config.isIntegratedServerRunning()) {
         Config.waterOpacityChanged = true;
      }

      ClearWater.updateWaterOpacity(this, this.mc.theWorld);
   }

   public void setAllAnimations(boolean var1) {
      int var2 = var1 ? 0 : 2;
      this.ofAnimatedWater = var2;
      this.ofAnimatedLava = var2;
      this.ofAnimatedFire = var1;
      this.ofAnimatedPortal = var1;
      this.ofAnimatedRedstone = var1;
      this.ofAnimatedExplosion = var1;
      this.ofAnimatedFlame = var1;
      this.ofAnimatedSmoke = var1;
      this.ofVoidParticles = var1;
      this.ofWaterParticles = var1;
      this.ofRainSplash = var1;
      this.ofPortalParticles = var1;
      this.ofPotionParticles = var1;
      this.ofFireworkParticles = var1;
      this.particleSetting = var1 ? 0 : 2;
      this.ofDrippingWaterLava = var1;
      this.ofAnimatedTerrain = var1;
      this.ofAnimatedTextures = var1;
   }

   private static int nextValue(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      if (var2 < 0) {
         return var1[0];
      } else {
         if (++var2 >= var1.length) {
            var2 = 0;
         }

         return var1[var2];
      }
   }

   private static int limit(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      return var2 < 0 ? var1[0] : var0;
   }

   private static int indexOf(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return var2;
         }
      }

      return -1;
   }

   public static enum Options {
      INVERT_MOUSE("options.invertMouse", false, true),
      SENSITIVITY("options.sensitivity", true, false),
      FOV("options.fov", true, false, 30.0F, 110.0F, 1.0F),
      GAMMA("options.gamma", true, false),
      SATURATION("options.saturation", true, false),
      RENDER_DISTANCE("options.renderDistance", true, false, 2.0F, 16.0F, 1.0F),
      VIEW_BOBBING("options.viewBobbing", false, true),
      ANAGLYPH("options.anaglyph", false, true),
      FRAMERATE_LIMIT("options.framerateLimit", true, false, 0.0F, 260.0F, 5.0F),
      FBO_ENABLE("options.fboEnable", false, true),
      RENDER_CLOUDS("options.renderClouds", false, false),
      GRAPHICS("options.graphics", false, false),
      AMBIENT_OCCLUSION("options.ao", false, false),
      GUI_SCALE("options.guiScale", false, false),
      PARTICLES("options.particles", false, false),
      CHAT_VISIBILITY("options.chat.visibility", false, false),
      CHAT_COLOR("options.chat.color", false, true),
      CHAT_LINKS("options.chat.links", false, true),
      CHAT_OPACITY("options.chat.opacity", true, false),
      CHAT_LINKS_PROMPT("options.chat.links.prompt", false, true),
      SNOOPER_ENABLED("options.snooper", false, true),
      USE_FULLSCREEN("options.fullscreen", false, true),
      ENABLE_VSYNC("options.vsync", false, true),
      USE_VBO("options.vbo", false, true),
      TOUCHSCREEN("options.touchscreen", false, true),
      CHAT_SCALE("options.chat.scale", true, false),
      CHAT_WIDTH("options.chat.width", true, false),
      CHAT_HEIGHT_FOCUSED("options.chat.height.focused", true, false),
      CHAT_HEIGHT_UNFOCUSED("options.chat.height.unfocused", true, false),
      MIPMAP_LEVELS("options.mipmapLevels", true, false, 0.0F, 4.0F, 1.0F),
      FORCE_UNICODE_FONT("options.forceUnicodeFont", false, true),
      STREAM_BYTES_PER_PIXEL("options.stream.bytesPerPixel", true, false),
      STREAM_VOLUME_MIC("options.stream.micVolumne", true, false),
      STREAM_VOLUME_SYSTEM("options.stream.systemVolume", true, false),
      STREAM_KBPS("options.stream.kbps", true, false),
      STREAM_FPS("options.stream.fps", true, false),
      STREAM_COMPRESSION("options.stream.compression", false, false),
      STREAM_SEND_METADATA("options.stream.sendMetadata", false, true),
      STREAM_CHAT_ENABLED("options.stream.chat.enabled", false, false),
      STREAM_CHAT_USER_FILTER("options.stream.chat.userFilter", false, false),
      STREAM_MIC_TOGGLE_BEHAVIOR("options.stream.micToggleBehavior", false, false),
      BLOCK_ALTERNATIVES("options.blockAlternatives", false, true),
      REDUCED_DEBUG_INFO("options.reducedDebugInfo", false, true),
      ENTITY_SHADOWS("options.entityShadows", false, true),
      FOG_FANCY("of.options.FOG_FANCY", false, false),
      FOG_START("of.options.FOG_START", false, false),
      MIPMAP_TYPE("of.options.MIPMAP_TYPE", true, false, 0.0F, 3.0F, 1.0F),
      SMOOTH_FPS("of.options.SMOOTH_FPS", false, false),
      CLOUDS("of.options.CLOUDS", false, false),
      CLOUD_HEIGHT("of.options.CLOUD_HEIGHT", true, false),
      TREES("of.options.TREES", false, false),
      RAIN("of.options.RAIN", false, false),
      ANIMATED_WATER("of.options.ANIMATED_WATER", false, false),
      ANIMATED_LAVA("of.options.ANIMATED_LAVA", false, false),
      ANIMATED_FIRE("of.options.ANIMATED_FIRE", false, false),
      ANIMATED_PORTAL("of.options.ANIMATED_PORTAL", false, false),
      AO_LEVEL("of.options.AO_LEVEL", true, false),
      LAGOMETER("of.options.LAGOMETER", false, false),
      SHOW_FPS("of.options.SHOW_FPS", false, false),
      AUTOSAVE_TICKS("of.options.AUTOSAVE_TICKS", false, false),
      BETTER_GRASS("of.options.BETTER_GRASS", false, false),
      ANIMATED_REDSTONE("of.options.ANIMATED_REDSTONE", false, false),
      ANIMATED_EXPLOSION("of.options.ANIMATED_EXPLOSION", false, false),
      ANIMATED_FLAME("of.options.ANIMATED_FLAME", false, false),
      ANIMATED_SMOKE("of.options.ANIMATED_SMOKE", false, false),
      WEATHER("of.options.WEATHER", false, false),
      SKY("of.options.SKY", false, false),
      STARS("of.options.STARS", false, false),
      SUN_MOON("of.options.SUN_MOON", false, false),
      VIGNETTE("of.options.VIGNETTE", false, false),
      CHUNK_UPDATES("of.options.CHUNK_UPDATES", false, false),
      CHUNK_UPDATES_DYNAMIC("of.options.CHUNK_UPDATES_DYNAMIC", false, false),
      TIME("of.options.TIME", false, false),
      CLEAR_WATER("of.options.CLEAR_WATER", false, false),
      SMOOTH_WORLD("of.options.SMOOTH_WORLD", false, false),
      VOID_PARTICLES("of.options.VOID_PARTICLES", false, false),
      WATER_PARTICLES("of.options.WATER_PARTICLES", false, false),
      RAIN_SPLASH("of.options.RAIN_SPLASH", false, false),
      PORTAL_PARTICLES("of.options.PORTAL_PARTICLES", false, false),
      POTION_PARTICLES("of.options.POTION_PARTICLES", false, false),
      FIREWORK_PARTICLES("of.options.FIREWORK_PARTICLES", false, false),
      PROFILER("of.options.PROFILER", false, false),
      DRIPPING_WATER_LAVA("of.options.DRIPPING_WATER_LAVA", false, false),
      BETTER_SNOW("of.options.BETTER_SNOW", false, false),
      FULLSCREEN_MODE("of.options.FULLSCREEN_MODE", true, false, 0.0F, Config.getDisplayModes().length, 1.0F),
      ANIMATED_TERRAIN("of.options.ANIMATED_TERRAIN", false, false),
      SWAMP_COLORS("of.options.SWAMP_COLORS", false, false),
      RANDOM_ENTITIES("of.options.RANDOM_ENTITIES", false, false),
      SMOOTH_BIOMES("of.options.SMOOTH_BIOMES", false, false),
      CUSTOM_FONTS("of.options.CUSTOM_FONTS", false, false),
      CUSTOM_COLORS("of.options.CUSTOM_COLORS", false, false),
      SHOW_CAPES("of.options.SHOW_CAPES", false, false),
      CONNECTED_TEXTURES("of.options.CONNECTED_TEXTURES", false, false),
      CUSTOM_ITEMS("of.options.CUSTOM_ITEMS", false, false),
      AA_LEVEL("of.options.AA_LEVEL", true, false, 0.0F, 16.0F, 1.0F),
      AF_LEVEL("of.options.AF_LEVEL", true, false, 1.0F, 16.0F, 1.0F),
      ANIMATED_TEXTURES("of.options.ANIMATED_TEXTURES", false, false),
      NATURAL_TEXTURES("of.options.NATURAL_TEXTURES", false, false),
      EMISSIVE_TEXTURES("of.options.EMISSIVE_TEXTURES", false, false),
      HELD_ITEM_TOOLTIPS("of.options.HELD_ITEM_TOOLTIPS", false, false),
      DROPPED_ITEMS("of.options.DROPPED_ITEMS", false, false),
      LAZY_CHUNK_LOADING("of.options.LAZY_CHUNK_LOADING", false, false),
      CUSTOM_SKY("of.options.CUSTOM_SKY", false, false),
      FAST_MATH("of.options.FAST_MATH", false, false),
      TRANSLUCENT_BLOCKS("of.options.TRANSLUCENT_BLOCKS", false, false),
      DYNAMIC_FOV("of.options.DYNAMIC_FOV", false, false),
      DYNAMIC_LIGHTS("of.options.DYNAMIC_LIGHTS", false, false),
      ALTERNATE_BLOCKS("of.options.ALTERNATE_BLOCKS", false, false),
      CUSTOM_ENTITY_MODELS("of.options.CUSTOM_ENTITY_MODELS", false, false),
      ADVANCED_TOOLTIPS("of.options.ADVANCED_TOOLTIPS", false, false),
      SCREENSHOT_SIZE("of.options.SCREENSHOT_SIZE", false, false),
      CUSTOM_GUIS("of.options.CUSTOM_GUIS", false, false),
      RENDER_REGIONS("of.options.RENDER_REGIONS", false, false),
      SHOW_GL_ERRORS("of.options.SHOW_GL_ERRORS", false, false),
      SMART_ANIMATIONS("of.options.SMART_ANIMATIONS", false, false);

      private final boolean enumBoolean;
      private final boolean enumString;
      private final String valueStep;
      private final float valueMin;
      private float valueMax;
      private float $VALUES;

      public static GameSettings.Options getEnumOptions(int var0) {
         for (GameSettings.Options var4 : values()) {
            if (var4.returnEnumOrdinal() == var0) {
               return var4;
            }
         }

         return null;
      }

      private Options(String var3, boolean var4, boolean var5) {
         this(var3, var4, var5, 0.0F, 1.0F, 0.0F);
      }

      private Options(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
         this.valueStep = var3;
         this.enumBoolean = var4;
         this.enumString = var5;
         this.valueMax = var6;
         this.$VALUES = var7;
         this.valueMin = var8;
      }

      public boolean getEnumFloat() {
         return this.enumBoolean;
      }

      public boolean getEnumBoolean() {
         return this.enumString;
      }

      public int returnEnumOrdinal() {
         return this.ordinal();
      }

      public String getEnumString() {
         return this.valueStep;
      }

      public float getValueMax() {
         return this.$VALUES;
      }

      public void setValueMax(float var1) {
         this.$VALUES = var1;
      }

      public float normalizeValue(float var1) {
         return MathHelper.clamp_float((this.snapToStepClamp(var1) - this.valueMax) / (this.$VALUES - this.valueMax), 0.0F, 1.0F);
      }

      public float denormalizeValue(float var1) {
         return this.snapToStepClamp(this.valueMax + (this.$VALUES - this.valueMax) * MathHelper.clamp_float(var1, 0.0F, 1.0F));
      }

      public float snapToStepClamp(float var1) {
         var1 = this.snapToStep(var1);
         return MathHelper.clamp_float(var1, this.valueMax, this.$VALUES);
      }

      protected float snapToStep(float var1) {
         if (this.valueMin > 0.0F) {
            var1 = this.valueMin * Math.round(var1 / this.valueMin);
         }

         return var1;
      }
   }
}
