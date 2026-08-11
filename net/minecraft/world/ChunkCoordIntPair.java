package net.minecraft.world;

import net.minecraft.util.BlockPos;

public class ChunkCoordIntPair {
    public final int chunkXPos;
    public final int chunkZPos;
    private int cachedHashCode = 0;

    public ChunkCoordIntPair(int par0, int par1) {
        this.chunkXPos = par0;
        this.chunkZPos = par1;
    }

    public static long chunkXZ2Int(int par0, int par1) {
        return par0 & 4294967295L | (par1 & 4294967295L) << 32;
    }

    @Override
    public int hashCode() {
        if (this.cachedHashCode == 0) {
            int var1 = 1664525 * this.chunkXPos + 1013904223;
            int var2 = 1664525 * (this.chunkZPos ^ -559038737) + 1013904223;
            this.cachedHashCode = var1 ^ var2;
        }

        return this.cachedHashCode;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ChunkCoordIntPair)) {
            return false;
        }

        ChunkCoordIntPair var2 = (ChunkCoordIntPair)par0;
        return this.chunkXPos == var2.chunkXPos && this.chunkZPos == var2.chunkZPos;
    }

    public int getCenterXPos() {
        return (this.chunkXPos << 4) + 8;
    }

    public int getCenterZPosition() {
        return (this.chunkZPos << 4) + 8;
    }

    public int getXStart() {
        return this.chunkXPos << 4;
    }

    public int getZStart() {
        return this.chunkZPos << 4;
    }

    public int getXEnd() {
        return (this.chunkXPos << 4) + 15;
    }

    public int getZEnd() {
        return (this.chunkZPos << 4) + 15;
    }

    public BlockPos getBlock(int par0, int par1, int par2) {
        return new BlockPos((this.chunkXPos << 4) + par0, par1, (this.chunkZPos << 4) + par2);
    }

    public BlockPos getCenterBlock(int par0) {
        return new BlockPos(this.getCenterXPos(), par0, this.getCenterZPosition());
    }

    @Override
    public String toString() {
        return "[" + this.chunkXPos + ", " + this.chunkZPos + "]";
    }
}
