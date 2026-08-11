package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenWaterlily extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 10; var4++) {
            int var5 = par2.getX() + par1.nextInt(8) - par1.nextInt(8);
            int var6 = par2.getY() + par1.nextInt(4) - par1.nextInt(4);
            int var7 = par2.getZ() + par1.nextInt(8) - par1.nextInt(8);
            if (par0.isAirBlock(new BlockPos(var5, var6, var7))
                && Blocks.waterlily.canPlaceBlockAt(par0, new BlockPos(var5, var6, var7))) {
                par0.setBlockState(new BlockPos(var5, var6, var7), Blocks.waterlily.getDefaultState(), 2);
            }
        }

        return true;
    }
}
