package a.core.render.colors;

import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;

public class C225 extends C72 {
   private static final ResourceLocation f1293 = new ResourceLocation("shaders/post/color_convolve.json");
   private static C225 f1294;
   private final C60 f1295 = new C60("Saturation", 1.0, 5.0, -1.0, 0.1);
   private ShaderGroup f1296;

   public C225() {
      super("ColorSaturation", C16.RENDER, "Adjusts the saturation of the game");
      f1294 = this;
      this.addSettings(this.f1295);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.m1086();
   }

   @Override
   public void onDisable() {
      this.m1088();
      super.onDisable();
   }

   public static boolean isShaderActive() {
      return f1294 != null && f1294.enabled && f1294.f1296 != null && OpenGlHelper.shadersSupported;
   }

   public static ShaderGroup getShaderGroup() {
      return isShaderActive() ? f1294.f1296 : null;
   }

   public static void render(float var0) {
      if (f1294 != null && f1294.enabled && f1294.m1086()) {
         f1294.m1087();
         GlStateManager.matrixMode(5890);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         f1294.f1296.loadShaderGroup(var0);
         GlStateManager.popMatrix();
      }
   }

   public static void resize(int var0, int var1) {
      if (isShaderActive()) {
         f1294.f1296.createBindFramebuffers(var0, var1);
      }
   }

   public static void reloadShader() {
      if (f1294 != null) {
         f1294.m1088();
      }
   }

   private boolean m1086() {
      if (this.f1296 != null) {
         return true;
      } else if (mc.theWorld != null && OpenGlHelper.shadersSupported) {
         try {
            this.f1296 = new ShaderGroup(mc.getTextureManager(), mc.getResourceManager(), mc.getFramebuffer(), f1293);
            this.f1296.createBindFramebuffers(mc.displayWidth, mc.displayHeight);
            this.m1087();
            return true;
         } catch (RuntimeException | IOException var2) {
            C359.LOGGER.error("[ColorSaturation] Failed to load saturation shader", var2);
            this.m1088();
            return false;
         }
      } else {
         return false;
      }
   }

   private void m1087() {
      for (Shader var2 : this.f1296.getListShaders()) {
         ShaderUniform var3 = var2.getShaderManager().getShaderUniform("Saturation");
         if (var3 != null) {
            var3.set(this.f1295.getValue().floatValue());
         }
      }
   }

   private void m1088() {
      if (this.f1296 != null) {
         this.f1296.deleteShaderGroup();
         this.f1296 = null;
      }
   }
}
