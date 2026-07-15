package a.core.render.shaders;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class C200 {
   private final Minecraft f1137 = Minecraft.getMinecraft();
   private final FloatBuffer f1138 = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer f1139 = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer f1140 = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer f1141 = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer f1142 = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer f1143 = BufferUtils.createFloatBuffer(16);
   private C395 f1144;
   private C449 f1145;
   private boolean f1146;
   private boolean f1147;
   private boolean f1148;
   private boolean f1149;
   private int f1150;
   private float f1151;
   private float f1152;
   private float f1153;
   private float f1154;
   private float f1155;
   private float f1156;

   public void startFrame() {
      if (this.f1150 != this.f1137.gameSettings.thirdPersonView) {
         this.f1150 = this.f1137.gameSettings.thirdPersonView;
         this.f1149 = false;
         this.f1148 = false;
      } else if (this.m1006()) {
         if (this.f1149) {
            m1010(this.f1138, this.f1142);
            m1010(this.f1140, this.f1143);
            this.f1154 = this.f1151;
            this.f1155 = this.f1152;
            this.f1156 = this.f1153;
         }

         if (this.m1007()) {
            this.f1144.bind();
            this.f1144.clear();
            this.f1148 = true;
         }
      }
   }

   public void captureCamera(float var1) {
      if (this.f1148) {
         Entity var2 = this.f1137.getRenderViewEntity();
         if (var2 != null) {
            this.f1151 = (float)(var2.lastTickPosX + (var2.posX - var2.lastTickPosX) * var1);
            this.f1152 = (float)(var2.lastTickPosY + (var2.posY - var2.lastTickPosY) * var1);
            this.f1153 = (float)(var2.lastTickPosZ + (var2.posZ - var2.lastTickPosZ) * var1);
            ((Buffer)this.f1138).position(0);
            GL11.glGetFloat(2983, this.f1138);
            invertMat4(this.f1138, this.f1139);
            ((Buffer)this.f1140).position(0);
            GL11.glGetFloat(2982, this.f1140);
            invertMat4(this.f1140, this.f1141);
            if (!this.f1149) {
               m1010(this.f1138, this.f1142);
               m1010(this.f1140, this.f1143);
               this.f1154 = this.f1151;
               this.f1155 = this.f1152;
               this.f1156 = this.f1153;
               this.f1149 = true;
            }
         }
      }
   }

   public void endFrame(float var1) {
      boolean var2 = this.f1148;
      this.f1148 = false;
      if (var2 && this.f1144 != null) {
         this.f1137.getFramebuffer().bindFramebuffer(false);
         if (this.m1006() && this.f1149 && this.m1008()) {
            this.f1145.init();
            GlStateManager.setActiveTexture(33985);
            GlStateManager.bindTexture(this.f1144.depthTexture);
            GlStateManager.setActiveTexture(33984);
            this.f1145.setUniformi("texture", 0);
            this.f1145.setUniformi("depthtex", 1);
            this.f1145.setUniformf("strength", var1 / 2.0F);
            this.f1145.setUniformMatrix4("modelViewInverse", this.f1141);
            this.f1145.setUniformMatrix4("projectionInverse", this.f1139);
            this.f1145.setUniformMatrix4("previousProjection", this.f1142);
            this.f1145.setUniformMatrix4("previousModelView", this.f1143);
            this.f1145.setUniformf("cameraPosition", this.f1151, this.f1152, this.f1153);
            this.f1145.setUniformf("previousCameraPosition", this.f1154, this.f1155, this.f1156);
            this.f1144.render();
            this.f1145.unload();
            GlStateManager.setActiveTexture(33985);
            GlStateManager.bindTexture(0);
            GlStateManager.setActiveTexture(33984);
         } else {
            this.f1144.render();
         }
      }
   }

   public void onFramebufferBound(Framebuffer var1) {
      if (this.f1148 && var1 == this.f1137.getFramebuffer() && this.f1144 != null) {
         this.f1144.bind();
      }
   }

   public void onResize() {
      this.m1009();
      this.f1149 = false;
      this.f1147 = false;
   }

   public void cleanup() {
      this.f1148 = false;
      this.f1149 = false;
      this.m1009();
      if (this.f1145 != null) {
         this.f1145.delete();
      }

      this.f1145 = null;
      this.f1146 = false;
      this.f1147 = false;
   }

   private boolean m1006() {
      return OpenGlHelper.shadersSupported && this.f1137.gameSettings.fboEnable && this.f1137.getRenderViewEntity() != null && !Config.isShaders();
   }

   private boolean m1007() {
      if (this.f1147) {
         return false;
      } else {
         if (this.f1144 != null && (this.f1144.width != this.f1137.displayWidth || this.f1144.height != this.f1137.displayHeight)) {
            this.m1009();
         }

         if (this.f1144 == null) {
            try {
               this.f1144 = new C395(this.f1137.displayWidth, this.f1137.displayHeight);
            } catch (RuntimeException var2) {
               this.f1147 = true;
               this.f1137.getFramebuffer().bindFramebuffer(true);
               C359.LOGGER.error("[MotionBlur] Failed to create Monkey Blur framebuffer", var2);
               return false;
            }
         }

         return true;
      }
   }

   private boolean m1008() {
      if (this.f1145 != null) {
         return true;
      } else if (this.f1146) {
         return false;
      } else {
         try {
            this.f1145 = new C449("Tenacity/Shaders/motionblur/monkeyblur.frag", "Tenacity/Shaders/motionblur/monkeyblur.vert");
            return true;
         } catch (RuntimeException var2) {
            this.f1146 = true;
            C359.LOGGER.error("[MotionBlur] Failed to load Monkey Blur shader", var2);
            return false;
         }
      }
   }

   private void m1009() {
      if (this.f1144 != null) {
         this.f1144.delete();
      }

      this.f1144 = null;
   }

   private static void m1010(FloatBuffer var0, FloatBuffer var1) {
      ((Buffer)var0).position(0);
      ((Buffer)var1).position(0);
      ((Buffer)var1.put(var0)).position(0);
      ((Buffer)var0).position(0);
   }

   public static void invertMat4(FloatBuffer var0, FloatBuffer var1) {
      float[] var2 = new float[16];
      float[] var3 = new float[16];
      ((Buffer)var0).position(0);
      ((Buffer)var0.get(var2)).position(0);
      var3[0] = var2[5] * var2[10] * var2[15]
         - var2[5] * var2[11] * var2[14]
         - var2[9] * var2[6] * var2[15]
         + var2[9] * var2[7] * var2[14]
         + var2[13] * var2[6] * var2[11]
         - var2[13] * var2[7] * var2[10];
      var3[4] = -var2[4] * var2[10] * var2[15]
         + var2[4] * var2[11] * var2[14]
         + var2[8] * var2[6] * var2[15]
         - var2[8] * var2[7] * var2[14]
         - var2[12] * var2[6] * var2[11]
         + var2[12] * var2[7] * var2[10];
      var3[8] = var2[4] * var2[9] * var2[15]
         - var2[4] * var2[11] * var2[13]
         - var2[8] * var2[5] * var2[15]
         + var2[8] * var2[7] * var2[13]
         + var2[12] * var2[5] * var2[11]
         - var2[12] * var2[7] * var2[9];
      var3[12] = -var2[4] * var2[9] * var2[14]
         + var2[4] * var2[10] * var2[13]
         + var2[8] * var2[5] * var2[14]
         - var2[8] * var2[6] * var2[13]
         - var2[12] * var2[5] * var2[10]
         + var2[12] * var2[6] * var2[9];
      var3[1] = -var2[1] * var2[10] * var2[15]
         + var2[1] * var2[11] * var2[14]
         + var2[9] * var2[2] * var2[15]
         - var2[9] * var2[3] * var2[14]
         - var2[13] * var2[2] * var2[11]
         + var2[13] * var2[3] * var2[10];
      var3[5] = var2[0] * var2[10] * var2[15]
         - var2[0] * var2[11] * var2[14]
         - var2[8] * var2[2] * var2[15]
         + var2[8] * var2[3] * var2[14]
         + var2[12] * var2[2] * var2[11]
         - var2[12] * var2[3] * var2[10];
      var3[9] = -var2[0] * var2[9] * var2[15]
         + var2[0] * var2[11] * var2[13]
         + var2[8] * var2[1] * var2[15]
         - var2[8] * var2[3] * var2[13]
         - var2[12] * var2[1] * var2[11]
         + var2[12] * var2[3] * var2[9];
      var3[13] = var2[0] * var2[9] * var2[14]
         - var2[0] * var2[10] * var2[13]
         - var2[8] * var2[1] * var2[14]
         + var2[8] * var2[2] * var2[13]
         + var2[12] * var2[1] * var2[10]
         - var2[12] * var2[2] * var2[9];
      var3[2] = var2[1] * var2[6] * var2[15]
         - var2[1] * var2[7] * var2[14]
         - var2[5] * var2[2] * var2[15]
         + var2[5] * var2[3] * var2[14]
         + var2[13] * var2[2] * var2[7]
         - var2[13] * var2[3] * var2[6];
      var3[6] = -var2[0] * var2[6] * var2[15]
         + var2[0] * var2[7] * var2[14]
         + var2[4] * var2[2] * var2[15]
         - var2[4] * var2[3] * var2[14]
         - var2[12] * var2[2] * var2[7]
         + var2[12] * var2[3] * var2[6];
      var3[10] = var2[0] * var2[5] * var2[15]
         - var2[0] * var2[7] * var2[13]
         - var2[4] * var2[1] * var2[15]
         + var2[4] * var2[3] * var2[13]
         + var2[12] * var2[1] * var2[7]
         - var2[12] * var2[3] * var2[5];
      var3[14] = -var2[0] * var2[5] * var2[14]
         + var2[0] * var2[6] * var2[13]
         + var2[4] * var2[1] * var2[14]
         - var2[4] * var2[2] * var2[13]
         - var2[12] * var2[1] * var2[6]
         + var2[12] * var2[2] * var2[5];
      var3[3] = -var2[1] * var2[6] * var2[11]
         + var2[1] * var2[7] * var2[10]
         + var2[5] * var2[2] * var2[11]
         - var2[5] * var2[3] * var2[10]
         - var2[9] * var2[2] * var2[7]
         + var2[9] * var2[3] * var2[6];
      var3[7] = var2[0] * var2[6] * var2[11]
         - var2[0] * var2[7] * var2[10]
         - var2[4] * var2[2] * var2[11]
         + var2[4] * var2[3] * var2[10]
         + var2[8] * var2[2] * var2[7]
         - var2[8] * var2[3] * var2[6];
      var3[11] = -var2[0] * var2[5] * var2[11]
         + var2[0] * var2[7] * var2[9]
         + var2[4] * var2[1] * var2[11]
         - var2[4] * var2[3] * var2[9]
         - var2[8] * var2[1] * var2[7]
         + var2[8] * var2[3] * var2[5];
      var3[15] = var2[0] * var2[5] * var2[10]
         - var2[0] * var2[6] * var2[9]
         - var2[4] * var2[1] * var2[10]
         + var2[4] * var2[2] * var2[9]
         + var2[8] * var2[1] * var2[6]
         - var2[8] * var2[2] * var2[5];
      ((Buffer)var1).position(0);
      ((Buffer)var1.put(var3)).position(0);
   }
}
