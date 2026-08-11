package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerBiomeEdge extends GenLayer {
    public GenLayerBiomeEdge(long par0, GenLayer par1) {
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
                if (!this.replaceBiomeEdgeIfNecessary(
                        var5,
                        var6,
                        var8,
                        var7,
                        par2,
                        var9,
                        BiomeGenBase.extremeHills.biomeID,
                        BiomeGenBase.extremeHillsEdge.biomeID
                    )
                    && !this.replaceBiomeEdge(
                        var5,
                        var6,
                        var8,
                        var7,
                        par2,
                        var9,
                        BiomeGenBase.mesaPlateau_F.biomeID,
                        BiomeGenBase.mesa.biomeID
                    )
                    && !this.replaceBiomeEdge(
                        var5, var6, var8, var7, par2, var9, BiomeGenBase.mesaPlateau.biomeID, BiomeGenBase.mesa.biomeID
                    )
                    && !this.replaceBiomeEdge(
                        var5, var6, var8, var7, par2, var9, BiomeGenBase.megaTaiga.biomeID, BiomeGenBase.taiga.biomeID
                    )) {
                    if (var9 == BiomeGenBase.desert.biomeID) {
                        int var10 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                        int var11 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                        int var12 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                        int var13 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                        if (var10 != BiomeGenBase.icePlains.biomeID
                            && var11 != BiomeGenBase.icePlains.biomeID
                            && var12 != BiomeGenBase.icePlains.biomeID
                            && var13 != BiomeGenBase.icePlains.biomeID) {
                            var6[var8 + var7 * par2] = var9;
                        } else {
                            var6[var8 + var7 * par2] = BiomeGenBase.extremeHillsPlus.biomeID;
                        }
                    } else if (var9 == BiomeGenBase.swampland.biomeID) {
                        int var14 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                        int var15 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                        int var16 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                        int var17 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                        if (var14 == BiomeGenBase.desert.biomeID
                            || var15 == BiomeGenBase.desert.biomeID
                            || var16 == BiomeGenBase.desert.biomeID
                            || var17 == BiomeGenBase.desert.biomeID
                            || var14 == BiomeGenBase.coldTaiga.biomeID
                            || var15 == BiomeGenBase.coldTaiga.biomeID
                            || var16 == BiomeGenBase.coldTaiga.biomeID
                            || var17 == BiomeGenBase.coldTaiga.biomeID
                            || var14 == BiomeGenBase.icePlains.biomeID
                            || var15 == BiomeGenBase.icePlains.biomeID
                            || var16 == BiomeGenBase.icePlains.biomeID
                            || var17 == BiomeGenBase.icePlains.biomeID) {
                            var6[var8 + var7 * par2] = BiomeGenBase.plains.biomeID;
                        } else if (var14 != BiomeGenBase.jungle.biomeID
                            && var17 != BiomeGenBase.jungle.biomeID
                            && var15 != BiomeGenBase.jungle.biomeID
                            && var16 != BiomeGenBase.jungle.biomeID) {
                            var6[var8 + var7 * par2] = var9;
                        } else {
                            var6[var8 + var7 * par2] = BiomeGenBase.jungleEdge.biomeID;
                        }
                    } else {
                        var6[var8 + var7 * par2] = var9;
                    }
                }
            }
        }

        return var6;
    }

    private boolean replaceBiomeEdgeIfNecessary(
        int[] par0, int[] par1, int par2, int par3, int par4, int par5, int par6, int par7
    ) {
        if (!biomesEqualOrMesaPlateau(par5, par6)) {
            return false;
        }

        int var9 = par0[par2 + 1 + (par3 + 1 - 1) * (par4 + 2)];
        int var10 = par0[par2 + 1 + 1 + (par3 + 1) * (par4 + 2)];
        int var11 = par0[par2 + 1 - 1 + (par3 + 1) * (par4 + 2)];
        int var12 = par0[par2 + 1 + (par3 + 1 + 1) * (par4 + 2)];
        if (this.canBiomesBeNeighbors(var9, par6)
            && this.canBiomesBeNeighbors(var10, par6)
            && this.canBiomesBeNeighbors(var11, par6)
            && this.canBiomesBeNeighbors(var12, par6)) {
            par1[par2 + par3 * par4] = par5;
        } else {
            par1[par2 + par3 * par4] = par7;
        }

        return true;
    }

    private boolean replaceBiomeEdge(int[] par0, int[] par1, int par2, int par3, int par4, int par5, int par6, int par7) {
        if (par5 != par6) {
            return false;
        }

        int var9 = par0[par2 + 1 + (par3 + 1 - 1) * (par4 + 2)];
        int var10 = par0[par2 + 1 + 1 + (par3 + 1) * (par4 + 2)];
        int var11 = par0[par2 + 1 - 1 + (par3 + 1) * (par4 + 2)];
        int var12 = par0[par2 + 1 + (par3 + 1 + 1) * (par4 + 2)];
        if (biomesEqualOrMesaPlateau(var9, par6)
            && biomesEqualOrMesaPlateau(var10, par6)
            && biomesEqualOrMesaPlateau(var11, par6)
            && biomesEqualOrMesaPlateau(var12, par6)) {
            par1[par2 + par3 * par4] = par5;
        } else {
            par1[par2 + par3 * par4] = par7;
        }

        return true;
    }

    private boolean canBiomesBeNeighbors(int par0, int par1) {
        if (biomesEqualOrMesaPlateau(par0, par1)) {
            return true;
        } else {
            BiomeGenBase var3 = BiomeGenBase.getBiome(par0);
            BiomeGenBase var4 = BiomeGenBase.getBiome(par1);
            if (var3 != null && var4 != null) {
                BiomeGenBase.TempCategory var5 = var3.getTempCategory();
                BiomeGenBase.TempCategory var6 = var4.getTempCategory();
                return var5 == var6
                    || var5 == BiomeGenBase.TempCategory.MEDIUM
                    || var6 == BiomeGenBase.TempCategory.MEDIUM;
            } else {
                return false;
            }
        }
    }
}
