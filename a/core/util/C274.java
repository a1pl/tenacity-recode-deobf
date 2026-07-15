package a.core.util;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class C274 {
   private static final Minecraft f1616 = Minecraft.getMinecraft();

   public static float wrapAngleDiff(float var0, float var1) {
      return var1 + MathHelper.wrapAngleTo180_float(var0 - var1);
   }

   public static float clampAngle(float var0, float var1) {
      var1 = Math.max(0.0F, Math.min(180.0F, var1));
      if (var0 > var1) {
         var0 = var1;
      } else if (var0 < -var1) {
         var0 = -var1;
      }

      return var0;
   }

   public static float smoothAngle(float var0, float var1) {
      return var0 * (0.5F + 0.5F * (1.0F - Math.max(0.0F, Math.min(1.0F, var1 + C415.nextFloat(-0.1F, 0.1F)))));
   }

   public static float quantizeAngle(float var0) {
      return (float)(var0 - var0 % 0.0096F);
   }

   public static float[] getRotationsToBox(AxisAlignedBB var0, float var1, float var2, float var3, float var4) {
      Vec3 var5 = f1616.thePlayer.getPositionEyes(1.0F);
      double var6 = var0.minY + 0.05 * (var0.maxY - var0.minY);
      double var8 = var0.minY + 0.75 * (var0.maxY - var0.minY);
      double var10 = (var0.minX + var0.maxX) / 2.0 - var5.xCoord;
      double var12 = var5.yCoord >= var8 ? var8 - var5.yCoord : (var5.yCoord <= var6 ? var6 - var5.yCoord : 0.0);
      double var14 = (var0.minZ + var0.maxZ) / 2.0 - var5.zCoord;
      return getRotations(var10, var12, var14, var1, var2, var3, var4);
   }

   public static float[] getRotationsTo(double var0, double var2, double var4, float var6, float var7) {
      return getRotations(var0, var2, var4, var6, var7, 180.0F, 0.0F);
   }

   public static float[] getRotations(double var0, double var2, double var4, float var6, float var7, float var8, float var9) {
      double var10 = Math.sqrt(var0 * var0 + var4 * var4);
      float var12 = MathHelper.wrapAngleTo180_float((float)(Math.atan2(var4, var0) * 180.0 / Math.PI) - 90.0F - var6);
      float var13 = MathHelper.wrapAngleTo180_float((float)(-Math.atan2(var2, var10) * 180.0 / Math.PI) - var7);
      var12 = Math.abs(var12) <= 1.0F ? 0.0F : smoothAngle(clampAngle(var12, var8), var9);
      var13 = Math.abs(var13) <= 1.0F ? 0.0F : smoothAngle(clampAngle(var13, var8), var9);
      return new float[]{quantizeAngle(var6 + var12), quantizeAngle(var7 + var13)};
   }

   public static Vec3 clampVecToBox(Vec3 var0, AxisAlignedBB var1) {
      double[] var2 = new double[]{var0.xCoord, var0.yCoord, var0.zCoord};
      double[] var3 = new double[]{var1.minX, var1.minY, var1.minZ};
      double[] var4 = new double[]{var1.maxX, var1.maxY, var1.maxZ};

      for (int var5 = 0; var5 < 3; var5++) {
         if (var2[var5] > var4[var5]) {
            var2[var5] = var4[var5];
         } else if (var2[var5] < var3[var5]) {
            var2[var5] = var3[var5];
         }
      }

      return new Vec3(var2[0], var2[1], var2[2]);
   }

   public static double distanceToEntity(Entity var0) {
      float var1 = var0.getCollisionBorderSize();
      AxisAlignedBB var2 = var0.getEntityBoundingBox().expand(var1, var1, var1);
      return distanceToBox(var2);
   }

   public static double distanceToBox(Entity var0, Vec3 var1) {
      float var2 = var0.getCollisionBorderSize();
      return clampVecToBox(var0.getEntityBoundingBox().expand(var2, var2, var2), var1);
   }

   public static double distanceToBox(AxisAlignedBB var0) {
      return clampVecToBox(var0, f1616.thePlayer.getPositionEyes(1.0F));
   }

   public static double clampVecToBox(AxisAlignedBB var0, Vec3 var1) {
      if (var0.isVecInside(var1)) {
         return 0.0;
      } else {
         Vec3 var2 = clampVecToBox(var1, var0);
         double var3 = var2.xCoord - var1.xCoord;
         double var5 = var2.yCoord - var1.yCoord;
         double var7 = var2.zCoord - var1.zCoord;
         return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      }
   }

   public static float angleToEntity(Entity var0) {
      Vec3 var1 = f1616.thePlayer.getPositionEyes(1.0F);
      float var2 = var0.getCollisionBorderSize();
      AxisAlignedBB var3 = var0.getEntityBoundingBox().expand(var2, var2, var2);
      if (var3.isVecInside(var1)) {
         return 0.0F;
      } else {
         double var4 = var0.posX - var1.xCoord;
         double var6 = var0.posZ - var1.zCoord;
         return Math.abs(MathHelper.wrapAngleTo180_float((float)(Math.atan2(var6, var4) * 180.0 / Math.PI) - 90.0F - f1616.thePlayer.rotationYaw));
      }
   }

   public static float getYawBetween(double var0, double var2, double var4, double var6) {
      return MathHelper.wrapAngleTo180_float((float)(Math.atan2(var6 - var2, var4 - var0) * 180.0 / Math.PI) - 90.0F - f1616.thePlayer.rotationYaw);
   }

   public static MovingObjectPosition rayTrace(float var0, float var1, double var2, float var4) {
      Vec3 var5 = f1616.thePlayer.getPositionEyes(var4);
      Vec3 var6 = f1616.thePlayer.getVectorForRotation(var1, var0);
      Vec3 var7 = var5.addVector(var6.xCoord * var2, var6.yCoord * var2, var6.zCoord * var2);
      return f1616.theWorld.rayTraceBlocks(var5, var7);
   }

   public static MovingObjectPosition rayTrace(Entity var0) {
      Vec3 var1 = f1616.thePlayer.getPositionEyes(1.0F);
      float var2 = var0.getCollisionBorderSize();
      Vec3 var3 = clampVecToBox(var1, var0.getEntityBoundingBox().expand(var2, var2, var2));
      return f1616.theWorld.rayTraceBlocks(var1, var3);
   }

   public static MovingObjectPosition rayTrace(AxisAlignedBB var0, float var1, float var2, double var3) {
      Vec3 var5 = f1616.thePlayer.getPositionEyes(1.0F);
      Vec3 var6 = f1616.thePlayer.getVectorForRotation(var2, var1);
      Vec3 var7 = var5.addVector(var6.xCoord * var3, var6.yCoord * var3, var6.zCoord * var3);
      return var0.calculateIntercept(var5, var7);
   }

   public static float smoothRotation(float var0, float var1, float var2) {
      float var3 = MathHelper.wrapAngleTo180_float(var1 - var0);
      if (var3 > var2) {
         var3 = var2;
      }

      if (var3 < -var2) {
         var3 = -var2;
      }

      return var0 + var3;
   }

   public static float getYaw(Vec3 var0) {
      float var1 = (float)(var0.xCoord - f1616.thePlayer.posX);
      float var2 = (float)(var0.zCoord - f1616.thePlayer.posZ);
      float var3 = (float)(StrictMath.atan2(var2, var1) * 180.0 / Math.PI) - 90.0F;
      return f1616.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(var3 - f1616.thePlayer.rotationYaw);
   }

   public static Vec3 yawPitchToVec(float var0, float var1) {
      double var2 = Math.cos(Math.toRadians(-var1));
      double var4 = Math.sin(Math.toRadians(-var1));
      double var6 = Math.cos(Math.toRadians(-var0) - Math.PI);
      double var8 = Math.sin(Math.toRadians(-var0) - Math.PI);
      return new Vec3(var8 * var2, var4, var6 * var2);
   }
}
