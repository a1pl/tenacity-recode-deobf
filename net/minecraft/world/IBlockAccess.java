package net.minecraft.world;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.biome.BiomeGenBase;

public interface IBlockAccess {
    TileEntity getTileEntity(BlockPos par0);

    int getCombinedLight(BlockPos par0, int par1);

    IBlockState getBlockState(BlockPos par0);

    boolean isAirBlock(BlockPos par0);

    BiomeGenBase getBiomeGenForCoords(BlockPos par0);

    boolean extendedLevelsInChunkCache();

    int getStrongPower(BlockPos par0, EnumFacing par1);

    WorldType getWorldType();
}
