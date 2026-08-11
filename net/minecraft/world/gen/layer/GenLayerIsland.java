package net.minecraft.world.gen.layer;

public class GenLayerIsland extends GenLayer {
    public GenLayerIsland(long par0) {
        super(par0);
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int[] var5 = IntCache.getIntCache(par2 * par3);

        for (int var6 = 0; var6 < par3; var6++) {
            for (int var7 = 0; var7 < par2; var7++) {
                this.initChunkSeed(par0 + var7, par1 + var6);
                var5[var7 + var6 * par2] = this.nextInt(10) == 0 ? 1 : 0;
            }
        }

        if (par0 > -par2 && par0 <= 0 && par1 > -par3 && par1 <= 0) {
            var5[-par0 + -par1 * par2] = 1;
        }

        return var5;
    }
}
