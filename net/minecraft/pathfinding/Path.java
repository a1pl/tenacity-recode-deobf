package net.minecraft.pathfinding;

public class Path {
    private PathPoint[] pathPoints = new PathPoint[1024];
    private int count;

    public PathPoint addPoint(PathPoint par0) {
        if (par0.index >= 0) {
            throw new IllegalStateException("OW KNOWS!");
        }

        if (this.count == this.pathPoints.length) {
            PathPoint[] var2 = new PathPoint[this.count << 1];
            System.arraycopy(this.pathPoints, 0, var2, 0, this.count);
            this.pathPoints = var2;
        }

        this.pathPoints[this.count] = par0;
        par0.index = this.count;
        this.sortBack(this.count++);
        return par0;
    }

    public void clearPath() {
        this.count = 0;
    }

    public PathPoint dequeue() {
        PathPoint var1 = this.pathPoints[0];
        this.pathPoints[0] = this.pathPoints[--this.count];
        this.pathPoints[this.count] = null;
        if (this.count > 0) {
            this.sortForward(0);
        }

        var1.index = -1;
        return var1;
    }

    public void changeDistance(PathPoint par0, float par1) {
        float var3 = par0.distanceToTarget;
        par0.distanceToTarget = par1;
        if (par1 < var3) {
            this.sortBack(par0.index);
        } else {
            this.sortForward(par0.index);
        }
    }

    private void sortBack(int par0) {
        PathPoint var2 = this.pathPoints[par0];
        float var4 = var2.distanceToTarget;

        while (par0 > 0) {
            int var3 = par0 - 1 >> 1;
            PathPoint var5 = this.pathPoints[var3];
            if (var4 >= var5.distanceToTarget) {
                break;
            }

            this.pathPoints[par0] = var5;
            var5.index = par0;
            par0 = var3;
        }

        this.pathPoints[par0] = var2;
        var2.index = par0;
    }

    private void sortForward(int par0) {
        PathPoint var2 = this.pathPoints[par0];
        float var3 = var2.distanceToTarget;

        while (true) {
            int var4 = 1 + (par0 << 1);
            int var5 = var4 + 1;
            if (var4 >= this.count) {
                break;
            }

            PathPoint var6 = this.pathPoints[var4];
            float var7 = var6.distanceToTarget;
            PathPoint var8;
            float var9;
            if (var5 >= this.count) {
                var8 = null;
                var9 = Float.POSITIVE_INFINITY;
            } else {
                var8 = this.pathPoints[var5];
                var9 = var8.distanceToTarget;
            }

            if (var7 < var9) {
                if (var7 >= var3) {
                    break;
                }

                this.pathPoints[par0] = var6;
                var6.index = par0;
                par0 = var4;
            } else {
                if (var9 >= var3) {
                    break;
                }

                this.pathPoints[par0] = var8;
                var8.index = par0;
                par0 = var5;
            }
        }

        this.pathPoints[par0] = var2;
        var2.index = par0;
    }

    public boolean isPathEmpty() {
        return this.count == 0;
    }
}
