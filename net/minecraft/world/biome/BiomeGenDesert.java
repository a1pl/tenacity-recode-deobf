package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenDesertWells;

public class BiomeGenDesert extends BiomeGenBase {
    public BiomeGenDesert(int par0) {
        super(par0);
        this.spawnableCreatureList.clear();
        this.topBlock = Blocks.sand.getDefaultState();
        this.fillerBlock = Blocks.sand.getDefaultState();
        this.theBiomeDecorator.treesPerChunk = -999;
        this.theBiomeDecorator.deadBushPerChunk = 2;
        this.theBiomeDecorator.reedsPerChunk = 50;
        this.theBiomeDecorator.cactiPerChunk = 10;
        this.spawnableCreatureList.clear();
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        super.decorate(par0, par1, par2);
        if (par1.nextInt(1000) == 0) {
            int var4 = par1.nextInt(16) + 8;
            int var5 = par1.nextInt(16) + 8;
            BlockPos var6 = par0.getHeight(par2.add(var4, 0, var5)).up();
            new WorldGenDesertWells().generate(par0, par1, var6);
        }
    }
}
