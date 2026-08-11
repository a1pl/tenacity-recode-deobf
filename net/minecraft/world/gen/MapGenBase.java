package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;

public class MapGenBase {
    protected int range = 8;
    protected Random rand = new Random();
    protected World worldObj;

    public void generate(IChunkProvider par0, World par1, int par2, int par3, ChunkPrimer par4) {
        int var6 = this.range;
        this.worldObj = par1;
        this.rand.setSeed(par1.getSeed());
        long var7 = this.rand.nextLong();
        long var9 = this.rand.nextLong();

        for (int var11 = par2 - var6; var11 <= par2 + var6; var11++) {
            for (int var12 = par3 - var6; var12 <= par3 + var6; var12++) {
                long var13 = var11 * var7;
                long var15 = var12 * var9;
                this.rand.setSeed(var13 ^ var15 ^ par1.getSeed());
                this.recursiveGenerate(par1, var11, var12, par2, par3, par4);
            }
        }
    }

    protected void recursiveGenerate(World par0, int par1, int par2, int par3, int par4, ChunkPrimer par5) {
    }
}
