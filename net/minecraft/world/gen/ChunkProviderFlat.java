package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureOceanMonument;

public class ChunkProviderFlat implements IChunkProvider {
    private World worldObj;
    private Random random;
    private final IBlockState[] cachedBlockIDs = new IBlockState[256];
    private final FlatGeneratorInfo flatWorldGenInfo;
    private final List<MapGenStructure> structureGenerators = Lists.newArrayList();
    private final boolean hasDecoration;
    private final boolean hasDungeons;
    private WorldGenLakes waterLakeGenerator;
    private WorldGenLakes lavaLakeGenerator;

    public ChunkProviderFlat(World par0, long par1, boolean par2, String par3) {
        this.worldObj = par0;
        this.random = new Random(par1);
        this.flatWorldGenInfo = FlatGeneratorInfo.createFlatGeneratorFromString(par3);
        if (par3) {
            Map var6 = this.flatWorldGenInfo.getWorldFeatures();
            if (var6.containsKey("village")) {
                Map var7 = (Map)var6.get("village");
                if (!var7.containsKey("size")) {
                    var7.put("size", "1");
                }

                this.structureGenerators.add(new MapGenVillage(var7));
            }

            if (var6.containsKey("biome_1")) {
                this.structureGenerators.add(new MapGenScatteredFeature((Map<String, String>)var6.get("biome_1")));
            }

            if (var6.containsKey("mineshaft")) {
                this.structureGenerators.add(new MapGenMineshaft((Map<String, String>)var6.get("mineshaft")));
            }

            if (var6.containsKey("stronghold")) {
                this.structureGenerators.add(new MapGenStronghold((Map<String, String>)var6.get("stronghold")));
            }

            if (var6.containsKey("oceanmonument")) {
                this.structureGenerators
                    .add(new StructureOceanMonument((Map<String, String>)var6.get("oceanmonument")));
            }
        }

        if (this.flatWorldGenInfo.getWorldFeatures().containsKey("lake")) {
            this.waterLakeGenerator = new WorldGenLakes(Blocks.water);
        }

        if (this.flatWorldGenInfo.getWorldFeatures().containsKey("lava_lake")) {
            this.lavaLakeGenerator = new WorldGenLakes(Blocks.lava);
        }

        this.hasDungeons = this.flatWorldGenInfo.getWorldFeatures().containsKey("dungeon");
        int var13 = 0;
        int var14 = 0;
        boolean var8 = true;

        for (FlatLayerInfo var10 : this.flatWorldGenInfo.getFlatLayers()) {
            for (int var11 = var10.getMinY(); var11 < var10.getMinY() + var10.getLayerCount(); var11++) {
                IBlockState var12 = var10.getLayerMaterial();
                if (var12.getBlock() != Blocks.air) {
                    var8 = false;
                    this.cachedBlockIDs[var11] = var12;
                }
            }

            if (var10.getLayerMaterial().getBlock() == Blocks.air) {
                var14 += var10.getLayerCount();
            } else {
                var13 += var10.getLayerCount() + var14;
                var14 = 0;
            }
        }

        par0.setSeaLevel(var13);
        this.hasDecoration = var8 ? false : this.flatWorldGenInfo.getWorldFeatures().containsKey("decoration");
    }

    @Override
    public Chunk provideChunk(int par0, int par1) {
        ChunkPrimer var3 = new ChunkPrimer();

        for (int var4 = 0; var4 < this.cachedBlockIDs.length; var4++) {
            IBlockState var5 = this.cachedBlockIDs[var4];
            if (var5 != null) {
                for (int var6 = 0; var6 < 16; var6++) {
                    for (int var7 = 0; var7 < 16; var7++) {
                        var3.setBlockState(var6, var4, var7, var5);
                    }
                }
            }
        }

        for (MapGenBase var10 : this.structureGenerators) {
            var10.generate(this, this.worldObj, par0, par1, var3);
        }

        Chunk var9 = new Chunk(this.worldObj, var3, par0, par1);
        BiomeGenBase[] var11 = this.worldObj
            .getWorldChunkManager()
            .loadBlockGeneratorData((BiomeGenBase[])null, par0 * 16, par1 * 16, 16, 16);
        byte[] var12 = var9.getBiomeArray();

        for (int var13 = 0; var13 < var12.length; var13++) {
            var12[var13] = (byte)var11[var13].biomeID;
        }

        var9.generateSkylightMap();
        return var9;
    }

    @Override
    public boolean chunkExists(int par0, int par1) {
        return true;
    }

    @Override
    public void populate(IChunkProvider par0, int par1, int par2) {
        int var4 = par1 * 16;
        int var5 = par2 * 16;
        BlockPos var6 = new BlockPos(var4, 0, var5);
        BiomeGenBase var7 = this.worldObj.getBiomeGenForCoords(new BlockPos(var4 + 16, 0, var5 + 16));
        boolean var8 = false;
        this.random.setSeed(this.worldObj.getSeed());
        long var9 = this.random.nextLong() / 2L * 2L + 1L;
        long var11 = this.random.nextLong() / 2L * 2L + 1L;
        this.random.setSeed(par1 * var9 + par2 * var11 ^ this.worldObj.getSeed());
        ChunkCoordIntPair var13 = new ChunkCoordIntPair(par1, par2);

        for (MapGenStructure var15 : this.structureGenerators) {
            boolean var16 = var15.generateStructure(this.worldObj, this.random, var13);
            if (var15 instanceof MapGenVillage) {
                var8 |= var16;
            }
        }

        if (this.waterLakeGenerator != null && !var8 && this.random.nextInt(4) == 0) {
            this.waterLakeGenerator
                .generate(
                    this.worldObj,
                    this.random,
                    var6.add(this.random.nextInt(16) + 8, this.random.nextInt(256), this.random.nextInt(16) + 8)
                );
        }

        if (this.lavaLakeGenerator != null && !var8 && this.random.nextInt(8) == 0) {
            BlockPos var17 = var6.add(
                this.random.nextInt(16) + 8,
                this.random.nextInt(this.random.nextInt(248) + 8),
                this.random.nextInt(16) + 8
            );
            if (var17.getY() < this.worldObj.getSeaLevel() || this.random.nextInt(10) == 0) {
                this.lavaLakeGenerator.generate(this.worldObj, this.random, var17);
            }
        }

        if (this.hasDungeons) {
            for (int var18 = 0; var18 < 8; var18++) {
                new WorldGenDungeons()
                    .generate(
                        this.worldObj,
                        this.random,
                        var6.add(this.random.nextInt(16) + 8, this.random.nextInt(256), this.random.nextInt(16) + 8)
                    );
            }
        }

        if (this.hasDecoration) {
            var7.decorate(this.worldObj, this.random, var6);
        }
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
        return "FlatLevelSource";
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1) {
        BiomeGenBase var3 = this.worldObj.getBiomeGenForCoords(par1);
        return var3.getSpawnableList(par0);
    }

    @Override
    public BlockPos getStrongholdGen(World par0, String par1, BlockPos par2) {
        if ("Stronghold".equals(par1)) {
            for (MapGenStructure var5 : this.structureGenerators) {
                if (var5 instanceof MapGenStronghold) {
                    return var5.getClosestStrongholdPos(par0, par2);
                }
            }
        }

        return null;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    @Override
    public void recreateStructures(Chunk par0, int par1, int par2) {
        for (MapGenStructure var5 : this.structureGenerators) {
            var5.generate(this, this.worldObj, par1, par2, (ChunkPrimer)null);
        }
    }

    @Override
    public Chunk provideChunk(BlockPos par0) {
        return this.provideChunk(par0.getX() >> 4, par0.getZ() >> 4);
    }
}
