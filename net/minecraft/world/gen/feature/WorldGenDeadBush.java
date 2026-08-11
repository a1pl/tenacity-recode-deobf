package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenDeadBush extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        Block var4;
        while (
            (
                    (var4 = par0.getBlockState(par2).getBlock()).getMaterial() == Material.air
                        || var4.getMaterial() == Material.leaves
                )
                && par2.getY() > 0
        ) {
            par2 = par2.down();
        }

        for (int var5 = 0; var5 < 4; var5++) {
            BlockPos var6 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var6) && Blocks.deadbush.canBlockStay(par0, var6, Blocks.deadbush.getDefaultState())) {
                par0.setBlockState(var6, Blocks.deadbush.getDefaultState(), 2);
            }
        }

        return true;
    }
}
