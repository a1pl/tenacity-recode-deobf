package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenReed extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 20; var4++) {
            BlockPos var5 = par2.add(par1.nextInt(4) - par1.nextInt(4), 0, par1.nextInt(4) - par1.nextInt(4));
            if (par0.isAirBlock(var5)) {
                BlockPos var6 = var5.down();
                if (par0.getBlockState(var6.west()).getBlock().getMaterial() == Material.water
                    || par0.getBlockState(var6.east()).getBlock().getMaterial() == Material.water
                    || par0.getBlockState(var6.north()).getBlock().getMaterial() == Material.water
                    || par0.getBlockState(var6.south()).getBlock().getMaterial() == Material.water) {
                    int var7 = 2 + par1.nextInt(par1.nextInt(3) + 1);

                    for (int var8 = 0; var8 < var7; var8++) {
                        if (Blocks.reeds.canBlockStay(par0, var5)) {
                            par0.setBlockState(var5.up(var8), Blocks.reeds.getDefaultState(), 2);
                        }
                    }
                }
            }
        }

        return true;
    }
}
