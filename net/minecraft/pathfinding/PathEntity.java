package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;

public class PathEntity {
    private final PathPoint[] points;
    private int currentPathIndex;
    private int pathLength;

    public PathEntity(PathPoint[] par0) {
        this.points = par0;
        this.pathLength = par0.length;
    }

    public void incrementPathIndex() {
        this.currentPathIndex++;
    }

    public boolean isFinished() {
        return this.currentPathIndex >= this.pathLength;
    }

    public PathPoint getFinalPathPoint() {
        return this.pathLength > 0 ? this.points[this.pathLength - 1] : null;
    }

    public PathPoint getPathPointFromIndex(int par0) {
        return this.points[par0];
    }

    public int getCurrentPathLength() {
        return this.pathLength;
    }

    public void setCurrentPathLength(int par0) {
        this.pathLength = par0;
    }

    public int getCurrentPathIndex() {
        return this.currentPathIndex;
    }

    public void setCurrentPathIndex(int par0) {
        this.currentPathIndex = par0;
    }

    public Vec3 getVectorFromIndex(Entity par0, int par1) {
        double var3 = this.points[par1].xCoord + (int)(par0.width + 1.0F) * 0.5;
        double var5 = this.points[par1].yCoord;
        double var7 = this.points[par1].zCoord + (int)(par0.width + 1.0F) * 0.5;
        return new Vec3(var3, var5, var7);
    }

    public Vec3 getPosition(Entity par0) {
        return this.getVectorFromIndex(par0, this.currentPathIndex);
    }

    public boolean isSamePath(PathEntity par0) {
        if (par0 == null) {
            return false;
        }

        if (par0.points.length != this.points.length) {
            return false;
        }

        for (int var2 = 0; var2 < this.points.length; var2++) {
            if (this.points[var2].xCoord != par0.points[var2].xCoord
                || this.points[var2].yCoord != par0.points[var2].yCoord
                || this.points[var2].zCoord != par0.points[var2].zCoord) {
                return false;
            }
        }

        return true;
    }

    public boolean isDestinationSame(Vec3 par0) {
        PathPoint var2 = this.getFinalPathPoint();
        return var2 == null ? false : var2.xCoord == (int)par0.xCoord && var2.zCoord == (int)par0.zCoord;
    }
}
