package a.core.render.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class C31 {
   private static final Minecraft f147 = Minecraft.getMinecraft();
   private static int f148 = -1;
   private static float f149;
   private static float f150;
   private static float f151;
   private static float f152;
   private static float f153;
   private static float f154;
   private static float f155;
   private static int f156;
   private static float f157 = Float.NaN;
   private static float f158 = Float.NaN;
   private static float f159 = Float.NaN;
   private static final float f160 = 0.55F;
   private static final float[] f161 = new float[4];
   private static final float[] f162 = new float[4];
   private static final float[] f163 = new float[4];
   private static float f164;
   private static float f165;
   private static float f166;
   private static int f167 = 0;
   private static int f168 = 0;

   public static void acquireMovementBypass() {
      f168++;
   }

   public static void releaseMovementBypass() {
      if (f168 > 0) {
         f168--;
      }
   }

   public static boolean isMovementBypassed() {
      return f168 > 0;
   }

   private static float m133(float var0, float var1) {
      float var2 = var1;
      double var3 = f147.thePlayer.posX - f147.thePlayer.prevPosX;
      double var5 = f147.thePlayer.posZ - f147.thePlayer.prevPosZ;
      if ((float)(var3 * var3 + var5 * var5) > 0.0025000002F) {
         var2 = (float)MathHelper.atan2(var5, var3) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (f147.thePlayer.swingProgress > 0.0F) {
         var2 = var1 + MathHelper.wrapAngleTo180_float(var0 - var1) * 0.5F;
      }

      float var7 = MathHelper.wrapAngleTo180_float(var2 - var1);
      float var10002 = var1 + var7 * 0.3F;
      float var8 = MathHelper.wrapAngleTo180_float(var0 - (var1 + var7 * 0.3F));
      if (var8 < -75.0F) {
         var8 = -75.0F;
      }

      if (var8 >= 75.0F) {
         var8 = 75.0F;
      }

      var2 = var0 - var8;
      if (var8 * var8 > 2500.0F) {
         var2 += var8 * 0.2F;
      }

      return var2;
   }

   public static void applyState(boolean var0, float var1, float var2, float var3, int var4) {
      f148 = var0 ? 0 : f148 + 1;
      f149 = f150;
      f151 = f152;
      f153 = f154;
      if (!Float.isNaN(f159)) {
         f150 = f159;
      } else {
         f150 = var0 ? m133(var1, f150) : f147.thePlayer.renderYawOffset;
      }

      f152 = !Float.isNaN(f157) ? f157 : (var0 ? var1 : f147.thePlayer.rotationYawHead);
      f154 = !Float.isNaN(f158) ? f158 : (var0 ? var2 : f147.thePlayer.rotationPitch);
      f155 = var3;
      f156 = var4;
      m134(f152, f150, f154);
   }

   private static void m134(float var0, float var1, float var2) {
      if (f167 == 0) {
         f164 = var0;
         f165 = var1;
         f166 = var2;
      } else {
         f164 = MathHelper.wrapAngleTo180_float(f164 + 0.55F * MathHelper.wrapAngleTo180_float(var0 - f164));
         f165 = MathHelper.wrapAngleTo180_float(f165 + 0.55F * MathHelper.wrapAngleTo180_float(var1 - f165));
         f166 = f166 + 0.55F * (var2 - f166);
      }

      m135(f161, f164);
      m135(f162, f165);
      m135(f163, f166);
      if (f167 < 4) {
         f167++;
      }
   }

   private static void m135(float[] var0, float var1) {
      var0[0] = var0[1];
      var0[1] = var0[2];
      var0[2] = var0[3];
      var0[3] = var1;
   }

   public static void setFakeYaw(float var0, float var1) {
      f157 = var0;
      f158 = var1;
   }

   public static void clearFakeYaw() {
      f157 = Float.NaN;
      f158 = Float.NaN;
   }

   public static void setBodyYaw(float var0) {
      f159 = var0;
   }

   public static void setRotateBody(boolean var0) {
   }

   public static boolean hasFakeYaw() {
      return !Float.isNaN(f157);
   }

   public static boolean hasBodyYaw() {
      return !Float.isNaN(f159);
   }

   public static boolean isActived() {
      return isRotated(0);
   }

   public static boolean isRotated(int var0) {
      return f148 < 0 ? false : f148 <= var0;
   }

   public static float getPrevRenderYawOffset() {
      return f149;
   }

   public static float getRenderYawOffset() {
      return f150;
   }

   public static float getPrevRotationYawHead() {
      return f151;
   }

   public static float getRotationYawHead() {
      return f152;
   }

   public static float getPrevRotationPitch() {
      return f153;
   }

   public static float getRotationPitch() {
      return f154;
   }

   public static float getRenderYawOffset(float var0) {
      return m136(f149, f150, var0);
   }

   public static float getRotationYawHead(float var0) {
      return m136(f151, f152, var0);
   }

   public static float getRotationPitch(float var0) {
      return f153 + (f154 - f153) * var0;
   }

   public static float getSmoothedYaw() {
      return f155;
   }

   public static float getPriority() {
      return f156;
   }

   public static float getVisualRotationYawHead(float var0) {
      return f167 < 4 ? getRotationYawHead(var0) : MathHelper.wrapAngleTo180_float(m137(f161, var0));
   }

   public static float getVisualRenderYawOffset(float var0) {
      return f167 < 4 ? getRenderYawOffset(var0) : MathHelper.wrapAngleTo180_float(m137(f162, var0));
   }

   public static float getVisualRotationPitch(float var0) {
      if (f167 < 4) {
         return getRotationPitch(var0);
      } else {
         float var1 = m138(f163[0], f163[1], f163[2], f163[3], var0);
         return MathHelper.clamp_float(var1, -90.0F, 90.0F);
      }
   }

   private static float m136(float var0, float var1, float var2) {
      return var0 + MathHelper.wrapAngleTo180_float(var1 - var0) * var2;
   }

   private static float m137(float[] var0, float var1) {
      float var2 = var0[0];
      float var3 = var2 + MathHelper.wrapAngleTo180_float(var0[1] - var0[0]);
      float var4 = var3 + MathHelper.wrapAngleTo180_float(var0[2] - var0[1]);
      float var5 = var4 + MathHelper.wrapAngleTo180_float(var0[3] - var0[2]);
      return m138(var2, var3, var4, var5, var1);
   }

   private static float m138(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return 0.5F
         * (2.0F * var1 + (-var0 + var2) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (-var0 + 3.0F * var1 - 3.0F * var2 + var3) * var6);
   }
}
