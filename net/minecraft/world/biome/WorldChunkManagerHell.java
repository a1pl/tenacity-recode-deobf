package net.minecraft.world.biome;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.util.BlockPos;

public class WorldChunkManagerHell extends WorldChunkManager {
    private BiomeGenBase biomeGenerator;
    private float rainfall;

    public WorldChunkManagerHell(BiomeGenBase par0, float par1) {
        this.biomeGenerator = par0;
        this.rainfall = par1;
    }

    @Override
    public BiomeGenBase getBiomeGenerator(BlockPos par0) {
        return this.biomeGenerator;
    }

    @Override
    public BiomeGenBase[] getBiomesForGeneration(BiomeGenBase[] par0, int par1, int par2, int par3, int par4) {
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new BiomeGenBase[par3 * par4];
        }

        Arrays.fill(par0, 0, par3 * par4, this.biomeGenerator);
        return par0;
    }

    @Override
    public float[] getRainfall(float[] par0, int par1, int par2, int par3, int par4) {
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new float[par3 * par4];
        }

        Arrays.fill(par0, 0, par3 * par4, this.rainfall);
        return par0;
    }

    @Override
    public BiomeGenBase[] loadBlockGeneratorData(BiomeGenBase[] par0, int par1, int par2, int par3, int par4) {
        if (par0 == null || par0.length < par3 * par4) {
            par0 = new BiomeGenBase[par3 * par4];
        }

        Arrays.fill(par0, 0, par3 * par4, this.biomeGenerator);
        return par0;
    }

    @Override
    public BiomeGenBase[] getBiomeGenAt(BiomeGenBase[] par0, int par1, int par2, int par3, int par4, boolean par5) {
        return this.loadBlockGeneratorData(par0, par1, par2, par3, par4);
    }

    @Override
    public BlockPos findBiomePosition(int par0, int par1, int par2, List<BiomeGenBase> par3, Random par4) {
        return par3.contains(this.biomeGenerator)
            ? new BlockPos(par0 - par2 + par4.nextInt(par2 * 2 + 1), 0, par1 - par2 + par4.nextInt(par2 * 2 + 1))
            : null;
    }

    @Override
    public boolean areBiomesViable(int par0, int par1, int par2, List<BiomeGenBase> par3) {
        return par3.contains(this.biomeGenerator);
    }
}
