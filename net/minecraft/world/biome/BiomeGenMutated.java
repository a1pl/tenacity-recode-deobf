package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class BiomeGenMutated extends BiomeGenBase {
    protected BiomeGenBase baseBiome;

    public BiomeGenMutated(int par0, BiomeGenBase par1) {
        super(par0);
        this.baseBiome = par1;
        this.func_150557_a(par1.color, true);
        this.biomeName = par1.biomeName + " M";
        this.topBlock = par1.topBlock;
        this.fillerBlock = par1.fillerBlock;
        this.fillerBlockMetadata = par1.fillerBlockMetadata;
        this.minHeight = par1.minHeight;
        this.maxHeight = par1.maxHeight;
        this.temperature = par1.temperature;
        this.rainfall = par1.rainfall;
        this.waterColorMultiplier = par1.waterColorMultiplier;
        this.enableSnow = par1.enableSnow;
        this.enableRain = par1.enableRain;
        this.spawnableCreatureList = Lists.newArrayList(par1.spawnableCreatureList);
        this.spawnableMonsterList = Lists.newArrayList(par1.spawnableMonsterList);
        this.spawnableCaveCreatureList = Lists.newArrayList(par1.spawnableCaveCreatureList);
        this.spawnableWaterCreatureList = Lists.newArrayList(par1.spawnableWaterCreatureList);
        this.temperature = par1.temperature;
        this.rainfall = par1.rainfall;
        this.minHeight = par1.minHeight + 0.1F;
        this.maxHeight = par1.maxHeight + 0.2F;
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        this.baseBiome.theBiomeDecorator.decorate(par0, par1, this, par2);
    }

    @Override
    public void genTerrainBlocks(World par0, Random par1, ChunkPrimer par2, int par3, int par4, double par5) {
        this.baseBiome.genTerrainBlocks(par0, par1, par2, par3, par4, par5);
    }

    @Override
    public float getSpawningChance() {
        return this.baseBiome.getSpawningChance();
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return this.baseBiome.genBigTreeChance(par0);
    }

    @Override
    public int getFoliageColorAtPos(BlockPos par0) {
        return this.baseBiome.getFoliageColorAtPos(par0);
    }

    @Override
    public int getGrassColorAtPos(BlockPos par0) {
        return this.baseBiome.getGrassColorAtPos(par0);
    }

    @Override
    public Class<? extends BiomeGenBase> getBiomeClass() {
        return this.baseBiome.getBiomeClass();
    }

    @Override
    public boolean isEqualTo(BiomeGenBase par0) {
        return this.baseBiome.isEqualTo(par0);
    }

    @Override
    public BiomeGenBase.TempCategory getTempCategory() {
        return this.baseBiome.getTempCategory();
    }
}
