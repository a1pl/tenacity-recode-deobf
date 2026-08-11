package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeGenHills extends BiomeGenBase {
    private WorldGenerator theWorldGenerator = new WorldGenMinable(
        Blocks.monster_egg.getDefaultState().withProperty(BlockSilverfish.VARIANT, BlockSilverfish.EnumType.STONE), 9
    );
    private WorldGenTaiga2 field_150634_aD = new WorldGenTaiga2(false);
    private int field_150635_aE = 0;
    private int field_150636_aF = 1;
    private int field_150637_aG = 2;
    private int field_150638_aH = this.field_150635_aE;

    protected BiomeGenHills(int par0, boolean par1) {
        super(par0);
        if (par1) {
            this.theBiomeDecorator.treesPerChunk = 3;
            this.field_150638_aH = this.field_150636_aF;
        }
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return par0.nextInt(3) > 0 ? this.field_150634_aD : super.genBigTreeChance(par0);
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        super.decorate(par0, par1, par2);
        int var4 = 3 + par1.nextInt(6);

        for (int var5 = 0; var5 < var4; var5++) {
            int var6 = par1.nextInt(16);
            int var7 = par1.nextInt(28) + 4;
            int var8 = par1.nextInt(16);
            BlockPos var9 = par2.add(var6, var7, var8);
            if (par0.getBlockState(var9).getBlock() == Blocks.stone) {
                par0.setBlockState(var9, Blocks.emerald_ore.getDefaultState(), 2);
            }
        }

        for (int var10 = 0; var10 < 7; var10++) {
            int var11 = par1.nextInt(16);
            int var12 = par1.nextInt(64);
            int var13 = par1.nextInt(16);
            this.theWorldGenerator.generate(par0, par1, par2.add(var11, var12, var13));
        }
    }

    @Override
    public void genTerrainBlocks(World par0, Random par1, ChunkPrimer par2, int par3, int par4, double par5) {
        this.topBlock = Blocks.grass.getDefaultState();
        this.fillerBlock = Blocks.dirt.getDefaultState();
        if ((par5 < -1.0 || par5 > 2.0) && this.field_150638_aH == this.field_150637_aG) {
            this.topBlock = Blocks.gravel.getDefaultState();
            this.fillerBlock = Blocks.gravel.getDefaultState();
        } else if (par5 > 1.0 && this.field_150638_aH != this.field_150636_aF) {
            this.topBlock = Blocks.stone.getDefaultState();
            this.fillerBlock = Blocks.stone.getDefaultState();
        }

        this.generateBiomeTerrain(par0, par1, par2, par3, par4, par5);
    }

    private BiomeGenHills mutateHills(BiomeGenBase par0) {
        this.field_150638_aH = this.field_150637_aG;
        this.func_150557_a(par0.color, true);
        this.setBiomeName(par0.biomeName + " M");
        this.setHeight(new BiomeGenBase.Height(par0.minHeight, par0.maxHeight));
        this.setTemperatureRainfall(par0.temperature, par0.rainfall);
        return this;
    }

    @Override
    protected BiomeGenBase createMutatedBiome(int par0) {
        return new BiomeGenHills(par0, false).mutateHills(this);
    }
}
