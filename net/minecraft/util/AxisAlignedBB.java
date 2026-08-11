package net.minecraft.util;

public class AxisAlignedBB {
    public final double minX;
    public final double minY;
    public final double minZ;
    public final double maxX;
    public final double maxY;
    public final double maxZ;

    public AxisAlignedBB(double par0, double par1, double par2, double par3, double par4, double par5) {
        this.minX = Math.min(par0, par3);
        this.minY = Math.min(par2, par4);
        this.minZ = Math.min(par4, par5);
        this.maxX = Math.max(par0, par3);
        this.maxY = Math.max(par2, par4);
        this.maxZ = Math.max(par4, par5);
    }

    public AxisAlignedBB(BlockPos par0, BlockPos par1) {
        this.minX = par0.getX();
        this.minY = par0.getY();
        this.minZ = par0.getZ();
        this.maxX = par1.getX();
        this.maxY = par1.getY();
        this.maxZ = par1.getZ();
    }

    public AxisAlignedBB addCoord(double par0, double par1, double par2) {
        double var7 = this.minX;
        double var9 = this.minY;
        double var11 = this.minZ;
        double var13 = this.maxX;
        double var15 = this.maxY;
        double var17 = this.maxZ;
        if (par0 < 0.0) {
            var7 += par0;
        } else if (par0 > 0.0) {
            var13 += par0;
        }

        if (par2 < 0.0) {
            var9 += par2;
        } else if (par2 > 0.0) {
            var15 += par2;
        }

        if (par2 < 0.0) {
            var11 += par2;
        } else if (par2 > 0.0) {
            var17 += par2;
        }

        return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
    }

    public AxisAlignedBB expand(double par0, double par1, double par2) {
        double var7 = this.minX - par0;
        double var9 = this.minY - par2;
        double var11 = this.minZ - par2;
        double var13 = this.maxX + par0;
        double var15 = this.maxY + par2;
        double var17 = this.maxZ + par2;
        return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
    }

    public AxisAlignedBB union(AxisAlignedBB par0) {
        double var2 = Math.min(this.minX, par0.minX);
        double var4 = Math.min(this.minY, par0.minY);
        double var6 = Math.min(this.minZ, par0.minZ);
        double var8 = Math.max(this.maxX, par0.maxX);
        double var10 = Math.max(this.maxY, par0.maxY);
        double var12 = Math.max(this.maxZ, par0.maxZ);
        return new AxisAlignedBB(var2, var4, var6, var8, var10, var12);
    }

    public static AxisAlignedBB fromBounds(double par0, double par1, double par2, double par3, double par4, double par5) {
        double var12 = Math.min(par0, par3);
        double var14 = Math.min(par2, par4);
        double var16 = Math.min(par4, par5);
        double var18 = Math.max(par0, par3);
        double var20 = Math.max(par2, par4);
        double var22 = Math.max(par4, par5);
        return new AxisAlignedBB(var12, var14, var16, var18, var20, var22);
    }

    public AxisAlignedBB offset(double par0, double par1, double par2) {
        return new AxisAlignedBB(
            this.minX + par0,
            this.minY + par2,
            this.minZ + par2,
            this.maxX + par0,
            this.maxY + par2,
            this.maxZ + par2
        );
    }

    public double calculateXOffset(AxisAlignedBB par0, double par1) {
        if (par0.maxY > this.minY && par0.minY < this.maxY && par0.maxZ > this.minZ && par0.minZ < this.maxZ) {
            if (par1 > 0.0 && par0.maxX <= this.minX) {
                double var6 = this.minX - par0.maxX;
                if (var6 < par1) {
                    par1 = var6;
                }
            } else if (par1 < 0.0 && par0.minX >= this.maxX) {
                double var4 = this.maxX - par0.minX;
                if (var4 > par1) {
                    par1 = var4;
                }
            }

            return par1;
        } else {
            return par1;
        }
    }

    public double calculateYOffset(AxisAlignedBB par0, double par1) {
        if (par0.maxX > this.minX && par0.minX < this.maxX && par0.maxZ > this.minZ && par0.minZ < this.maxZ) {
            if (par1 > 0.0 && par0.maxY <= this.minY) {
                double var6 = this.minY - par0.maxY;
                if (var6 < par1) {
                    par1 = var6;
                }
            } else if (par1 < 0.0 && par0.minY >= this.maxY) {
                double var4 = this.maxY - par0.minY;
                if (var4 > par1) {
                    par1 = var4;
                }
            }

            return par1;
        } else {
            return par1;
        }
    }

    public double calculateZOffset(AxisAlignedBB par0, double par1) {
        if (par0.maxX > this.minX && par0.minX < this.maxX && par0.maxY > this.minY && par0.minY < this.maxY) {
            if (par1 > 0.0 && par0.maxZ <= this.minZ) {
                double var6 = this.minZ - par0.maxZ;
                if (var6 < par1) {
                    par1 = var6;
                }
            } else if (par1 < 0.0 && par0.minZ >= this.maxZ) {
                double var4 = this.maxZ - par0.minZ;
                if (var4 > par1) {
                    par1 = var4;
                }
            }

            return par1;
        } else {
            return par1;
        }
    }

    public boolean intersectsWith(AxisAlignedBB par0) {
        return !(par0.maxX > this.minX) || !(par0.minX < this.maxX)
            ? false
            : (par0.maxY > this.minY && par0.minY < this.maxY ? par0.maxZ > this.minZ && par0.minZ < this.maxZ : false);
    }

    public boolean isVecInside(Vec3 par0) {
        return !(par0.xCoord > this.minX) || !(par0.xCoord < this.maxX)
            ? false
            : (
                par0.yCoord > this.minY && par0.yCoord < this.maxY
                    ? par0.zCoord > this.minZ && par0.zCoord < this.maxZ
                    : false
            );
    }

    public double getAverageEdgeLength() {
        double var1 = this.maxX - this.minX;
        double var3 = this.maxY - this.minY;
        double var5 = this.maxZ - this.minZ;
        return (var1 + var3 + var5) / 3.0;
    }

    public AxisAlignedBB contract(double par0, double par1, double par2) {
        double var7 = this.minX + par0;
        double var9 = this.minY + par2;
        double var11 = this.minZ + par2;
        double var13 = this.maxX - par0;
        double var15 = this.maxY - par2;
        double var17 = this.maxZ - par2;
        return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
    }

    public MovingObjectPosition calculateIntercept(Vec3 par0, Vec3 par1) {
        Vec3 var3 = par0.getIntermediateWithXValue(par1, this.minX);
        Vec3 var4 = par0.getIntermediateWithXValue(par1, this.maxX);
        Vec3 var5 = par0.getIntermediateWithYValue(par1, this.minY);
        Vec3 var6 = par0.getIntermediateWithYValue(par1, this.maxY);
        Vec3 var7 = par0.getIntermediateWithZValue(par1, this.minZ);
        Vec3 var8 = par0.getIntermediateWithZValue(par1, this.maxZ);
        if (!this.isVecInYZ(var3)) {
            var3 = null;
        }

        if (!this.isVecInYZ(var4)) {
            var4 = null;
        }

        if (!this.isVecInXZ(var5)) {
            var5 = null;
        }

        if (!this.isVecInXZ(var6)) {
            var6 = null;
        }

        if (!this.isVecInXY(var7)) {
            var7 = null;
        }

        if (!this.isVecInXY(var8)) {
            var8 = null;
        }

        Vec3 var9 = null;
        if (var3 != null) {
            var9 = var3;
        }

        if (var4 != null && (var9 == null || par0.squareDistanceTo(var4) < par0.squareDistanceTo(var9))) {
            var9 = var4;
        }

        if (var5 != null && (var9 == null || par0.squareDistanceTo(var5) < par0.squareDistanceTo(var9))) {
            var9 = var5;
        }

        if (var6 != null && (var9 == null || par0.squareDistanceTo(var6) < par0.squareDistanceTo(var9))) {
            var9 = var6;
        }

        if (var7 != null && (var9 == null || par0.squareDistanceTo(var7) < par0.squareDistanceTo(var9))) {
            var9 = var7;
        }

        if (var8 != null && (var9 == null || par0.squareDistanceTo(var8) < par0.squareDistanceTo(var9))) {
            var9 = var8;
        }

        if (var9 == null) {
            return null;
        }

        EnumFacing var10 = null;
        if (var9 == var3) {
            var10 = EnumFacing.WEST;
        } else if (var9 == var4) {
            var10 = EnumFacing.EAST;
        } else if (var9 == var5) {
            var10 = EnumFacing.DOWN;
        } else if (var9 == var6) {
            var10 = EnumFacing.UP;
        } else if (var9 == var7) {
            var10 = EnumFacing.NORTH;
        } else {
            var10 = EnumFacing.SOUTH;
        }

        return new MovingObjectPosition(var9, var10);
    }

    private boolean isVecInYZ(Vec3 par0) {
        return par0 == null
            ? false
            : par0.yCoord >= this.minY
                && par0.yCoord <= this.maxY
                && par0.zCoord >= this.minZ
                && par0.zCoord <= this.maxZ;
    }

    private boolean isVecInXZ(Vec3 par0) {
        return par0 == null
            ? false
            : par0.xCoord >= this.minX
                && par0.xCoord <= this.maxX
                && par0.zCoord >= this.minZ
                && par0.zCoord <= this.maxZ;
    }

    private boolean isVecInXY(Vec3 par0) {
        return par0 == null
            ? false
            : par0.xCoord >= this.minX
                && par0.xCoord <= this.maxX
                && par0.yCoord >= this.minY
                && par0.yCoord <= this.maxY;
    }

    @Override
    public String toString() {
        return "box["
            + this.minX
            + ", "
            + this.minY
            + ", "
            + this.minZ
            + " -> "
            + this.maxX
            + ", "
            + this.maxY
            + ", "
            + this.maxZ
            + "]";
    }

    public boolean hasNaN() {
        return Double.isNaN(this.minX)
            || Double.isNaN(this.minY)
            || Double.isNaN(this.minZ)
            || Double.isNaN(this.maxX)
            || Double.isNaN(this.maxY)
            || Double.isNaN(this.maxZ);
    }
}
