package net.minecraft.pathfinding;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;

public abstract class PathNavigate {
    protected EntityLiving theEntity;
    protected World worldObj;
    protected PathEntity currentPath;
    protected double speed;
    private final IAttributeInstance pathSearchRange;
    private int totalTicks;
    private int ticksAtLastPos;
    private Vec3 lastPosCheck = new Vec3(0.0, 0.0, 0.0);
    private float heightRequirement = 1.0F;
    private final PathFinder pathFinder;

    public PathNavigate(EntityLiving par0, World par1) {
        this.theEntity = par0;
        this.worldObj = par1;
        this.pathSearchRange = par0.getEntityAttribute(SharedMonsterAttributes.followRange);
        this.pathFinder = this.getPathFinder();
    }

    protected abstract PathFinder getPathFinder();

    public void setSpeed(double par0) {
        this.speed = par0;
    }

    public float getPathSearchRange() {
        return (float)this.pathSearchRange.getAttributeValue();
    }

    public final PathEntity getPathToXYZ(double par0, double par1, double par2) {
        return this.getPathToPos(new BlockPos(MathHelper.floor_double(par0), (int)par2, MathHelper.floor_double(par2)));
    }

    public PathEntity getPathToPos(BlockPos par0) {
        if (!this.canNavigate()) {
            return null;
        }

        float var2 = this.getPathSearchRange();
        this.worldObj.theProfiler.startSection("pathfind");
        BlockPos var3 = new BlockPos(this.theEntity);
        int var4 = (int)(var2 + 8.0F);
        ChunkCache var5 = new ChunkCache(this.worldObj, var3.add(-var4, -var4, -var4), var3.add(var4, var4, var4), 0);
        PathEntity var6 = this.pathFinder.createEntityPathTo(var5, this.theEntity, par0, var2);
        this.worldObj.theProfiler.endSection();
        return var6;
    }

    public boolean tryMoveToXYZ(double par0, double par1, double par2, double par3) {
        PathEntity var9 = this.getPathToXYZ(MathHelper.floor_double(par0), (int)par2, MathHelper.floor_double(par2));
        return this.setPath(var9, par3);
    }

    public void setHeightRequirement(float par0) {
        this.heightRequirement = par0;
    }

    public PathEntity getPathToEntityLiving(Entity par0) {
        if (!this.canNavigate()) {
            return null;
        }

        float var2 = this.getPathSearchRange();
        this.worldObj.theProfiler.startSection("pathfind");
        BlockPos var3 = new BlockPos(this.theEntity).up();
        int var4 = (int)(var2 + 16.0F);
        ChunkCache var5 = new ChunkCache(this.worldObj, var3.add(-var4, -var4, -var4), var3.add(var4, var4, var4), 0);
        PathEntity var6 = this.pathFinder.createEntityPathTo(var5, this.theEntity, par0, var2);
        this.worldObj.theProfiler.endSection();
        return var6;
    }

    public boolean tryMoveToEntityLiving(Entity par0, double par1) {
        PathEntity var4 = this.getPathToEntityLiving(par0);
        return var4 != null ? this.setPath(var4, par1) : false;
    }

    public boolean setPath(PathEntity par0, double par1) {
        if (par0 == null) {
            this.currentPath = null;
            return false;
        }

        if (!par0.isSamePath(this.currentPath)) {
            this.currentPath = par0;
        }

        this.removeSunnyPath();
        if (this.currentPath.getCurrentPathLength() == 0) {
            return false;
        }

        this.speed = par1;
        Vec3 var4 = this.getEntityPosition();
        this.ticksAtLastPos = this.totalTicks;
        this.lastPosCheck = var4;
        return true;
    }

    public PathEntity getPath() {
        return this.currentPath;
    }

    public void onUpdateNavigation() {
        this.totalTicks++;
        if (!this.noPath()) {
            if (this.canNavigate()) {
                this.pathFollow();
            } else if (this.currentPath != null
                && this.currentPath.getCurrentPathIndex() < this.currentPath.getCurrentPathLength()) {
                Vec3 var1 = this.getEntityPosition();
                Vec3 var2 = this.currentPath.getVectorFromIndex(this.theEntity, this.currentPath.getCurrentPathIndex());
                if (var1.yCoord > var2.yCoord
                    && !this.theEntity.onGround
                    && MathHelper.floor_double(var1.xCoord) == MathHelper.floor_double(var2.xCoord)
                    && MathHelper.floor_double(var1.zCoord) == MathHelper.floor_double(var2.zCoord)) {
                    this.currentPath.setCurrentPathIndex(this.currentPath.getCurrentPathIndex() + 1);
                }
            }

            if (!this.noPath()) {
                Vec3 var8 = this.currentPath.getPosition(this.theEntity);
                if (var8 != null) {
                    AxisAlignedBB var9 = new AxisAlignedBB(
                            var8.xCoord, var8.yCoord, var8.zCoord, var8.xCoord, var8.yCoord, var8.zCoord
                        )
                        .expand(0.5, 0.5, 0.5);
                    List var3 = this.worldObj.getCollidingBoundingBoxes(this.theEntity, var9.addCoord(0.0, -1.0, 0.0));
                    double var4 = -1.0;
                    var9 = var9.offset(0.0, 1.0, 0.0);

                    for (AxisAlignedBB var7 : var3) {
                        var4 = var7.calculateYOffset(var9, var4);
                    }

                    this.theEntity.getMoveHelper().setMoveTo(var8.xCoord, var8.yCoord + var4, var8.zCoord, this.speed);
                }
            }
        }
    }

    protected void pathFollow() {
        Vec3 var1 = this.getEntityPosition();
        int var2 = this.currentPath.getCurrentPathLength();

        for (int var3 = this.currentPath.getCurrentPathIndex(); var3 < this.currentPath.getCurrentPathLength(); var3++) {
            if (this.currentPath.getPathPointFromIndex(var3).yCoord != (int)var1.yCoord) {
                var2 = var3;
                break;
            }
        }

        float var8 = this.theEntity.width * this.theEntity.width * this.heightRequirement;

        for (int var4 = this.currentPath.getCurrentPathIndex(); var4 < var2; var4++) {
            Vec3 var5 = this.currentPath.getVectorFromIndex(this.theEntity, var4);
            if (var1.squareDistanceTo(var5) < var8) {
                this.currentPath.setCurrentPathIndex(var4 + 1);
            }
        }

        int var9 = MathHelper.ceiling_float_int(this.theEntity.width);
        int var10 = (int)this.theEntity.height + 1;
        int var6 = var9;

        for (int var7 = var2 - 1; var7 >= this.currentPath.getCurrentPathIndex(); var7--) {
            if (this.isDirectPathBetweenPoints(
                var1, this.currentPath.getVectorFromIndex(this.theEntity, var7), var9, var10, var6
            )) {
                this.currentPath.setCurrentPathIndex(var7);
                break;
            }
        }

        this.checkForStuck(var1);
    }

    protected void checkForStuck(Vec3 par0) {
        if (this.totalTicks - this.ticksAtLastPos > 100) {
            if (par0.squareDistanceTo(this.lastPosCheck) < 2.25) {
                this.clearPathEntity();
            }

            this.ticksAtLastPos = this.totalTicks;
            this.lastPosCheck = par0;
        }
    }

    public boolean noPath() {
        return this.currentPath == null || this.currentPath.isFinished();
    }

    public void clearPathEntity() {
        this.currentPath = null;
    }

    protected abstract Vec3 getEntityPosition();

    protected abstract boolean canNavigate();

    protected boolean isInLiquid() {
        return this.theEntity.isInWater() || this.theEntity.isInLava();
    }

    protected void removeSunnyPath() {
    }

    protected abstract boolean isDirectPathBetweenPoints(Vec3 par0, Vec3 par1, int par2, int par3, int par4);
}
