package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;

public class BiomeGenSavanna extends BiomeGenBase {
    private static final WorldGenSavannaTree field_150627_aC = new WorldGenSavannaTree(false);

    protected BiomeGenSavanna(int par0) {
        super(par0);
        this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityHorse.class, 1, 2, 6));
        this.theBiomeDecorator.treesPerChunk = 1;
        this.theBiomeDecorator.flowersPerChunk = 4;
        this.theBiomeDecorator.grassPerChunk = 20;
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return par0.nextInt(5) > 0 ? field_150627_aC : this.worldGeneratorTrees;
    }

    @Override
    protected BiomeGenBase createMutatedBiome(int par0) {
        BiomeGenSavanna.Mutated var2 = new BiomeGenSavanna.Mutated(par0, this);
        var2.temperature = (this.temperature + 1.0F) * 0.5F;
        var2.minHeight = this.minHeight * 0.5F + 0.3F;
        var2.maxHeight = this.maxHeight * 0.5F + 1.2F;
        return var2;
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.GRASS);

        for (int var4 = 0; var4 < 7; var4++) {
            int var5 = par1.nextInt(16) + 8;
            int var6 = par1.nextInt(16) + 8;
            int var7 = par1.nextInt(par0.getHeight(par2.add(var5, 0, var6)).getY() + 32);
            DOUBLE_PLANT_GENERATOR.generate(par0, par1, par2.add(var5, var7, var6));
        }

        super.decorate(par0, par1, par2);
    }

    public static class Mutated extends BiomeGenMutated {
        public Mutated(int par0, BiomeGenBase par1) {
            super(par0, par1);
            this.theBiomeDecorator.treesPerChunk = 2;
            this.theBiomeDecorator.flowersPerChunk = 2;
            this.theBiomeDecorator.grassPerChunk = 5;
        }

        @Override
        public void genTerrainBlocks(World par0, Random par1, ChunkPrimer par2, int par3, int par4, double par5) {
            this.topBlock = Blocks.grass.getDefaultState();
            this.fillerBlock = Blocks.dirt.getDefaultState();
            if (par5 > 1.75) {
                this.topBlock = Blocks.stone.getDefaultState();
                this.fillerBlock = Blocks.stone.getDefaultState();
            } else if (par5 > -0.5) {
                this.topBlock = Blocks.dirt
                    .getDefaultState()
                    .withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.COARSE_DIRT);
            }

            this.generateBiomeTerrain(par0, par1, par2, par3, par4, par5);
        }

        @Override
        public void decorate(World par0, Random par1, BlockPos par2) {
            this.theBiomeDecorator.decorate(par0, par1, this, par2);
        }
    }
}
