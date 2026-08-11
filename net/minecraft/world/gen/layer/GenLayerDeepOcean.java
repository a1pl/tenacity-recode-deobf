package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerDeepOcean extends GenLayer {
    public GenLayerDeepOcean(long par0, GenLayer par1) {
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
                int var13 = var9[var12 + 1 + (var11 + 1 - 1) * (par2 + 2)];
                int var14 = var9[var12 + 1 + 1 + (var11 + 1) * (par2 + 2)];
                int var15 = var9[var12 + 1 - 1 + (var11 + 1) * (par2 + 2)];
                int var16 = var9[var12 + 1 + (var11 + 1 + 1) * (par2 + 2)];
                int var17 = var9[var12 + 1 + (var11 + 1) * var7];
                int var18 = 0;
                if (var13 == 0) {
                    var18++;
                }

                if (var14 == 0) {
                    var18++;
                }

                if (var15 == 0) {
                    var18++;
                }

                if (var16 == 0) {
                    var18++;
                }

                if (var17 == 0 && var18 > 3) {
                    var10[var12 + var11 * par2] = BiomeGenBase.deepOcean.biomeID;
                } else {
                    var10[var12 + var11 * par2] = var17;
                }
            }
        }

        return var10;
    }
}
