package net.minecraft.src;

import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.URI;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.DynamicLights;
import net.optifine.GlErrors;
import net.optifine.VersionCheckThread;
import net.optifine.config.GlVersion;
import net.optifine.gui.GuiMessage;
import net.optifine.reflect.Reflector;
import net.optifine.shaders.Shaders;
import net.optifine.util.DisplayModeComparator;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.TextureUtils;
import net.optifine.util.TimedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;

public class Config {
   public static final String OF_NAME = "OptiFine";
   public static final String MC_VERSION = "1.8.9";
   public static final String OF_EDITION = "HD_U";
   public static final String OF_RELEASE = "M5";
   public static final String VERSION = "OptiFine_1.8.9_HD_U_M5";
   private static String build = null;
   private static String newRelease = null;
   private static boolean notify64BitJava = false;
   public static String openGlVersion = null;
   public static String openGlRenderer = null;
   public static String openGlVendor = null;
   public static String[] openGlExtensions = null;
   public static GlVersion glVersion = null;
   public static GlVersion glslVersion = null;
   public static int minecraftVersionInt = -1;
   public static boolean fancyFogAvailable = false;
   public static boolean occlusionAvailable = false;
   private static GameSettings gameSettings = null;
   private static Minecraft minecraft = Minecraft.getMinecraft();
   private static boolean initialized = false;
   private static Thread minecraftThread = null;
   private static DisplayMode desktopDisplayMode = null;
   private static DisplayMode[] displayModes = null;
   private static int antialiasingLevel = 0;
   private static int availableProcessors = 0;
   public static boolean zoomMode = false;
   public static boolean zoomSmoothCamera = false;
   private static int texturePackClouds = 0;
   public static boolean waterOpacityChanged = false;
   private static boolean fullscreenModeChecked = false;
   private static boolean desktopModeChecked = false;
   private static DefaultResourcePack defaultResourcePackLazy = null;
   public static final Float DEF_ALPHA_FUNC_LEVEL = 0.1F;
   private static final Logger LOGGER = LogManager.getLogger();
   public static final boolean logDetail = System.getProperty("log.detail", "false").equals("true");
   private static String mcDebugLast = null;
   private static int fpsMinLast = 0;
   public static float renderPartialTicks;

   public static String getVersion() {
      return "OptiFine_1.8.9_HD_U_M5";
   }

   public static String getVersionDebug() {
      StringBuffer var0 = new StringBuffer(32);
      if (isDynamicLights()) {
         var0.append("DL: ");
         var0.append(String.valueOf(DynamicLights.getCount()));
         var0.append(", ");
      }

      var0.append("OptiFine_1.8.9_HD_U_M5");
      String var1 = Shaders.getShaderPackName();
      if (var1 != null) {
         var0.append(", ");
         var0.append(var1);
      }

      return var0.toString();
   }

   public static void initGameSettings(GameSettings var0) {
      if (gameSettings == null) {
         gameSettings = var0;
         desktopDisplayMode = Display.getDesktopDisplayMode();
         updateAvailableProcessors();
      }
   }

   public static void initDisplay() {
      checkInitialized();
      antialiasingLevel = gameSettings.ofAaLevel;
      checkDisplaySettings();
      checkDisplayMode();
      minecraftThread = Thread.currentThread();
      updateThreadPriorities();
      Shaders.startup(Minecraft.getMinecraft());
   }

   public static void checkInitialized() {
      if (!initialized && Display.isCreated()) {
         initialized = true;
         checkOpenGlCaps();
         startVersionCheckThread();
      }
   }

   private static void checkOpenGlCaps() {
      log("");
      log(getVersion());
      log("Build: " + getBuild());
      log("OS: " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version"));
      log("Java: " + System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
      log("VM: " + System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor"));
      log("LWJGL: " + Sys.getVersion());
      openGlVersion = GL11.glGetString(7938);
      openGlRenderer = GL11.glGetString(7937);
      openGlVendor = GL11.glGetString(7936);
      log("OpenGL: " + openGlRenderer + ", version " + openGlVersion + ", " + openGlVendor);
      log("OpenGL Version: " + getOpenGlVersionString());
      if (!GLContext.getCapabilities().OpenGL12) {
         log("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
      }

      fancyFogAvailable = GLContext.getCapabilities().GL_NV_fog_distance;
      if (!fancyFogAvailable) {
         log("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
      }

      occlusionAvailable = GLContext.getCapabilities().GL_ARB_occlusion_query;
      if (!occlusionAvailable) {
         log("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
      }

      int var0 = TextureUtils.getGLMaximumTextureSize();
      dbg("Maximum texture size: " + var0 + "x" + var0);
   }

   public static String getBuild() {
      if (build == null) {
         try {
            InputStream var0 = Config.class.getResourceAsStream("/buildof.txt");
            if (var0 == null) {
               return null;
            }

            build = readLines(var0)[0];
         } catch (Exception var1) {
            warn("" + var1.getClass().getName() + ": " + var1.getMessage());
            build = "";
         }
      }

      return build;
   }

   public static boolean isFancyFogAvailable() {
      return fancyFogAvailable;
   }

   public static boolean isOcclusionAvailable() {
      return occlusionAvailable;
   }

   public static int getMinecraftVersionInt() {
      if (minecraftVersionInt < 0) {
         String[] var0 = tokenize("1.8.9", ".");
         int var1 = 0;
         if (var0.length > 0) {
            var1 = 0 + 10000 * parseInt(var0[0], 0);
         }

         if (var0.length > 1) {
            var1 += 100 * parseInt(var0[1], 0);
         }

         if (var0.length > 2) {
            var1 += 1 * parseInt(var0[2], 0);
         }

         minecraftVersionInt = var1;
      }

      return minecraftVersionInt;
   }

   public static String getOpenGlVersionString() {
      GlVersion var0 = getGlVersion();
      return "" + var0.getMajor() + "." + var0.getMinor() + "." + var0.getRelease();
   }

   private static GlVersion getGlVersionLwjgl() {
      return GLContext.getCapabilities().OpenGL44
         ? new GlVersion(4, 4)
         : (
            GLContext.getCapabilities().OpenGL43
               ? new GlVersion(4, 3)
               : (
                  GLContext.getCapabilities().OpenGL42
                     ? new GlVersion(4, 2)
                     : (
                        GLContext.getCapabilities().OpenGL41
                           ? new GlVersion(4, 1)
                           : (
                              GLContext.getCapabilities().OpenGL40
                                 ? new GlVersion(4, 0)
                                 : (
                                    GLContext.getCapabilities().OpenGL33
                                       ? new GlVersion(3, 3)
                                       : (
                                          GLContext.getCapabilities().OpenGL32
                                             ? new GlVersion(3, 2)
                                             : (
                                                GLContext.getCapabilities().OpenGL31
                                                   ? new GlVersion(3, 1)
                                                   : (
                                                      GLContext.getCapabilities().OpenGL30
                                                         ? new GlVersion(3, 0)
                                                         : (
                                                            GLContext.getCapabilities().OpenGL21
                                                               ? new GlVersion(2, 1)
                                                               : (
                                                                  GLContext.getCapabilities().OpenGL20
                                                                     ? new GlVersion(2, 0)
                                                                     : (
                                                                        GLContext.getCapabilities().OpenGL15
                                                                           ? new GlVersion(1, 5)
                                                                           : (
                                                                              GLContext.getCapabilities().OpenGL14
                                                                                 ? new GlVersion(1, 4)
                                                                                 : (
                                                                                    GLContext.getCapabilities().OpenGL13
                                                                                       ? new GlVersion(1, 3)
                                                                                       : (
                                                                                          GLContext.getCapabilities().OpenGL12
                                                                                             ? new GlVersion(1, 2)
                                                                                             : (
                                                                                                GLContext.getCapabilities().OpenGL11
                                                                                                   ? new GlVersion(1, 1)
                                                                                                   : new GlVersion(1, 0)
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

   public static GlVersion getGlVersion() {
      if (glVersion == null) {
         String var0 = GL11.glGetString(7938);
         glVersion = parseGlVersion(var0, (GlVersion)null);
         if (glVersion == null) {
            glVersion = getGlVersionLwjgl();
         }

         if (glVersion == null) {
            glVersion = new GlVersion(1, 0);
         }
      }

      return glVersion;
   }

   public static GlVersion getGlslVersion() {
      if (glslVersion == null) {
         String var0 = GL11.glGetString(35724);
         glslVersion = parseGlVersion(var0, (GlVersion)null);
         if (glslVersion == null) {
            glslVersion = new GlVersion(1, 10);
         }
      }

      return glslVersion;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static GlVersion parseGlVersion(String var0, GlVersion var1) {
      if (var0 == null) {
         return var1;
      } else {
         Matcher var3;
         try {
            Pattern var2 = Pattern.compile("([0-9]+)\\.([0-9]+)(\\.([0-9]+))?(.+)?");
            var3 = var2.matcher(var0);
            if (!var3.matches()) {
               return var1;
            }
         } catch (Exception var10) {
            var10.printStackTrace();
            return var1;
         }

         int var4;
         int var5;
         int var10000;
         label29: {
            try {
               var4 = Integer.parseInt(var3.group(1));
               var5 = Integer.parseInt(var3.group(2));
               if (var3.group(4) != null) {
                  var10000 = Integer.parseInt(var3.group(4));
                  break label29;
               }
            } catch (Exception var9) {
               var9.printStackTrace();
               return var1;
            }

            var10000 = 0;
         }

         try {
            int var6 = var10000;
            String var7 = var3.group(5);
            return new GlVersion(var4, var5, var6, var7);
         } catch (Exception var8) {
            var8.printStackTrace();
            return var1;
         }
      }
   }

   public static String[] getOpenGlExtensions() {
      if (openGlExtensions == null) {
         openGlExtensions = detectOpenGlExtensions();
      }

      return openGlExtensions;
   }

   // $VF: Accidentally destroyed if statement, the decompiled code is not correct!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String[] detectOpenGlExtensions() {
      GlVersion var0 = getGlVersion();
      if (var0.getMajor() >= 3)
      int var1 = GL11.glGetInteger(33309);
      if (var1 > 0)
      String[] var2 = new String[var1];
      int var3 = 0;
      if (var3 < var1)
      var2[var3] = GL30.glGetStringi(7939, var3);
      var3++;
      return var2;

      try {
         String var6 = GL11.glGetString(7939);
         return var6.split(" ");
      } catch (Exception var5) {
         var5.printStackTrace();
         return new String[0];
      }
   }

   public static void updateThreadPriorities() {
      updateAvailableProcessors();
      if (isSingleProcessor()) {
         if (isSmoothWorld()) {
            minecraftThread.setPriority(10);
            setThreadPriority("Server thread", 1);
         } else {
            minecraftThread.setPriority(5);
            setThreadPriority("Server thread", 5);
         }
      } else {
         minecraftThread.setPriority(10);
         setThreadPriority("Server thread", 5);
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private static void setThreadPriority(String var0, int var1) {
      ThreadGroup var2;
      try {
         var2 = Thread.currentThread().getThreadGroup();
         if (var2 == null) {
            return;
         }
      } catch (Throwable var9) {
         warn(var9.getClass().getName() + ": " + var9.getMessage());
         return;
      }

      Thread[] var4;
      int var5;
      try {
         int var3 = (var2.activeCount() + 10) * 2;
         var4 = new Thread[var3];
         var2.enumerate(var4, false);
         var5 = 0;
      } catch (Throwable var7) {
         warn(var7.getClass().getName() + ": " + var7.getMessage());
         return;
      }

      while (true) {
         try {
            if (var5 >= var4.length) {
               break;
            }

            Thread var6 = var4[var5];
            if (var6 != null && var6.getName().startsWith(var0)) {
               var6.setPriority(var1);
            }
         } catch (Throwable var8) {
            warn(var8.getClass().getName() + ": " + var8.getMessage());
            break;
         }

         var5++;
      }
   }

   public static boolean isMinecraftThread() {
      return Thread.currentThread() == minecraftThread;
   }

   private static void startVersionCheckThread() {
      VersionCheckThread var0 = new VersionCheckThread();
      var0.start();
   }

   public static boolean isMipmaps() {
      return gameSettings.mipmapLevels > 0;
   }

   public static int getMipmapLevels() {
      return gameSettings.mipmapLevels;
   }

   public static int getMipmapType() {
      switch (gameSettings.ofMipmapType) {
         case 0:
            return 9986;
         case 1:
            return 9986;
         case 2:
            if (isMultiTexture()) {
               return 9985;
            }

            return 9986;
         case 3:
            if (isMultiTexture()) {
               return 9987;
            }

            return 9986;
         default:
            return 9986;
      }
   }

   public static boolean isUseAlphaFunc() {
      float var0 = getAlphaFuncLevel();
      return var0 > DEF_ALPHA_FUNC_LEVEL + 1.0E-5F;
   }

   public static float getAlphaFuncLevel() {
      return DEF_ALPHA_FUNC_LEVEL;
   }

   public static boolean isFogFancy() {
      return !isFancyFogAvailable() ? false : gameSettings.ofFogType == 2;
   }

   public static boolean isFogFast() {
      return gameSettings.ofFogType == 1;
   }

   public static boolean isFogOff() {
      return gameSettings.ofFogType == 3;
   }

   public static boolean isFogOn() {
      return gameSettings.ofFogType != 3;
   }

   public static float getFogStart() {
      return gameSettings.ofFogStart;
   }

   public static void detail(String var0) {
      if (logDetail) {
         LOGGER.info("[OptiFine] " + var0);
      }
   }

   public static void dbg(String var0) {
      LOGGER.info("[OptiFine] " + var0);
   }

   public static void warn(String var0) {
      LOGGER.warn("[OptiFine] " + var0);
   }

   public static void error(String var0) {
      LOGGER.error("[OptiFine] " + var0);
   }

   public static void log(String var0) {
      dbg(var0);
   }

   public static int getUpdatesPerFrame() {
      return gameSettings.ofChunkUpdates;
   }

   public static boolean isDynamicUpdates() {
      return gameSettings.ofChunkUpdatesDynamic;
   }

   public static boolean isRainFancy() {
      return gameSettings.ofRain == 0 ? gameSettings.fancyGraphics : gameSettings.ofRain == 2;
   }

   public static boolean isRainOff() {
      return gameSettings.ofRain == 3;
   }

   public static boolean isCloudsFancy() {
      return gameSettings.ofClouds != 0
         ? gameSettings.ofClouds == 2
         : (
            isShaders() && !Shaders.shaderPackClouds.isDefault()
               ? Shaders.shaderPackClouds.isFancy()
               : (texturePackClouds != 0 ? texturePackClouds == 2 : gameSettings.fancyGraphics)
         );
   }

   public static boolean isCloudsOff() {
      return gameSettings.ofClouds != 0
         ? gameSettings.ofClouds == 3
         : (isShaders() && !Shaders.shaderPackClouds.isDefault() ? Shaders.shaderPackClouds.isOff() : (texturePackClouds != 0 ? texturePackClouds == 3 : false));
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static void updateTexturePackClouds() {
      texturePackClouds = 0;
      IResourceManager var0 = getResourceManager();
      if (var0 != null) {
         InputStream var1;
         try {
            var1 = var0.getResource(new ResourceLocation("mcpatcher/color.properties")).getInputStream();
            if (var1 == null) {
               return;
            }
         } catch (Exception var8) {
            return;
         }

         String var3;
         try {
            PropertiesOrdered var2 = new PropertiesOrdered();
            var2.load(var1);
            var1.close();
            var3 = var2.getProperty("clouds");
            if (var3 == null) {
               return;
            }
         } catch (Exception var7) {
            return;
         }

         label40: {
            try {
               dbg("Texture pack clouds: " + var3);
               var3 = var3.toLowerCase();
               if (!var3.equals("fast")) {
                  break label40;
               }
            } catch (Exception var6) {
               return;
            }

            texturePackClouds = 1;
         }

         label34: {
            try {
               if (!var3.equals("fancy")) {
                  break label34;
               }
            } catch (Exception var5) {
               return;
            }

            texturePackClouds = 2;
         }

         try {
            if (!var3.equals("off")) {
               return;
            }
         } catch (Exception var4) {
            return;
         }

         texturePackClouds = 3;
      }
   }

   public static ModelManager getModelManager() {
      return minecraft.getRenderItem().modelManager;
   }

   public static boolean isTreesFancy() {
      return gameSettings.ofTrees == 0 ? gameSettings.fancyGraphics : gameSettings.ofTrees != 1;
   }

   public static boolean isTreesSmart() {
      return gameSettings.ofTrees == 4;
   }

   public static boolean isCullFacesLeaves() {
      return gameSettings.ofTrees == 0 ? !gameSettings.fancyGraphics : gameSettings.ofTrees == 4;
   }

   public static boolean isDroppedItemsFancy() {
      return gameSettings.ofDroppedItems == 0 ? gameSettings.fancyGraphics : gameSettings.ofDroppedItems == 2;
   }

   public static int limit(int var0, int var1, int var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static float limit(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static double limit(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   public static float limitTo1(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static boolean isAnimatedWater() {
      return gameSettings.ofAnimatedWater != 2;
   }

   public static boolean isGeneratedWater() {
      return gameSettings.ofAnimatedWater == 1;
   }

   public static boolean isAnimatedPortal() {
      return gameSettings.ofAnimatedPortal;
   }

   public static boolean isAnimatedLava() {
      return gameSettings.ofAnimatedLava != 2;
   }

   public static boolean isGeneratedLava() {
      return gameSettings.ofAnimatedLava == 1;
   }

   public static boolean isAnimatedFire() {
      return gameSettings.ofAnimatedFire;
   }

   public static boolean isAnimatedRedstone() {
      return gameSettings.ofAnimatedRedstone;
   }

   public static boolean isAnimatedExplosion() {
      return gameSettings.ofAnimatedExplosion;
   }

   public static boolean isAnimatedFlame() {
      return gameSettings.ofAnimatedFlame;
   }

   public static boolean isAnimatedSmoke() {
      return gameSettings.ofAnimatedSmoke;
   }

   public static boolean isVoidParticles() {
      return gameSettings.ofVoidParticles;
   }

   public static boolean isWaterParticles() {
      return gameSettings.ofWaterParticles;
   }

   public static boolean isRainSplash() {
      return gameSettings.ofRainSplash;
   }

   public static boolean isPortalParticles() {
      return gameSettings.ofPortalParticles;
   }

   public static boolean isPotionParticles() {
      return gameSettings.ofPotionParticles;
   }

   public static boolean isFireworkParticles() {
      return gameSettings.ofFireworkParticles;
   }

   public static float getAmbientOcclusionLevel() {
      return isShaders() && Shaders.aoLevel >= 0.0F ? Shaders.aoLevel : gameSettings.ofAoLevel;
   }

   public static String listToString(List var0) {
      return listToString(var0, ", ");
   }

   public static String listToString(List var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.size() * 5);

         for (int var3 = 0; var3 < var0.size(); var3++) {
            Object var4 = var0.get(var3);
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(String.valueOf(var4));
         }

         return var2.toString();
      }
   }

   public static String arrayToString(Object[] var0) {
      return arrayToString(var0, ", ");
   }

   public static String arrayToString(Object[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(String.valueOf(var4));
         }

         return var2.toString();
      }
   }

   public static String arrayToString(int[] var0) {
      return arrayToString(var0, ", ");
   }

   public static String arrayToString(int[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            int var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(String.valueOf(var4));
         }

         return var2.toString();
      }
   }

   public static String arrayToString(float[] var0) {
      return arrayToString(var0, ", ");
   }

   public static String arrayToString(float[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            float var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(String.valueOf(var4));
         }

         return var2.toString();
      }
   }

   public static Minecraft getMinecraft() {
      return minecraft;
   }

   public static TextureManager getTextureManager() {
      return minecraft.getTextureManager();
   }

   public static IResourceManager getResourceManager() {
      return minecraft.getResourceManager();
   }

   public static InputStream getResourceStream(ResourceLocation var0) throws IOException {
      return getResourceStream(minecraft.getResourceManager(), var0);
   }

   public static InputStream getResourceStream(IResourceManager var0, ResourceLocation var1) throws IOException {
      IResource var2 = var0.getResource(var1);
      return var2 == null ? null : var2.getInputStream();
   }

   public static IResource getResource(ResourceLocation var0) throws IOException {
      return minecraft.getResourceManager().getResource(var0);
   }

   public static boolean hasResource(ResourceLocation var0) {
      if (var0 == null) {
         return false;
      } else {
         IResourcePack var1 = getDefiningResourcePack(var0);
         return var1 != null;
      }
   }

   public static boolean hasResource(IResourceManager var0, ResourceLocation var1) {
      try {
         IResource var2 = var0.getResource(var1);
         if (var2 != null) {
            return true;
         }
      } catch (IOException var3) {
         return false;
      }

      return false;
   }

   public static IResourcePack[] getResourcePacks() {
      ResourcePackRepository var0 = minecraft.getResourcePackRepository();
      List var1 = var0.getRepositoryEntries();
      ArrayList var2 = new ArrayList();

      for (Object var4 : var1) {
         ResourcePackRepository.Entry var5 = (ResourcePackRepository.Entry)var4;
         var2.add(var5.getResourcePack());
      }

      if (var0.getResourcePackInstance() != null) {
         var2.add(var0.getResourcePackInstance());
      }

      return var2.toArray(new IResourcePack[var2.size()]);
   }

   public static String getResourcePackNames() {
      if (minecraft.getResourcePackRepository() == null) {
         return "";
      } else {
         IResourcePack[] var0 = getResourcePacks();
         if (var0.length <= 0) {
            return getDefaultResourcePack().getPackName();
         } else {
            String[] var1 = new String[var0.length];

            for (int var2 = 0; var2 < var0.length; var2++) {
               var1[var2] = var0[var2].getPackName();
            }

            return arrayToString(var1);
         }
      }
   }

   public static DefaultResourcePack getDefaultResourcePack() {
      if (defaultResourcePackLazy == null) {
         Minecraft var0 = Minecraft.getMinecraft();
         defaultResourcePackLazy = (DefaultResourcePack)Reflector.getFieldValue(var0, Reflector.Minecraft_defaultResourcePack);
         if (defaultResourcePackLazy == null) {
            ResourcePackRepository var1 = var0.getResourcePackRepository();
            if (var1 != null) {
               defaultResourcePackLazy = (DefaultResourcePack)var1.rprDefaultResourcePack;
            }
         }
      }

      return defaultResourcePackLazy;
   }

   public static boolean isFromDefaultResourcePack(ResourceLocation var0) {
      IResourcePack var1 = getDefiningResourcePack(var0);
      return var1 == getDefaultResourcePack();
   }

   public static IResourcePack getDefiningResourcePack(ResourceLocation var0) {
      ResourcePackRepository var1 = minecraft.getResourcePackRepository();
      IResourcePack var2 = var1.getResourcePackInstance();
      if (var2 != null && var2.resourceExists(var0)) {
         return var2;
      } else {
         List var3 = var1.repositoryEntries;

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            ResourcePackRepository.Entry var5 = (ResourcePackRepository.Entry)var3.get(var4);
            IResourcePack var6 = var5.getResourcePack();
            if (var6.resourceExists(var0)) {
               return var6;
            }
         }

         return getDefaultResourcePack().resourceExists(var0) ? getDefaultResourcePack() : null;
      }
   }

   public static RenderGlobal getRenderGlobal() {
      return minecraft.renderGlobal;
   }

   public static boolean isBetterGrass() {
      return gameSettings.ofBetterGrass != 3;
   }

   public static boolean isBetterGrassFancy() {
      return gameSettings.ofBetterGrass == 2;
   }

   public static boolean isWeatherEnabled() {
      return gameSettings.ofWeather;
   }

   public static boolean isSkyEnabled() {
      return gameSettings.ofSky;
   }

   public static boolean isSunMoonEnabled() {
      return gameSettings.ofSunMoon;
   }

   public static boolean isSunTexture() {
      return !isSunMoonEnabled() ? false : !isShaders() || Shaders.isSun();
   }

   public static boolean isMoonTexture() {
      return !isSunMoonEnabled() ? false : !isShaders() || Shaders.isMoon();
   }

   public static boolean isVignetteEnabled() {
      return isShaders() && !Shaders.isVignette() ? false : (gameSettings.ofVignette == 0 ? gameSettings.fancyGraphics : gameSettings.ofVignette == 2);
   }

   public static boolean isStarsEnabled() {
      return gameSettings.ofStars;
   }

   public static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         var3.printStackTrace();
      }
   }

   public static boolean isTimeDayOnly() {
      return gameSettings.ofTime == 1;
   }

   public static boolean isTimeDefault() {
      return gameSettings.ofTime == 0;
   }

   public static boolean isTimeNightOnly() {
      return gameSettings.ofTime == 2;
   }

   public static boolean isClearWater() {
      return gameSettings.ofClearWater;
   }

   public static int getAnisotropicFilterLevel() {
      return gameSettings.ofAfLevel;
   }

   public static boolean isAnisotropicFiltering() {
      return getAnisotropicFilterLevel() > 1;
   }

   public static int getAntialiasingLevel() {
      return antialiasingLevel;
   }

   public static boolean isAntialiasing() {
      return getAntialiasingLevel() > 0;
   }

   public static boolean isAntialiasingConfigured() {
      return getGameSettings().ofAaLevel > 0;
   }

   public static boolean isMultiTexture() {
      return getAnisotropicFilterLevel() > 1 ? true : getAntialiasingLevel() > 0;
   }

   public static boolean between(int var0, int var1, int var2) {
      return var0 >= var1 && var0 <= var2;
   }

   public static boolean between(float var0, float var1, float var2) {
      return var0 >= var1 && var0 <= var2;
   }

   public static boolean isDrippingWaterLava() {
      return gameSettings.ofDrippingWaterLava;
   }

   public static boolean isBetterSnow() {
      return gameSettings.ofBetterSnow;
   }

   public static Dimension getFullscreenDimension() {
      if (desktopDisplayMode == null) {
         return null;
      } else if (gameSettings == null) {
         return new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight());
      } else {
         String var0 = gameSettings.ofFullscreenMode;
         if (var0.equals("Default")) {
            return new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight());
         } else {
            String[] var1 = tokenize(var0, " x");
            return var1.length < 2
               ? new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight())
               : new Dimension(parseInt(var1[0], -1), parseInt(var1[1], -1));
         }
      }
   }

   public static int parseInt(String var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            var0 = var0.trim();
            return Integer.parseInt(var0);
         } catch (NumberFormatException var2) {
            return var1;
         }
      }
   }

   public static float parseFloat(String var0, float var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            var0 = var0.trim();
            return Float.parseFloat(var0);
         } catch (NumberFormatException var2) {
            return var1;
         }
      }
   }

   public static boolean parseBoolean(String var0, boolean var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            var0 = var0.trim();
            return Boolean.parseBoolean(var0);
         } catch (NumberFormatException var2) {
            return var1;
         }
      }
   }

   public static Boolean parseBoolean(String var0, Boolean var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            var0 = var0.trim().toLowerCase();
            if (var0.equals("true")) {
               return Boolean.TRUE;
            }

            if (var0.equals("false")) {
               return Boolean.FALSE;
            }
         } catch (NumberFormatException var2) {
            return var1;
         }

         return var1;
      }
   }

   public static String[] tokenize(String var0, String var1) {
      StringTokenizer var2 = new StringTokenizer(var0, var1);
      ArrayList var3 = new ArrayList();

      while (var2.hasMoreTokens()) {
         String var4 = var2.nextToken();
         var3.add(var4);
      }

      return var3.toArray(new String[var3.size()]);
   }

   public static DisplayMode getDesktopDisplayMode() {
      return desktopDisplayMode;
   }

   public static DisplayMode[] getDisplayModes() {
      if (displayModes == null) {
         try {
            DisplayMode[] var0 = Display.getAvailableDisplayModes();
            Set var1 = getDisplayModeDimensions(var0);
            ArrayList var2 = new ArrayList();

            for (Dimension var4 : var1) {
               DisplayMode[] var5 = getDisplayModes(var0, var4);
               DisplayMode var6 = getDisplayMode(var5, desktopDisplayMode);
               if (var6 != null) {
                  var2.add(var6);
               }
            }

            DisplayMode[] var8 = var2.toArray(new DisplayMode[var2.size()]);
            Arrays.sort(var8, new DisplayModeComparator());
            return var8;
         } catch (Exception var7) {
            var7.printStackTrace();
            displayModes = new DisplayMode[]{desktopDisplayMode};
         }
      }

      return displayModes;
   }

   public static DisplayMode getLargestDisplayMode() {
      DisplayMode[] var0 = getDisplayModes();
      if (var0 != null && var0.length >= 1) {
         DisplayMode var1 = var0[var0.length - 1];
         return desktopDisplayMode.getWidth() > var1.getWidth()
            ? desktopDisplayMode
            : (desktopDisplayMode.getWidth() == var1.getWidth() && desktopDisplayMode.getHeight() > var1.getHeight() ? desktopDisplayMode : var1);
      } else {
         return desktopDisplayMode;
      }
   }

   private static Set<Dimension> getDisplayModeDimensions(DisplayMode[] var0) {
      HashSet var1 = new HashSet();

      for (int var2 = 0; var2 < var0.length; var2++) {
         DisplayMode var3 = var0[var2];
         Dimension var4 = new Dimension(var3.getWidth(), var3.getHeight());
         var1.add(var4);
      }

      return var1;
   }

   private static DisplayMode[] getDisplayModes(DisplayMode[] var0, Dimension var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var0.length; var3++) {
         DisplayMode var4 = var0[var3];
         if (var4.getWidth() == var1.getWidth() && var4.getHeight() == var1.getHeight()) {
            var2.add(var4);
         }
      }

      return var2.toArray(new DisplayMode[var2.size()]);
   }

   private static DisplayMode getDisplayMode(DisplayMode[] var0, DisplayMode var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            DisplayMode var3 = var0[var2];
            if (var3.getBitsPerPixel() == var1.getBitsPerPixel() && var3.getFrequency() == var1.getFrequency()) {
               return var3;
            }
         }
      }

      if (var0.length <= 0) {
         return null;
      } else {
         Arrays.sort(var0, new DisplayModeComparator());
         return var0[var0.length - 1];
      }
   }

   public static String[] getDisplayModeNames() {
      DisplayMode[] var0 = getDisplayModes();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         DisplayMode var3 = var0[var2];
         String var4 = "" + var3.getWidth() + "x" + var3.getHeight();
         var1[var2] = var4;
      }

      return var1;
   }

   public static DisplayMode getDisplayMode(Dimension var0) throws LWJGLException {
      DisplayMode[] var1 = getDisplayModes();

      for (int var2 = 0; var2 < var1.length; var2++) {
         DisplayMode var3 = var1[var2];
         if (var3.getWidth() == var0.width && var3.getHeight() == var0.height) {
            return var3;
         }
      }

      return desktopDisplayMode;
   }

   public static boolean isAnimatedTerrain() {
      return gameSettings.ofAnimatedTerrain;
   }

   public static boolean isAnimatedTextures() {
      return gameSettings.ofAnimatedTextures;
   }

   public static boolean isSwampColors() {
      return gameSettings.ofSwampColors;
   }

   public static boolean isRandomEntities() {
      return gameSettings.ofRandomEntities;
   }

   public static void checkGlError(String var0) {
      int var1 = GlStateManager.glGetError();
      if (var1 != 0 && GlErrors.isEnabled(var1)) {
         String var2 = getGlErrorString(var1);
         String var3 = String.format("OpenGL error: %s (%s), at: %s", var1, var2, var0);
         error(var3);
         if (isShowGlErrors() && TimedEvent.isActive("ShowGlError", 10000L)) {
            String var4 = I18n.format("of.message.openglError", var1, var2);
            minecraft.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText(var4));
         }
      }
   }

   public static boolean isSmoothBiomes() {
      return gameSettings.ofSmoothBiomes;
   }

   public static boolean isCustomColors() {
      return gameSettings.ofCustomColors;
   }

   public static boolean isCustomSky() {
      return gameSettings.ofCustomSky;
   }

   public static boolean isCustomFonts() {
      return gameSettings.ofCustomFonts;
   }

   public static boolean isShowCapes() {
      return gameSettings.ofShowCapes;
   }

   public static boolean isConnectedTextures() {
      return gameSettings.ofConnectedTextures != 3;
   }

   public static boolean isNaturalTextures() {
      return gameSettings.ofNaturalTextures;
   }

   public static boolean isEmissiveTextures() {
      return gameSettings.ofEmissiveTextures;
   }

   public static boolean isConnectedTexturesFancy() {
      return gameSettings.ofConnectedTextures == 2;
   }

   public static boolean isTranslucentBlocksFancy() {
      return gameSettings.ofTranslucentBlocks == 0 ? gameSettings.fancyGraphics : gameSettings.ofTranslucentBlocks == 2;
   }

   public static boolean isShaders() {
      return Shaders.shaderPackLoaded;
   }

   public static String[] readLines(File var0) throws IOException {
      FileInputStream var1 = new FileInputStream(var0);
      return readLines(var1);
   }

   public static String[] readLines(InputStream var0) throws IOException {
      ArrayList var1 = new ArrayList();
      InputStreamReader var2 = new InputStreamReader(var0, "ASCII");
      BufferedReader var3 = new BufferedReader(var2);

      while (true) {
         String var4 = var3.readLine();
         if (var4 == null) {
            return var1.toArray(new String[var1.size()]);
         }

         var1.add(var4);
      }
   }

   public static String readFile(File var0) throws IOException {
      FileInputStream var1 = new FileInputStream(var0);
      return readInputStream(var1, "ASCII");
   }

   public static String readInputStream(InputStream var0) throws IOException {
      return readInputStream(var0, "ASCII");
   }

   public static String readInputStream(InputStream var0, String var1) throws IOException {
      InputStreamReader var2 = new InputStreamReader(var0, var1);
      BufferedReader var3 = new BufferedReader(var2);
      StringBuffer var4 = new StringBuffer();

      while (true) {
         String var5 = var3.readLine();
         if (var5 == null) {
            return var4.toString();
         }

         var4.append(var5);
         var4.append("\n");
      }
   }

   public static byte[] readAll(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[1024];

      while (true) {
         int var3 = var0.read(var2);
         if (var3 < 0) {
            var0.close();
            return var1.toByteArray();
         }

         var1.write(var2, 0, var3);
      }
   }

   public static GameSettings getGameSettings() {
      return gameSettings;
   }

   public static String getNewRelease() {
      return newRelease;
   }

   public static void setNewRelease(String var0) {
      newRelease = var0;
   }

   public static int compareRelease(String var0, String var1) {
      String[] var2 = splitRelease(var0);
      String[] var3 = splitRelease(var1);
      String var4 = var2[0];
      String var5 = var3[0];
      if (!var4.equals(var5)) {
         return var4.compareTo(var5);
      } else {
         int var6 = parseInt(var2[1], -1);
         int var7 = parseInt(var3[1], -1);
         if (var6 != var7) {
            return var6 - var7;
         } else {
            String var8 = var2[2];
            String var9 = var3[2];
            if (!var8.equals(var9)) {
               if (var8.isEmpty()) {
                  return 1;
               }

               if (var9.isEmpty()) {
                  return -1;
               }
            }

            return var8.compareTo(var9);
         }
      }
   }

   private static String[] splitRelease(String var0) {
      if (var0 != null && var0.length() > 0) {
         Pattern var1 = Pattern.compile("([A-Z])([0-9]+)(.*)");
         Matcher var2 = var1.matcher(var0);
         if (!var2.matches()) {
            return new String[]{"", "", ""};
         } else {
            String var3 = normalize(var2.group(1));
            String var4 = normalize(var2.group(2));
            String var5 = normalize(var2.group(3));
            return new String[]{var3, var4, var5};
         }
      } else {
         return new String[]{"", "", ""};
      }
   }

   public static int intHash(int var0) {
      var0 = var0 ^ 61 ^ var0 >> 16;
      var0 += var0 << 3;
      var0 ^= var0 >> 4;
      var0 *= 668265261;
      return var0 ^ var0 >> 15;
   }

   public static int getRandom(BlockPos var0, int var1) {
      int var2 = intHash(var1 + 37);
      var2 = intHash(var2 + var0.getX());
      var2 = intHash(var2 + var0.getZ());
      return intHash(var2 + var0.getY());
   }

   public static int getAvailableProcessors() {
      return availableProcessors;
   }

   public static void updateAvailableProcessors() {
      availableProcessors = Runtime.getRuntime().availableProcessors();
   }

   public static boolean isSingleProcessor() {
      return getAvailableProcessors() <= 1;
   }

   public static boolean isSmoothWorld() {
      return gameSettings.ofSmoothWorld;
   }

   public static boolean isLazyChunkLoading() {
      return gameSettings.ofLazyChunkLoading;
   }

   public static boolean isDynamicFov() {
      return gameSettings.ofDynamicFov;
   }

   public static boolean isAlternateBlocks() {
      return gameSettings.ofAlternateBlocks;
   }

   public static int getChunkViewDistance() {
      return gameSettings == null ? 10 : gameSettings.renderDistanceChunks;
   }

   public static boolean equals(Object var0, Object var1) {
      return var0 == var1 ? true : (var0 == null ? false : var0.equals(var1));
   }

   public static boolean equalsOne(Object var0, Object[] var1) {
      if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var1[var2];
            if (equals(var0, var3)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean equalsOne(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSameOne(Object var0, Object[] var1) {
      if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var1[var2];
            if (var0 == var3) {
               return true;
            }
         }

         return false;
      }
   }

   public static String normalize(String var0) {
      return var0 == null ? "" : var0;
   }

   public static void checkDisplaySettings() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.getAntialiasingLevel ()I
         // Corpseflower: 3: istore 0
         // Corpseflower: 4: iload 0
         // Corpseflower: 5: ifle 141
         // Corpseflower: targets: block_37, block_2
      // Corpseflower: block_2:
         // Corpseflower: 08: invokestatic org/lwjgl/opengl/Display.getDisplayMode ()Lorg/lwjgl/opengl/DisplayMode;
         // Corpseflower: 0b: astore 1
         // Corpseflower: 0c: new java/lang/StringBuilder
         // Corpseflower: 0f: dup
         // Corpseflower: 10: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 13: ldc_w "FSAA Samples: "
         // Corpseflower: 16: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 19: iload 0
         // Corpseflower: 1a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 1d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 20: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_3
      // Corpseflower: block_3:
         // Corpseflower: 23: invokestatic org/lwjgl/opengl/Display.destroy ()V
         // Corpseflower: 26: aload 1
         // Corpseflower: 27: invokestatic org/lwjgl/opengl/Display.setDisplayMode (Lorg/lwjgl/opengl/DisplayMode;)V
         // Corpseflower: 2a: new org/lwjgl/opengl/PixelFormat
         // Corpseflower: 2d: dup
         // Corpseflower: 2e: invokespecial org/lwjgl/opengl/PixelFormat.<init> ()V
         // Corpseflower: 31: bipush 24
         // Corpseflower: 33: invokevirtual org/lwjgl/opengl/PixelFormat.withDepthBits (I)Lorg/lwjgl/opengl/PixelFormat;
         // Corpseflower: 36: iload 0
         // Corpseflower: 37: invokevirtual org/lwjgl/opengl/PixelFormat.withSamples (I)Lorg/lwjgl/opengl/PixelFormat;
         // Corpseflower: 3a: invokestatic org/lwjgl/opengl/Display.create (Lorg/lwjgl/opengl/PixelFormat;)V
         // Corpseflower: 3d: bipush 0
         // Corpseflower: 3e: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: 41: bipush 1
         // Corpseflower: 42: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: targets: block_40, exception -> block_24
      // Corpseflower: block_6:
         // Corpseflower: 6a: aload 1
         // Corpseflower: 6b: invokestatic org/lwjgl/opengl/Display.setDisplayMode (Lorg/lwjgl/opengl/DisplayMode;)V
         // Corpseflower: 6e: new org/lwjgl/opengl/PixelFormat
         // Corpseflower: 71: dup
         // Corpseflower: 72: invokespecial org/lwjgl/opengl/PixelFormat.<init> ()V
         // Corpseflower: 75: bipush 24
         // Corpseflower: 77: invokevirtual org/lwjgl/opengl/PixelFormat.withDepthBits (I)Lorg/lwjgl/opengl/PixelFormat;
         // Corpseflower: 7a: invokestatic org/lwjgl/opengl/Display.create (Lorg/lwjgl/opengl/PixelFormat;)V
         // Corpseflower: 7d: bipush 0
         // Corpseflower: 7e: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: 81: bipush 1
         // Corpseflower: 82: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: targets: block_40, exception -> block_25
      // Corpseflower: block_9:
         // Corpseflower: 8d: aload 1
         // Corpseflower: 8e: invokestatic org/lwjgl/opengl/Display.setDisplayMode (Lorg/lwjgl/opengl/DisplayMode;)V
         // Corpseflower: 91: invokestatic org/lwjgl/opengl/Display.create ()V
         // Corpseflower: 94: bipush 0
         // Corpseflower: 95: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: 98: bipush 1
         // Corpseflower: 99: invokestatic org/lwjgl/opengl/Display.setResizable (Z)V
         // Corpseflower: targets: block_40, exception -> block_26
      // Corpseflower: block_12:
         // Corpseflower: a6: invokestatic net/minecraft/src/Config.getDefaultResourcePack ()Lnet/minecraft/client/resources/DefaultResourcePack;
         // Corpseflower: a9: ifnull 141
         // Corpseflower: targets: block_37, block_13
      // Corpseflower: block_13:
         // Corpseflower: ac: aconst_null
         // Corpseflower: ad: astore 2
         // Corpseflower: ae: aconst_null
         // Corpseflower: af: astore 3
         // Corpseflower: targets: block_14
      // Corpseflower: block_14:
         // Corpseflower: b0: invokestatic net/minecraft/src/Config.getDefaultResourcePack ()Lnet/minecraft/client/resources/DefaultResourcePack;
         // Corpseflower: b3: new net/minecraft/util/ResourceLocation
         // Corpseflower: b6: dup
         // Corpseflower: b7: ldc_w "icons/icon_16x16.png"
         // Corpseflower: ba: invokespecial net/minecraft/util/ResourceLocation.<init> (Ljava/lang/String;)V
         // Corpseflower: bd: invokevirtual net/minecraft/client/resources/DefaultResourcePack.getInputStreamAssets (Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;
         // Corpseflower: c0: astore 2
         // Corpseflower: c1: invokestatic net/minecraft/src/Config.getDefaultResourcePack ()Lnet/minecraft/client/resources/DefaultResourcePack;
         // Corpseflower: c4: new net/minecraft/util/ResourceLocation
         // Corpseflower: c7: dup
         // Corpseflower: c8: ldc_w "icons/icon_32x32.png"
         // Corpseflower: cb: invokespecial net/minecraft/util/ResourceLocation.<init> (Ljava/lang/String;)V
         // Corpseflower: ce: invokevirtual net/minecraft/client/resources/DefaultResourcePack.getInputStreamAssets (Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;
         // Corpseflower: d1: astore 3
         // Corpseflower: d2: aload 2
         // Corpseflower: d3: ifnull f0
         // Corpseflower: targets: block_35, block_15, exception -> block_32, exception -> block_31
      // Corpseflower: block_15:
         // Corpseflower: d6: aload 3
         // Corpseflower: d7: ifnull f0
         // Corpseflower: targets: block_35, block_16
      // Corpseflower: block_16:
         // Corpseflower: da: bipush 2
         // Corpseflower: db: anewarray 1404
         // Corpseflower: de: dup
         // Corpseflower: df: bipush 0
         // Corpseflower: e0: aload 2
         // Corpseflower: e1: invokestatic net/minecraft/src/Config.readIconImage (Ljava/io/InputStream;)Ljava/nio/ByteBuffer;
         // Corpseflower: e4: aastore
         // Corpseflower: e5: dup
         // Corpseflower: e6: bipush 1
         // Corpseflower: e7: aload 3
         // Corpseflower: e8: invokestatic net/minecraft/src/Config.readIconImage (Ljava/io/InputStream;)Ljava/nio/ByteBuffer;
         // Corpseflower: eb: aastore
         // Corpseflower: ec: invokestatic org/lwjgl/opengl/Display.setIcon ([Ljava/nio/ByteBuffer;)I
         // Corpseflower: ef: pop
         // Corpseflower: targets: block_35, exception -> block_27, exception -> block_29
      // Corpseflower: block_17:
         // Corpseflower: f0: aload 2
         // Corpseflower: f1: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: f4: aload 3
         // Corpseflower: f5: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_19:
         // Corpseflower: 129: aload 2
         // Corpseflower: 12a: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 12d: aload 3
         // Corpseflower: 12e: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_22:
         // Corpseflower: 141: return
         // Corpseflower: targets: exit
      // Corpseflower: block_24:
         // Corpseflower: 48: astore 2
         // Corpseflower: 49: new java/lang/StringBuilder
         // Corpseflower: 4c: dup
         // Corpseflower: 4d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 50: ldc_w "Error setting FSAA: "
         // Corpseflower: 53: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 56: iload 0
         // Corpseflower: 57: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 5a: ldc_w "x"
         // Corpseflower: 5d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 60: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 63: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: 66: aload 2
         // Corpseflower: 67: invokevirtual org/lwjgl/LWJGLException.printStackTrace ()V
         // Corpseflower: targets: block_6
      // Corpseflower: block_25:
         // Corpseflower: 88: astore 3
         // Corpseflower: 89: aload 3
         // Corpseflower: 8a: invokevirtual org/lwjgl/LWJGLException.printStackTrace ()V
         // Corpseflower: targets: block_9
      // Corpseflower: block_26:
         // Corpseflower: 9f: astore 4
         // Corpseflower: a1: aload 4
         // Corpseflower: a3: invokevirtual org/lwjgl/LWJGLException.printStackTrace ()V
         // Corpseflower: targets: block_40
      // Corpseflower: block_27:
         // Corpseflower: 0fb: astore 4
         // Corpseflower: 0fd: new java/lang/StringBuilder
         // Corpseflower: 100: dup
         // Corpseflower: 101: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 104: ldc_w "Error setting window icon: "
         // Corpseflower: 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 10a: aload 4
         // Corpseflower: 10c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 10f: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 112: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 115: ldc_w ": "
         // Corpseflower: 118: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 11b: aload 4
         // Corpseflower: 11d: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // Corpseflower: 120: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 123: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 126: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: targets: block_36, exception -> block_30
      // Corpseflower: block_29:
         // Corpseflower: 134: astore 5
         // Corpseflower: 136: aload 2
         // Corpseflower: 137: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 13a: aload 3
         // Corpseflower: 13b: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 13e: aload 5
         // Corpseflower: 140: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_30:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_31:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 3
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_32:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Error setting window icon: "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc_w ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: targets: block_36, exception -> block_30
      // Corpseflower: block_33:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 9
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_34, block_17, block_19, block_22
      // Corpseflower: block_34:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_35
      // Corpseflower: block_35:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 9
         // Corpseflower: targets: block_33
      // Corpseflower: block_36:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 9
         // Corpseflower: targets: block_33
      // Corpseflower: block_37:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 9
         // Corpseflower: targets: block_33
      // Corpseflower: block_38:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 13
         // Corpseflower: 0: lookupswitch -6 4 0 -5 1 -4 2 -3 3 -2
         // Corpseflower: targets: block_39, block_12, block_17, block_19, block_22
      // Corpseflower: block_39:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_40
      // Corpseflower: block_40:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_38
      // Corpseflower: block_41:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_38
      // Corpseflower: block_42:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_38
      // Corpseflower: block_43:
         // Corpseflower: 0: iconst_3
         // Corpseflower: 0: istore 13
         // Corpseflower: targets: block_38
      // Corpseflower: block_44:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 17
         // Corpseflower: 0: lookupswitch -6 4 0 -5 1 -4 2 -3 3 -2
         // Corpseflower: targets: block_45, block_12, block_17, block_19, block_22
      // Corpseflower: block_45:
         // Corpseflower: 0: nop
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_44
      // Corpseflower: block_47:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_44
      // Corpseflower: block_48:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_44
      // Corpseflower: block_49:
         // Corpseflower: 0: iconst_3
         // Corpseflower: 0: istore 17
         // Corpseflower: targets: block_44
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private static ByteBuffer readIconImage(InputStream var0) throws IOException {
      BufferedImage var1 = ImageIO.read(var0);
      int[] var2 = var1.getRGB(0, 0, var1.getWidth(), var1.getHeight(), (int[])null, 0, var1.getWidth());
      ByteBuffer var3 = ByteBuffer.allocate(4 * var2.length);

      for (int var7 : var2) {
         var3.putInt(var7 << 8 | var7 >> 24 & 0xFF);
      }

      ((Buffer)var3).flip();
      return var3;
   }

   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static void checkDisplayMode() {
      label91: {
         try {
            if (!minecraft.isFullScreen()) {
               break label91;
            }
         } catch (Exception var11) {
            var11.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
            return;
         }

         if (fullscreenModeChecked) {
            return;
         }

         DisplayMode var0;
         Dimension var1;
         try {
            fullscreenModeChecked = true;
            desktopModeChecked = false;
            var0 = Display.getDisplayMode();
            var1 = getFullscreenDimension();
            if (var1 == null) {
               return;
            }
         } catch (Exception var10) {
            var10.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
            return;
         }

         try {
            if (var0.getWidth() == var1.width && var0.getHeight() == var1.height) {
               return;
            }
         } catch (Exception var9) {
            var9.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
            return;
         }

         DisplayMode var2;
         try {
            var2 = getDisplayMode(var1);
            if (var2 == null) {
               return;
            }
         } catch (Exception var8) {
            var8.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
            return;
         }

         try {
            Display.setDisplayMode(var2);
            minecraft.displayWidth = Display.getDisplayMode().getWidth();
            minecraft.displayHeight = Display.getDisplayMode().getHeight();
            if (minecraft.displayWidth <= 0) {
               minecraft.displayWidth = 1;
            }

            if (minecraft.displayHeight <= 0) {
               minecraft.displayHeight = 1;
            }

            if (minecraft.currentScreen != null) {
               ScaledResolution var3 = new ScaledResolution(minecraft);
               int var4 = var3.getScaledWidth();
               int var5 = var3.getScaledHeight();
               minecraft.currentScreen.setWorldAndResolution(minecraft, var4, var5);
            }

            updateFramebufferSize();
            Display.setFullscreen(true);
            minecraft.gameSettings.updateVSync();
            GlStateManager.enableTexture2D();
         } catch (Exception var7) {
            var7.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
         }

         return;
      }

      if (!desktopModeChecked) {
         try {
            desktopModeChecked = true;
            fullscreenModeChecked = false;
            minecraft.gameSettings.updateVSync();
            Display.update();
            GlStateManager.enableTexture2D();
            Display.setResizable(false);
            Display.setResizable(true);
         } catch (Exception var6) {
            var6.printStackTrace();
            gameSettings.ofFullscreenMode = "Default";
            gameSettings.saveOfOptions();
         }
      }
   }

   public static void updateFramebufferSize() {
      minecraft.getFramebuffer().createBindFramebuffer(minecraft.displayWidth, minecraft.displayHeight);
      if (minecraft.entityRenderer != null) {
         minecraft.entityRenderer.updateShaderGroupSize(minecraft.displayWidth, minecraft.displayHeight);
      }

      minecraft.loadingScreen = new LoadingScreenRenderer(minecraft);
   }

   public static Object[] addObjectToArray(Object[] var0, Object var1) {
      if (var0 == null) {
         throw new NullPointerException("The given array is NULL");
      } else {
         int var2 = var0.length;
         int var3 = var2 + 1;
         Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3);
         System.arraycopy(var0, 0, var4, 0, var2);
         var4[var2] = var1;
         return var4;
      }
   }

   public static Object[] addObjectToArray(Object[] var0, Object var1, int var2) {
      ArrayList var3 = new ArrayList<>(Arrays.asList(var0));
      var3.add(var2, var1);
      Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3.size());
      return var3.toArray(var4);
   }

   public static Object[] addObjectsToArray(Object[] var0, Object[] var1) {
      if (var0 == null) {
         throw new NullPointerException("The given array is NULL");
      } else if (var1.length == 0) {
         return var0;
      } else {
         int var2 = var0.length;
         int var3 = var2 + var1.length;
         Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3);
         System.arraycopy(var0, 0, var4, 0, var2);
         System.arraycopy(var1, 0, var4, var2, var1.length);
         return var4;
      }
   }

   public static Object[] removeObjectFromArray(Object[] var0, Object var1) {
      ArrayList var2 = new ArrayList<>(Arrays.asList(var0));
      var2.remove(var1);
      return collectionToArray(var2, var0.getClass().getComponentType());
   }

   public static Object[] collectionToArray(Collection var0, Class var1) {
      if (var0 == null) {
         return null;
      } else if (var1 == null) {
         return null;
      } else if (var1.isPrimitive()) {
         throw new IllegalArgumentException("Can not make arrays with primitive elements (int, double), element class: " + var1);
      } else {
         Object[] var2 = (Object[])Array.newInstance(var1, var0.size());
         return var0.toArray(var2);
      }
   }

   public static boolean isCustomItems() {
      return gameSettings.ofCustomItems;
   }

   public static void drawFps() {
      int var0 = Minecraft.getDebugFPS();
      String var1 = getUpdates(minecraft.debug);
      int var2 = minecraft.renderGlobal.getCountActiveRenderers();
      int var3 = minecraft.renderGlobal.getCountEntitiesRendered();
      int var4 = minecraft.renderGlobal.getCountTileEntitiesRendered();
      String var5 = "" + var0 + "/" + getFpsMin() + " fps, C: " + var2 + ", E: " + var3 + "+" + var4 + ", U: " + var1;
      minecraft.fontRendererObj.drawString(var5, 2.0F, 2.0F, -2039584);
   }

   public static int getFpsMin() {
      if (minecraft.debug == mcDebugLast) {
         return fpsMinLast;
      } else {
         mcDebugLast = minecraft.debug;
         FrameTimer var0 = minecraft.getFrameTimer();
         long[] var1 = var0.getFrames();
         int var2 = var0.getIndex();
         int var3 = var0.getLastIndex();
         if (var2 == var3) {
            return fpsMinLast;
         } else {
            int var4 = Minecraft.getDebugFPS();
            if (var4 <= 0) {
               var4 = 1;
            }

            long var5 = (long)(1.0 / var4 * 1.0E9);
            long var7 = var5;
            long var9 = 0L;

            for (int var11 = MathHelper.normalizeAngle(var2 - 1, var1.length);
               var11 != var3 && var9 < 1.0E9;
               var11 = MathHelper.normalizeAngle(var11 - 1, var1.length)
            ) {
               long var12 = var1[var11];
               if (var12 > var7) {
                  var7 = var12;
               }

               var9 += var12;
            }

            double var14 = var7 / 1.0E9;
            fpsMinLast = (int)(1.0 / var14);
            return fpsMinLast;
         }
      }
   }

   private static String getUpdates(String var0) {
      int var1 = var0.indexOf(40);
      if (var1 < 0) {
         return "";
      } else {
         int var2 = var0.indexOf(32, var1);
         return var2 < 0 ? "" : var0.substring(var1 + 1, var2);
      }
   }

   public static int getBitsOs() {
      String var0 = System.getenv("ProgramFiles(X86)");
      return var0 != null ? 64 : 32;
   }

   public static int getBitsJre() {
      String[] var0 = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var2 = var0[var1];
         String var3 = System.getProperty(var2);
         if (var3 != null && var3.contains("64")) {
            return 64;
         }
      }

      return 32;
   }

   public static boolean isNotify64BitJava() {
      return notify64BitJava;
   }

   public static void setNotify64BitJava(boolean var0) {
      notify64BitJava = var0;
   }

   public static boolean isConnectedModels() {
      return false;
   }

   public static void showGuiMessage(String var0, String var1) {
      GuiMessage var2 = new GuiMessage(minecraft.currentScreen, var0, var1);
      minecraft.displayGuiScreen(var2);
   }

   public static int[] addIntToArray(int[] var0, int var1) {
      return addIntsToArray(var0, new int[]{var1});
   }

   public static int[] addIntsToArray(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         int var3 = var2 + var1.length;
         int[] var4 = new int[var3];
         System.arraycopy(var0, 0, var4, 0, var2);

         for (int var5 = 0; var5 < var1.length; var5++) {
            var4[var5 + var2] = var1[var5];
         }

         return var4;
      } else {
         throw new NullPointerException("The given array is NULL");
      }
   }

   public static DynamicTexture getMojangLogoTexture(DynamicTexture var0) {
      try {
         ResourceLocation var1 = new ResourceLocation("textures/gui/title/mojang.png");
         InputStream var2 = getResourceStream(var1);
         if (var2 == null) {
            return var0;
         }

         BufferedImage var3 = ImageIO.read(var2);
         if (var3 != null) {
            return new DynamicTexture(var3);
         }
      } catch (Exception var5) {
         warn(var5.getClass().getName() + ": " + var5.getMessage());
         return var0;
      }

      return var0;
   }

   public static void writeFile(File var0, String var1) throws IOException {
      FileOutputStream var2 = new FileOutputStream(var0);
      byte[] var3 = var1.getBytes("ASCII");
      var2.write(var3);
      var2.close();
   }

   public static TextureMap getTextureMap() {
      return getMinecraft().getTextureMapBlocks();
   }

   public static boolean isDynamicLights() {
      return gameSettings.ofDynamicLights != 3;
   }

   public static boolean isDynamicLightsFast() {
      return gameSettings.ofDynamicLights == 1;
   }

   public static boolean isDynamicHandLight() {
      return !isDynamicLights() ? false : (isShaders() ? Shaders.isDynamicHandLight() : true);
   }

   public static boolean isCustomEntityModels() {
      return gameSettings.ofCustomEntityModels;
   }

   public static boolean isCustomGuis() {
      return gameSettings.ofCustomGuis;
   }

   public static int getScreenshotSize() {
      return gameSettings.ofScreenshotSize;
   }

   public static int[] toPrimitive(Integer[] var0) {
      if (var0 == null) {
         return null;
      } else if (var0.length == 0) {
         return new int[0];
      } else {
         int[] var1 = new int[var0.length];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var0[var2];
         }

         return var1;
      }
   }

   public static boolean isRenderRegions() {
      return gameSettings.ofRenderRegions;
   }

   public static boolean isVbo() {
      return OpenGlHelper.useVbo();
   }

   public static boolean isSmoothFps() {
      return gameSettings.ofSmoothFps;
   }

   public static boolean openWebLink(URI var0) {
      try {
         Desktop.getDesktop().browse(var0);
         return true;
      } catch (Exception var2) {
         warn("Error opening link: " + var0);
         warn(var2.getClass().getName() + ": " + var2.getMessage());
         return false;
      }
   }

   public static boolean isShowGlErrors() {
      return gameSettings.ofShowGlErrors;
   }

   public static String arrayToString(boolean[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            boolean var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(String.valueOf(var4));
         }

         return var2.toString();
      }
   }

   public static boolean isIntegratedServerRunning() {
      return minecraft.getIntegratedServer() == null ? false : minecraft.isIntegratedServerRunning();
   }

   public static IntBuffer createDirectIntBuffer(int var0) {
      return GLAllocation.createDirectByteBuffer(var0 << 2).asIntBuffer();
   }

   public static String getGlErrorString(int var0) {
      switch (var0) {
         case 0:
            return "No error";
         case 1280:
            return "Invalid enum";
         case 1281:
            return "Invalid value";
         case 1282:
            return "Invalid operation";
         case 1283:
            return "Stack overflow";
         case 1284:
            return "Stack underflow";
         case 1285:
            return "Out of memory";
         case 1286:
            return "Invalid framebuffer operation";
         default:
            return "Unknown";
      }
   }

   public static boolean isTrue(Boolean var0) {
      return var0 != null && var0;
   }

   public static boolean isQuadsToTriangles() {
      return !isShaders() ? false : !Shaders.canRenderQuads();
   }

   public static void checkNull(Object var0, String var1) throws NullPointerException {
      if (var0 == null) {
         throw new NullPointerException(var1);
      }
   }
}
