package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureOceanMonument;

public class ChunkProviderGenerate implements IChunkProvider {
    private Random rand;
    private NoiseGeneratorOctaves field_147431_j;
    private NoiseGeneratorOctaves field_147432_k;
    private NoiseGeneratorOctaves field_147429_l;
    private NoiseGeneratorPerlin field_147430_m;
    public NoiseGeneratorOctaves noiseGen5;
    public NoiseGeneratorOctaves noiseGen6;
    public NoiseGeneratorOctaves mobSpawnerNoise;
    private World worldObj;
    private final boolean mapFeaturesEnabled;
    private WorldType field_177475_o;
    private final double[] field_147434_q;
    private final float[] parabolicField;
    private ChunkProviderSettings settings;
    private Block oceanBlockTmpl = Blocks.water;
    private double[] stoneNoise = new double[256];
    private MapGenBase caveGenerator = new MapGenCaves();
    private MapGenStronghold strongholdGenerator = new MapGenStronghold();
    private MapGenVillage villageGenerator = new MapGenVillage();
    private MapGenMineshaft mineshaftGenerator = new MapGenMineshaft();
    private MapGenScatteredFeature scatteredFeatureGenerator = new MapGenScatteredFeature();
    private MapGenBase ravineGenerator = new MapGenRavine();
    private StructureOceanMonument oceanMonumentGenerator = new StructureOceanMonument();
    private BiomeGenBase[] biomesForGeneration;
    double[] mainNoiseArray;
    double[] lowerLimitNoiseArray;
    double[] upperLimitNoiseArray;
    double[] depthNoiseArray;

    public ChunkProviderGenerate(World par0, long par1, boolean par2, String par3) {
        this.worldObj = par0;
        this.mapFeaturesEnabled = (boolean)par3;
        this.field_177475_o = par0.getWorldInfo().getTerrainType();
        this.rand = new Random(par1);
        this.field_147431_j = new NoiseGeneratorOctaves(this.rand, 16);
        this.field_147432_k = new NoiseGeneratorOctaves(this.rand, 16);
        this.field_147429_l = new NoiseGeneratorOctaves(this.rand, 8);
        this.field_147430_m = new NoiseGeneratorPerlin(this.rand, 4);
        this.noiseGen5 = new NoiseGeneratorOctaves(this.rand, 10);
        this.noiseGen6 = new NoiseGeneratorOctaves(this.rand, 16);
        this.mobSpawnerNoise = new NoiseGeneratorOctaves(this.rand, 8);
        this.field_147434_q = new double[825];
        this.parabolicField = new float[25];

        for (int var6 = -2; var6 <= 2; var6++) {
            for (int var7 = -2; var7 <= 2; var7++) {
                float var8 = 10.0F / MathHelper.sqrt_float(var6 * var6 + var7 * var7 + 0.2F);
                this.parabolicField[var6 + 2 + (var7 + 2) * 5] = var8;
            }
        }

        if (par3 != null) {
            this.settings = ChunkProviderSettings.Factory.jsonToFactory(par3).func_177864_b();
            this.oceanBlockTmpl = this.settings.useLavaOceans ? Blocks.lava : Blocks.water;
            par0.setSeaLevel(this.settings.seaLevel);
        }
    }

    public void setBlocksInChunk(int par0, int par1, ChunkPrimer par2) {
        this.biomesForGeneration = this.worldObj
            .getWorldChunkManager()
            .getBiomesForGeneration(this.biomesForGeneration, par0 * 4 - 2, par1 * 4 - 2, 10, 10);
        this.func_147423_a(par0 * 4, 0, par1 * 4);

        for (int var4 = 0; var4 < 4; var4++) {
            int var5 = var4 * 5;
            int var6 = (var4 + 1) * 5;

            for (int var7 = 0; var7 < 4; var7++) {
                int var8 = (var5 + var7) * 33;
                int var9 = (var5 + var7 + 1) * 33;
                int var10 = (var6 + var7) * 33;
                int var11 = (var6 + var7 + 1) * 33;

                for (int var12 = 0; var12 < 32; var12++) {
                    double var13 = 0.125;
                    double var15 = this.field_147434_q[var8 + var12];
                    double var17 = this.field_147434_q[var9 + var12];
                    double var19 = this.field_147434_q[var10 + var12];
                    double var21 = this.field_147434_q[var11 + var12];
                    double var23 = (this.field_147434_q[var8 + var12 + 1] - var15) * var13;
                    double var25 = (this.field_147434_q[var9 + var12 + 1] - var17) * var13;
                    double var27 = (this.field_147434_q[var10 + var12 + 1] - var19) * var13;
                    double var29 = (this.field_147434_q[var11 + var12 + 1] - var21) * var13;

                    for (int var31 = 0; var31 < 8; var31++) {
                        double var32 = 0.25;
                        double var34 = var15;
                        double var36 = var17;
                        double var38 = (var19 - var15) * var32;
                        double var40 = (var21 - var17) * var32;

                        for (int var42 = 0; var42 < 4; var42++) {
                            double var43 = 0.25;
                            double var45 = (var36 - var34) * var43;
                            double var47 = var34 - var45;

                            for (int var49 = 0; var49 < 4; var49++) {
                                if ((var47 += var45) > 0.0) {
                                    par2.setBlockState(
                                        var4 * 4 + var42,
                                        var12 * 8 + var31,
                                        var7 * 4 + var49,
                                        Blocks.stone.getDefaultState()
                                    );
                                } else if (var12 * 8 + var31 < this.settings.seaLevel) {
                                    par2.setBlockState(
                                        var4 * 4 + var42,
                                        var12 * 8 + var31,
                                        var7 * 4 + var49,
                                        this.oceanBlockTmpl.getDefaultState()
                                    );
                                }
                            }

                            var34 += var38;
                            var36 += var40;
                        }

                        var15 += var23;
                        var17 += var25;
                        var19 += var27;
                        var21 += var29;
                    }
                }
            }
        }
    }

    public void replaceBlocksForBiome(int par0, int par1, ChunkPrimer par2, BiomeGenBase[] par3) {
        double var5 = 0.03125;
        this.stoneNoise = this.field_147430_m
            .func_151599_a(this.stoneNoise, par0 * 16, par1 * 16, 16, 16, var5 * 2.0, var5 * 2.0, 1.0);

        for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
                BiomeGenBase var9 = par3[var8 + var7 * 16];
                var9.genTerrainBlocks(
                    this.worldObj,
                    this.rand,
                    par2,
                    par0 * 16 + var7,
                    par1 * 16 + var8,
                    this.stoneNoise[var8 + var7 * 16]
                );
            }
        }
    }

    @Override
    public Chunk provideChunk(int par0, int par1) {
        this.rand.setSeed(par0 * 341873128712L + par1 * 132897987541L);
        ChunkPrimer var3 = new ChunkPrimer();
        this.setBlocksInChunk(par0, par1, var3);
        this.biomesForGeneration = this.worldObj
            .getWorldChunkManager()
            .loadBlockGeneratorData(this.biomesForGeneration, par0 * 16, par1 * 16, 16, 16);
        this.replaceBlocksForBiome(par0, par1, var3, this.biomesForGeneration);
        if (this.settings.useCaves) {
            this.caveGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useRavines) {
            this.ravineGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useMineShafts && this.mapFeaturesEnabled) {
            this.mineshaftGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useVillages && this.mapFeaturesEnabled) {
            this.villageGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useStrongholds && this.mapFeaturesEnabled) {
            this.strongholdGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useTemples && this.mapFeaturesEnabled) {
            this.scatteredFeatureGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        if (this.settings.useMonuments && this.mapFeaturesEnabled) {
            this.oceanMonumentGenerator.generate(this, this.worldObj, par0, par1, var3);
        }

        Chunk var4 = new Chunk(this.worldObj, var3, par0, par1);
        byte[] var5 = var4.getBiomeArray();

        for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = (byte)this.biomesForGeneration[var6].biomeID;
        }

        var4.generateSkylightMap();
        return var4;
    }

    private void func_147423_a(int par0, int par1, int par2) {
        this.depthNoiseArray = this.noiseGen6
            .generateNoiseOctaves(
                this.depthNoiseArray,
                par0,
                par2,
                5,
                5,
                this.settings.depthNoiseScaleX,
                this.settings.depthNoiseScaleZ,
                this.settings.depthNoiseScaleExponent
            );
        float var4 = this.settings.coordinateScale;
        float var5 = this.settings.heightScale;
        this.mainNoiseArray = this.field_147429_l
            .generateNoiseOctaves(
                this.mainNoiseArray,
                par0,
                par1,
                par2,
                5,
                33,
                5,
                var4 / this.settings.mainNoiseScaleX,
                var5 / this.settings.mainNoiseScaleY,
                var4 / this.settings.mainNoiseScaleZ
            );
        this.lowerLimitNoiseArray = this.field_147431_j
            .generateNoiseOctaves(this.lowerLimitNoiseArray, par0, par1, par2, 5, 33, 5, var4, var5, var4);
        this.upperLimitNoiseArray = this.field_147432_k
            .generateNoiseOctaves(this.upperLimitNoiseArray, par0, par1, par2, 5, 33, 5, var4, var5, var4);
        boolean var37 = false;
        boolean var36 = false;
        int var6 = 0;
        int var7 = 0;

        for (int var8 = 0; var8 < 5; var8++) {
            for (int var9 = 0; var9 < 5; var9++) {
                float var10 = 0.0F;
                float var11 = 0.0F;
                float var12 = 0.0F;
                byte var13 = 2;
                BiomeGenBase var14 = this.biomesForGeneration[var8 + 2 + (var9 + 2) * 10];

                for (int var15 = -var13; var15 <= var13; var15++) {
                    for (int var16 = -var13; var16 <= var13; var16++) {
                        BiomeGenBase var17 = this.biomesForGeneration[var8 + var15 + 2 + (var9 + var16 + 2) * 10];
                        float var18 = this.settings.biomeDepthOffSet + var17.minHeight * this.settings.biomeDepthWeight;
                        float var19 = this.settings.biomeScaleOffset + var17.maxHeight * this.settings.biomeScaleWeight;
                        if (this.field_177475_o == WorldType.AMPLIFIED && var18 > 0.0F) {
                            var18 = 1.0F + var18 * 2.0F;
                            var19 = 1.0F + var19 * 4.0F;
                        }

                        float var20 = this.parabolicField[var15 + 2 + (var16 + 2) * 5] / (var18 + 2.0F);
                        if (var17.minHeight > var14.minHeight) {
                            var20 /= 2.0F;
                        }

                        var10 += var19 * var20;
                        var11 += var18 * var20;
                        var12 += var20;
                    }
                }

                var10 /= var12;
                var11 /= var12;
                var10 = var10 * 0.9F + 0.1F;
                var11 = (var11 * 4.0F - 1.0F) / 8.0F;
                double var42 = this.depthNoiseArray[var7] / 8000.0;
                if (var42 < 0.0) {
                    var42 = -var42 * 0.3;
                }

                var42 = var42 * 3.0 - 2.0;
                if (var42 < 0.0) {
                    var42 /= 2.0;
                    if (var42 < -1.0) {
                        var42 = -1.0;
                    }

                    var42 /= 1.4;
                    var42 /= 2.0;
                } else {
                    if (var42 > 1.0) {
                        var42 = 1.0;
                    }

                    var42 /= 8.0;
                }

                var7++;
                double var47 = var11;
                double var50 = var10;
                var47 += var42 * 0.2;
                var47 = var47 * this.settings.baseSize / 8.0;
                double var21 = this.settings.baseSize + var47 * 4.0;

                for (int var23 = 0; var23 < 33; var23++) {
                    double var24 = (var23 - var21) * this.settings.stretchY * 128.0 / 256.0 / var50;
                    if (var24 < 0.0) {
                        var24 *= 4.0;
                    }

                    double var26 = this.lowerLimitNoiseArray[var6] / this.settings.lowerLimitScale;
                    double var28 = this.upperLimitNoiseArray[var6] / this.settings.upperLimitScale;
                    double var30 = (this.mainNoiseArray[var6] / 10.0 + 1.0) / 2.0;
                    double var32 = MathHelper.denormalizeClamp(var26, var28, var30) - var24;
                    if (var23 > 29) {
                        double var34 = (var23 - 29) / 3.0F;
                        var32 = var32 * (1.0 - var34) + -10.0 * var34;
                    }

                    this.field_147434_q[var6] = var32;
                    var6++;
                }
            }
        }
    }

    @Override
    public boolean chunkExists(int par0, int par1) {
        return true;
    }

    @Override
    public void populate(IChunkProvider par0, int par1, int par2) {
        BlockFalling.fallInstantly = true;
        int var4 = par1 * 16;
        int var5 = par2 * 16;
        BlockPos var6 = new BlockPos(var4, 0, var5);
        BiomeGenBase var7 = this.worldObj.getBiomeGenForCoords(var6.add(16, 0, 16));
        this.rand.setSeed(this.worldObj.getSeed());
        long var8 = this.rand.nextLong() / 2L * 2L + 1L;
        long var10 = this.rand.nextLong() / 2L * 2L + 1L;
        this.rand.setSeed(par1 * var8 + par2 * var10 ^ this.worldObj.getSeed());
        boolean var12 = false;
        ChunkCoordIntPair var13 = new ChunkCoordIntPair(par1, par2);
        if (this.settings.useMineShafts && this.mapFeaturesEnabled) {
            this.mineshaftGenerator.generateStructure(this.worldObj, this.rand, var13);
        }

        if (this.settings.useVillages && this.mapFeaturesEnabled) {
            var12 = this.villageGenerator.generateStructure(this.worldObj, this.rand, var13);
        }

        if (this.settings.useStrongholds && this.mapFeaturesEnabled) {
            this.strongholdGenerator.generateStructure(this.worldObj, this.rand, var13);
        }

        if (this.settings.useTemples && this.mapFeaturesEnabled) {
            this.scatteredFeatureGenerator.generateStructure(this.worldObj, this.rand, var13);
        }

        if (this.settings.useMonuments && this.mapFeaturesEnabled) {
            this.oceanMonumentGenerator.generateStructure(this.worldObj, this.rand, var13);
        }

        if (var7 != BiomeGenBase.desert
            && var7 != BiomeGenBase.desertHills
            && this.settings.useWaterLakes
            && !var12
            && this.rand.nextInt(this.settings.waterLakeChance) == 0) {
            int var14 = this.rand.nextInt(16) + 8;
            int var15 = this.rand.nextInt(256);
            int var16 = this.rand.nextInt(16) + 8;
            new WorldGenLakes(Blocks.water).generate(this.worldObj, this.rand, var6.add(var14, var15, var16));
        }

        if (!var12 && this.rand.nextInt(this.settings.lavaLakeChance / 10) == 0 && this.settings.useLavaLakes) {
            int var19 = this.rand.nextInt(16) + 8;
            int var22 = this.rand.nextInt(this.rand.nextInt(248) + 8);
            int var25 = this.rand.nextInt(16) + 8;
            if (var22 < this.worldObj.getSeaLevel() || this.rand.nextInt(this.settings.lavaLakeChance / 8) == 0) {
                new WorldGenLakes(Blocks.lava).generate(this.worldObj, this.rand, var6.add(var19, var22, var25));
            }
        }

        if (this.settings.useDungeons) {
            for (int var20 = 0; var20 < this.settings.dungeonChance; var20++) {
                int var23 = this.rand.nextInt(16) + 8;
                int var26 = this.rand.nextInt(256);
                int var17 = this.rand.nextInt(16) + 8;
                new WorldGenDungeons().generate(this.worldObj, this.rand, var6.add(var23, var26, var17));
            }
        }

        var7.decorate(this.worldObj, this.rand, new BlockPos(var4, 0, var5));
        SpawnerAnimals.performWorldGenSpawning(this.worldObj, var7, var4 + 8, var5 + 8, 16, 16, this.rand);
        var6 = var6.add(8, 0, 8);

        for (int var21 = 0; var21 < 16; var21++) {
            for (int var24 = 0; var24 < 16; var24++) {
                BlockPos var27 = this.worldObj.getPrecipitationHeight(var6.add(var21, 0, var24));
                BlockPos var28 = var27.down();
                if (this.worldObj.canBlockFreezeWater(var28)) {
                    this.worldObj.setBlockState(var28, Blocks.ice.getDefaultState(), 2);
                }

                if (this.worldObj.canSnowAt(var27, true)) {
                    this.worldObj.setBlockState(var27, Blocks.snow_layer.getDefaultState(), 2);
                }
            }
        }

        BlockFalling.fallInstantly = false;
    }

    @Override
    public boolean populateChunk(IChunkProvider par0, Chunk par1, int par2, int par3) {
        boolean var5 = false;
        if (this.settings.useMonuments && this.mapFeaturesEnabled && par1.getInhabitedTime() < 3600L) {
            var5 |= this.oceanMonumentGenerator
                .generateStructure(this.worldObj, this.rand, new ChunkCoordIntPair(par2, par3));
        }

        return var5;
    }

    @Override
    public boolean saveChunks(boolean par0, IProgressUpdate par1) {
        return true;
    }

    @Override
    public void saveExtraData() {
    }

    @Override
    public boolean unloadQueuedChunks() {
        return false;
    }

    @Override
    public boolean canSave() {
        return true;
    }

    @Override
    public String makeString() {
        return "RandomLevelSource";
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1) {
        BiomeGenBase var3 = this.worldObj.getBiomeGenForCoords(par1);
        if (this.mapFeaturesEnabled) {
            if (par0 == EnumCreatureType.MONSTER && this.scatteredFeatureGenerator.func_175798_a(par1)) {
                return this.scatteredFeatureGenerator.getScatteredFeatureSpawnList();
            }

            if (par0 == EnumCreatureType.MONSTER
                && this.settings.useMonuments
                && this.oceanMonumentGenerator.isPositionInStructure(this.worldObj, par1)) {
                return this.oceanMonumentGenerator.getScatteredFeatureSpawnList();
            }
        }

        return var3.getSpawnableList(par0);
    }

    @Override
    public BlockPos getStrongholdGen(World par0, String par1, BlockPos par2) {
        return "Stronghold".equals(par1) && this.strongholdGenerator != null
            ? this.strongholdGenerator.getClosestStrongholdPos(par0, par2)
            : null;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    @Override
    public void recreateStructures(Chunk par0, int par1, int par2) {
        if (this.settings.useMineShafts && this.mapFeaturesEnabled) {
            this.mineshaftGenerator.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }

        if (this.settings.useVillages && this.mapFeaturesEnabled) {
            this.villageGenerator.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }

        if (this.settings.useStrongholds && this.mapFeaturesEnabled) {
            this.strongholdGenerator.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }

        if (this.settings.useTemples && this.mapFeaturesEnabled) {
            this.scatteredFeatureGenerator.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }

        if (this.settings.useMonuments && this.mapFeaturesEnabled) {
            this.oceanMonumentGenerator.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }
    }

    @Override
    public Chunk provideChunk(BlockPos par0) {
        return this.provideChunk(par0.getX() >> 4, par0.getZ() >> 4);
    }
}
