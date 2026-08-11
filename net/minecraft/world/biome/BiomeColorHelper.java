package net.minecraft.world.biome;

import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;

public class BiomeColorHelper {
    private static final BiomeColorHelper.ColorResolver GRASS_COLOR = new BiomeColorHelper.ColorResolver() {
        @Override
        public int getColorAtPos(BiomeGenBase par0, BlockPos par1) {
            return par0.getGrassColorAtPos(par1);
        }
    };
    private static final BiomeColorHelper.ColorResolver FOLIAGE_COLOR = new BiomeColorHelper.ColorResolver() {
        @Override
        public int getColorAtPos(BiomeGenBase par0, BlockPos par1) {
            return par0.getFoliageColorAtPos(par1);
        }
    };
    private static final BiomeColorHelper.ColorResolver WATER_COLOR_MULTIPLIER = new BiomeColorHelper.ColorResolver() {
        @Override
        public int getColorAtPos(BiomeGenBase par0, BlockPos par1) {
            return par0.waterColorMultiplier;
        }
    };

    private static int getColorAtPos(IBlockAccess par0, BlockPos par1, BiomeColorHelper.ColorResolver par2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;

        for (BlockPos.MutableBlockPos var7 : BlockPos.getAllInBoxMutable(par1.add(-1, 0, -1), par1.add(1, 0, 1))) {
            int var8 = par2.getColorAtPos(par0.getBiomeGenForCoords(var7), var7);
            var3 += (var8 & 0xFF0000) >> 16;
            var4 += (var8 & 0xFF00) >> 8;
            var5 += var8 & 0xFF;
        }

        return (var3 / 9 & 0xFF) << 16 | (var4 / 9 & 0xFF) << 8 | var5 / 9 & 0xFF;
    }

    public static int getGrassColorAtPos(IBlockAccess par0, BlockPos par1) {
        return getColorAtPos(par0, par1, GRASS_COLOR);
    }

    public static int getFoliageColorAtPos(IBlockAccess par0, BlockPos par1) {
        return getColorAtPos(par0, par1, FOLIAGE_COLOR);
    }

    public static int getWaterColorAtPos(IBlockAccess par0, BlockPos par1) {
        return getColorAtPos(par0, par1, WATER_COLOR_MULTIPLIER);
    }

    interface ColorResolver {
        int getColorAtPos(BiomeGenBase par0, BlockPos par1);
    }
}
