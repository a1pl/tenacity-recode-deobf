package net.minecraft.world.gen.layer;

public class GenLayerRiverInit extends GenLayer {
    public GenLayerRiverInit(long par0, GenLayer par1) {
        super(par0);
        this.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int[] var5 = this.parent.getInts(par0, par1, par2, par3);
        int[] var6 = IntCache.getIntCache(par2 * par3);

        for (int var7 = 0; var7 < par3; var7++) {
            for (int var8 = 0; var8 < par2; var8++) {
                this.initChunkSeed(var8 + par0, var7 + par1);
                var6[var8 + var7 * par2] = var5[var8 + var7 * par2] > 0 ? this.nextInt(299999) + 2 : 0;
            }
        }

        return var6;
    }
}
