package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerRareBiome extends GenLayer {
    public GenLayerRareBiome(long par0, GenLayer par1) {
        super(par0);
        this.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int[] var5 = this.parent.getInts(par0 - 1, par1 - 1, par2 + 2, par3 + 2);
        int[] var6 = IntCache.getIntCache(par2 * par3);

        for (int var7 = 0; var7 < par3; var7++) {
            for (int var8 = 0; var8 < par2; var8++) {
                this.initChunkSeed(var8 + par0, var7 + par1);
                int var9 = var5[var8 + 1 + (var7 + 1) * (par2 + 2)];
                if (this.nextInt(57) == 0) {
                    if (var9 == BiomeGenBase.plains.biomeID) {
                        var6[var8 + var7 * par2] = BiomeGenBase.plains.biomeID + 128;
                    } else {
                        var6[var8 + var7 * par2] = var9;
                    }
                } else {
                    var6[var8 + var7 * par2] = var9;
                }
            }
        }

        return var6;
    }
}
