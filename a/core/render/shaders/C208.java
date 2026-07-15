package a.core.render.shaders;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;

public final class C208 {
   private static final ResourceLocation f1209 = new ResourceLocation("shaders/post/phosphor_motion_blur.json");
   private final Minecraft f1210 = Minecraft.getMinecraft();
   private ShaderGroup f1211;
   private float f1212 = Float.NaN;
   private boolean f1213;

   public void ensureLoaded(float var1) {
      if (this.f1210.theWorld != null && OpenGlHelper.shadersSupported && !this.f1213) {
         if (this.f1211 == null) {
            try {
               this.f1211 = new ShaderGroup(this.f1210.getTextureManager(), this.f1210.getResourceManager(), this.f1210.getFramebuffer(), f1209);
               this.f1211.createBindFramebuffers(this.f1210.displayWidth, this.f1210.displayHeight);
            } catch (Exception var5) {
               this.f1213 = true;
               C359.LOGGER.error("[MotionBlur] Failed to load Phosphor Blur shader", var5);
               return;
            }
         }

         if (Float.compare(this.f1212, var1) != 0) {
            this.f1212 = var1;

            for (Shader var3 : this.f1211.getListShaders()) {
               ShaderUniform var4 = var3.getShaderManager().getShaderUniform("Weight");
               if (var4 != null) {
                  var4.set(this.f1212);
               }
            }
         }
      }
   }

   public void render(float var1) {
      if (this.isActive()) {
         GlStateManager.matrixMode(5890);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         this.f1211.loadShaderGroup(var1);
         GlStateManager.popMatrix();
      }
   }

   public void resize(int var1, int var2) {
      if (this.f1211 != null) {
         this.f1211.createBindFramebuffers(var1, var2);
      }
   }

   public boolean isActive() {
      return this.f1211 != null && OpenGlHelper.shadersSupported;
   }

   public ShaderGroup getShaderGroup() {
      return this.f1211;
   }

   public void cleanup() {
      if (this.f1211 != null) {
         this.f1211.deleteShaderGroup();
      }

      this.f1211 = null;
      this.f1212 = Float.NaN;
      this.f1213 = false;
   }
}
