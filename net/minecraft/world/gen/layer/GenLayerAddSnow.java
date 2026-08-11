package net.minecraft.world.gen.layer;

public class GenLayerAddSnow extends GenLayer {
    public GenLayerAddSnow(long par0, GenLayer par1) {
        super(par0);
        this.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int var5 = par0 - 1;
        int var6 = par1 - 1;
        int var7 = par2 + 2;
        int var8 = par3 + 2;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int[] var10 = IntCache.getIntCache(par2 * par3);

        for (int var11 = 0; var11 < par3; var11++) {
            for (int var12 = 0; var12 < par2; var12++) {
                int var13 = var9[var12 + 1 + (var11 + 1) * var7];
                this.initChunkSeed(var12 + par0, var11 + par1);
                if (var13 == 0) {
                    var10[var12 + var11 * par2] = 0;
                } else {
                    int var14 = this.nextInt(6);
                    byte var15;
                    if (var14 == 0) {
                        var15 = 4;
                    } else if (var14 <= 1) {
                        var15 = 3;
                    } else {
                        var15 = 1;
                    }

                    var10[var12 + var11 * par2] = var15;
                }
            }
        }

        return var10;
    }
}
