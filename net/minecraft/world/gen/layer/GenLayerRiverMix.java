package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerRiverMix extends GenLayer {
    private GenLayer biomePatternGeneratorChain;
    private GenLayer riverPatternGeneratorChain;

    public GenLayerRiverMix(long par0, GenLayer par1, GenLayer par2) {
        super(par0);
        this.biomePatternGeneratorChain = par2;
        this.riverPatternGeneratorChain = par2;
    }

    @Override
    public void initWorldGenSeed(long par0) {
        this.biomePatternGeneratorChain.initWorldGenSeed(par0);
        this.riverPatternGeneratorChain.initWorldGenSeed(par0);
        super.initWorldGenSeed(par0);
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int[] var5 = this.biomePatternGeneratorChain.getInts(par0, par1, par2, par3);
        int[] var6 = this.riverPatternGeneratorChain.getInts(par0, par1, par2, par3);
        int[] var7 = IntCache.getIntCache(par2 * par3);

        for (int var8 = 0; var8 < par2 * par3; var8++) {
            if (var5[var8] == BiomeGenBase.ocean.biomeID || var5[var8] == BiomeGenBase.deepOcean.biomeID) {
                var7[var8] = var5[var8];
            } else if (var6[var8] == BiomeGenBase.river.biomeID) {
                if (var5[var8] == BiomeGenBase.icePlains.biomeID) {
                    var7[var8] = BiomeGenBase.frozenRiver.biomeID;
                } else if (var5[var8] != BiomeGenBase.mushroomIsland.biomeID
                    && var5[var8] != BiomeGenBase.mushroomIslandShore.biomeID) {
                    var7[var8] = var6[var8] & 0xFF;
                } else {
                    var7[var8] = BiomeGenBase.mushroomIslandShore.biomeID;
                }
            } else {
                var7[var8] = var5[var8];
            }
        }

        return var7;
    }
}
