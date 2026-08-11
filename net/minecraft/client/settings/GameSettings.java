package net.minecraft.client.settings;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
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
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;
import org.lwjglx.input.Mouse;
import org.lwjglx.opengl.Display;
import org.lwjglx.opengl.DisplayMode;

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
    private static final String[] PARTICLES = new String[]{
        "options.particles.all", "options.particles.decreased", "options.particles.minimal"
    };
    private static final String[] AMBIENT_OCCLUSIONS = new String[]{
        "options.ao.off", "options.ao.min", "options.ao.max"
    };
    private static final String[] STREAM_COMPRESSIONS = new String[]{
        "options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high"
    };
    private static final String[] STREAM_CHAT_MODES = new String[]{
        "options.stream.chat.enabled.streaming",
        "options.stream.chat.enabled.always",
        "options.stream.chat.enabled.never"
    };
    private static final String[] STREAM_CHAT_FILTER_MODES = new String[]{
        "options.stream.chat.userFilter.all",
        "options.stream.chat.userFilter.subs",
        "options.stream.chat.userFilter.mods"
    };
    private static final String[] STREAM_MIC_MODES = new String[]{
        "options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"
    };
    private static final String[] field_181149_aW = new String[]{
        "options.off", "options.graphics.fast", "options.graphics.fancy"
    };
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
    public String ofChunkRenderer = "legacy_optifine";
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
    private static final String[] KEYS_DYNAMIC_LIGHTS = new String[]{
        "options.off", "options.graphics.fast", "options.graphics.fancy"
    };
    public KeyBinding ofKeyBindZoom;
    private File optionsFileOF;

    public GameSettings(Minecraft par0, File par1) {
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
        this.mc = par0;
        this.optionsFile = new File(par1, "options.txt");
        if (par0.isJava64bit() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
            GameSettings.Options.RENDER_DISTANCE.setValueMax(32.0F);
            long var3 = 1000000L;
            if (Runtime.getRuntime().maxMemory() >= 1500L * var3) {
                GameSettings.Options.RENDER_DISTANCE.setValueMax(48.0F);
            }

            if (Runtime.getRuntime().maxMemory() >= 2500L * var3) {
                GameSettings.Options.RENDER_DISTANCE.setValueMax(64.0F);
            }
        } else {
            GameSettings.Options.RENDER_DISTANCE.setValueMax(16.0F);
        }

        this.renderDistanceChunks = par0.isJava64bit() ? 12 : 8;
        this.optionsFileOF = new File(par1, "optionsof.txt");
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

    public static String getKeyDisplayString(int par0) {
        return par0 < 0
            ? I18n.format("key.mouseButton", par0 + 101)
            : (par0 < 256 ? Keyboard.getKeyName(par0) : String.format("%c", (char)(par0 - 256)).toUpperCase());
    }

    public static boolean isKeyDown(KeyBinding par0) {
        return par0.getKeyCode() != 0
            && (
                par0.getKeyCode() < 0
                    ? Mouse.isButtonDown(par0.getKeyCode() + 100)
                    : Keyboard.isKeyDown(par0.getKeyCode())
            );
    }

    public void setOptionKeyBinding(KeyBinding par0, int par1) {
        par0.setKeyCode(par1);
        this.saveOptions();
    }

    public void setOptionFloatValue(GameSettings.Options par0, float par1) {
        this.setOptionFloatValueOF(par0, par1);
        if (par0 == GameSettings.Options.SENSITIVITY) {
            this.mouseSensitivity = par1;
        }

        if (par0 == GameSettings.Options.FOV) {
            this.fovSetting = par1;
        }

        if (par0 == GameSettings.Options.GAMMA) {
            this.gammaSetting = par1;
        }

        if (par0 == GameSettings.Options.FRAMERATE_LIMIT) {
            this.limitFramerate = (int)par1;
            this.enableVsync = false;
            if (this.limitFramerate <= 0) {
                this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
                this.enableVsync = true;
            }

            this.updateVSync();
        }

        if (par0 == GameSettings.Options.CHAT_OPACITY) {
            this.chatOpacity = par1;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }

        if (par0 == GameSettings.Options.CHAT_HEIGHT_FOCUSED) {
            this.chatHeightFocused = par1;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }

        if (par0 == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED) {
            this.chatHeightUnfocused = par1;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }

        if (par0 == GameSettings.Options.CHAT_WIDTH) {
            this.chatWidth = par1;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }

        if (par0 == GameSettings.Options.CHAT_SCALE) {
            this.chatScale = par1;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }

        if (par0 == GameSettings.Options.MIPMAP_LEVELS) {
            int var3 = this.mipmapLevels;
            this.mipmapLevels = (int)par1;
            if (var3 != par1) {
                this.mc.getTextureMapBlocks().setMipmapLevels(this.mipmapLevels);
                this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
                this.mc.getTextureMapBlocks().setBlurMipmapDirect(false, this.mipmapLevels > 0);
                this.mc.scheduleResourcesRefresh();
            }
        }

        if (par0 == GameSettings.Options.BLOCK_ALTERNATIVES) {
            this.allowBlockAlternatives = !this.allowBlockAlternatives;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.RENDER_DISTANCE) {
            this.renderDistanceChunks = (int)par1;
            this.mc.renderGlobal.setDisplayListEntitiesDirty();
        }
    }

    public void setOptionValue(GameSettings.Options par0, int par1) {
        this.setOptionValueOF(par0, par1);
        if (par0 == GameSettings.Options.INVERT_MOUSE) {
            this.invertMouse = !this.invertMouse;
        }

        if (par0 == GameSettings.Options.GUI_SCALE) {
            this.guiScale += par1;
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
                this.guiScale += par1;
            }

            if (this.guiScale < 0 || this.guiScale >= var6) {
                this.guiScale = 0;
            }
        }

        if (par0 == GameSettings.Options.PARTICLES) {
            this.particleSetting = (this.particleSetting + par1) % 3;
        }

        if (par0 == GameSettings.Options.VIEW_BOBBING) {
            this.viewBobbing = !this.viewBobbing;
        }

        if (par0 == GameSettings.Options.RENDER_CLOUDS) {
            this.clouds = (this.clouds + par1) % 3;
        }

        if (par0 == GameSettings.Options.FORCE_UNICODE_FONT) {
            this.forceUnicodeFont = !this.forceUnicodeFont;
            this.mc
                .fontRendererObj
                .setUnicodeFlag(this.mc.getLanguageManager().isCurrentLocaleUnicode() || this.forceUnicodeFont);
        }

        if (par0 == GameSettings.Options.FBO_ENABLE) {
            this.fboEnable = !this.fboEnable;
        }

        if (par0 == GameSettings.Options.ANAGLYPH) {
            if (!this.anaglyph && Config.isShaders()) {
                Config.showGuiMessage(Lang.get("of.message.an.shaders1"), Lang.get("of.message.an.shaders2"));
                return;
            }

            this.anaglyph = !this.anaglyph;
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.GRAPHICS) {
            this.fancyGraphics = !this.fancyGraphics;
            this.updateRenderClouds();
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.AMBIENT_OCCLUSION) {
            this.ambientOcclusion = (this.ambientOcclusion + par1) % 3;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.CHAT_VISIBILITY) {
            this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility(
                (this.chatVisibility.getChatVisibility() + par1) % 3
            );
        }

        if (par0 == GameSettings.Options.STREAM_COMPRESSION) {
            this.streamCompression = (this.streamCompression + par1) % 3;
        }

        if (par0 == GameSettings.Options.STREAM_SEND_METADATA) {
            this.streamSendMetadata = !this.streamSendMetadata;
        }

        if (par0 == GameSettings.Options.STREAM_CHAT_ENABLED) {
            this.streamChatEnabled = (this.streamChatEnabled + par1) % 3;
        }

        if (par0 == GameSettings.Options.STREAM_CHAT_USER_FILTER) {
            this.streamChatUserFilter = (this.streamChatUserFilter + par1) % 3;
        }

        if (par0 == GameSettings.Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
            this.streamMicToggleBehavior = (this.streamMicToggleBehavior + par1) % 2;
        }

        if (par0 == GameSettings.Options.CHAT_COLOR) {
            this.chatColours = !this.chatColours;
        }

        if (par0 == GameSettings.Options.CHAT_LINKS) {
            this.chatLinks = !this.chatLinks;
        }

        if (par0 == GameSettings.Options.CHAT_LINKS_PROMPT) {
            this.chatLinksPrompt = !this.chatLinksPrompt;
        }

        if (par0 == GameSettings.Options.SNOOPER_ENABLED) {
            this.snooperEnabled = !this.snooperEnabled;
        }

        if (par0 == GameSettings.Options.TOUCHSCREEN) {
            this.touchscreen = !this.touchscreen;
        }

        if (par0 == GameSettings.Options.USE_FULLSCREEN) {
            this.fullScreen = !this.fullScreen;
            if (this.mc.isFullScreen() != this.fullScreen) {
                this.mc.toggleFullscreen();
            }
        }

        if (par0 == GameSettings.Options.ENABLE_VSYNC) {
            this.enableVsync = !this.enableVsync;
            Display.setVSyncEnabled(this.enableVsync);
        }

        if (par0 == GameSettings.Options.USE_VBO) {
            this.useVbo = !this.useVbo;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.BLOCK_ALTERNATIVES) {
            this.allowBlockAlternatives = !this.allowBlockAlternatives;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.REDUCED_DEBUG_INFO) {
            this.reducedDebugInfo = !this.reducedDebugInfo;
        }

        if (par0 == GameSettings.Options.ENTITY_SHADOWS) {
            this.entityShadows = !this.entityShadows;
        }

        this.saveOptions();
    }

    public float getOptionFloatValue(GameSettings.Options par0) {
        float var2 = this.getOptionFloatValueOF(par0);
        return var2 != Float.MAX_VALUE
            ? var2
            : (
                par0 == GameSettings.Options.FOV
                    ? this.fovSetting
                    : (
                        par0 == GameSettings.Options.GAMMA
                            ? this.gammaSetting
                            : (
                                par0 == GameSettings.Options.SATURATION
                                    ? this.saturation
                                    : (
                                        par0 == GameSettings.Options.SENSITIVITY
                                            ? this.mouseSensitivity
                                            : (
                                                par0 == GameSettings.Options.CHAT_OPACITY
                                                    ? this.chatOpacity
                                                    : (
                                                        par0 == GameSettings.Options.CHAT_HEIGHT_FOCUSED
                                                            ? this.chatHeightFocused
                                                            : (
                                                                par0 == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED
                                                                    ? this.chatHeightUnfocused
                                                                    : (
                                                                        par0 == GameSettings.Options.CHAT_SCALE
                                                                            ? this.chatScale
                                                                            : (
                                                                                par0 == GameSettings.Options.CHAT_WIDTH
                                                                                    ? this.chatWidth
                                                                                    : (
                                                                                        par0
                                                                                                == GameSettings.Options.FRAMERATE_LIMIT
                                                                                            ? this.limitFramerate
                                                                                            : (
                                                                                                par0
                                                                                                        == GameSettings.Options.MIPMAP_LEVELS
                                                                                                    ? this.mipmapLevels
                                                                                                    : (
                                                                                                        par0
                                                                                                                == GameSettings.Options.RENDER_DISTANCE
                                                                                                            ? this.renderDistanceChunks
                                                                                                            : (
                                                                                                                par0
                                                                                                                        == GameSettings.Options.STREAM_BYTES_PER_PIXEL
                                                                                                                    ? this.streamBytesPerPixel
                                                                                                                    : (
                                                                                                                        par0
                                                                                                                                == GameSettings.Options.STREAM_VOLUME_MIC
                                                                                                                            ? this.streamMicVolume
                                                                                                                            : (
                                                                                                                                par0
                                                                                                                                        == GameSettings.Options.STREAM_VOLUME_SYSTEM
                                                                                                                                    ? this.streamGameVolume
                                                                                                                                    : (
                                                                                                                                        par0
                                                                                                                                                == GameSettings.Options.STREAM_KBPS
                                                                                                                                            ? this.streamKbps
                                                                                                                                            : (
                                                                                                                                                par0
                                                                                                                                                        == GameSettings.Options.STREAM_FPS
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

    public boolean getOptionOrdinalValue(GameSettings.Options par0) {
        switch (par0) {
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

    private static String getTranslation(String[] par0, int par1) {
        if (par1 < 0 || par1 >= par0.length) {
            par1 = 0;
        }

        return I18n.format(par0[par1]);
    }

    public String getKeyBinding(GameSettings.Options par0) {
        String var2 = this.getKeyBindingOF(par0);
        if (var2 != null) {
            return var2;
        }

        String var3 = I18n.format(par0.getEnumString()) + ": ";
        if (!par0.getEnumFloat()) {
            if (par0.getEnumBoolean()) {
                boolean var7 = this.getOptionOrdinalValue(par0);
                return var7 ? var3 + I18n.format("options.on") : var3 + I18n.format("options.off");
            }

            if (par0 == GameSettings.Options.GUI_SCALE) {
                return this.guiScale >= GUISCALES.length
                    ? var3 + this.guiScale + "x"
                    : var3 + getTranslation(GUISCALES, this.guiScale);
            }

            if (par0 == GameSettings.Options.CHAT_VISIBILITY) {
                return var3 + I18n.format(this.chatVisibility.getResourceKey());
            }

            if (par0 == GameSettings.Options.PARTICLES) {
                return var3 + getTranslation(PARTICLES, this.particleSetting);
            }

            if (par0 == GameSettings.Options.AMBIENT_OCCLUSION) {
                return var3 + getTranslation(AMBIENT_OCCLUSIONS, this.ambientOcclusion);
            }

            if (par0 == GameSettings.Options.STREAM_COMPRESSION) {
                return var3 + getTranslation(STREAM_COMPRESSIONS, this.streamCompression);
            }

            if (par0 == GameSettings.Options.STREAM_CHAT_ENABLED) {
                return var3 + getTranslation(STREAM_CHAT_MODES, this.streamChatEnabled);
            }

            if (par0 == GameSettings.Options.STREAM_CHAT_USER_FILTER) {
                return var3 + getTranslation(STREAM_CHAT_FILTER_MODES, this.streamChatUserFilter);
            }

            if (par0 == GameSettings.Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
                return var3 + getTranslation(STREAM_MIC_MODES, this.streamMicToggleBehavior);
            }

            if (par0 == GameSettings.Options.RENDER_CLOUDS) {
                return var3 + getTranslation(field_181149_aW, this.clouds);
            }

            if (par0 == GameSettings.Options.GRAPHICS) {
                if (this.fancyGraphics) {
                    return var3 + I18n.format("options.graphics.fancy");
                }

                String var6 = "options.graphics.fast";
                return var3 + I18n.format("options.graphics.fast");
            } else {
                return var3;
            }
        } else {
            float var4 = this.getOptionFloatValue(par0);
            float var5 = par0.normalizeValue(var4);
            return par0 == GameSettings.Options.MIPMAP_LEVELS && var4 >= 4.0
                ? var3 + Lang.get("of.general.max")
                : (
                    par0 == GameSettings.Options.SENSITIVITY
                        ? (
                            var5 == 0.0F
                                ? var3 + I18n.format("options.sensitivity.min")
                                : (
                                    var5 == 1.0F
                                        ? var3 + I18n.format("options.sensitivity.max")
                                        : var3 + (int)(var5 * 200.0F) + "%"
                                )
                        )
                        : (
                            par0 == GameSettings.Options.FOV
                                ? (
                                    var4 == 70.0F
                                        ? var3 + I18n.format("options.fov.min")
                                        : (var4 == 110.0F ? var3 + I18n.format("options.fov.max") : var3 + (int)var4)
                                )
                                : (
                                    par0 == GameSettings.Options.FRAMERATE_LIMIT
                                        ? (
                                            var4 == par0.$VALUES
                                                ? var3 + I18n.format("options.framerateLimit.max")
                                                : var3 + (int)var4 + " fps"
                                        )
                                        : (
                                            par0 == GameSettings.Options.RENDER_CLOUDS
                                                ? (
                                                    var4 == par0.valueMax
                                                        ? var3 + I18n.format("options.cloudHeight.min")
                                                        : var3 + ((int)var4 + 128)
                                                )
                                                : (
                                                    par0 == GameSettings.Options.GAMMA
                                                        ? (
                                                            var5 == 0.0F
                                                                ? var3 + I18n.format("options.gamma.min")
                                                                : (
                                                                    var5 == 1.0F
                                                                        ? var3 + I18n.format("options.gamma.max")
                                                                        : var3 + "+" + (int)(var5 * 100.0F) + "%"
                                                                )
                                                        )
                                                        : (
                                                            par0 == GameSettings.Options.SATURATION
                                                                ? var3 + (int)(var5 * 400.0F) + "%"
                                                                : (
                                                                    par0 == GameSettings.Options.CHAT_OPACITY
                                                                        ? var3 + (int)(var5 * 90.0F + 10.0F) + "%"
                                                                        : (
                                                                            par0
                                                                                    == GameSettings.Options.CHAT_HEIGHT_UNFOCUSED
                                                                                ? var3
                                                                                    + GuiNewChat.calculateChatboxHeight(
                                                                                        var5
                                                                                    )
                                                                                    + "px"
                                                                                : (
                                                                                    par0
                                                                                            == GameSettings.Options.CHAT_HEIGHT_FOCUSED
                                                                                        ? var3
                                                                                            + GuiNewChat.calculateChatboxHeight(
                                                                                                var5
                                                                                            )
                                                                                            + "px"
                                                                                        : (
                                                                                            par0
                                                                                                    == GameSettings.Options.CHAT_WIDTH
                                                                                                ? var3
                                                                                                    + GuiNewChat.calculateChatboxWidth(
                                                                                                        var5
                                                                                                    )
                                                                                                    + "px"
                                                                                                : (
                                                                                                    par0
                                                                                                            == GameSettings.Options.RENDER_DISTANCE
                                                                                                        ? var3
                                                                                                            + (int)var4
                                                                                                            + " chunks"
                                                                                                        : (
                                                                                                            par0
                                                                                                                    == GameSettings.Options.MIPMAP_LEVELS
                                                                                                                ? (
                                                                                                                    var4
                                                                                                                            == 0.0F
                                                                                                                        ? var3
                                                                                                                            + I18n.format(
                                                                                                                                "options.off"
                                                                                                                            )
                                                                                                                        : var3
                                                                                                                            + (int)var4
                                                                                                                )
                                                                                                                : var3
                                                                                                                    + (int)(
                                                                                                                        var5
                                                                                                                            * 100.0F
                                                                                                                    )
                                                                                                                    + "%"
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

    public void loadOptions() {
        FileInputStream var1 = null;

        label526: {
            try {
                if (this.optionsFile.exists()) {
                    BufferedReader var2 = new BufferedReader(
                        new InputStreamReader(var1 = new FileInputStream(this.optionsFile))
                    );
                    String var3 = "";
                    this.mapSoundLevels.clear();

                    while ((var3 = var2.readLine()) != null) {
                        try {
                            String[] var4 = var3.split(":");
                            if (var4[0].equals("mouseSensitivity")) {
                                this.mouseSensitivity = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("fov")) {
                                this.fovSetting = this.parseFloat(var4[1]) * 40.0F + 70.0F;
                            }

                            if (var4[0].equals("gamma")) {
                                this.gammaSetting = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("saturation")) {
                                this.saturation = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("invertYMouse")) {
                                this.invertMouse = var4[1].equals("true");
                            }

                            if (var4[0].equals("renderDistance")) {
                                this.renderDistanceChunks = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("guiScale")) {
                                this.guiScale = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("particles")) {
                                this.particleSetting = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("bobView")) {
                                this.viewBobbing = var4[1].equals("true");
                            }

                            if (var4[0].equals("anaglyph3d")) {
                                this.anaglyph = var4[1].equals("true");
                            }

                            if (var4[0].equals("maxFps")) {
                                this.limitFramerate = Integer.parseInt(var4[1]);
                                if (this.enableVsync) {
                                    this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
                                }

                                if (this.limitFramerate <= 0) {
                                    this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
                                }
                            }

                            if (var4[0].equals("fboEnable")) {
                                this.fboEnable = var4[1].equals("true");
                            }

                            if (var4[0].equals("difficulty")) {
                                this.difficulty = EnumDifficulty.getDifficultyEnum(Integer.parseInt(var4[1]));
                            }

                            if (var4[0].equals("fancyGraphics")) {
                                this.fancyGraphics = var4[1].equals("true");
                                this.updateRenderClouds();
                            }

                            if (var4[0].equals("ao")) {
                                if (var4[1].equals("true")) {
                                    this.ambientOcclusion = 2;
                                } else if (var4[1].equals("false")) {
                                    this.ambientOcclusion = 0;
                                } else {
                                    this.ambientOcclusion = Integer.parseInt(var4[1]);
                                }
                            }

                            if (var4[0].equals("renderClouds")) {
                                if (var4[1].equals("true")) {
                                    this.clouds = 2;
                                } else if (var4[1].equals("false")) {
                                    this.clouds = 0;
                                } else if (var4[1].equals("fast")) {
                                    this.clouds = 1;
                                }
                            }

                            if (var4[0].equals("resourcePacks")) {
                                this.resourcePacks = (List<String>)gson.fromJson(
                                    var3.substring(var3.indexOf(58) + 1), typeListString
                                );
                                if (this.resourcePacks == null) {
                                    this.resourcePacks = Lists.newArrayList();
                                }
                            }

                            if (var4[0].equals("incompatibleResourcePacks")) {
                                this.incompatibleResourcePacks = (List<String>)gson.fromJson(
                                    var3.substring(var3.indexOf(58) + 1), typeListString
                                );
                                if (this.incompatibleResourcePacks == null) {
                                    this.incompatibleResourcePacks = Lists.newArrayList();
                                }
                            }

                            if (var4[0].equals("lastServer") && var4.length >= 2) {
                                this.lastServer = var3.substring(var3.indexOf(58) + 1);
                            }

                            if (var4[0].equals("lang") && var4.length >= 2) {
                                this.language = var4[1];
                            }

                            if (var4[0].equals("chatVisibility")) {
                                this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility(
                                    Integer.parseInt(var4[1])
                                );
                            }

                            if (var4[0].equals("chatColors")) {
                                this.chatColours = var4[1].equals("true");
                            }

                            if (var4[0].equals("chatLinks")) {
                                this.chatLinks = var4[1].equals("true");
                            }

                            if (var4[0].equals("chatLinksPrompt")) {
                                this.chatLinksPrompt = var4[1].equals("true");
                            }

                            if (var4[0].equals("chatOpacity")) {
                                this.chatOpacity = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("snooperEnabled")) {
                                this.snooperEnabled = var4[1].equals("true");
                            }

                            if (var4[0].equals("fullscreen")) {
                                this.fullScreen = var4[1].equals("true");
                            }

                            if (var4[0].equals("enableVsync")) {
                                this.enableVsync = var4[1].equals("true");
                                if (this.enableVsync) {
                                    this.limitFramerate = (int)GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
                                }

                                this.updateVSync();
                            }

                            if (var4[0].equals("useVbo")) {
                                this.useVbo = var4[1].equals("true");
                            }

                            if (var4[0].equals("hideServerAddress")) {
                                this.hideServerAddress = var4[1].equals("true");
                            }

                            if (var4[0].equals("advancedItemTooltips")) {
                                this.advancedItemTooltips = var4[1].equals("true");
                            }

                            if (var4[0].equals("pauseOnLostFocus")) {
                                this.pauseOnLostFocus = var4[1].equals("true");
                            }

                            if (var4[0].equals("touchscreen")) {
                                this.touchscreen = var4[1].equals("true");
                            }

                            if (var4[0].equals("overrideHeight")) {
                                this.overrideHeight = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("overrideWidth")) {
                                this.overrideWidth = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("heldItemTooltips")) {
                                this.heldItemTooltips = var4[1].equals("true");
                            }

                            if (var4[0].equals("chatHeightFocused")) {
                                this.chatHeightFocused = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("chatHeightUnfocused")) {
                                this.chatHeightUnfocused = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("chatScale")) {
                                this.chatScale = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("chatWidth")) {
                                this.chatWidth = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("showInventoryAchievementHint")) {
                                this.showInventoryAchievementHint = var4[1].equals("true");
                            }

                            if (var4[0].equals("mipmapLevels")) {
                                this.mipmapLevels = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("streamBytesPerPixel")) {
                                this.streamBytesPerPixel = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("streamMicVolume")) {
                                this.streamMicVolume = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("streamSystemVolume")) {
                                this.streamGameVolume = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("streamKbps")) {
                                this.streamKbps = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("streamFps")) {
                                this.streamFps = this.parseFloat(var4[1]);
                            }

                            if (var4[0].equals("streamCompression")) {
                                this.streamCompression = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("streamSendMetadata")) {
                                this.streamSendMetadata = var4[1].equals("true");
                            }

                            if (var4[0].equals("streamPreferredServer") && var4.length >= 2) {
                                this.streamPreferredServer = var3.substring(var3.indexOf(58) + 1);
                            }

                            if (var4[0].equals("streamChatEnabled")) {
                                this.streamChatEnabled = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("streamChatUserFilter")) {
                                this.streamChatUserFilter = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("streamMicToggleBehavior")) {
                                this.streamMicToggleBehavior = Integer.parseInt(var4[1]);
                            }

                            if (var4[0].equals("forceUnicodeFont")) {
                                this.forceUnicodeFont = var4[1].equals("true");
                            }

                            if (var4[0].equals("allowBlockAlternatives")) {
                                this.allowBlockAlternatives = var4[1].equals("true");
                            }

                            if (var4[0].equals("reducedDebugInfo")) {
                                this.reducedDebugInfo = var4[1].equals("true");
                            }

                            if (var4[0].equals("useNativeTransport")) {
                                this.useNativeTransport = var4[1].equals("true");
                            }

                            if (var4[0].equals("entityShadows")) {
                                this.entityShadows = var4[1].equals("true");
                            }

                            for (KeyBinding var8 : this.keyBindings) {
                                if (var4[0].equals("key_" + var8.getKeyDescription())) {
                                    var8.setKeyCode(Integer.parseInt(var4[1]));
                                }
                            }

                            for (SoundCategory var23 : SoundCategory.values()) {
                                if (var4[0].equals("soundCategory_" + var23.getCategoryName())) {
                                    this.mapSoundLevels.put(var23, this.parseFloat(var4[1]));
                                }
                            }

                            for (EnumPlayerModelParts var24 : EnumPlayerModelParts.values()) {
                                if (var4[0].equals("modelPart_" + var24.getPartName())) {
                                    this.setModelPartEnabled(var24, var4[1].equals("true"));
                                }
                            }
                        } catch (Exception var13) {
                            logger.warn("Skipping bad option: " + var3);
                            var13.printStackTrace();
                        }
                    }

                    KeyBinding.resetKeyBindingArrayAndHash();
                    var2.close();
                    break label526;
                }
            } catch (Exception var14) {
                logger.error("Failed to load options", var14);
                break label526;
            } finally {
                IOUtils.closeQuietly(var1);
            }

            return;
        }

        this.loadOfOptions();
    }

    private float parseFloat(String par0) {
        return par0.equals("true") ? 1.0F : (par0.equals("false") ? 0.0F : Float.parseFloat(par0));
    }

    public void saveOptions() {
        try {
            PrintWriter var1 = new PrintWriter(new FileWriter(this.optionsFile));
            var1.println("invertYMouse:" + this.invertMouse);
            var1.println("mouseSensitivity:" + this.mouseSensitivity);
            var1.println("fov:" + (this.fovSetting - 70.0F) / 40.0F);
            var1.println("gamma:" + this.gammaSetting);
            var1.println("saturation:" + this.saturation);
            var1.println("renderDistance:" + this.renderDistanceChunks);
            var1.println("guiScale:" + this.guiScale);
            var1.println("particles:" + this.particleSetting);
            var1.println("bobView:" + this.viewBobbing);
            var1.println("anaglyph3d:" + this.anaglyph);
            var1.println("maxFps:" + this.limitFramerate);
            var1.println("fboEnable:" + this.fboEnable);
            var1.println("difficulty:" + this.difficulty.getDifficultyId());
            var1.println("fancyGraphics:" + this.fancyGraphics);
            var1.println("ao:" + this.ambientOcclusion);
            switch (this.clouds) {
                case 0:
                    var1.println("renderClouds:false");
                    break;
                case 1:
                    var1.println("renderClouds:fast");
                    break;
                case 2:
                    var1.println("renderClouds:true");
            }

            var1.println("resourcePacks:" + gson.toJson(this.resourcePacks));
            var1.println("incompatibleResourcePacks:" + gson.toJson(this.incompatibleResourcePacks));
            var1.println("lastServer:" + this.lastServer);
            var1.println("lang:" + this.language);
            var1.println("chatVisibility:" + this.chatVisibility.getChatVisibility());
            var1.println("chatColors:" + this.chatColours);
            var1.println("chatLinks:" + this.chatLinks);
            var1.println("chatLinksPrompt:" + this.chatLinksPrompt);
            var1.println("chatOpacity:" + this.chatOpacity);
            var1.println("snooperEnabled:" + this.snooperEnabled);
            var1.println("fullscreen:" + this.fullScreen);
            var1.println("enableVsync:" + this.enableVsync);
            var1.println("useVbo:" + this.useVbo);
            var1.println("hideServerAddress:" + this.hideServerAddress);
            var1.println("advancedItemTooltips:" + this.advancedItemTooltips);
            var1.println("pauseOnLostFocus:" + this.pauseOnLostFocus);
            var1.println("touchscreen:" + this.touchscreen);
            var1.println("overrideWidth:" + this.overrideWidth);
            var1.println("overrideHeight:" + this.overrideHeight);
            var1.println("heldItemTooltips:" + this.heldItemTooltips);
            var1.println("chatHeightFocused:" + this.chatHeightFocused);
            var1.println("chatHeightUnfocused:" + this.chatHeightUnfocused);
            var1.println("chatScale:" + this.chatScale);
            var1.println("chatWidth:" + this.chatWidth);
            var1.println("showInventoryAchievementHint:" + this.showInventoryAchievementHint);
            var1.println("mipmapLevels:" + this.mipmapLevels);
            var1.println("streamBytesPerPixel:" + this.streamBytesPerPixel);
            var1.println("streamMicVolume:" + this.streamMicVolume);
            var1.println("streamSystemVolume:" + this.streamGameVolume);
            var1.println("streamKbps:" + this.streamKbps);
            var1.println("streamFps:" + this.streamFps);
            var1.println("streamCompression:" + this.streamCompression);
            var1.println("streamSendMetadata:" + this.streamSendMetadata);
            var1.println("streamPreferredServer:" + this.streamPreferredServer);
            var1.println("streamChatEnabled:" + this.streamChatEnabled);
            var1.println("streamChatUserFilter:" + this.streamChatUserFilter);
            var1.println("streamMicToggleBehavior:" + this.streamMicToggleBehavior);
            var1.println("forceUnicodeFont:" + this.forceUnicodeFont);
            var1.println("allowBlockAlternatives:" + this.allowBlockAlternatives);
            var1.println("reducedDebugInfo:" + this.reducedDebugInfo);
            var1.println("useNativeTransport:" + this.useNativeTransport);
            var1.println("entityShadows:" + this.entityShadows);

            for (KeyBinding var5 : this.keyBindings) {
                var1.println("key_" + var5.getKeyDescription() + ":" + var5.getKeyCode());
            }

            for (SoundCategory var13 : SoundCategory.values()) {
                var1.println("soundCategory_" + var13.getCategoryName() + ":" + this.getSoundLevel(var13));
            }

            for (EnumPlayerModelParts var14 : EnumPlayerModelParts.values()) {
                var1.println("modelPart_" + var14.getPartName() + ":" + this.setModelParts.contains(var14));
            }

            var1.close();
        } catch (Exception var6) {
            logger.error("Failed to save options", var6);
        }

        this.saveOfOptions();
        this.sendSettingsToServer();
    }

    public float getSoundLevel(SoundCategory par0) {
        return this.mapSoundLevels.containsKey(par0) ? this.mapSoundLevels.get(par0) : 1.0F;
    }

    public void setSoundLevel(SoundCategory par0, float par1) {
        this.mc.getSoundHandler().setSoundLevel(par0, par1);
        this.mapSoundLevels.put(par0, par1);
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
                .addToSendQueue(
                    new C15PacketClientSettings(
                        this.language, this.renderDistanceChunks, this.chatVisibility, this.chatColours, var1
                    )
                );
        }
    }

    public Set<EnumPlayerModelParts> getModelParts() {
        return ImmutableSet.copyOf(this.setModelParts);
    }

    public void setModelPartEnabled(EnumPlayerModelParts par0, boolean par1) {
        if (par1) {
            this.setModelParts.add(par0);
        } else {
            this.setModelParts.remove(par0);
        }

        this.sendSettingsToServer();
    }

    public void switchModelPartEnabled(EnumPlayerModelParts par0) {
        if (!this.getModelParts().contains(par0)) {
            this.setModelParts.add(par0);
        } else {
            this.setModelParts.remove(par0);
        }

        this.sendSettingsToServer();
    }

    public int shouldRenderClouds() {
        return this.renderDistanceChunks >= 4 ? this.clouds : 0;
    }

    public boolean isUsingNativeTransport() {
        return this.useNativeTransport;
    }

    private void setOptionFloatValueOF(GameSettings.Options par0, float par1) {
        if (par0 == GameSettings.Options.CLOUD_HEIGHT) {
            this.ofCloudsHeight = par1;
            this.mc.renderGlobal.resetClouds();
        }

        if (par0 == GameSettings.Options.AO_LEVEL) {
            this.ofAoLevel = par1;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.AA_LEVEL) {
            int var3 = (int)par1;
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

        if (par0 == GameSettings.Options.AF_LEVEL) {
            int var6 = (int)par1;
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

        if (par0 == GameSettings.Options.MIPMAP_TYPE) {
            int var7 = (int)par1;
            this.ofMipmapType = Config.limit(var7, 0, 3);
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.FULLSCREEN_MODE) {
            int var8 = (int)par1 - 1;
            String[] var9 = Config.getDisplayModeNames();
            if (var8 < 0 || var8 >= var9.length) {
                this.ofFullscreenMode = "Default";
                return;
            }

            this.ofFullscreenMode = var9[var8];
        }
    }

    private float getOptionFloatValueOF(GameSettings.Options par0) {
        if (par0 == GameSettings.Options.CLOUD_HEIGHT) {
            return this.ofCloudsHeight;
        }

        if (par0 == GameSettings.Options.AO_LEVEL) {
            return this.ofAoLevel;
        }

        if (par0 == GameSettings.Options.AA_LEVEL) {
            return this.ofAaLevel;
        }

        if (par0 == GameSettings.Options.AF_LEVEL) {
            return this.ofAfLevel;
        }

        if (par0 == GameSettings.Options.MIPMAP_TYPE) {
            return this.ofMipmapType;
        }

        if (par0 != GameSettings.Options.FRAMERATE_LIMIT) {
            if (par0 == GameSettings.Options.FULLSCREEN_MODE) {
                if (this.ofFullscreenMode.equals("Default")) {
                    return 0.0F;
                }

                List var2 = Arrays.asList(Config.getDisplayModeNames());
                int var3 = var2.indexOf(this.ofFullscreenMode);
                return var3 < 0 ? 0.0F : var3 + 1;
            } else {
                return Float.MAX_VALUE;
            }
        } else {
            return this.limitFramerate == GameSettings.Options.FRAMERATE_LIMIT.getValueMax() && this.enableVsync
                ? 0.0F
                : this.limitFramerate;
        }
    }

    private void setOptionValueOF(GameSettings.Options par0, int par1) {
        if (par0 == GameSettings.Options.FOG_FANCY) {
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

        if (par0 == GameSettings.Options.FOG_START) {
            this.ofFogStart += 0.2F;
            if (this.ofFogStart > 0.81F) {
                this.ofFogStart = 0.2F;
            }
        }

        if (par0 == GameSettings.Options.SMOOTH_FPS) {
            this.ofSmoothFps = !this.ofSmoothFps;
        }

        if (par0 == GameSettings.Options.SMOOTH_WORLD) {
            this.ofSmoothWorld = !this.ofSmoothWorld;
            Config.updateThreadPriorities();
        }

        if (par0 == GameSettings.Options.CLOUDS) {
            this.ofClouds++;
            if (this.ofClouds > 3) {
                this.ofClouds = 0;
            }

            this.updateRenderClouds();
            this.mc.renderGlobal.resetClouds();
        }

        if (par0 == GameSettings.Options.TREES) {
            this.ofTrees = nextValue(this.ofTrees, OF_TREES_VALUES);
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.DROPPED_ITEMS) {
            this.ofDroppedItems++;
            if (this.ofDroppedItems > 2) {
                this.ofDroppedItems = 0;
            }
        }

        if (par0 == GameSettings.Options.RAIN) {
            this.ofRain++;
            if (this.ofRain > 3) {
                this.ofRain = 0;
            }
        }

        if (par0 == GameSettings.Options.ANIMATED_WATER) {
            this.ofAnimatedWater++;
            if (this.ofAnimatedWater == 1) {
                this.ofAnimatedWater++;
            }

            if (this.ofAnimatedWater > 2) {
                this.ofAnimatedWater = 0;
            }
        }

        if (par0 == GameSettings.Options.ANIMATED_LAVA) {
            this.ofAnimatedLava++;
            if (this.ofAnimatedLava == 1) {
                this.ofAnimatedLava++;
            }

            if (this.ofAnimatedLava > 2) {
                this.ofAnimatedLava = 0;
            }
        }

        if (par0 == GameSettings.Options.ANIMATED_FIRE) {
            this.ofAnimatedFire = !this.ofAnimatedFire;
        }

        if (par0 == GameSettings.Options.ANIMATED_PORTAL) {
            this.ofAnimatedPortal = !this.ofAnimatedPortal;
        }

        if (par0 == GameSettings.Options.ANIMATED_REDSTONE) {
            this.ofAnimatedRedstone = !this.ofAnimatedRedstone;
        }

        if (par0 == GameSettings.Options.ANIMATED_EXPLOSION) {
            this.ofAnimatedExplosion = !this.ofAnimatedExplosion;
        }

        if (par0 == GameSettings.Options.ANIMATED_FLAME) {
            this.ofAnimatedFlame = !this.ofAnimatedFlame;
        }

        if (par0 == GameSettings.Options.ANIMATED_SMOKE) {
            this.ofAnimatedSmoke = !this.ofAnimatedSmoke;
        }

        if (par0 == GameSettings.Options.VOID_PARTICLES) {
            this.ofVoidParticles = !this.ofVoidParticles;
        }

        if (par0 == GameSettings.Options.WATER_PARTICLES) {
            this.ofWaterParticles = !this.ofWaterParticles;
        }

        if (par0 == GameSettings.Options.PORTAL_PARTICLES) {
            this.ofPortalParticles = !this.ofPortalParticles;
        }

        if (par0 == GameSettings.Options.POTION_PARTICLES) {
            this.ofPotionParticles = !this.ofPotionParticles;
        }

        if (par0 == GameSettings.Options.FIREWORK_PARTICLES) {
            this.ofFireworkParticles = !this.ofFireworkParticles;
        }

        if (par0 == GameSettings.Options.DRIPPING_WATER_LAVA) {
            this.ofDrippingWaterLava = !this.ofDrippingWaterLava;
        }

        if (par0 == GameSettings.Options.ANIMATED_TERRAIN) {
            this.ofAnimatedTerrain = !this.ofAnimatedTerrain;
        }

        if (par0 == GameSettings.Options.ANIMATED_TEXTURES) {
            this.ofAnimatedTextures = !this.ofAnimatedTextures;
        }

        if (par0 == GameSettings.Options.RAIN_SPLASH) {
            this.ofRainSplash = !this.ofRainSplash;
        }

        if (par0 == GameSettings.Options.LAGOMETER) {
            this.ofLagometer = !this.ofLagometer;
        }

        if (par0 == GameSettings.Options.SHOW_FPS) {
            this.ofShowFps = !this.ofShowFps;
        }

        if (par0 == GameSettings.Options.AUTOSAVE_TICKS) {
            short var3 = 900;
            this.ofAutoSaveTicks = Math.max(this.ofAutoSaveTicks / var3 * var3, var3);
            this.ofAutoSaveTicks *= 2;
            if (this.ofAutoSaveTicks > 32 * var3) {
                this.ofAutoSaveTicks = var3;
            }
        }

        if (par0 == GameSettings.Options.BETTER_GRASS) {
            this.ofBetterGrass++;
            if (this.ofBetterGrass > 3) {
                this.ofBetterGrass = 1;
            }

            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.CONNECTED_TEXTURES) {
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

        if (par0 == GameSettings.Options.WEATHER) {
            this.ofWeather = !this.ofWeather;
        }

        if (par0 == GameSettings.Options.SKY) {
            this.ofSky = !this.ofSky;
        }

        if (par0 == GameSettings.Options.STARS) {
            this.ofStars = !this.ofStars;
        }

        if (par0 == GameSettings.Options.SUN_MOON) {
            this.ofSunMoon = !this.ofSunMoon;
        }

        if (par0 == GameSettings.Options.VIGNETTE) {
            this.ofVignette++;
            if (this.ofVignette > 2) {
                this.ofVignette = 0;
            }
        }

        if (par0 == GameSettings.Options.CHUNK_UPDATES) {
            this.ofChunkUpdates++;
            if (this.ofChunkUpdates > 5) {
                this.ofChunkUpdates = 1;
            }
        }

        if (par0 == GameSettings.Options.CHUNK_UPDATES_DYNAMIC) {
            this.ofChunkUpdatesDynamic = !this.ofChunkUpdatesDynamic;
        }

        if (par0 == GameSettings.Options.TIME) {
            this.ofTime++;
            if (this.ofTime > 2) {
                this.ofTime = 0;
            }
        }

        if (par0 == GameSettings.Options.CLEAR_WATER) {
            this.ofClearWater = !this.ofClearWater;
            this.updateWaterOpacity();
        }

        if (par0 == GameSettings.Options.PROFILER) {
            this.ofProfiler = !this.ofProfiler;
        }

        if (par0 == GameSettings.Options.BETTER_SNOW) {
            this.ofBetterSnow = !this.ofBetterSnow;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.SWAMP_COLORS) {
            this.ofSwampColors = !this.ofSwampColors;
            CustomColors.updateUseDefaultGrassFoliageColors();
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.RANDOM_ENTITIES) {
            this.ofRandomEntities = !this.ofRandomEntities;
            RandomEntities.update();
        }

        if (par0 == GameSettings.Options.SMOOTH_BIOMES) {
            this.ofSmoothBiomes = !this.ofSmoothBiomes;
            CustomColors.updateUseDefaultGrassFoliageColors();
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.CUSTOM_FONTS) {
            this.ofCustomFonts = !this.ofCustomFonts;
            this.mc.fontRendererObj.onResourceManagerReload(Config.getResourceManager());
            this.mc.standardGalacticFontRenderer.onResourceManagerReload(Config.getResourceManager());
        }

        if (par0 == GameSettings.Options.CUSTOM_COLORS) {
            this.ofCustomColors = !this.ofCustomColors;
            CustomColors.update();
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.CUSTOM_ITEMS) {
            this.ofCustomItems = !this.ofCustomItems;
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.CUSTOM_SKY) {
            this.ofCustomSky = !this.ofCustomSky;
            CustomSky.update();
        }

        if (par0 == GameSettings.Options.SHOW_CAPES) {
            this.ofShowCapes = !this.ofShowCapes;
        }

        if (par0 == GameSettings.Options.NATURAL_TEXTURES) {
            this.ofNaturalTextures = !this.ofNaturalTextures;
            NaturalTextures.update();
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.EMISSIVE_TEXTURES) {
            this.ofEmissiveTextures = !this.ofEmissiveTextures;
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.FAST_MATH) {
            this.ofFastMath = !this.ofFastMath;
            MathHelper.fastMath = this.ofFastMath;
        }

        if (par0 == GameSettings.Options.TRANSLUCENT_BLOCKS) {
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

        if (par0 == GameSettings.Options.LAZY_CHUNK_LOADING) {
            this.ofLazyChunkLoading = !this.ofLazyChunkLoading;
        }

        if (par0 == GameSettings.Options.RENDER_REGIONS) {
            this.ofRenderRegions = !this.ofRenderRegions;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.SMART_ANIMATIONS) {
            this.ofSmartAnimations = !this.ofSmartAnimations;
            this.mc.renderGlobal.loadRenderers();
        }

        if (par0 == GameSettings.Options.DYNAMIC_FOV) {
            this.ofDynamicFov = !this.ofDynamicFov;
        }

        if (par0 == GameSettings.Options.ALTERNATE_BLOCKS) {
            this.ofAlternateBlocks = !this.ofAlternateBlocks;
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.DYNAMIC_LIGHTS) {
            this.ofDynamicLights = nextValue(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
            DynamicLights.removeLights(this.mc.renderGlobal);
        }

        if (par0 == GameSettings.Options.SCREENSHOT_SIZE) {
            this.ofScreenshotSize++;
            if (this.ofScreenshotSize > 4) {
                this.ofScreenshotSize = 1;
            }

            if (!OpenGlHelper.isFramebufferEnabled()) {
                this.ofScreenshotSize = 1;
            }
        }

        if (par0 == GameSettings.Options.CUSTOM_ENTITY_MODELS) {
            this.ofCustomEntityModels = !this.ofCustomEntityModels;
            this.mc.refreshResources();
        }

        if (par0 == GameSettings.Options.CUSTOM_GUIS) {
            this.ofCustomGuis = !this.ofCustomGuis;
            CustomGuis.update();
        }

        if (par0 == GameSettings.Options.SHOW_GL_ERRORS) {
            this.ofShowGlErrors = !this.ofShowGlErrors;
        }

        if (par0 == GameSettings.Options.HELD_ITEM_TOOLTIPS) {
            this.heldItemTooltips = !this.heldItemTooltips;
        }

        if (par0 == GameSettings.Options.ADVANCED_TOOLTIPS) {
            this.advancedItemTooltips = !this.advancedItemTooltips;
        }
    }

    private String getKeyBindingOF(GameSettings.Options par0) {
        String var2 = I18n.format(par0.getEnumString()) + ": ";
        if (var2 == null) {
            var2 = par0.getEnumString();
        }

        if (par0 == GameSettings.Options.RENDER_DISTANCE) {
            int var11 = (int)this.getOptionFloatValue(par0);
            String var4 = I18n.format("options.renderDistance.tiny");
            byte var5 = 2;
            if (var11 >= 4) {
                var4 = I18n.format("options.renderDistance.short");
                var5 = 4;
            }

            if (var11 >= 8) {
                var4 = I18n.format("options.renderDistance.normal");
                var5 = 8;
            }

            if (var11 >= 16) {
                var4 = I18n.format("options.renderDistance.far");
                var5 = 16;
            }

            if (var11 >= 32) {
                var4 = Lang.get("of.options.renderDistance.extreme");
                var5 = 32;
            }

            if (var11 >= 48) {
                var4 = Lang.get("of.options.renderDistance.insane");
                var5 = 48;
            }

            if (var11 >= 64) {
                var4 = Lang.get("of.options.renderDistance.ludicrous");
                var5 = 64;
            }

            int var6 = this.renderDistanceChunks - var5;
            String var7 = var4;
            if (var6 > 0) {
                var7 = var4 + "+";
            }

            return var2 + var11 + " " + var7 + "";
        } else if (par0 == GameSettings.Options.FOG_FANCY) {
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
        } else {
            if (par0 == GameSettings.Options.FOG_START) {
                return var2 + this.ofFogStart;
            }

            if (par0 == GameSettings.Options.MIPMAP_TYPE) {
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
            } else {
                if (par0 == GameSettings.Options.SMOOTH_FPS) {
                    return this.ofSmoothFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
                }

                if (par0 == GameSettings.Options.SMOOTH_WORLD) {
                    return this.ofSmoothWorld ? var2 + Lang.getOn() : var2 + Lang.getOff();
                }

                if (par0 == GameSettings.Options.CLOUDS) {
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
                } else if (par0 == GameSettings.Options.TREES) {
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
                } else if (par0 == GameSettings.Options.DROPPED_ITEMS) {
                    switch (this.ofDroppedItems) {
                        case 1:
                            return var2 + Lang.getFast();
                        case 2:
                            return var2 + Lang.getFancy();
                        default:
                            return var2 + Lang.getDefault();
                    }
                } else if (par0 == GameSettings.Options.RAIN) {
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
                } else if (par0 == GameSettings.Options.ANIMATED_WATER) {
                    switch (this.ofAnimatedWater) {
                        case 1:
                            return var2 + Lang.get("of.options.animation.dynamic");
                        case 2:
                            return var2 + Lang.getOff();
                        default:
                            return var2 + Lang.getOn();
                    }
                } else if (par0 == GameSettings.Options.ANIMATED_LAVA) {
                    switch (this.ofAnimatedLava) {
                        case 1:
                            return var2 + Lang.get("of.options.animation.dynamic");
                        case 2:
                            return var2 + Lang.getOff();
                        default:
                            return var2 + Lang.getOn();
                    }
                } else {
                    if (par0 == GameSettings.Options.ANIMATED_FIRE) {
                        return this.ofAnimatedFire ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_PORTAL) {
                        return this.ofAnimatedPortal ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_REDSTONE) {
                        return this.ofAnimatedRedstone ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_EXPLOSION) {
                        return this.ofAnimatedExplosion ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_FLAME) {
                        return this.ofAnimatedFlame ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_SMOKE) {
                        return this.ofAnimatedSmoke ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.VOID_PARTICLES) {
                        return this.ofVoidParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.WATER_PARTICLES) {
                        return this.ofWaterParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.PORTAL_PARTICLES) {
                        return this.ofPortalParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.POTION_PARTICLES) {
                        return this.ofPotionParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.FIREWORK_PARTICLES) {
                        return this.ofFireworkParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.DRIPPING_WATER_LAVA) {
                        return this.ofDrippingWaterLava ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_TERRAIN) {
                        return this.ofAnimatedTerrain ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.ANIMATED_TEXTURES) {
                        return this.ofAnimatedTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.RAIN_SPLASH) {
                        return this.ofRainSplash ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.LAGOMETER) {
                        return this.ofLagometer ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.SHOW_FPS) {
                        return this.ofShowFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
                    }

                    if (par0 == GameSettings.Options.AUTOSAVE_TICKS) {
                        short var10 = 900;
                        return this.ofAutoSaveTicks <= var10
                            ? var2 + Lang.get("of.options.save.45s")
                            : (
                                this.ofAutoSaveTicks <= 2 * var10
                                    ? var2 + Lang.get("of.options.save.90s")
                                    : (
                                        this.ofAutoSaveTicks <= 4 * var10
                                            ? var2 + Lang.get("of.options.save.3min")
                                            : (
                                                this.ofAutoSaveTicks <= 8 * var10
                                                    ? var2 + Lang.get("of.options.save.6min")
                                                    : (
                                                        this.ofAutoSaveTicks <= 16 * var10
                                                            ? var2 + Lang.get("of.options.save.12min")
                                                            : var2 + Lang.get("of.options.save.24min")
                                                    )
                                            )
                                    )
                            );
                    }

                    if (par0 == GameSettings.Options.BETTER_GRASS) {
                        switch (this.ofBetterGrass) {
                            case 1:
                                return var2 + Lang.getFast();
                            case 2:
                                return var2 + Lang.getFancy();
                            default:
                                return var2 + Lang.getOff();
                        }
                    } else if (par0 == GameSettings.Options.CONNECTED_TEXTURES) {
                        switch (this.ofConnectedTextures) {
                            case 1:
                                return var2 + Lang.getFast();
                            case 2:
                                return var2 + Lang.getFancy();
                            default:
                                return var2 + Lang.getOff();
                        }
                    } else {
                        if (par0 == GameSettings.Options.WEATHER) {
                            return this.ofWeather ? var2 + Lang.getOn() : var2 + Lang.getOff();
                        }

                        if (par0 == GameSettings.Options.SKY) {
                            return this.ofSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
                        }

                        if (par0 == GameSettings.Options.STARS) {
                            return this.ofStars ? var2 + Lang.getOn() : var2 + Lang.getOff();
                        }

                        if (par0 == GameSettings.Options.SUN_MOON) {
                            return this.ofSunMoon ? var2 + Lang.getOn() : var2 + Lang.getOff();
                        }

                        if (par0 == GameSettings.Options.VIGNETTE) {
                            switch (this.ofVignette) {
                                case 1:
                                    return var2 + Lang.getFast();
                                case 2:
                                    return var2 + Lang.getFancy();
                                default:
                                    return var2 + Lang.getDefault();
                            }
                        } else {
                            if (par0 == GameSettings.Options.CHUNK_UPDATES) {
                                return var2 + this.ofChunkUpdates;
                            }

                            if (par0 == GameSettings.Options.CHUNK_UPDATES_DYNAMIC) {
                                return this.ofChunkUpdatesDynamic ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            }

                            if (par0 == GameSettings.Options.TIME) {
                                return this.ofTime == 1
                                    ? var2 + Lang.get("of.options.time.dayOnly")
                                    : (
                                        this.ofTime == 2
                                            ? var2 + Lang.get("of.options.time.nightOnly")
                                            : var2 + Lang.getDefault()
                                    );
                            }

                            if (par0 == GameSettings.Options.CLEAR_WATER) {
                                return this.ofClearWater ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            }

                            if (par0 == GameSettings.Options.AA_LEVEL) {
                                String var9 = "";
                                if (this.ofAaLevel != Config.getAntialiasingLevel()) {
                                    var9 = " (" + Lang.get("of.general.restart") + ")";
                                }

                                return this.ofAaLevel == 0 ? var2 + Lang.getOff() + var9 : var2 + this.ofAaLevel + var9;
                            } else if (par0 == GameSettings.Options.AF_LEVEL) {
                                return this.ofAfLevel == 1 ? var2 + Lang.getOff() : var2 + this.ofAfLevel;
                            } else if (par0 == GameSettings.Options.PROFILER) {
                                return this.ofProfiler ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.BETTER_SNOW) {
                                return this.ofBetterSnow ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.SWAMP_COLORS) {
                                return this.ofSwampColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.RANDOM_ENTITIES) {
                                return this.ofRandomEntities ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.SMOOTH_BIOMES) {
                                return this.ofSmoothBiomes ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.CUSTOM_FONTS) {
                                return this.ofCustomFonts ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.CUSTOM_COLORS) {
                                return this.ofCustomColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.CUSTOM_SKY) {
                                return this.ofCustomSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.SHOW_CAPES) {
                                return this.ofShowCapes ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.CUSTOM_ITEMS) {
                                return this.ofCustomItems ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.NATURAL_TEXTURES) {
                                return this.ofNaturalTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.EMISSIVE_TEXTURES) {
                                return this.ofEmissiveTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.FAST_MATH) {
                                return this.ofFastMath ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.TRANSLUCENT_BLOCKS) {
                                return this.ofTranslucentBlocks == 1
                                    ? var2 + Lang.getFast()
                                    : (
                                        this.ofTranslucentBlocks == 2
                                            ? var2 + Lang.getFancy()
                                            : var2 + Lang.getDefault()
                                    );
                            } else if (par0 == GameSettings.Options.LAZY_CHUNK_LOADING) {
                                return this.ofLazyChunkLoading ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.RENDER_REGIONS) {
                                return this.ofRenderRegions ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.SMART_ANIMATIONS) {
                                return this.ofSmartAnimations ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.DYNAMIC_FOV) {
                                return this.ofDynamicFov ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.ALTERNATE_BLOCKS) {
                                return this.ofAlternateBlocks ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.DYNAMIC_LIGHTS) {
                                int var8 = indexOf(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
                                return var2 + getTranslation(KEYS_DYNAMIC_LIGHTS, var8);
                            } else if (par0 == GameSettings.Options.SCREENSHOT_SIZE) {
                                return this.ofScreenshotSize <= 1
                                    ? var2 + Lang.getDefault()
                                    : var2 + this.ofScreenshotSize + "x";
                            } else if (par0 == GameSettings.Options.CUSTOM_ENTITY_MODELS) {
                                return this.ofCustomEntityModels ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.CUSTOM_GUIS) {
                                return this.ofCustomGuis ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.SHOW_GL_ERRORS) {
                                return this.ofShowGlErrors ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.FULLSCREEN_MODE) {
                                return this.ofFullscreenMode.equals("Default")
                                    ? var2 + Lang.getDefault()
                                    : var2 + this.ofFullscreenMode;
                            } else if (par0 == GameSettings.Options.HELD_ITEM_TOOLTIPS) {
                                return this.heldItemTooltips ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.ADVANCED_TOOLTIPS) {
                                return this.advancedItemTooltips ? var2 + Lang.getOn() : var2 + Lang.getOff();
                            } else if (par0 == GameSettings.Options.FRAMERATE_LIMIT) {
                                float var3 = this.getOptionFloatValue(par0);
                                return var3 == 0.0F
                                    ? var2 + Lang.get("of.options.framerateLimit.vsync")
                                    : (
                                        var3 == par0.$VALUES
                                            ? var2 + I18n.format("options.framerateLimit.max")
                                            : var2 + (int)var3 + " fps"
                                    );
                            } else {
                                return null;
                            }
                        }
                    }
                }
            }
        }
    }

    public void loadOfOptions() {
        try {
            File var1 = this.optionsFileOF;
            if (!var1.exists()) {
                var1 = this.optionsFile;
            }

            if (!var1.exists()) {
                return;
            }

            BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(var1), "UTF-8"));
            String var3 = "";

            while ((var3 = var2.readLine()) != null) {
                try {
                    String[] var4 = var3.split(":");
                    if (var4[0].equals("ofRenderDistanceChunks") && var4.length >= 2) {
                        this.renderDistanceChunks = Integer.valueOf(var4[1]);
                        this.renderDistanceChunks = Config.limit(this.renderDistanceChunks, 2, 1024);
                    }

                    if (var4[0].equals("ofFogType") && var4.length >= 2) {
                        this.ofFogType = Integer.valueOf(var4[1]);
                        this.ofFogType = Config.limit(this.ofFogType, 1, 3);
                    }

                    if (var4[0].equals("ofFogStart") && var4.length >= 2) {
                        this.ofFogStart = Float.valueOf(var4[1]);
                        if (this.ofFogStart < 0.2F) {
                            this.ofFogStart = 0.2F;
                        }

                        if (this.ofFogStart > 0.81F) {
                            this.ofFogStart = 0.8F;
                        }
                    }

                    if (var4[0].equals("ofMipmapType") && var4.length >= 2) {
                        this.ofMipmapType = Integer.valueOf(var4[1]);
                        this.ofMipmapType = Config.limit(this.ofMipmapType, 0, 3);
                    }

                    if (var4[0].equals("ofOcclusionFancy") && var4.length >= 2) {
                        this.ofOcclusionFancy = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSmoothFps") && var4.length >= 2) {
                        this.ofSmoothFps = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSmoothWorld") && var4.length >= 2) {
                        this.ofSmoothWorld = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAoLevel") && var4.length >= 2) {
                        this.ofAoLevel = Float.valueOf(var4[1]);
                        this.ofAoLevel = Config.limit(this.ofAoLevel, 0.0F, 1.0F);
                    }

                    if (var4[0].equals("ofClouds") && var4.length >= 2) {
                        this.ofClouds = Integer.valueOf(var4[1]);
                        this.ofClouds = Config.limit(this.ofClouds, 0, 3);
                        this.updateRenderClouds();
                    }

                    if (var4[0].equals("ofCloudsHeight") && var4.length >= 2) {
                        this.ofCloudsHeight = Float.valueOf(var4[1]);
                        this.ofCloudsHeight = Config.limit(this.ofCloudsHeight, 0.0F, 1.0F);
                    }

                    if (var4[0].equals("ofTrees") && var4.length >= 2) {
                        this.ofTrees = Integer.valueOf(var4[1]);
                        this.ofTrees = limit(this.ofTrees, OF_TREES_VALUES);
                    }

                    if (var4[0].equals("ofDroppedItems") && var4.length >= 2) {
                        this.ofDroppedItems = Integer.valueOf(var4[1]);
                        this.ofDroppedItems = Config.limit(this.ofDroppedItems, 0, 2);
                    }

                    if (var4[0].equals("ofRain") && var4.length >= 2) {
                        this.ofRain = Integer.valueOf(var4[1]);
                        this.ofRain = Config.limit(this.ofRain, 0, 3);
                    }

                    if (var4[0].equals("ofAnimatedWater") && var4.length >= 2) {
                        this.ofAnimatedWater = Integer.valueOf(var4[1]);
                        this.ofAnimatedWater = Config.limit(this.ofAnimatedWater, 0, 2);
                    }

                    if (var4[0].equals("ofAnimatedLava") && var4.length >= 2) {
                        this.ofAnimatedLava = Integer.valueOf(var4[1]);
                        this.ofAnimatedLava = Config.limit(this.ofAnimatedLava, 0, 2);
                    }

                    if (var4[0].equals("ofAnimatedFire") && var4.length >= 2) {
                        this.ofAnimatedFire = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedPortal") && var4.length >= 2) {
                        this.ofAnimatedPortal = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedRedstone") && var4.length >= 2) {
                        this.ofAnimatedRedstone = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedExplosion") && var4.length >= 2) {
                        this.ofAnimatedExplosion = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedFlame") && var4.length >= 2) {
                        this.ofAnimatedFlame = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedSmoke") && var4.length >= 2) {
                        this.ofAnimatedSmoke = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofVoidParticles") && var4.length >= 2) {
                        this.ofVoidParticles = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofWaterParticles") && var4.length >= 2) {
                        this.ofWaterParticles = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofPortalParticles") && var4.length >= 2) {
                        this.ofPortalParticles = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofPotionParticles") && var4.length >= 2) {
                        this.ofPotionParticles = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofFireworkParticles") && var4.length >= 2) {
                        this.ofFireworkParticles = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofDrippingWaterLava") && var4.length >= 2) {
                        this.ofDrippingWaterLava = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedTerrain") && var4.length >= 2) {
                        this.ofAnimatedTerrain = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAnimatedTextures") && var4.length >= 2) {
                        this.ofAnimatedTextures = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofRainSplash") && var4.length >= 2) {
                        this.ofRainSplash = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofLagometer") && var4.length >= 2) {
                        this.ofLagometer = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofShowFps") && var4.length >= 2) {
                        this.ofShowFps = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAutoSaveTicks") && var4.length >= 2) {
                        this.ofAutoSaveTicks = Integer.valueOf(var4[1]);
                        this.ofAutoSaveTicks = Config.limit(this.ofAutoSaveTicks, 40, 40000);
                    }

                    if (var4[0].equals("ofBetterGrass") && var4.length >= 2) {
                        this.ofBetterGrass = Integer.valueOf(var4[1]);
                        this.ofBetterGrass = Config.limit(this.ofBetterGrass, 1, 3);
                    }

                    if (var4[0].equals("ofConnectedTextures") && var4.length >= 2) {
                        this.ofConnectedTextures = Integer.valueOf(var4[1]);
                        this.ofConnectedTextures = Config.limit(this.ofConnectedTextures, 1, 3);
                    }

                    if (var4[0].equals("ofWeather") && var4.length >= 2) {
                        this.ofWeather = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSky") && var4.length >= 2) {
                        this.ofSky = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofStars") && var4.length >= 2) {
                        this.ofStars = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSunMoon") && var4.length >= 2) {
                        this.ofSunMoon = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofVignette") && var4.length >= 2) {
                        this.ofVignette = Integer.valueOf(var4[1]);
                        this.ofVignette = Config.limit(this.ofVignette, 0, 2);
                    }

                    if (var4[0].equals("ofChunkUpdates") && var4.length >= 2) {
                        this.ofChunkUpdates = Integer.valueOf(var4[1]);
                        this.ofChunkUpdates = Config.limit(this.ofChunkUpdates, 1, 5);
                    }

                    if (var4[0].equals("ofChunkUpdatesDynamic") && var4.length >= 2) {
                        this.ofChunkUpdatesDynamic = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofTime") && var4.length >= 2) {
                        this.ofTime = Integer.valueOf(var4[1]);
                        this.ofTime = Config.limit(this.ofTime, 0, 2);
                    }

                    if (var4[0].equals("ofClearWater") && var4.length >= 2) {
                        this.ofClearWater = Boolean.valueOf(var4[1]);
                        this.updateWaterOpacity();
                    }

                    if (var4[0].equals("ofAaLevel") && var4.length >= 2) {
                        this.ofAaLevel = Integer.valueOf(var4[1]);
                        this.ofAaLevel = Config.limit(this.ofAaLevel, 0, 16);
                    }

                    if (var4[0].equals("ofAfLevel") && var4.length >= 2) {
                        this.ofAfLevel = Integer.valueOf(var4[1]);
                        this.ofAfLevel = Config.limit(this.ofAfLevel, 1, 16);
                    }

                    if (var4[0].equals("ofProfiler") && var4.length >= 2) {
                        this.ofProfiler = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofBetterSnow") && var4.length >= 2) {
                        this.ofBetterSnow = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSwampColors") && var4.length >= 2) {
                        this.ofSwampColors = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofRandomEntities") && var4.length >= 2) {
                        this.ofRandomEntities = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofSmoothBiomes") && var4.length >= 2) {
                        this.ofSmoothBiomes = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofCustomFonts") && var4.length >= 2) {
                        this.ofCustomFonts = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofCustomColors") && var4.length >= 2) {
                        this.ofCustomColors = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofCustomItems") && var4.length >= 2) {
                        this.ofCustomItems = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofCustomSky") && var4.length >= 2) {
                        this.ofCustomSky = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofShowCapes") && var4.length >= 2) {
                        this.ofShowCapes = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofNaturalTextures") && var4.length >= 2) {
                        this.ofNaturalTextures = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofEmissiveTextures") && var4.length >= 2) {
                        this.ofEmissiveTextures = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofLazyChunkLoading") && var4.length >= 2) {
                        this.ofLazyChunkLoading = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofRenderRegions") && var4.length >= 2) {
                        this.ofRenderRegions = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofChunkRenderer") && var4.length >= 2) {
                        this.ofChunkRenderer = "legacy_optifine".equalsIgnoreCase(var4[1])
                            ? "legacy_optifine"
                            : "Nothirium";
                    }

                    if (var4[0].equals("ofNothiriumBackend") && var4.length >= 2) {
                        this.ofNothiriumBackend = var4[1];
                    }

                    if (var4[0].equals("ofSmartAnimations") && var4.length >= 2) {
                        this.ofSmartAnimations = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofDynamicFov") && var4.length >= 2) {
                        this.ofDynamicFov = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofAlternateBlocks") && var4.length >= 2) {
                        this.ofAlternateBlocks = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofDynamicLights") && var4.length >= 2) {
                        this.ofDynamicLights = Integer.valueOf(var4[1]);
                        this.ofDynamicLights = limit(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
                    }

                    if (var4[0].equals("ofScreenshotSize") && var4.length >= 2) {
                        this.ofScreenshotSize = Integer.valueOf(var4[1]);
                        this.ofScreenshotSize = Config.limit(this.ofScreenshotSize, 1, 4);
                    }

                    if (var4[0].equals("ofCustomEntityModels") && var4.length >= 2) {
                        this.ofCustomEntityModels = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofCustomGuis") && var4.length >= 2) {
                        this.ofCustomGuis = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofShowGlErrors") && var4.length >= 2) {
                        this.ofShowGlErrors = Boolean.valueOf(var4[1]);
                    }

                    if (var4[0].equals("ofFullscreenMode") && var4.length >= 2) {
                        this.ofFullscreenMode = var4[1];
                    }

                    if (var4[0].equals("ofFastMath") && var4.length >= 2) {
                        this.ofFastMath = Boolean.valueOf(var4[1]);
                        MathHelper.fastMath = this.ofFastMath;
                    }

                    if (var4[0].equals("ofTranslucentBlocks") && var4.length >= 2) {
                        this.ofTranslucentBlocks = Integer.valueOf(var4[1]);
                        this.ofTranslucentBlocks = Config.limit(this.ofTranslucentBlocks, 0, 2);
                    }

                    if (var4[0].equals("key_" + this.ofKeyBindZoom.getKeyDescription())) {
                        this.ofKeyBindZoom.setKeyCode(Integer.parseInt(var4[1]));
                    }
                } catch (Exception var5) {
                    Config.dbg("Skipping bad option: " + var3);
                    var5.printStackTrace();
                }
            }

            KeyUtils.fixKeyConflicts(this.keyBindings, new KeyBinding[]{this.ofKeyBindZoom});
            KeyBinding.resetKeyBindingArrayAndHash();
            var2.close();
        } catch (Exception var6) {
            Config.warn("Failed to load options");
            var6.printStackTrace();
        }
    }

    public void saveOfOptions() {
        try {
            PrintWriter var1 = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(this.optionsFileOF), "UTF-8")
            );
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
            var1.close();
        } catch (Exception var2) {
            Config.warn("Failed to save options");
            var2.printStackTrace();
        }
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
        this.ofChunkRenderer = "legacy_optifine";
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

    public void setAllAnimations(boolean par0) {
        int var2 = par0 ? 0 : 2;
        this.ofAnimatedWater = var2;
        this.ofAnimatedLava = var2;
        this.ofAnimatedFire = par0;
        this.ofAnimatedPortal = par0;
        this.ofAnimatedRedstone = par0;
        this.ofAnimatedExplosion = par0;
        this.ofAnimatedFlame = par0;
        this.ofAnimatedSmoke = par0;
        this.ofVoidParticles = par0;
        this.ofWaterParticles = par0;
        this.ofRainSplash = par0;
        this.ofPortalParticles = par0;
        this.ofPotionParticles = par0;
        this.ofFireworkParticles = par0;
        this.particleSetting = par0 ? 0 : 2;
        this.ofDrippingWaterLava = par0;
        this.ofAnimatedTerrain = par0;
        this.ofAnimatedTextures = par0;
    }

    private static int nextValue(int par0, int[] par1) {
        int var2 = indexOf(par0, par1);
        if (var2 < 0) {
            return par1[0];
        }

        if (++var2 >= par1.length) {
            var2 = 0;
        }

        return par1[var2];
    }

    private static int limit(int par0, int[] par1) {
        int var2 = indexOf(par0, par1);
        return var2 < 0 ? par1[0] : par0;
    }

    private static int indexOf(int par0, int[] par1) {
        for (int var2 = 0; var2 < par1.length; var2++) {
            if (par1[var2] == par0) {
                return var2;
            }
        }

        return -1;
    }

    public enum Options {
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

        public static GameSettings.Options getEnumOptions(int par0) {
            for (GameSettings.Options var4 : values()) {
                if (var4.returnEnumOrdinal() == par0) {
                    return var4;
                }
            }

            return null;
        }

        Options(String par2, boolean par3, boolean par4) {
            this(par2, par3, par4, 0.0F, 1.0F, 0.0F);
        }

        Options(String par2, boolean par3, boolean par4, float par5, float par6, float par7) {
            this.valueStep = par2;
            this.enumBoolean = par3;
            this.enumString = par4;
            this.valueMax = par5;
            this.$VALUES = par6;
            this.valueMin = par7;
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

        public void setValueMax(float par0) {
            this.$VALUES = par0;
        }

        public float normalizeValue(float par0) {
            return MathHelper.clamp_float(
                (this.snapToStepClamp(par0) - this.valueMax) / (this.$VALUES - this.valueMax), 0.0F, 1.0F
            );
        }

        public float denormalizeValue(float par0) {
            return this.snapToStepClamp(
                this.valueMax + (this.$VALUES - this.valueMax) * MathHelper.clamp_float(par0, 0.0F, 1.0F)
            );
        }

        public float snapToStepClamp(float par0) {
            par0 = this.snapToStep(par0);
            return MathHelper.clamp_float(par0, this.valueMax, this.$VALUES);
        }

        protected float snapToStep(float par0) {
            if (this.valueMin > 0.0F) {
                par0 = this.valueMin * Math.round(par0 / this.valueMin);
            }

            return par0;
        }
    }
}
