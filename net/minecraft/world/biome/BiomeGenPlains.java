package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BiomeGenPlains extends BiomeGenBase {
    protected boolean field_150628_aC;

    protected BiomeGenPlains(int par0) {
        super(par0);
        this.setTemperatureRainfall(0.8F, 0.4F);
        this.setHeight(height_LowPlains);
        this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityHorse.class, 5, 2, 6));
        this.theBiomeDecorator.treesPerChunk = -999;
        this.theBiomeDecorator.flowersPerChunk = 4;
        this.theBiomeDecorator.grassPerChunk = 10;
    }

    @Override
    public BlockFlower.EnumFlowerType pickRandomFlower(Random par0, BlockPos par1) {
        double var3 = GRASS_COLOR_NOISE.func_151601_a(par1.getX() / 200.0, par1.getZ() / 200.0);
        if (var3 < -0.8) {
            int var6 = par0.nextInt(4);
            switch (var6) {
                case 0:
                    return BlockFlower.EnumFlowerType.ORANGE_TULIP;
                case 1:
                    return BlockFlower.EnumFlowerType.RED_TULIP;
                case 2:
                    return BlockFlower.EnumFlowerType.PINK_TULIP;
                case 3:
                default:
                    return BlockFlower.EnumFlowerType.WHITE_TULIP;
            }
        } else if (par0.nextInt(3) > 0) {
            int var5 = par0.nextInt(3);
            return var5 == 0
                ? BlockFlower.EnumFlowerType.POPPY
                : (var5 == 1 ? BlockFlower.EnumFlowerType.HOUSTONIA : BlockFlower.EnumFlowerType.OXEYE_DAISY);
        } else {
            return BlockFlower.EnumFlowerType.DANDELION;
        }
    }

    @Override
    public void decorate(World par0, Random par1, BlockPos par2) {
        double var4 = GRASS_COLOR_NOISE.func_151601_a((par2.getX() + 8) / 200.0, (par2.getZ() + 8) / 200.0);
        if (var4 < -0.8) {
            this.theBiomeDecorator.flowersPerChunk = 15;
            this.theBiomeDecorator.grassPerChunk = 5;
        } else {
            this.theBiomeDecorator.flowersPerChunk = 4;
            this.theBiomeDecorator.grassPerChunk = 10;
            DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.GRASS);

            for (int var6 = 0; var6 < 7; var6++) {
                int var7 = par1.nextInt(16) + 8;
                int var8 = par1.nextInt(16) + 8;
                int var9 = par1.nextInt(par0.getHeight(par2.add(var7, 0, var8)).getY() + 32);
                DOUBLE_PLANT_GENERATOR.generate(par0, par1, par2.add(var7, var9, var8));
            }
        }

        if (this.field_150628_aC) {
            DOUBLE_PLANT_GENERATOR.setPlantType(BlockDoublePlant.EnumPlantType.SUNFLOWER);

            for (int var10 = 0; var10 < 10; var10++) {
                int var11 = par1.nextInt(16) + 8;
                int var12 = par1.nextInt(16) + 8;
                int var13 = par1.nextInt(par0.getHeight(par2.add(var11, 0, var12)).getY() + 32);
                DOUBLE_PLANT_GENERATOR.generate(par0, par1, par2.add(var11, var13, var12));
            }
        }

        super.decorate(par0, par1, par2);
    }

    @Override
    protected BiomeGenBase createMutatedBiome(int par0) {
        BiomeGenPlains var2 = new BiomeGenPlains(par0);
        var2.setBiomeName("Sunflower Plains");
        var2.field_150628_aC = true;
        var2.setColor(9286496);
        var2.field_150609_ah = 14273354;
        return var2;
    }
}
