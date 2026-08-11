package dev.tenacity.utils.player;

import dev.tenacity.utils.misc.RandomUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class RotationUtils {
    private static final Minecraft f1683 = Minecraft.getMinecraft();

    public static float wrapAngleDiff(float par0, float par1) {
        return par1 + MathHelper.wrapAngleTo180_float(par0 - par1);
    }

    public static float clampAngle(float par0, float par1) {
        par1 = Math.max(0.0F, Math.min(180.0F, par1));
        if (par0 > par1) {
            par0 = par1;
        } else if (par0 < -par1) {
            par0 = -par1;
        }

        return par0;
    }

    public static float smoothAngle(float par0, float par1) {
        return par0 * (0.5F + 0.5F * (1.0F - Math.max(0.0F, Math.min(1.0F, par1 + RandomUtil.nextFloat(-0.1F, 0.1F)))));
    }

    public static float quantizeAngle(float par0) {
        return (float)(par0 - par0 % 0.0096F);
    }

    public static float[] getRotationsToBox(AxisAlignedBB par0, float par1, float par2, float par3, float par4) {
        Vec3 var5 = f1683.thePlayer.getPositionEyes(1.0F);
        double var6 = par0.minY + 0.05 * (par0.maxY - par0.minY);
        double var8 = par0.minY + 0.75 * (par0.maxY - par0.minY);
        double var10 = (par0.minX + par0.maxX) / 2.0 - var5.xCoord;
        double var12 = var5.yCoord >= var8 ? var8 - var5.yCoord : (var5.yCoord <= var6 ? var6 - var5.yCoord : 0.0);
        double var14 = (par0.minZ + par0.maxZ) / 2.0 - var5.zCoord;
        return getRotations(var10, var12, var14, par1, par2, par3, par4);
    }

    public static float[] getRotationsTo(double par0, double par1, double par2, float par3, float par4) {
        return getRotations(par0, par2, (double)par4, par3, par4, 180.0F, 0.0F);
    }

    public static float[] getRotations(
        double par0, double par1, double par2, float par3, float par4, float par5, float par6
    ) {
        double var10 = Math.sqrt(par0 * par0 + par4 * par4);
        float var12 = MathHelper.wrapAngleTo180_float(
            (float)(Math.atan2((double)par4, par0) * 180.0 / Math.PI) - 90.0F - par6
        );
        float var13 = MathHelper.wrapAngleTo180_float((float)(-Math.atan2(par2, var10) * 180.0 / Math.PI) - par4);
        var12 = Math.abs(var12) <= 1.0F ? 0.0F : smoothAngle(clampAngle(var12, par5), par6);
        var13 = Math.abs(var13) <= 1.0F ? 0.0F : smoothAngle(clampAngle(var13, par5), par6);
        return new float[]{quantizeAngle(par6 + var12), quantizeAngle(par4 + var13)};
    }

    public static Vec3 clampVecToBox(Vec3 par0, AxisAlignedBB par1) {
        double[] var2 = new double[]{par0.xCoord, par0.yCoord, par0.zCoord};
        double[] var3 = new double[]{par1.minX, par1.minY, par1.minZ};
        double[] var4 = new double[]{par1.maxX, par1.maxY, par1.maxZ};

        for (int var5 = 0; var5 < 3; var5++) {
            if (var2[var5] > var4[var5]) {
                var2[var5] = var4[var5];
            } else if (var2[var5] < var3[var5]) {
                var2[var5] = var3[var5];
            }
        }

        return new Vec3(var2[0], var2[1], var2[2]);
    }

    public static double distanceToEntity(Entity par0) {
        float var1 = par0.getCollisionBorderSize();
        AxisAlignedBB var2 = par0.getEntityBoundingBox().expand(var1, var1, var1);
        return distanceToBox(var2);
    }

    public static double distanceToBox(Entity par0, Vec3 par1) {
        float var2 = par0.getCollisionBorderSize();
        return clampVecToBox(par0.getEntityBoundingBox().expand(var2, var2, var2), par1);
    }

    public static double distanceToBox(AxisAlignedBB par0) {
        return clampVecToBox(par0, f1683.thePlayer.getPositionEyes(1.0F));
    }

    public static double clampVecToBox(AxisAlignedBB par0, Vec3 par1) {
        if (par0.isVecInside(par1)) {
            return 0.0;
        }

        Vec3 var2 = clampVecToBox(par1, par0);
        double var3 = var2.xCoord - par1.xCoord;
        double var5 = var2.yCoord - par1.yCoord;
        double var7 = var2.zCoord - par1.zCoord;
        return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
    }

    public static float angleToEntity(Entity par0) {
        Vec3 var1 = f1683.thePlayer.getPositionEyes(1.0F);
        float var2 = par0.getCollisionBorderSize();
        AxisAlignedBB var3 = par0.getEntityBoundingBox().expand(var2, var2, var2);
        if (var3.isVecInside(var1)) {
            return 0.0F;
        }

        double var4 = par0.posX - var1.xCoord;
        double var6 = par0.posZ - var1.zCoord;
        return Math.abs(
            MathHelper.wrapAngleTo180_float(
                (float)(Math.atan2(var6, var4) * 180.0 / Math.PI) - 90.0F - f1683.thePlayer.rotationYaw
            )
        );
    }

    public static float getYawBetween(double par0, double par1, double par2, double par3) {
        return MathHelper.wrapAngleTo180_float(
            (float)(Math.atan2(par3 - par2, par2 - par0) * 180.0 / Math.PI) - 90.0F - f1683.thePlayer.rotationYaw
        );
    }

    public static MovingObjectPosition rayTrace(float par0, float par1, double par2, float par3) {
        Vec3 var5 = f1683.thePlayer.getPositionEyes(par3);
        Vec3 var6 = f1683.thePlayer.getVectorForRotation(par1, par0);
        Vec3 var7 = var5.addVector(var6.xCoord * par2, var6.yCoord * par2, var6.zCoord * par2);
        return f1683.theWorld.rayTraceBlocks(var5, var7);
    }

    public static MovingObjectPosition rayTrace(Entity par0) {
        Vec3 var1 = f1683.thePlayer.getPositionEyes(1.0F);
        float var2 = par0.getCollisionBorderSize();
        Vec3 var3 = clampVecToBox(var1, par0.getEntityBoundingBox().expand(var2, var2, var2));
        return f1683.theWorld.rayTraceBlocks(var1, var3);
    }

    public static MovingObjectPosition rayTrace(AxisAlignedBB par0, float par1, float par2, double par3) {
        Vec3 var5 = f1683.thePlayer.getPositionEyes(1.0F);
        Vec3 var6 = f1683.thePlayer.getVectorForRotation(par2, par1);
        Vec3 var7 = var5.addVector(var6.xCoord * par3, var6.yCoord * par3, var6.zCoord * par3);
        return par0.calculateIntercept(var5, var7);
    }

    public static float smoothRotation(float par0, float par1, float par2) {
        float var3 = MathHelper.wrapAngleTo180_float(par1 - par0);
        if (var3 > par2) {
            var3 = par2;
        }

        if (var3 < -par2) {
            var3 = -par2;
        }

        return par0 + var3;
    }

    public static float getYaw(Vec3 par0) {
        float var1 = (float)(par0.xCoord - f1683.thePlayer.posX);
        float var2 = (float)(par0.zCoord - f1683.thePlayer.posZ);
        float var3 = (float)(StrictMath.atan2(var2, var1) * 180.0 / Math.PI) - 90.0F;
        return f1683.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(var3 - f1683.thePlayer.rotationYaw);
    }

    public static Vec3 yawPitchToVec(float par0, float par1) {
        double var2 = Math.cos(Math.toRadians(-par1));
        double var4 = Math.sin(Math.toRadians(-par1));
        double var6 = Math.cos(Math.toRadians(-par0) - Math.PI);
        double var8 = Math.sin(Math.toRadians(-par0) - Math.PI);
        return new Vec3(var8 * var2, var4, var6 * var2);
    }
}
