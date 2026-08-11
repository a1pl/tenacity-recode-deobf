package net.minecraft.world.gen.layer;

import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;

public abstract class GenLayer {
    private long worldGenSeed;
    protected GenLayer parent;
    private long chunkSeed;
    protected long baseSeed;

    public static GenLayer[] initializeAllBiomeGenerators(long par0, WorldType par1, String par2) {
        GenLayerIsland var4 = new GenLayerIsland(1L);
        GenLayerFuzzyZoom var33 = new GenLayerFuzzyZoom(2000L, var4);
        GenLayerAddIsland var5 = new GenLayerAddIsland(1L, var33);
        GenLayerZoom var6 = new GenLayerZoom(2001L, var5);
        GenLayerAddIsland var7 = new GenLayerAddIsland(2L, var6);
        var7 = new GenLayerAddIsland(50L, var7);
        var7 = new GenLayerAddIsland(70L, var7);
        GenLayerRemoveTooMuchOcean var8 = new GenLayerRemoveTooMuchOcean(2L, var7);
        GenLayerAddSnow var9 = new GenLayerAddSnow(2L, var8);
        GenLayerAddIsland var10 = new GenLayerAddIsland(3L, var9);
        GenLayerEdge var11 = new GenLayerEdge(2L, var10, GenLayerEdge.Mode.COOL_WARM);
        var11 = new GenLayerEdge(2L, var11, GenLayerEdge.Mode.HEAT_ICE);
        var11 = new GenLayerEdge(3L, var11, GenLayerEdge.Mode.SPECIAL);
        GenLayerZoom var12 = new GenLayerZoom(2002L, var11);
        var12 = new GenLayerZoom(2003L, var12);
        GenLayerAddIsland var13 = new GenLayerAddIsland(4L, var12);
        GenLayerAddMushroomIsland var14 = new GenLayerAddMushroomIsland(5L, var13);
        GenLayerDeepOcean var15 = new GenLayerDeepOcean(4L, var14);
        GenLayer var16 = GenLayerZoom.magnify(1000L, var15, 0);
        int var18 = 4;
        int var19 = var18;
        if (par2 == WorldType.CUSTOMIZED && par2.length() > 0) {
            ChunkProviderSettings var17 = ChunkProviderSettings.Factory.jsonToFactory(par2).func_177864_b();
            var18 = var17.biomeSize;
            var19 = var17.riverSize;
        }

        if (par2 == WorldType.LARGE_BIOMES) {
            var18 = 6;
        }

        GenLayer var20 = GenLayerZoom.magnify(1000L, var16, 0);
        GenLayerRiverInit var21 = new GenLayerRiverInit(100L, var20);
        GenLayerBiome var22 = new GenLayerBiome(200L, var16, par2, par2);
        GenLayer var23 = GenLayerZoom.magnify(1000L, var22, 2);
        GenLayerBiomeEdge var24 = new GenLayerBiomeEdge(1000L, var23);
        GenLayer var25 = GenLayerZoom.magnify(1000L, var21, 2);
        GenLayer var26 = new GenLayerHills(1000L, var24, var25);
        GenLayer var27 = GenLayerZoom.magnify(1000L, var21, 2);
        var27 = GenLayerZoom.magnify(1000L, var27, var19);
        GenLayerRiver var28 = new GenLayerRiver(1L, var27);
        GenLayerSmooth var29 = new GenLayerSmooth(1000L, var28);
        var26 = new GenLayerRareBiome(1001L, var26);

        for (int var30 = 0; var30 < var18; var30++) {
            var26 = new GenLayerZoom(1000 + var30, var26);
            if (var30 == 0) {
                var26 = new GenLayerAddIsland(3L, var26);
            }

            if (var30 == 1 || var18 == 1) {
                var26 = new GenLayerShore(1000L, var26);
            }
        }

        GenLayerSmooth var41 = new GenLayerSmooth(1000L, var26);
        GenLayerRiverMix var31 = new GenLayerRiverMix(100L, var41, var29);
        GenLayerVoronoiZoom var32 = new GenLayerVoronoiZoom(10L, var31);
        var31.initWorldGenSeed(par0);
        var32.initWorldGenSeed(par0);
        return new GenLayer[]{var31, var32, var31};
    }

    public GenLayer(long par0) {
        this.baseSeed = par0;
        this.baseSeed = this.baseSeed * (this.baseSeed * 6364136223846793005L + 1442695040888963407L);
        this.baseSeed += par0;
        this.baseSeed = this.baseSeed * (this.baseSeed * 6364136223846793005L + 1442695040888963407L);
        this.baseSeed += par0;
        this.baseSeed = this.baseSeed * (this.baseSeed * 6364136223846793005L + 1442695040888963407L);
        this.baseSeed += par0;
    }

    public void initWorldGenSeed(long par0) {
        this.worldGenSeed = par0;
        if (this.parent != null) {
            this.parent.initWorldGenSeed(par0);
        }

        this.worldGenSeed = this.worldGenSeed * (this.worldGenSeed * 6364136223846793005L + 1442695040888963407L);
        this.worldGenSeed = this.worldGenSeed + this.baseSeed;
        this.worldGenSeed = this.worldGenSeed * (this.worldGenSeed * 6364136223846793005L + 1442695040888963407L);
        this.worldGenSeed = this.worldGenSeed + this.baseSeed;
        this.worldGenSeed = this.worldGenSeed * (this.worldGenSeed * 6364136223846793005L + 1442695040888963407L);
        this.worldGenSeed = this.worldGenSeed + this.baseSeed;
    }

    public void initChunkSeed(long par0, long par1) {
        this.chunkSeed = this.worldGenSeed;
        this.chunkSeed = this.chunkSeed * (this.chunkSeed * 6364136223846793005L + 1442695040888963407L);
        this.chunkSeed += par0;
        this.chunkSeed = this.chunkSeed * (this.chunkSeed * 6364136223846793005L + 1442695040888963407L);
        this.chunkSeed += par1;
        this.chunkSeed = this.chunkSeed * (this.chunkSeed * 6364136223846793005L + 1442695040888963407L);
        this.chunkSeed += par0;
        this.chunkSeed = this.chunkSeed * (this.chunkSeed * 6364136223846793005L + 1442695040888963407L);
        this.chunkSeed += par1;
    }

    protected int nextInt(int par0) {
        int var2 = (int)((this.chunkSeed >> 24) % par0);
        if (var2 < 0) {
            var2 += par0;
        }

        this.chunkSeed = this.chunkSeed * (this.chunkSeed * 6364136223846793005L + 1442695040888963407L);
        this.chunkSeed = this.chunkSeed + this.worldGenSeed;
        return var2;
    }

    public abstract int[] getInts(int par0, int par1, int par2, int par3);

    protected static boolean biomesEqualOrMesaPlateau(int par0, int par1) {
        if (par0 == par1) {
            return true;
        }

        if (par0 != BiomeGenBase.mesaPlateau_F.biomeID && par0 != BiomeGenBase.mesaPlateau.biomeID) {
            BiomeGenBase var2 = BiomeGenBase.getBiome(par0);
            BiomeGenBase var3 = BiomeGenBase.getBiome(par1);

            try {
                return var2 != null && var3 != null && var2.isEqualTo(var3);
            } catch (Throwable var7) {
                CrashReport var5 = CrashReport.makeCrashReport(var7, "Comparing biomes");
                CrashReportCategory var6 = var5.makeCategory("Biomes being compared");
                var6.addCrashSection("Biome A ID", par0);
                var6.addCrashSection("Biome B ID", par1);
                var6.addCrashSectionCallable("Biome A", () -> String.valueOf(var2));
                var6.addCrashSectionCallable("Biome B", () -> String.valueOf(var3));
                throw new ReportedException(var5);
            }
        } else {
            return par1 == BiomeGenBase.mesaPlateau_F.biomeID || par1 == BiomeGenBase.mesaPlateau.biomeID;
        }
    }

    protected static boolean isBiomeOceanic(int par0) {
        return par0 == BiomeGenBase.ocean.biomeID
            || par0 == BiomeGenBase.deepOcean.biomeID
            || par0 == BiomeGenBase.frozenOcean.biomeID;
    }

    protected int selectRandom(int... par0) {
        return par0[this.nextInt(par0.length)];
    }

    protected int selectModeOrRandom(int par0, int par1, int par2, int par3) {
        return par1 == par2 && par2 == par3
            ? par1
            : (
                par0 == par1 && par0 == par2
                    ? par0
                    : (
                        par0 == par1 && par0 == par3
                            ? par0
                            : (
                                par0 == par2 && par0 == par3
                                    ? par0
                                    : (
                                        par0 == par1 && par2 != par3
                                            ? par0
                                            : (
                                                par0 == par2 && par1 != par3
                                                    ? par0
                                                    : (
                                                        par0 == par3 && par1 != par2
                                                            ? par0
                                                            : (
                                                                par1 == par2 && par0 != par3
                                                                    ? par1
                                                                    : (
                                                                        par1 == par3 && par0 != par2
                                                                            ? par1
                                                                            : (
                                                                                par2 == par3 && par0 != par1
                                                                                    ? par2
                                                                                    : this.selectRandom(
                                                                                        par0, par1, par2, par3
                                                                                    )
                                                                            )
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }
}
