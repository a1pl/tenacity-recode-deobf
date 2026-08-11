package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;

public class BiomeGenOcean extends BiomeGenBase {
    public BiomeGenOcean(int par0) {
        super(par0);
        this.spawnableCreatureList.clear();
    }

    @Override
    public BiomeGenBase.TempCategory getTempCategory() {
        return BiomeGenBase.TempCategory.OCEAN;
    }

    @Override
    public void genTerrainBlocks(World par0, Random par1, ChunkPrimer par2, int par3, int par4, double par5) {
        super.genTerrainBlocks(par0, par1, par2, par3, par4, par5);
    }
}
