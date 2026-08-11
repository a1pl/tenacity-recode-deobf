package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenVines extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        while (par2.getY() < 128) {
            if (par0.isAirBlock(par2)) {
                for (EnumFacing var7 : EnumFacing.Plane.HORIZONTAL.facings()) {
                    if (Blocks.vine.canPlaceBlockOnSide(par0, par2, var7)) {
                        IBlockState var8 = Blocks.vine
                            .getDefaultState()
                            .withProperty(BlockVine.NORTH, var7 == EnumFacing.NORTH)
                            .withProperty(BlockVine.EAST, var7 == EnumFacing.EAST)
                            .withProperty(BlockVine.SOUTH, var7 == EnumFacing.SOUTH)
                            .withProperty(BlockVine.WEST, var7 == EnumFacing.WEST);
                        par0.setBlockState(par2, var8, 2);
                        break;
                    }
                }
            } else {
                par2 = par2.add(par1.nextInt(4) - par1.nextInt(4), 0, par1.nextInt(4) - par1.nextInt(4));
            }

            par2 = par2.up();
        }

        return true;
    }
}
