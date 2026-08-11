package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.pathfinder.NodeProcessor;

public class PathFinder {
    private Path path = new Path();
    private PathPoint[] pathOptions = new PathPoint[32];
    private NodeProcessor nodeProcessor;

    public PathFinder(NodeProcessor par0) {
        this.nodeProcessor = par0;
    }

    public PathEntity createEntityPathTo(IBlockAccess par0, Entity par1, Entity par2, float par3) {
        return this.createEntityPathTo(par0, par1, par2.posX, par2.getEntityBoundingBox().minY, par2.posZ, par3);
    }

    public PathEntity createEntityPathTo(IBlockAccess par0, Entity par1, BlockPos par2, float par3) {
        return this.createEntityPathTo(par0, par1, par2.getX() + 0.5F, par2.getY() + 0.5F, par2.getZ() + 0.5F, par3);
    }

    private PathEntity createEntityPathTo(
        IBlockAccess par0, Entity par1, double par2, double par3, double par4, float par5
    ) {
        this.path.clearPath();
        this.nodeProcessor.initProcessor(par0, par1);
        PathPoint var10 = this.nodeProcessor.getPathPointTo(par1);
        PathPoint var11 = this.nodeProcessor.getPathPointToCoords(par1, par2, par4, par4);
        PathEntity var12 = this.addToPath(par1, var10, var11, par5);
        this.nodeProcessor.postProcess();
        return var12;
    }

    private PathEntity addToPath(Entity par0, PathPoint par1, PathPoint par2, float par3) {
        par1.totalPathDistance = 0.0F;
        par1.distanceToNext = par1.distanceToSquared(par2);
        par1.distanceToTarget = par1.distanceToNext;
        this.path.clearPath();
        this.path.addPoint(par1);
        PathPoint var5 = par1;

        while (!this.path.isPathEmpty()) {
            PathPoint var6 = this.path.dequeue();
            if (var6.equals(par2)) {
                return this.createEntityPath(par1, par2);
            }

            if (var6.distanceToSquared(par2) < var5.distanceToSquared(par2)) {
                var5 = var6;
            }

            var6.visited = true;
            int var7 = this.nodeProcessor.findPathOptions(this.pathOptions, par0, var6, par2, par3);

            for (int var8 = 0; var8 < var7; var8++) {
                PathPoint var9 = this.pathOptions[var8];
                float var10 = var6.totalPathDistance + var6.distanceToSquared(var9);
                if (var10 < par3 * 2.0F && (!var9.isAssigned() || var10 < var9.totalPathDistance)) {
                    var9.previous = var6;
                    var9.totalPathDistance = var10;
                    var9.distanceToNext = var9.distanceToSquared(par2);
                    if (var9.isAssigned()) {
                        this.path.changeDistance(var9, var9.totalPathDistance + var9.distanceToNext);
                    } else {
                        var9.distanceToTarget = var9.totalPathDistance + var9.distanceToNext;
                        this.path.addPoint(var9);
                    }
                }
            }
        }

        return var5 == par1 ? null : this.createEntityPath(par1, var5);
    }

    private PathEntity createEntityPath(PathPoint par0, PathPoint par1) {
        int var3 = 1;

        for (PathPoint var4 = par1; var4.previous != null; var4 = var4.previous) {
            var3++;
        }

        PathPoint[] var7 = new PathPoint[var3];
        PathPoint var5 = par1;

        for (var7[--var3] = par1; var5.previous != null; var7[--var3] = var5) {
            var5 = var5.previous;
        }

        return new PathEntity(var7);
    }
}
