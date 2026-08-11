package net.optifine;

import java.util.Comparator;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;

public class ChunkPosComparator implements Comparator<ChunkCoordIntPair> {
    private int chunkPosX;
    private int chunkPosZ;
    private double yawRad;
    private double pitchNorm;

    public ChunkPosComparator(int par0, int par1, double par2, double par3) {
        this.chunkPosX = par0;
        this.chunkPosZ = par1;
        this.yawRad = par2;
        this.pitchNorm = 1.0 - MathHelper.clamp_double(Math.abs(par3) / (Math.PI / 2), 0.0, 1.0);
    }

    public int compare(ChunkCoordIntPair par0, ChunkCoordIntPair par1) {
        int var3 = this.getDistSq(par0);
        int var4 = this.getDistSq(par1);
        return var3 - var4;
    }

    private int getDistSq(ChunkCoordIntPair par0) {
        int var2 = par0.chunkXPos - this.chunkPosX;
        int var3 = par0.chunkZPos - this.chunkPosZ;
        int var4 = var2 * var2 + var3 * var3;
        double var5 = MathHelper.atan2(var3, var2);
        double var7 = Math.abs(var5 - this.yawRad);
        if (var7 > Math.PI) {
            var7 = (Math.PI * 2) - var7;
        }

        return (int)(var4 * 1000.0 * this.pitchNorm * var7 * var7);
    }
}
