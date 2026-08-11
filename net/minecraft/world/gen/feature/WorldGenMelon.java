package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenMelon extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 64; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (Blocks.melon_block.canPlaceBlockAt(par0, var5)
                && par0.getBlockState(var5.down()).getBlock() == Blocks.grass) {
                par0.setBlockState(var5, Blocks.melon_block.getDefaultState(), 2);
            }
        }

        return true;
    }
}
