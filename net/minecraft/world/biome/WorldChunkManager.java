package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class WorldChunkManager {
    private GenLayer genBiomes;
    private GenLayer biomeIndexLayer;
    private BiomeCache biomeCache = new BiomeCache(this);
    private List<BiomeGenBase> biomesToSpawnIn;
    private String generatorOptions = "";

    protected WorldChunkManager() {
        this.biomesToSpawnIn = Lists.newArrayList();
        this.biomesToSpawnIn.add(BiomeGenBase.forest);
        this.biomesToSpawnIn.add(BiomeGenBase.plains);
        this.biomesToSpawnIn.add(BiomeGenBase.taiga);
        this.biomesToSpawnIn.add(BiomeGenBase.taigaHills);
        this.biomesToSpawnIn.add(BiomeGenBase.forestHills);
        this.biomesToSpawnIn.add(BiomeGenBase.jungle);
        this.biomesToSpawnIn.add(BiomeGenBase.jungleHills);
    }

    public WorldChunkManager(long par0, WorldType par1, String par2) {
        this();
        this.generatorOptions = par2;
        GenLayer[] var5 = GenLayer.initializeAllBiomeGenerators(par0, par2, par2);
        this.genBiomes = var5[0];
        this.biomeIndexLayer = var5[1];
    }

    public WorldChunkManager(World par0) {
        this(par0.getSeed(), par0.getWorldInfo().getTerrainType(), par0.getWorldInfo().getGeneratorOptions());
    }

    public List<BiomeGenBase> getBiomesToSpawnIn() {
        return this.biomesToSpawnIn;
    }

    public BiomeGenBase getBiomeGenerator(BlockPos par0) {
        return this.getBiomeGenerator(par0, (BiomeGenBase)null);
    }

    public BiomeGenBase getBiomeGenerator(BlockPos par0, BiomeGenBase par1) {
        return this.biomeCache.func_180284_a(par0.getX(), par0.getZ(), par1);
    }

    public float[] getRainfall(float[] par0, int par1, int par2, int par3, int par4) {
        IntCache.resetIntCache();
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new float[par3 * par4];
        }

        int[] var6 = this.biomeIndexLayer.getInts(par1, par2, par3, par4);

        for (int var7 = 0; var7 < par3 * par4; var7++) {
            try {
                float var8 = BiomeGenBase.getBiomeFromBiomeList(var6[var7], BiomeGenBase.field_180279_ad)
                        .getIntRainfall()
                    / 65536.0F;
                if (var8 > 1.0F) {
                    var8 = 1.0F;
                }

                par0[var7] = var8;
            } catch (Throwable var11) {
                CrashReport var9 = CrashReport.makeCrashReport(var11, "Invalid Biome id");
                CrashReportCategory var10 = var9.makeCategory("DownfallBlock");
                var10.addCrashSection("biome id", var7);
                var10.addCrashSection("downfalls[] size", par0.length);
                var10.addCrashSection("x", par1);
                var10.addCrashSection("z", par2);
                var10.addCrashSection("w", par3);
                var10.addCrashSection("h", par4);
                throw new ReportedException(var9);
            }
        }

        return par0;
    }

    public float getTemperatureAtHeight(float par0, int par1) {
        return par0;
    }

    public BiomeGenBase[] getBiomesForGeneration(BiomeGenBase[] par0, int par1, int par2, int par3, int par4) {
        IntCache.resetIntCache();
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new BiomeGenBase[par3 * par4];
        }

        int[] var6 = this.genBiomes.getInts(par1, par2, par3, par4);

        try {
            for (int var7 = 0; var7 < par3 * par4; var7++) {
                par0[var7] = BiomeGenBase.getBiomeFromBiomeList(var6[var7], BiomeGenBase.field_180279_ad);
            }

            return par0;
        } catch (Throwable var10) {
            CrashReport var8 = CrashReport.makeCrashReport(var10, "Invalid Biome id");
            CrashReportCategory var9 = var8.makeCategory("RawBiomeBlock");
            var9.addCrashSection("biomes[] size", par0.length);
            var9.addCrashSection("x", par1);
            var9.addCrashSection("z", par2);
            var9.addCrashSection("w", par3);
            var9.addCrashSection("h", par4);
            throw new ReportedException(var8);
        }
    }

    public BiomeGenBase[] loadBlockGeneratorData(BiomeGenBase[] par0, int par1, int par2, int par3, int par4) {
        return this.getBiomeGenAt(par0, par1, par2, par3, par4, true);
    }

    public BiomeGenBase[] getBiomeGenAt(BiomeGenBase[] par0, int par1, int par2, int par3, int par4, boolean par5) {
        IntCache.resetIntCache();
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new BiomeGenBase[par3 * par4];
        }

        if (par5 && par3 == 16 && par4 == 16 && (par1 & 15) == 0 && (par2 & 15) == 0) {
            BiomeGenBase[] var9 = this.biomeCache.getCachedBiomes(par1, par2);
            System.arraycopy(var9, 0, par0, 0, par3 * par4);
            return par0;
        }

        int[] var7 = this.biomeIndexLayer.getInts(par1, par2, par3, par4);

        for (int var8 = 0; var8 < par3 * par4; var8++) {
            par0[var8] = BiomeGenBase.getBiomeFromBiomeList(var7[var8], BiomeGenBase.field_180279_ad);
        }

        return par0;
    }

    public boolean areBiomesViable(int par0, int par1, int par2, List<BiomeGenBase> par3) {
        IntCache.resetIntCache();
        int var5 = par0 - par2 >> 2;
        int var6 = par1 - par2 >> 2;
        int var7 = par0 + par2 >> 2;
        int var8 = par1 + par2 >> 2;
        int var9 = var7 - var5 + 1;
        int var10 = var8 - var6 + 1;
        int[] var11 = this.genBiomes.getInts(var5, var6, var9, var10);

        try {
            for (int var12 = 0; var12 < var9 * var10; var12++) {
                BiomeGenBase var16 = BiomeGenBase.getBiome(var11[var12]);
                if (!par3.contains(var16)) {
                    return false;
                }
            }

            return true;
        } catch (Throwable var15) {
            CrashReport var13 = CrashReport.makeCrashReport(var15, "Invalid Biome id");
            CrashReportCategory var14 = var13.makeCategory("Layer");
            var14.addCrashSection("Layer", this.genBiomes.toString());
            var14.addCrashSection("x", par0);
            var14.addCrashSection("z", par1);
            var14.addCrashSection("radius", par2);
            var14.addCrashSection("allowed", par3);
            throw new ReportedException(var13);
        }
    }

    public BlockPos findBiomePosition(int par0, int par1, int par2, List<BiomeGenBase> par3, Random par4) {
        IntCache.resetIntCache();
        int var6 = par0 - par2 >> 2;
        int var7 = par1 - par2 >> 2;
        int var8 = par0 + par2 >> 2;
        int var9 = par1 + par2 >> 2;
        int var10 = var8 - var6 + 1;
        int var11 = var9 - var7 + 1;
        int[] var12 = this.genBiomes.getInts(var6, var7, var10, var11);
        BlockPos var13 = null;
        int var14 = 0;

        for (int var15 = 0; var15 < var10 * var11; var15++) {
            int var16 = var6 + var15 % var10 << 2;
            int var17 = var7 + var15 / var10 << 2;
            BiomeGenBase var18 = BiomeGenBase.getBiome(var12[var15]);
            if (par3.contains(var18) && (var13 == null || par4.nextInt(var14 + 1) == 0)) {
                var13 = new BlockPos(var16, 0, var17);
                var14++;
            }
        }

        return var13;
    }

    public void cleanupCache() {
        this.biomeCache.cleanupCache();
    }
}
