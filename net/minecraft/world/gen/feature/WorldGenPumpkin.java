package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenPumpkin extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 64; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var5)
                && par0.getBlockState(var5.down()).getBlock() == Blocks.grass
                && Blocks.pumpkin.canPlaceBlockAt(par0, var5)) {
                par0.setBlockState(
                    var5,
                    Blocks.pumpkin
                        .getDefaultState()
                        .withProperty(BlockPumpkin.FACING, EnumFacing.Plane.HORIZONTAL.random(par1)),
                    2
                );
            }
        }

        return true;
    }
}
