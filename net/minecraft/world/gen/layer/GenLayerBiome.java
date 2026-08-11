package net.minecraft.world.gen.layer;

import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;

public class GenLayerBiome extends GenLayer {
    private BiomeGenBase[] field_151623_c = new BiomeGenBase[]{
        BiomeGenBase.desert,
        BiomeGenBase.desert,
        BiomeGenBase.desert,
        BiomeGenBase.savanna,
        BiomeGenBase.savanna,
        BiomeGenBase.plains
    };
    private BiomeGenBase[] field_151621_d = new BiomeGenBase[]{
        BiomeGenBase.forest,
        BiomeGenBase.roofedForest,
        BiomeGenBase.extremeHills,
        BiomeGenBase.plains,
        BiomeGenBase.birchForest,
        BiomeGenBase.swampland
    };
    private BiomeGenBase[] field_151622_e = new BiomeGenBase[]{
        BiomeGenBase.forest, BiomeGenBase.extremeHills, BiomeGenBase.taiga, BiomeGenBase.plains
    };
    private BiomeGenBase[] field_151620_f = new BiomeGenBase[]{
        BiomeGenBase.icePlains, BiomeGenBase.icePlains, BiomeGenBase.icePlains, BiomeGenBase.coldTaiga
    };
    private final ChunkProviderSettings field_175973_g;

    public GenLayerBiome(long par0, GenLayer par1, WorldType par2, String par3) {
        super(par0);
        this.parent = par2;
        if (par3 == WorldType.DEFAULT_1_1) {
            this.field_151623_c = new BiomeGenBase[]{
                BiomeGenBase.desert,
                BiomeGenBase.forest,
                BiomeGenBase.extremeHills,
                BiomeGenBase.swampland,
                BiomeGenBase.plains,
                BiomeGenBase.taiga
            };
            this.field_175973_g = null;
        } else if (par3 == WorldType.CUSTOMIZED) {
            this.field_175973_g = ChunkProviderSettings.Factory.jsonToFactory(par3).func_177864_b();
        } else {
            this.field_175973_g = null;
        }
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int[] var5 = this.parent.getInts(par0, par1, par2, par3);
        int[] var6 = IntCache.getIntCache(par2 * par3);

        for (int var7 = 0; var7 < par3; var7++) {
            for (int var8 = 0; var8 < par2; var8++) {
                this.initChunkSeed(var8 + par0, var7 + par1);
                int var9 = var5[var8 + var7 * par2];
                int var10 = (var9 & 3840) >> 8;
                var9 &= -3841;
                if (this.field_175973_g != null && this.field_175973_g.fixedBiome >= 0) {
                    var6[var8 + var7 * par2] = this.field_175973_g.fixedBiome;
                } else if (isBiomeOceanic(var9)) {
                    var6[var8 + var7 * par2] = var9;
                } else if (var9 == BiomeGenBase.mushroomIsland.biomeID) {
                    var6[var8 + var7 * par2] = var9;
                } else if (var9 == 1) {
                    if (var10 > 0) {
                        if (this.nextInt(3) == 0) {
                            var6[var8 + var7 * par2] = BiomeGenBase.mesaPlateau.biomeID;
                        } else {
                            var6[var8 + var7 * par2] = BiomeGenBase.mesaPlateau_F.biomeID;
                        }
                    } else {
                        var6[var8 + var7 * par2] = this.field_151623_c[this.nextInt(this.field_151623_c.length)].biomeID;
                    }
                } else if (var9 == 2) {
                    if (var10 > 0) {
                        var6[var8 + var7 * par2] = BiomeGenBase.jungle.biomeID;
                    } else {
                        var6[var8 + var7 * par2] = this.field_151621_d[this.nextInt(this.field_151621_d.length)].biomeID;
                    }
                } else if (var9 == 3) {
                    if (var10 > 0) {
                        var6[var8 + var7 * par2] = BiomeGenBase.megaTaiga.biomeID;
                    } else {
                        var6[var8 + var7 * par2] = this.field_151622_e[this.nextInt(this.field_151622_e.length)].biomeID;
                    }
                } else if (var9 == 4) {
                    var6[var8 + var7 * par2] = this.field_151620_f[this.nextInt(this.field_151620_f.length)].biomeID;
                } else {
                    var6[var8 + var7 * par2] = BiomeGenBase.mushroomIsland.biomeID;
                }
            }
        }

        return var6;
    }
}
