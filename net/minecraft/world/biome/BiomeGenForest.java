package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenBigMushroom;
import net.minecraft.world.gen.feature.WorldGenCanopyTree;
import net.minecraft.world.gen.feature.WorldGenForest;

public class BiomeGenForest extends BiomeGenBase {
    private int field_150632_aF;
    protected static final WorldGenForest field_150629_aC = new WorldGenForest(false, true);
    protected static final WorldGenForest field_150630_aD = new WorldGenForest(false, false);
    protected static final WorldGenCanopyTree field_150631_aE = new WorldGenCanopyTree(false);

    public BiomeGenForest(int par0, int par1) {
        super(par0);
        this.field_150632_aF = par1;
        this.theBiomeDecorator.treesPerChunk = 10;
        this.theBiomeDecorator.grassPerChunk = 2;
        if (this.field_150632_aF == 1) {
            this.theBiomeDecorator.treesPerChunk = 6;
            this.theBiomeDecorator.flowersPerChunk = 100;
            this.theBiomeDecorator.grassPerChunk = 1;
        }

        this.setFillerBlockMetadata(5159473);
        this.setTemperatureRainfall(0.7F, 0.8F);
        if (this.field_150632_aF == 2) {
            this.field_150609_ah = 353825;
            this.color = 3175492;
            this.setTemperatureRainfall(0.6F, 0.6F);
        }

        if (this.field_150632_aF == 0) {
            this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityWolf.class, 5, 4, 4));
        }

        if (this.field_150632_aF == 3) {
            this.theBiomeDecorator.treesPerChunk = -999;
        }
    }

    @Override
    protected BiomeGenBase func_150557_a(int par0, boolean par1) {
        if (this.field_150632_aF == 2) {
            this.field_150609_ah = 353825;
            this.color = par0;
            if (par1) {
                this.field_150609_ah = (this.field_150609_ah & 16711422) >> 1;
            }

            return this;
        } else {
            return super.func_150557_a(par0, par1);
        }
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random par0) {
        return this.field_150632_aF == 3 && par0.nextInt(3) > 0
            ? field_150631_aE
            : (this.field_150632_aF != 2 && par0.nextInt(5) != 0 ? this.worldGeneratorTrees : field_150630_aD);
    }

    @Override
    public BlockFlower.EnumFlowerType pickRandomFlower(Random par0, BlockPos par1) {
        if (this.field_150632_aF == 1) {
            double var3 = MathHelper.clamp_double(
                (1.0 + GRASS_COLOR_NOISE.func_151601_a(par1.getX() / 48.0, par1.getZ() / 48.0)) / 2.0, 0.0, 0.9999
            );
            BlockFlower.EnumFlowerType var5 = BlockFlower.EnumFlowerType.values()[(int)(
                var3 * BlockFlower.EnumFlowerType.values().length
            )];
            return var5 == BlockFlower.EnumFlowerType.BLUE_ORCHID ? BlockFlower.EnumFlowerType.POPPY : var5;
        } else {
            return super.pickRandomFlower(par0, par1);
        }
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        if (this.field_150632_aF == 3) {
            for (int var4 = 0; var4 < 4; var4++) {
                for (int var5 = 0; var5 < 4; var5++) {
                    int var6 = var4 * 4 + 1 + 8 + par1.nextInt(3);
                    int var7 = var5 * 4 + 1 + 8 + par1.nextInt(3);
                    BlockPos var8 = par0.getHeight(par2.add(var6, 0, var7));
                    if (par1.nextInt(20) == 0) {
                        WorldGenBigMushroom var9 = new WorldGenBigMushroom();
                        var9.generate(par0, par1, var8);
                    } else {
                        WorldGenAbstractTree var16 = this.genBigTreeChance(par1);
                        var16.func_175904_e();
                        if (var16.generate(par0, par1, var8)) {
                            var16.func_180711_a(par0, par1, var8);
                        }
                    }
                }
            }
        }

        int var11 = par1.nextInt(5) - 3;
        if (this.field_150632_aF == 1) {
            var11 += 2;
        }

        for (int var12 = 0; var12 < var11; var12++) {
            int var13 = par1.nextInt(3);
            if (var13 == 0) {
                DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.SYRINGA);
            } else if (var13 == 1) {
                DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.ROSE);
            } else if (var13 == 2) {
                DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.PAEONIA);
            }

            for (int var14 = 0; var14 < 5; var14++) {
                int var15 = par1.nextInt(16) + 8;
                int var17 = par1.nextInt(16) + 8;
                int var10 = par1.nextInt(par0.getHeight(par2.add(var15, 0, var17)).getY() + 32);
                if (DOUBLE_PLANT_GENERATOR.generate(
                    par0, par1, new BlockPos(par2.getX() + var15, var10, par2.getZ() + var17)
                )) {
                    break;
                }
            }
        }

        super.decorate(par0, par1, par2);
    }

    @Override
    public int getGrassColorAtPos(BlockPos par0) {
        int var2 = super.getGrassColorAtPos(par0);
        return this.field_150632_aF == 3 ? (var2 & 16711422) + 2634762 >> 1 : var2;
    }

    @Override
    protected BiomeGenBase createMutatedBiome(int par0) {
        if (this.biomeID == BiomeGenBase.forest.biomeID) {
            BiomeGenForest var2 = new BiomeGenForest(par0, 1);
            var2.setHeight(new BiomeGenBase.Height(this.minHeight, this.maxHeight + 0.2F));
            var2.setBiomeName("Flower Forest");
            var2.func_150557_a(6976549, true);
            var2.setFillerBlockMetadata(8233509);
            return var2;
        } else {
            return this.biomeID != BiomeGenBase.birchForest.biomeID
                    && this.biomeID != BiomeGenBase.birchForestHills.biomeID
                ? new BiomeGenMutated(par0, this) {
                    @Override
                    public void decorate(World par0, Random par1, BlockPos par2) {
                        this.baseBiome.decorate(par0, par1, par2);
                    }
                }
                : new BiomeGenMutated(par0, this) {
                    @Override
                    public WorldGenAbstractTree genBigTreeChance(Random par0) {
                        return par0.nextBoolean() ? BiomeGenForest.field_150629_aC : BiomeGenForest.field_150630_aD;
                    }
                };
        }
    }
}
