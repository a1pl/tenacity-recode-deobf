package net.optifine.shaders;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.optifine.BlockPosM;

public class Iterator3d implements Iterator<BlockPos> {
    private IteratorAxis iteratorAxis;
    private BlockPosM blockPos = new BlockPosM(0, 0, 0);
    private int axis = 0;
    private int kX;
    private int kY;
    private int kZ;
    private static final int AXIS_X = 0;
    private static final int AXIS_Y = 1;
    private static final int AXIS_Z = 2;

    public Iterator3d(BlockPos par0, BlockPos par1, int par2, int par3) {
        boolean var5 = par0.getX() > par1.getX();
        boolean var6 = par0.getY() > par1.getY();
        boolean var7 = par0.getZ() > par1.getZ();
        par0 = this.reverseCoord(par0, var5, var6, var7);
        par1 = this.reverseCoord(par1, var5, var6, var7);
        this.kX = var5 ? -1 : 1;
        this.kY = var6 ? -1 : 1;
        this.kZ = var7 ? -1 : 1;
        Vec3 var8 = new Vec3(par1.getX() - par0.getX(), par1.getY() - par0.getY(), par1.getZ() - par0.getZ());
        Vec3 var9 = var8.normalize();
        Vec3 var10 = new Vec3(1.0, 0.0, 0.0);
        double var11 = var9.dotProduct(var10);
        double var13 = Math.abs(var11);
        Vec3 var15 = new Vec3(0.0, 1.0, 0.0);
        double var16 = var9.dotProduct(var15);
        double var18 = Math.abs(var16);
        Vec3 var20 = new Vec3(0.0, 0.0, 1.0);
        double var21 = var9.dotProduct(var20);
        double var23 = Math.abs(var21);
        if (var23 >= var18 && var23 >= var13) {
            this.axis = 2;
            BlockPos var35 = new BlockPos(par0.getZ(), par0.getY() - par2, par0.getX() - par3);
            BlockPos var37 = new BlockPos(par1.getZ(), par0.getY() + par2 + 1, par0.getX() + par3 + 1);
            int var39 = par1.getZ() - par0.getZ();
            double var41 = (par1.getY() - par0.getY()) / (1.0 * var39);
            double var43 = (par1.getX() - par0.getX()) / (1.0 * var39);
            this.iteratorAxis = new IteratorAxis(var35, var37, var41, var43);
        } else if (var18 >= var13 && var18 >= var23) {
            this.axis = 1;
            BlockPos var34 = new BlockPos(par0.getY(), par0.getX() - par2, par0.getZ() - par3);
            BlockPos var36 = new BlockPos(par1.getY(), par0.getX() + par2 + 1, par0.getZ() + par3 + 1);
            int var38 = par1.getY() - par0.getY();
            double var40 = (par1.getX() - par0.getX()) / (1.0 * var38);
            double var42 = (par1.getZ() - par0.getZ()) / (1.0 * var38);
            this.iteratorAxis = new IteratorAxis(var34, var36, var40, var42);
        } else {
            this.axis = 0;
            BlockPos var25 = new BlockPos(par0.getX(), par0.getY() - par2, par0.getZ() - par3);
            BlockPos var26 = new BlockPos(par1.getX(), par0.getY() + par2 + 1, par0.getZ() + par3 + 1);
            int var27 = par1.getX() - par0.getX();
            double var28 = (par1.getY() - par0.getY()) / (1.0 * var27);
            double var30 = (par1.getZ() - par0.getZ()) / (1.0 * var27);
            this.iteratorAxis = new IteratorAxis(var25, var26, var28, var30);
        }
    }

    private BlockPos reverseCoord(BlockPos par0, boolean par1, boolean par2, boolean par3) {
        if (par1) {
            par0 = new BlockPos(-par0.getX(), par0.getY(), par0.getZ());
        }

        if (par2) {
            par0 = new BlockPos(par0.getX(), -par0.getY(), par0.getZ());
        }

        if (par3) {
            par0 = new BlockPos(par0.getX(), par0.getY(), -par0.getZ());
        }

        return par0;
    }

    @Override
    public boolean hasNext() {
        return this.iteratorAxis.hasNext();
    }

    public BlockPos next() {
        BlockPos var1 = this.iteratorAxis.next();
        switch (this.axis) {
            case 0:
                this.blockPos.setXyz(var1.getX() * this.kX, var1.getY() * this.kY, var1.getZ() * this.kZ);
                return this.blockPos;
            case 1:
                this.blockPos.setXyz(var1.getY() * this.kX, var1.getX() * this.kY, var1.getZ() * this.kZ);
                return this.blockPos;
            case 2:
                this.blockPos.setXyz(var1.getZ() * this.kX, var1.getY() * this.kY, var1.getX() * this.kZ);
                return this.blockPos;
            default:
                this.blockPos.setXyz(var1.getX() * this.kX, var1.getY() * this.kY, var1.getZ() * this.kZ);
                return this.blockPos;
        }
    }

    @Override
    public void remove() {
        throw new RuntimeException("Not supported");
    }

    public static void main(String[] par0) {
        BlockPos var1 = new BlockPos(10, 20, 30);
        BlockPos var2 = new BlockPos(30, 40, 20);
        Iterator3d var3 = new Iterator3d(var1, var2, 1, 1);

        while (var3.hasNext()) {
            BlockPos var4 = var3.next();
            System.out.println("" + var4);
        }
    }
}
