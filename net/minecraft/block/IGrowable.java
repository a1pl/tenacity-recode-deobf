package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public interface IGrowable {
    boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3);

    boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3);

    void grow(World par0, Random par1, BlockPos par2, IBlockState par3);
}
