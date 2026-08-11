package net.minecraft.world.pathfinder;

import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;

public abstract class NodeProcessor {
    protected IBlockAccess blockaccess;
    protected IntHashMap<PathPoint> pointMap = new IntHashMap<>();
    protected int entitySizeX;
    protected int entitySizeY;
    protected int entitySizeZ;

    public void initProcessor(IBlockAccess par0, Entity par1) {
        this.blockaccess = par0;
        this.pointMap.clearMap();
        this.entitySizeX = MathHelper.floor_float(par1.width + 1.0F);
        this.entitySizeY = MathHelper.floor_float(par1.height + 1.0F);
        this.entitySizeZ = MathHelper.floor_float(par1.width + 1.0F);
    }

    public void postProcess() {
        this.blockaccess = null;
        this.pointMap.clearMap();
    }

    protected PathPoint openPoint(int par0, int par1, int par2) {
        int var4 = PathPoint.makeHash(par0, par1, par2);
        PathPoint var5 = this.pointMap.lookup(var4);
        if (var5 == null) {
            var5 = new PathPoint(par0, par1, par2);
            this.pointMap.addKey(var4, var5);
        }

        return var5;
    }

    public abstract PathPoint getPathPointTo(Entity par0);

    public abstract PathPoint getPathPointToCoords(Entity par0, double par1, double par2, double par3);

    public abstract int findPathOptions(PathPoint[] par0, Entity par1, PathPoint par2, PathPoint par3, float par4);
}
