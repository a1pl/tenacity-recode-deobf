package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenGlowStone2 extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        if (!par0.isAirBlock(par2)) {
            return false;
        }

        if (par0.getBlockState(par2.up()).getBlock() != Blocks.netherrack) {
            return false;
        }

        par0.setBlockState(par2, Blocks.glowstone.getDefaultState(), 2);

        for (int var4 = 0; var4 < 1500; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), -par1.nextInt(12), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.getBlockState(var5).getBlock().getMaterial() == Material.air) {
                int var6 = 0;

                for (EnumFacing var10 : EnumFacing.values()) {
                    if (par0.getBlockState(var5.offset(var10)).getBlock() == Blocks.glowstone) {
                        var6++;
                    }

                    if (var6 > 1) {
                        break;
                    }
                }

                if (var6 == 1) {
                    par0.setBlockState(var5, Blocks.glowstone.getDefaultState(), 2);
                }
            }
        }

        return true;
    }
}
