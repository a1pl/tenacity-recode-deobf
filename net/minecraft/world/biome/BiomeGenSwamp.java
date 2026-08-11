package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.material.Material;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class BiomeGenSwamp extends BiomeGenBase {
    protected BiomeGenSwamp(int par0) {
        super(par0);
        this.theBiomeDecorator.treesPerChunk = 2;
        this.theBiomeDecorator.flowersPerChunk = 1;
        this.theBiomeDecorator.deadBushPerChunk = 1;
        this.theBiomeDecorator.mushroomsPerChunk = 8;
        this.theBiomeDecorator.reedsPerChunk = 10;
        this.theBiomeDecorator.clayPerChunk = 1;
        this.theBiomeDecorator.waterlilyPerChunk = 4;
        this.theBiomeDecorator.sandPerChunk2 = 0;
        this.theBiomeDecorator.sandPerChunk = 0;
        this.theBiomeDecorator.grassPerChunk = 5;
        this.waterColorMultiplier = 14745518;
        this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntitySlime.class, 1, 1, 1));
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return this.worldGeneratorSwamp;
    }

    @Override
    public int getGrassColorAtPos(BlockPos par0) {
        double var2 = GRASS_COLOR_NOISE.func_151601_a(par0.getX() * 0.0225, par0.getZ() * 0.0225);
        return var2 < -0.1 ? 5011004 : 6975545;
    }

    @Override
    public int getFoliageColorAtPos(BlockPos par0) {
        return 6975545;
    }

    @Override
    public BlockFlower.EnumFlowerType pickRandomFlower(Random par0, BlockPos par1) {
        return BlockFlower.EnumFlowerType.BLUE_ORCHID;
    }

    @Override
    public void genTerrainBlocks(World par0, Random par1, ChunkPrimer par2, int par3, int par4, double par5) {
        double var8 = GRASS_COLOR_NOISE.func_151601_a(par3 * 0.25, par4 * 0.25);
        if (var8 > 0.0) {
            int var10 = par3 & 15;
            int var11 = par4 & 15;

            for (int var12 = 255; var12 >= 0; var12--) {
                if (par2.getBlockState(var11, var12, var10).getBlock().getMaterial() != Material.air) {
                    if (var12 == 62 && par2.getBlockState(var11, var12, var10).getBlock() != Blocks.water) {
                        par2.setBlockState(var11, var12, var10, Blocks.water.getDefaultState());
                        if (var8 < 0.12) {
                            par2.setBlockState(var11, var12 + 1, var10, Blocks.waterlily.getDefaultState());
                        }
                    }
                    break;
                }
            }
        }

        this.generateBiomeTerrain(par0, par1, par2, par3, par4, par5);
    }
}
