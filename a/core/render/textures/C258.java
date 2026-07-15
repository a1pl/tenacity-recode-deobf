package a.core.render.textures;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class C258 {
   public static int[] enabledCaps = new int[32];

   public static void enableDepth() {
      GlStateManager.enableDepth();
      GlStateManager.depthMask(true);
   }

   public static void disableDepth() {
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
   }

   public static void enableCaps(int... var0) {
      int[] var1 = var0;
      int var2 = var0.length;

      for (int var3 = 0; var3 < var2; var3++) {
         GL11.glEnable(var1[var3]);
      }

      enabledCaps = var0;
   }

   public static void disableCaps() {
      int[] var0 = enabledCaps;
      int var1 = var0.length;

      for (int var2 = 0; var2 < var1; var2++) {
         GL11.glDisable(var0[var2]);
      }
   }

   public static void startBlend() {
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
   }

   public static void endBlend() {
      GlStateManager.disableBlend();
   }

   public static void setup2DRendering(boolean var0) {
      if (var0) {
         startBlend();
      }

      GlStateManager.disableTexture2D();
   }

   public static void setup2DRendering() {
      setup2DRendering(true);
   }

   public static void end2DRendering() {
      GlStateManager.enableTexture2D();
      endBlend();
   }

   public static void startRotate(float var0, float var1, float var2) {
      GlStateManager.pushMatrix();
      GlStateManager.translate(var0, var1, 0.0F);
      GlStateManager.rotate(var2, 0.0F, 0.0F, -1.0F);
      GlStateManager.translate(-var0, -var1, 0.0F);
   }

   public static void endRotate() {
      GlStateManager.popMatrix();
   }
}
