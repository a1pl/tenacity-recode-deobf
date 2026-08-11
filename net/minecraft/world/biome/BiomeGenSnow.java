package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenIcePath;
import net.minecraft.world.gen.feature.WorldGenIceSpike;
import net.minecraft.world.gen.feature.WorldGenTaiga2;

public class BiomeGenSnow extends BiomeGenBase {
    private boolean field_150615_aC;
    private WorldGenIceSpike field_150616_aD = new WorldGenIceSpike();
    private WorldGenIcePath field_150617_aE = new WorldGenIcePath(4);

    public BiomeGenSnow(int par0, boolean par1) {
        super(par0);
        this.field_150615_aC = par1;
        if (par1) {
            this.topBlock = Blocks.snow.getDefaultState();
        }

        this.spawnableCreatureList.clear();
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        if (this.field_150615_aC) {
            for (int var4 = 0; var4 < 3; var4++) {
                int var5 = par1.nextInt(16) + 8;
                int var6 = par1.nextInt(16) + 8;
                this.field_150616_aD.generate(par0, par1, par0.getHeight(par2.add(var5, 0, var6)));
            }

            for (int var7 = 0; var7 < 2; var7++) {
                int var8 = par1.nextInt(16) + 8;
                int var9 = par1.nextInt(16) + 8;
                this.field_150617_aE.generate(par0, par1, par0.getHeight(par2.add(var8, 0, var9)));
            }
        }

        super.decorate(par0, par1, par2);
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return new WorldGenTaiga2(false);
    }

    @Override
    protected BiomeGenBase createMutatedBiome(int par0) {
        BiomeGenBase var2 = new BiomeGenSnow(par0, true)
            .func_150557_a(13828095, true)
            .setBiomeName(this.biomeName + " Spikes")
            .setEnableSnow()
            .setTemperatureRainfall(0.0F, 0.5F)
            .setHeight(new BiomeGenBase.Height(this.minHeight + 0.1F, this.maxHeight + 0.1F));
        var2.minHeight = this.minHeight + 0.3F;
        var2.maxHeight = this.maxHeight + 0.4F;
        return var2;
    }
}
