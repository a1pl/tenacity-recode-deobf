package net.minecraft.util;

import net.minecraft.entity.Entity;

public class MovingObjectPosition {
    private BlockPos blockPos;
    public MovingObjectPosition.MovingObjectType typeOfHit;
    public EnumFacing sideHit;
    public Vec3 hitVec;
    public Entity entityHit;

    public MovingObjectPosition(Vec3 par0, EnumFacing par1, BlockPos par2) {
        this(MovingObjectPosition.MovingObjectType.BLOCK, par0, par1, par2);
    }

    public MovingObjectPosition(Vec3 par0, EnumFacing par1) {
        this(MovingObjectPosition.MovingObjectType.BLOCK, par0, par1, BlockPos.ORIGIN);
    }

    public MovingObjectPosition(Entity par0) {
        this(par0, new Vec3(par0.posX, par0.posY, par0.posZ));
    }

    public MovingObjectPosition(MovingObjectPosition.MovingObjectType par0, Vec3 par1, EnumFacing par2, BlockPos par3) {
        this.typeOfHit = par0;
        this.blockPos = par3;
        this.sideHit = par2;
        this.hitVec = new Vec3(par1.xCoord, par1.yCoord, par1.zCoord);
    }

    public MovingObjectPosition(Entity par0, Vec3 par1) {
        this.typeOfHit = MovingObjectPosition.MovingObjectType.ENTITY;
        this.entityHit = par0;
        this.hitVec = par1;
    }

    public BlockPos getBlockPos() {
        return this.blockPos;
    }

    @Override
    public String toString() {
        return "HitResult{type="
            + this.typeOfHit
            + ", blockpos="
            + this.blockPos
            + ", f="
            + this.sideHit
            + ", pos="
            + this.hitVec
            + ", entity="
            + this.entityHit
            + '}';
    }

    public enum MovingObjectType {
        MISS,
        BLOCK,
        ENTITY;
    }
}
