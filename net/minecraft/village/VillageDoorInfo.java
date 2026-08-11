package net.minecraft.village;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class VillageDoorInfo {
    private final BlockPos doorBlockPos;
    private final BlockPos insideBlock;
    private final EnumFacing insideDirection;
    private int lastActivityTimestamp;
    private boolean isDetachedFromVillageFlag;
    private int doorOpeningRestrictionCounter;

    public VillageDoorInfo(BlockPos par0, int par1, int par2, int par3) {
        this(par0, getFaceDirection(par1, par2), par3);
    }

    private static EnumFacing getFaceDirection(int par0, int par1) {
        return par0 < 0
            ? EnumFacing.WEST
            : (par0 > 0 ? EnumFacing.EAST : (par1 < 0 ? EnumFacing.NORTH : EnumFacing.SOUTH));
    }

    public VillageDoorInfo(BlockPos par0, EnumFacing par1, int par2) {
        this.doorBlockPos = par0;
        this.insideDirection = par1;
        this.insideBlock = par0.offset(par1, 2);
        this.lastActivityTimestamp = par2;
    }

    public int getDistanceSquared(int par0, int par1, int par2) {
        return (int)this.doorBlockPos.distanceSq(par0, par1, par2);
    }

    public int getDistanceToDoorBlockSq(BlockPos par0) {
        return (int)par0.distanceSq(this.getDoorBlockPos());
    }

    public int getDistanceToInsideBlockSq(BlockPos par0) {
        return (int)this.insideBlock.distanceSq(par0);
    }

    public boolean func_179850_c(BlockPos par0) {
        int var2 = par0.getX() - this.doorBlockPos.getX();
        int var3 = par0.getZ() - this.doorBlockPos.getY();
        return var2 * this.insideDirection.getFrontOffsetX() + var3 * this.insideDirection.getFrontOffsetZ() >= 0;
    }

    public void resetDoorOpeningRestrictionCounter() {
        this.doorOpeningRestrictionCounter = 0;
    }

    public void incrementDoorOpeningRestrictionCounter() {
        this.doorOpeningRestrictionCounter++;
    }

    public int getDoorOpeningRestrictionCounter() {
        return this.doorOpeningRestrictionCounter;
    }

    public BlockPos getDoorBlockPos() {
        return this.doorBlockPos;
    }

    public BlockPos getInsideBlockPos() {
        return this.insideBlock;
    }

    public int getInsideOffsetX() {
        return this.insideDirection.getFrontOffsetX() * 2;
    }

    public int getInsideOffsetZ() {
        return this.insideDirection.getFrontOffsetZ() * 2;
    }

    public int getInsidePosY() {
        return this.lastActivityTimestamp;
    }

    public void func_179849_a(int par0) {
        this.lastActivityTimestamp = par0;
    }

    public boolean getIsDetachedFromVillageFlag() {
        return this.isDetachedFromVillageFlag;
    }

    public void setIsDetachedFromVillageFlag(boolean par0) {
        this.isDetachedFromVillageFlag = par0;
    }
}
