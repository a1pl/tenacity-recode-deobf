package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.village.Village;
import net.minecraft.village.VillageDoorInfo;

public class EntityAIMoveIndoors extends EntityAIBase {
    private EntityCreature entityObj;
    private VillageDoorInfo doorInfo;
    private int insidePosX = -1;
    private int insidePosZ = -1;

    public EntityAIMoveIndoors(EntityCreature par0) {
        this.entityObj = par0;
        this.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        BlockPos var1 = new BlockPos(this.entityObj);
        if ((
                !this.entityObj.worldObj.isDaytime()
                    || this.entityObj.worldObj.isRaining()
                        && !this.entityObj.worldObj.getBiomeGenForCoords(var1).canRain()
            )
            && !this.entityObj.worldObj.provider.getHasNoSky()) {
            if (this.entityObj.getRNG().nextInt(50) != 0) {
                return false;
            }

            if (this.insidePosX != -1
                && this.entityObj.getDistanceSq(this.insidePosX, this.entityObj.posY, this.insidePosZ) < 4.0) {
                return false;
            }

            Village var2 = this.entityObj.worldObj.getVillageCollection().getNearestVillage(var1, 14);
            if (var2 == null) {
                return false;
            }

            this.doorInfo = var2.getDoorInfo(var1);
            return this.doorInfo != null;
        } else {
            return false;
        }
    }

    @Override
    public boolean continueExecuting() {
        return !this.entityObj.getNavigator().noPath();
    }

    @Override
    public void startExecuting() {
        this.insidePosX = -1;
        BlockPos var1 = this.doorInfo.getInsideBlockPos();
        int var2 = var1.getX();
        int var3 = var1.getY();
        int var4 = var1.getZ();
        if (this.entityObj.getDistanceSq(var1) > 256.0) {
            Vec3 var5 = RandomPositionGenerator.findRandomTargetBlockTowards(
                this.entityObj, 14, 3, new Vec3(var2 + 0.5, var3, var4 + 0.5)
            );
            if (var5 != null) {
                this.entityObj.getNavigator().tryMoveToXYZ(var5.xCoord, var5.yCoord, var5.zCoord, 1.0);
            }
        } else {
            this.entityObj.getNavigator().tryMoveToXYZ(var2 + 0.5, var3, var4 + 0.5, 1.0);
        }
    }

    @Override
    public void resetTask() {
        this.insidePosX = this.doorInfo.getInsideBlockPos().getX();
        this.insidePosZ = this.doorInfo.getInsideBlockPos().getZ();
        this.doorInfo = null;
    }
}
