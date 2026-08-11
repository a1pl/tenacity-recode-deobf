package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenJungle;
import net.minecraft.world.biome.BiomeGenMesa;

public class GenLayerShore extends GenLayer {
    public GenLayerShore(long par0, GenLayer par1) {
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
                BiomeGenBase var10 = BiomeGenBase.getBiome(var9);
                if (var9 == BiomeGenBase.mushroomIsland.biomeID) {
                    int var11 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                    int var12 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                    int var13 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                    int var14 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                    if (var11 != BiomeGenBase.ocean.biomeID
                        && var12 != BiomeGenBase.ocean.biomeID
                        && var13 != BiomeGenBase.ocean.biomeID
                        && var14 != BiomeGenBase.ocean.biomeID) {
                        var6[var8 + var7 * par2] = var9;
                    } else {
                        var6[var8 + var7 * par2] = BiomeGenBase.mushroomIslandShore.biomeID;
                    }
                } else if (var10 != null && var10.getBiomeClass() == BiomeGenJungle.class) {
                    int var17 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                    int var20 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                    int var23 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                    int var26 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                    if (!this.func_151631_c(var17)
                        || !this.func_151631_c(var20)
                        || !this.func_151631_c(var23)
                        || !this.func_151631_c(var26)) {
                        var6[var8 + var7 * par2] = BiomeGenBase.jungleEdge.biomeID;
                    } else if (!isBiomeOceanic(var17)
                        && !isBiomeOceanic(var20)
                        && !isBiomeOceanic(var23)
                        && !isBiomeOceanic(var26)) {
                        var6[var8 + var7 * par2] = var9;
                    } else {
                        var6[var8 + var7 * par2] = BiomeGenBase.beach.biomeID;
                    }
                } else if (var9 == BiomeGenBase.extremeHills.biomeID
                    || var9 == BiomeGenBase.extremeHillsPlus.biomeID
                    || var9 == BiomeGenBase.extremeHillsEdge.biomeID) {
                    this.func_151632_a(var5, var6, var8, var7, par2, var9, BiomeGenBase.stoneBeach.biomeID);
                } else if (var10 != null && var10.isSnowyBiome()) {
                    this.func_151632_a(var5, var6, var8, var7, par2, var9, BiomeGenBase.coldBeach.biomeID);
                } else if (var9 == BiomeGenBase.mesa.biomeID || var9 == BiomeGenBase.mesaPlateau_F.biomeID) {
                    int var16 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                    int var19 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                    int var22 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                    int var25 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                    if (isBiomeOceanic(var16)
                        || isBiomeOceanic(var19)
                        || isBiomeOceanic(var22)
                        || isBiomeOceanic(var25)) {
                        var6[var8 + var7 * par2] = var9;
                    } else if (this.func_151633_d(var16)
                        && this.func_151633_d(var19)
                        && this.func_151633_d(var22)
                        && this.func_151633_d(var25)) {
                        var6[var8 + var7 * par2] = var9;
                    } else {
                        var6[var8 + var7 * par2] = BiomeGenBase.desert.biomeID;
                    }
                } else if (var9 != BiomeGenBase.ocean.biomeID
                    && var9 != BiomeGenBase.deepOcean.biomeID
                    && var9 != BiomeGenBase.river.biomeID
                    && var9 != BiomeGenBase.swampland.biomeID) {
                    int var15 = var5[var8 + 1 + (var7 + 1 - 1) * (par2 + 2)];
                    int var18 = var5[var8 + 1 + 1 + (var7 + 1) * (par2 + 2)];
                    int var21 = var5[var8 + 1 - 1 + (var7 + 1) * (par2 + 2)];
                    int var24 = var5[var8 + 1 + (var7 + 1 + 1) * (par2 + 2)];
                    if (!isBiomeOceanic(var15)
                        && !isBiomeOceanic(var18)
                        && !isBiomeOceanic(var21)
                        && !isBiomeOceanic(var24)) {
                        var6[var8 + var7 * par2] = var9;
                    } else {
                        var6[var8 + var7 * par2] = BiomeGenBase.beach.biomeID;
                    }
                } else {
                    var6[var8 + var7 * par2] = var9;
                }
            }
        }

        return var6;
    }

    private void func_151632_a(int[] par0, int[] par1, int par2, int par3, int par4, int par5, int par6) {
        if (isBiomeOceanic(par5)) {
            par1[par2 + par3 * par4] = par5;
        } else {
            int var8 = par0[par2 + 1 + (par3 + 1 - 1) * (par4 + 2)];
            int var9 = par0[par2 + 1 + 1 + (par3 + 1) * (par4 + 2)];
            int var10 = par0[par2 + 1 - 1 + (par3 + 1) * (par4 + 2)];
            int var11 = par0[par2 + 1 + (par3 + 1 + 1) * (par4 + 2)];
            if (!isBiomeOceanic(var8) && !isBiomeOceanic(var9) && !isBiomeOceanic(var10) && !isBiomeOceanic(var11)) {
                par1[par2 + par3 * par4] = par5;
            } else {
                par1[par2 + par3 * par4] = par6;
            }
        }
    }

    private boolean func_151631_c(int par0) {
        return BiomeGenBase.getBiome(par0) != null
                && BiomeGenBase.getBiome(par0).getBiomeClass() == BiomeGenJungle.class
            ? true
            : par0 == BiomeGenBase.jungleEdge.biomeID
                || par0 == BiomeGenBase.jungle.biomeID
                || par0 == BiomeGenBase.jungleHills.biomeID
                || par0 == BiomeGenBase.forest.biomeID
                || par0 == BiomeGenBase.taiga.biomeID
                || isBiomeOceanic(par0);
    }

    private boolean func_151633_d(int par0) {
        return BiomeGenBase.getBiome(par0) instanceof BiomeGenMesa;
    }
}
