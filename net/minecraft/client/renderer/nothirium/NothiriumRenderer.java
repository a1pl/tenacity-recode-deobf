package net.minecraft.client.renderer.nothirium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GLContext;

public final class NothiriumRenderer {
   public static final String RENDERER_NAME = "Nothirium";
   public static final String LEGACY_RENDERER_NAME = "legacy_optifine";
   public static final String BACKEND_AUTO = "auto";
   public static final String BACKEND_GL43 = "gl43";
   public static final String BACKEND_GL42 = "gl42";
   public static final String BACKEND_GL20 = "gl20";
   public static final String BACKEND_GL15 = "gl15";
   private static final int[] RENDERED_SECTIONS = new int[EnumWorldBlockLayer.values().length];
   private static int frame;
   private static double cameraX;
   private static double cameraY;
   private static double cameraZ;
   private static ICamera frustum;

   private NothiriumRenderer() {
   }

   public static boolean isEnabled(GameSettings var0) {
      return var0 == null || !"legacy_optifine".equalsIgnoreCase(var0.ofChunkRenderer);
   }

   public static String getRendererName(GameSettings var0) {
      return isEnabled(var0) ? "Nothirium" : "legacy_optifine";
   }

   public static String getActiveBackend(GameSettings var0) {
      if (!isEnabled(var0)) {
         return "legacy_optifine";
      } else {
         String var1 = var0 == null ? "auto" : normalizeBackend(var0.ofNothiriumBackend);
         if (Config.isShaders()) {
            return "gl15";
         } else if (!"auto".equals(var1) && isBackendSupported(var1)) {
            return var1;
         } else {
            ContextCapabilities var2 = GLContext.getCapabilities();
            if (var2.OpenGL43) {
               return "gl43";
            } else if (var2.OpenGL42) {
               return "gl42";
            } else {
               return var2.OpenGL20 ? "gl20" : "gl15";
            }
         }
      }
   }

   public static String getDebugLine(Minecraft var0) {
      GameSettings var1 = var0 == null ? null : var0.gameSettings;
      return "Renderer: " + getRendererName(var1) + " (" + getActiveBackend(var1) + ")";
   }

   public static String getRenderedSectionsLine() {
      return "Nothirium sections: Solid "
         + RENDERED_SECTIONS[EnumWorldBlockLayer.SOLID.ordinal()]
         + ", Cutout "
         + RENDERED_SECTIONS[EnumWorldBlockLayer.CUTOUT.ordinal()]
         + ", Cutout Mipped "
         + RENDERED_SECTIONS[EnumWorldBlockLayer.CUTOUT_MIPPED.ordinal()]
         + ", Translucent "
         + RENDERED_SECTIONS[EnumWorldBlockLayer.TRANSLUCENT.ordinal()];
   }

   public static void recordRenderedSections(EnumWorldBlockLayer var0, int var1) {
      RENDERED_SECTIONS[var0.ordinal()] = var1;
   }

   public static void updateFrame(Entity var0, double var1, ICamera var3, int var4) {
      frame = var4;
      cameraX = var0.lastTickPosX + (var0.posX - var0.lastTickPosX) * var1;
      cameraY = var0.lastTickPosY + (var0.posY - var0.lastTickPosY) * var1;
      cameraZ = var0.lastTickPosZ + (var0.posZ - var0.lastTickPosZ) * var1;
      frustum = var3;
   }

   public static int getFrame() {
      return frame;
   }

   public static double getCameraX() {
      return cameraX;
   }

   public static double getCameraY() {
      return cameraY;
   }

   public static double getCameraZ() {
      return cameraZ;
   }

   public static ICamera getFrustum() {
      return frustum;
   }

   public static boolean useIndirectChunkDraw() {
      Minecraft var0 = Minecraft.getMinecraft();
      return var0 != null && "gl43".equals(getActiveBackend(var0.gameSettings));
   }

   private static String normalizeBackend(String var0) {
      if (var0 == null) {
         return "auto";
      } else {
         String var1 = var0.trim().toLowerCase();
         return var1.length() == 0 ? "auto" : var1;
      }
   }

   private static boolean isBackendSupported(String var0) {
      ContextCapabilities var1 = GLContext.getCapabilities();
      if ("gl43".equals(var0)) {
         return var1.OpenGL43;
      } else if ("gl42".equals(var0)) {
         return var1.OpenGL42;
      } else {
         return "gl20".equals(var0) ? var1.OpenGL20 : "gl15".equals(var0);
      }
   }
}
