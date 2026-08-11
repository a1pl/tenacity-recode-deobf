package net.minecraft.entity.ai;

import java.util.Random;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class RandomPositionGenerator {
    private static Vec3 staticVector = new Vec3(0.0, 0.0, 0.0);

    public static Vec3 findRandomTarget(EntityCreature par0, int par1, int par2) {
        return findRandomTargetBlock(par0, par1, par2, (Vec3)null);
    }

    public static Vec3 findRandomTargetBlockTowards(EntityCreature par0, int par1, int par2, Vec3 par3) {
        staticVector = par3.subtract(par0.posX, par0.posY, par0.posZ);
        return findRandomTargetBlock(par0, par1, par2, staticVector);
    }

    public static Vec3 findRandomTargetBlockAwayFrom(EntityCreature par0, int par1, int par2, Vec3 par3) {
        staticVector = new Vec3(par0.posX, par0.posY, par0.posZ).subtract(par3);
        return findRandomTargetBlock(par0, par1, par2, staticVector);
    }

    private static Vec3 findRandomTargetBlock(EntityCreature par0, int par1, int par2, Vec3 par3) {
        Random var4 = par0.getRNG();
        boolean var5 = false;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        float var9 = -99999.0F;
        boolean var10;
        if (par0.hasHome()) {
            double var11 = par0.getHomePosition()
                    .distanceSq(
                        MathHelper.floor_double(par0.posX),
                        MathHelper.floor_double(par0.posY),
                        MathHelper.floor_double(par0.posZ)
                    )
                + 4.0;
            double var13 = par0.getMaximumHomeDistance() + par1;
            var10 = var11 < var13 * var13;
        } else {
            var10 = false;
        }

        for (int var17 = 0; var17 < 10; var17++) {
            int var12 = var4.nextInt(2 * par1 + 1) - par1;
            int var19 = var4.nextInt(2 * par2 + 1) - par2;
            int var14 = var4.nextInt(2 * par1 + 1) - par1;
            if (par3 == null || var12 * par3.xCoord + var14 * par3.zCoord >= 0.0) {
                if (par0.hasHome() && par1 > 1) {
                    BlockPos var15 = par0.getHomePosition();
                    if (par0.posX > var15.getX()) {
                        var12 -= var4.nextInt(par1 / 2);
                    } else {
                        var12 += var4.nextInt(par1 / 2);
                    }

                    if (par0.posZ > var15.getZ()) {
                        var14 -= var4.nextInt(par1 / 2);
                    } else {
                        var14 += var4.nextInt(par1 / 2);
                    }
                }

                var12 += MathHelper.floor_double(par0.posX);
                var19 += MathHelper.floor_double(par0.posY);
                var14 += MathHelper.floor_double(par0.posZ);
                BlockPos var22 = new BlockPos(var12, var19, var14);
                if (!var10 || par0.isWithinHomeDistanceFromPosition(var22)) {
                    float var16 = par0.getBlockPathWeight(var22);
                    if (var16 > var9) {
                        var9 = var16;
                        var6 = var12;
                        var7 = var19;
                        var8 = var14;
                        var5 = true;
                    }
                }
            }
        }

        return var5 ? new Vec3(var6, var7, var8) : null;
    }
}
