package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockHelper;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenFire;
import net.minecraft.world.gen.feature.WorldGenGlowStone1;
import net.minecraft.world.gen.feature.WorldGenGlowStone2;
import net.minecraft.world.gen.feature.WorldGenHellLava;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.structure.MapGenNetherBridge;

public class ChunkProviderHell implements IChunkProvider {
    private final World worldObj;
    private final boolean field_177466_i;
    private final Random hellRNG;
    private double[] slowsandNoise = new double[256];
    private double[] gravelNoise = new double[256];
    private double[] netherrackExclusivityNoise = new double[256];
    private double[] noiseField;
    private final NoiseGeneratorOctaves netherNoiseGen1;
    private final NoiseGeneratorOctaves netherNoiseGen2;
    private final NoiseGeneratorOctaves netherNoiseGen3;
    private final NoiseGeneratorOctaves slowsandGravelNoiseGen;
    private final NoiseGeneratorOctaves netherrackExculsivityNoiseGen;
    public final NoiseGeneratorOctaves netherNoiseGen6;
    public final NoiseGeneratorOctaves netherNoiseGen7;
    private final WorldGenFire field_177470_t = new WorldGenFire();
    private final WorldGenGlowStone1 field_177469_u = new WorldGenGlowStone1();
    private final WorldGenGlowStone2 field_177468_v = new WorldGenGlowStone2();
    private final WorldGenerator field_177467_w = new WorldGenMinable(
        Blocks.quartz_ore.getDefaultState(), 14, BlockHelper.forBlock(Blocks.netherrack)
    );
    private final WorldGenHellLava field_177473_x = new WorldGenHellLava(Blocks.flowing_lava, true);
    private final WorldGenHellLava field_177472_y = new WorldGenHellLava(Blocks.flowing_lava, false);
    private final GeneratorBushFeature field_177471_z = new GeneratorBushFeature(Blocks.brown_mushroom);
    private final GeneratorBushFeature field_177465_A = new GeneratorBushFeature(Blocks.red_mushroom);
    private final MapGenNetherBridge genNetherBridge = new MapGenNetherBridge();
    private final MapGenBase netherCaveGenerator = new MapGenCavesHell();
    double[] noiseData1;
    double[] noiseData2;
    double[] noiseData3;
    double[] noiseData4;
    double[] noiseData5;

    public ChunkProviderHell(World par0, boolean par1, long par2) {
        this.worldObj = par0;
        this.field_177466_i = par1;
        this.hellRNG = new Random(par2);
        this.netherNoiseGen1 = new NoiseGeneratorOctaves(this.hellRNG, 16);
        this.netherNoiseGen2 = new NoiseGeneratorOctaves(this.hellRNG, 16);
        this.netherNoiseGen3 = new NoiseGeneratorOctaves(this.hellRNG, 8);
        this.slowsandGravelNoiseGen = new NoiseGeneratorOctaves(this.hellRNG, 4);
        this.netherrackExculsivityNoiseGen = new NoiseGeneratorOctaves(this.hellRNG, 4);
        this.netherNoiseGen6 = new NoiseGeneratorOctaves(this.hellRNG, 10);
        this.netherNoiseGen7 = new NoiseGeneratorOctaves(this.hellRNG, 16);
        par0.setSeaLevel(63);
    }

    public void func_180515_a(int par0, int par1, ChunkPrimer par2) {
        byte var4 = 4;
        int var5 = this.worldObj.getSeaLevel() / 2 + 1;
        int var6 = var4 + 1;
        byte var7 = 17;
        int var8 = var4 + 1;
        this.noiseField = this.initializeNoiseField(this.noiseField, par0 * var4, 0, par1 * var4, var6, var7, var8);

        for (int var9 = 0; var9 < var4; var9++) {
            for (int var10 = 0; var10 < var4; var10++) {
                for (int var11 = 0; var11 < 16; var11++) {
                    double var12 = 0.125;
                    double var14 = this.noiseField[((var9 + 0) * var8 + var10 + 0) * var7 + var11 + 0];
                    double var16 = this.noiseField[((var9 + 0) * var8 + var10 + 1) * var7 + var11 + 0];
                    double var18 = this.noiseField[((var9 + 1) * var8 + var10 + 0) * var7 + var11 + 0];
                    double var20 = this.noiseField[((var9 + 1) * var8 + var10 + 1) * var7 + var11 + 0];
                    double var22 = (this.noiseField[((var9 + 0) * var8 + var10 + 0) * var7 + var11 + 1] - var14)
                        * var12;
                    double var24 = (this.noiseField[((var9 + 0) * var8 + var10 + 1) * var7 + var11 + 1] - var16)
                        * var12;
                    double var26 = (this.noiseField[((var9 + 1) * var8 + var10 + 0) * var7 + var11 + 1] - var18)
                        * var12;
                    double var28 = (this.noiseField[((var9 + 1) * var8 + var10 + 1) * var7 + var11 + 1] - var20)
                        * var12;

                    for (int var30 = 0; var30 < 8; var30++) {
                        double var31 = 0.25;
                        double var33 = var14;
                        double var35 = var16;
                        double var37 = (var18 - var14) * var31;
                        double var39 = (var20 - var16) * var31;

                        for (int var41 = 0; var41 < 4; var41++) {
                            double var42 = 0.25;
                            double var44 = var33;
                            double var46 = (var35 - var33) * var42;

                            for (int var48 = 0; var48 < 4; var48++) {
                                IBlockState var49 = null;
                                if (var11 * 8 + var30 < var5) {
                                    var49 = Blocks.lava.getDefaultState();
                                }

                                if (var44 > 0.0) {
                                    var49 = Blocks.netherrack.getDefaultState();
                                }

                                int var50 = var41 + var9 * 4;
                                int var51 = var30 + var11 * 8;
                                int var52 = var48 + var10 * 4;
                                par2.setBlockState(var50, var51, var52, var49);
                                var44 += var46;
                            }

                            var33 += var37;
                            var35 += var39;
                        }

                        var14 += var22;
                        var16 += var24;
                        var18 += var26;
                        var20 += var28;
                    }
                }
            }
        }
    }

    public void func_180516_b(int par0, int par1, ChunkPrimer par2) {
        int var4 = this.worldObj.getSeaLevel() + 1;
        double var5 = 0.03125;
        this.slowsandNoise = this.slowsandGravelNoiseGen
            .generateNoiseOctaves(this.slowsandNoise, par0 * 16, par1 * 16, 0, 16, 16, 1, var5, var5, 1.0);
        this.gravelNoise = this.slowsandGravelNoiseGen
            .generateNoiseOctaves(this.gravelNoise, par0 * 16, 109, par1 * 16, 16, 1, 16, var5, 1.0, var5);
        this.netherrackExclusivityNoise = this.netherrackExculsivityNoiseGen
            .generateNoiseOctaves(
                this.netherrackExclusivityNoise, par0 * 16, par1 * 16, 0, 16, 16, 1, var5 * 2.0, var5 * 2.0, var5 * 2.0
            );

        for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
                boolean var9 = this.slowsandNoise[var7 + var8 * 16] + this.hellRNG.nextDouble() * 0.2 > 0.0;
                boolean var10 = this.gravelNoise[var7 + var8 * 16] + this.hellRNG.nextDouble() * 0.2 > 0.0;
                int var11 = (int)(
                    this.netherrackExclusivityNoise[var7 + var8 * 16] / 3.0 + 3.0 + this.hellRNG.nextDouble() * 0.25
                );
                int var12 = -1;
                IBlockState var13 = Blocks.netherrack.getDefaultState();
                IBlockState var14 = Blocks.netherrack.getDefaultState();

                for (int var15 = 127; var15 >= 0; var15--) {
                    if (var15 < 127 - this.hellRNG.nextInt(5) && var15 > this.hellRNG.nextInt(5)) {
                        IBlockState var16 = par2.getBlockState(var8, var15, var7);
                        if (var16.getBlock() == null || var16.getBlock().getMaterial() == Material.air) {
                            var12 = -1;
                        } else if (var16.getBlock() == Blocks.netherrack) {
                            if (var12 == -1) {
                                if (var11 <= 0) {
                                    var13 = null;
                                    var14 = Blocks.netherrack.getDefaultState();
                                } else if (var15 >= var4 - 4 && var15 <= var4 + 1) {
                                    var13 = Blocks.netherrack.getDefaultState();
                                    var14 = Blocks.netherrack.getDefaultState();
                                    if (var10) {
                                        var13 = Blocks.gravel.getDefaultState();
                                        var14 = Blocks.netherrack.getDefaultState();
                                    }

                                    if (var9) {
                                        var13 = Blocks.soul_sand.getDefaultState();
                                        var14 = Blocks.soul_sand.getDefaultState();
                                    }
                                }

                                if (var15 < var4 && (var13 == null || var13.getBlock().getMaterial() == Material.air)) {
                                    var13 = Blocks.lava.getDefaultState();
                                }

                                var12 = var11;
                                if (var15 >= var4 - 1) {
                                    par2.setBlockState(var8, var15, var7, var13);
                                } else {
                                    par2.setBlockState(var8, var15, var7, var14);
                                }
                            } else if (var12 > 0) {
                                var12--;
                                par2.setBlockState(var8, var15, var7, var14);
                            }
                        }
                    } else {
                        par2.setBlockState(var8, var15, var7, Blocks.bedrock.getDefaultState());
                    }
                }
            }
        }
    }

    @Override
    public Chunk provideChunk(int par0, int par1) {
        this.hellRNG.setSeed(par0 * 341873128712L + par1 * 132897987541L);
        ChunkPrimer var3 = new ChunkPrimer();
        this.func_180515_a(par0, par1, var3);
        this.func_180516_b(par0, par1, var3);
        this.netherCaveGenerator.generate(this, this.worldObj, par0, par1, var3);
        if (this.field_177466_i) {
            this.genNetherBridge.generate(this, this.worldObj, par0, par1, var3);
        }

        Chunk var4 = new Chunk(this.worldObj, var3, par0, par1);
        BiomeGenBase[] var5 = this.worldObj
            .getWorldChunkManager()
            .loadBlockGeneratorData((BiomeGenBase[])null, par0 * 16, par1 * 16, 16, 16);
        byte[] var6 = var4.getBiomeArray();

        for (int var7 = 0; var7 < var6.length; var7++) {
            var6[var7] = (byte)var5[var7].biomeID;
        }

        var4.resetRelightChecks();
        return var4;
    }

    private double[] initializeNoiseField(double[] par0, int par1, int par2, int par3, int par4, int par5, int par6) {
        if (par0 == null) {
            par0 = new double[par4 * par5 * par6];
        }

        double var8 = 684.412;
        double var10 = 2053.236;
        this.noiseData4 = this.netherNoiseGen6
            .generateNoiseOctaves(this.noiseData4, par1, par2, par3, par4, 1, par6, 1.0, 0.0, 1.0);
        this.noiseData5 = this.netherNoiseGen7
            .generateNoiseOctaves(this.noiseData5, par1, par2, par3, par4, 1, par6, 100.0, 0.0, 100.0);
        this.noiseData1 = this.netherNoiseGen3
            .generateNoiseOctaves(
                this.noiseData1, par1, par2, par3, par4, par5, par6, var8 / 80.0, var10 / 60.0, var8 / 80.0
            );
        this.noiseData2 = this.netherNoiseGen1
            .generateNoiseOctaves(this.noiseData2, par1, par2, par3, par4, par5, par6, var8, var10, var8);
        this.noiseData3 = this.netherNoiseGen2
            .generateNoiseOctaves(this.noiseData3, par1, par2, par3, par4, par5, par6, var8, var10, var8);
        int var12 = 0;
        double[] var13 = new double[par5];

        for (int var14 = 0; var14 < par5; var14++) {
            var13[var14] = Math.cos(var14 * Math.PI * 6.0 / par5) * 2.0;
            double var15 = var14;
            if (var14 > par5 / 2) {
                var15 = par5 - 1 - var14;
            }

            if (var15 < 4.0) {
                var15 = 4.0 - var15;
                var13[var14] -= var15 * var15 * var15 * 10.0;
            }
        }

        for (int var31 = 0; var31 < par4; var31++) {
            for (int var33 = 0; var33 < par6; var33++) {
                double var16 = 0.0;

                for (int var18 = 0; var18 < par5; var18++) {
                    double var19 = 0.0;
                    double var21 = var13[var18];
                    double var23 = this.noiseData2[var12] / 512.0;
                    double var25 = this.noiseData3[var12] / 512.0;
                    double var27 = (this.noiseData1[var12] / 10.0 + 1.0) / 2.0;
                    if (var27 < 0.0) {
                        var19 = var23;
                    } else if (var27 > 1.0) {
                        var19 = var25;
                    } else {
                        var19 = var23 + (var25 - var23) * var27;
                    }

                    var19 -= var21;
                    if (var18 > par5 - 4) {
                        double var29 = (var18 - (par5 - 4)) / 3.0F;
                        var19 = var19 * (1.0 - var29) + -10.0 * var29;
                    }

                    if (var18 < var16) {
                        double var36 = (var16 - var18) / 4.0;
                        var36 = MathHelper.clamp_double(var36, 0.0, 1.0);
                        var19 = var19 * (1.0 - var36) + -10.0 * var36;
                    }

                    par0[var12] = var19;
                    var12++;
                }
            }
        }

        return par0;
    }

    @Override
    public boolean chunkExists(int par0, int par1) {
        return true;
    }

    @Override
    public void populate(IChunkProvider par0, int par1, int par2) {
        BlockFalling.fallInstantly = true;
        BlockPos var4 = new BlockPos(par1 * 16, 0, par2 * 16);
        ChunkCoordIntPair var5 = new ChunkCoordIntPair(par1, par2);
        this.genNetherBridge.generateStructure(this.worldObj, this.hellRNG, var5);

        for (int var6 = 0; var6 < 8; var6++) {
            this.field_177472_y
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(120) + 4, this.hellRNG.nextInt(16) + 8)
                );
        }

        for (int var7 = 0; var7 < this.hellRNG.nextInt(this.hellRNG.nextInt(10) + 1) + 1; var7++) {
            this.field_177470_t
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(120) + 4, this.hellRNG.nextInt(16) + 8)
                );
        }

        for (int var8 = 0; var8 < this.hellRNG.nextInt(this.hellRNG.nextInt(10) + 1); var8++) {
            this.field_177469_u
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(120) + 4, this.hellRNG.nextInt(16) + 8)
                );
        }

        for (int var9 = 0; var9 < 10; var9++) {
            this.field_177468_v
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(128), this.hellRNG.nextInt(16) + 8)
                );
        }

        if (this.hellRNG.nextBoolean()) {
            this.field_177471_z
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(128), this.hellRNG.nextInt(16) + 8)
                );
        }

        if (this.hellRNG.nextBoolean()) {
            this.field_177465_A
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16) + 8, this.hellRNG.nextInt(128), this.hellRNG.nextInt(16) + 8)
                );
        }

        for (int var10 = 0; var10 < 16; var10++) {
            this.field_177467_w
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16), this.hellRNG.nextInt(108) + 10, this.hellRNG.nextInt(16))
                );
        }

        for (int var11 = 0; var11 < 16; var11++) {
            this.field_177473_x
                .generate(
                    this.worldObj,
                    this.hellRNG,
                    var4.add(this.hellRNG.nextInt(16), this.hellRNG.nextInt(108) + 10, this.hellRNG.nextInt(16))
                );
        }

        BlockFalling.fallInstantly = false;
    }

    @Override
    public boolean populateChunk(IChunkProvider par0, Chunk par1, int par2, int par3) {
        return false;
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
        return "HellRandomLevelSource";
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1) {
        if (par0 == EnumCreatureType.MONSTER) {
            if (this.genNetherBridge.func_175795_b(par1)) {
                return this.genNetherBridge.getSpawnList();
            }

            if (this.genNetherBridge.isPositionInStructure(this.worldObj, par1)
                && this.worldObj.getBlockState(par1.down()).getBlock() == Blocks.nether_brick) {
                return this.genNetherBridge.getSpawnList();
            }
        }

        BiomeGenBase var3 = this.worldObj.getBiomeGenForCoords(par1);
        return var3.getSpawnableList(par0);
    }

    @Override
    public BlockPos getStrongholdGen(World par0, String par1, BlockPos par2) {
        return null;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    @Override
    public void recreateStructures(Chunk par0, int par1, int par2) {
        this.genNetherBridge.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
    }

    @Override
    public Chunk provideChunk(BlockPos par0) {
        return this.provideChunk(par0.getX() >> 4, par0.getZ() >> 4);
    }
}
