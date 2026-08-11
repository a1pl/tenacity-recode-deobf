package net.optifine.shaders;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.minecraft.util.BlockPos;
import net.optifine.BlockPosM;

public class IteratorAxis implements Iterator<BlockPos> {
    private double yDelta;
    private double zDelta;
    private int xStart;
    private int xEnd;
    private double yStart;
    private double yEnd;
    private double zStart;
    private double zEnd;
    private int xNext;
    private double yNext;
    private double zNext;
    private BlockPosM pos = new BlockPosM(0, 0, 0);
    private boolean hasNext = false;

    public IteratorAxis(BlockPos par0, BlockPos par1, double par2, double par3) {
        this.yDelta = par2;
        this.zDelta = par3;
        this.xStart = par0.getX();
        this.xEnd = par1.getX();
        this.yStart = par0.getY();
        this.yEnd = par1.getY() - 0.5;
        this.zStart = par0.getZ();
        this.zEnd = par1.getZ() - 0.5;
        this.xNext = this.xStart;
        this.yNext = this.yStart;
        this.zNext = this.zStart;
        this.hasNext = this.xNext < this.xEnd && this.yNext < this.yEnd && this.zNext < this.zEnd;
    }

    @Override
    public boolean hasNext() {
        return this.hasNext;
    }

    public BlockPos next() {
        if (!this.hasNext) {
            throw new NoSuchElementException();
        }

        this.pos.setXyz(this.xNext, this.yNext, this.zNext);
        this.nextPos();
        this.hasNext = this.xNext < this.xEnd && this.yNext < this.yEnd && this.zNext < this.zEnd;
        return this.pos;
    }

    private void nextPos() {
        this.zNext++;
        if (this.zNext >= this.zEnd) {
            this.zNext = this.zStart;
            this.yNext++;
            if (this.yNext >= this.yEnd) {
                this.yNext = this.yStart;
                this.yStart = this.yStart + this.yDelta;
                this.yEnd = this.yEnd + this.yDelta;
                this.yNext = this.yStart;
                this.zStart = this.zStart + this.zDelta;
                this.zEnd = this.zEnd + this.zDelta;
                this.zNext = this.zStart;
                this.xNext++;
                if (this.xNext >= this.xEnd) {
                }
            }
        }
    }

    @Override
    public void remove() {
        throw new RuntimeException("Not implemented");
    }

    public static void main(String[] par0) throws Exception {
        BlockPos var1 = new BlockPos(-2, 10, 20);
        BlockPos var2 = new BlockPos(2, 12, 22);
        double var3 = -0.5;
        double var5 = 0.5;
        IteratorAxis var7 = new IteratorAxis(var1, var2, var3, var5);
        System.out.println("Start: " + var1 + ", end: " + var2 + ", yDelta: " + var3 + ", zDelta: " + var5);

        while (var7.hasNext()) {
            BlockPos var8 = var7.next();
            System.out.println("" + var8);
        }
    }
}
