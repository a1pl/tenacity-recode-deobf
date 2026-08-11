package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenCactus extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 10; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var5)) {
                int var6 = 1 + par1.nextInt(par1.nextInt(3) + 1);

                for (int var7 = 0; var7 < var6; var7++) {
                    if (Blocks.cactus.canBlockStay(par0, var5)) {
                        par0.setBlockState(var5.up(var7), Blocks.cactus.getDefaultState(), 2);
                    }
                }
            }
        }

        return true;
    }
}
