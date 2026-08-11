package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenClay extends WorldGenerator {
    private Block field_150546_a = Blocks.clay;
    private int numberOfBlocks;

    public WorldGenClay(int par0) {
        this.numberOfBlocks = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        if (par0.getBlockState(par2).getBlock().getMaterial() != Material.water) {
            return false;
        }

        int var4 = par1.nextInt(this.numberOfBlocks - 2) + 2;
        byte var5 = 1;

        for (int var6 = par2.getX() - var4; var6 <= par2.getX() + var4; var6++) {
            for (int var7 = par2.getZ() - var4; var7 <= par2.getZ() + var4; var7++) {
                int var8 = var6 - par2.getX();
                int var9 = var7 - par2.getZ();
                if (var8 * var8 + var9 * var9 <= var4 * var4) {
                    for (int var10 = par2.getY() - var5; var10 <= par2.getY() + var5; var10++) {
                        BlockPos var11 = new BlockPos(var6, var10, var7);
                        Block var12 = par0.getBlockState(var11).getBlock();
                        if (var12 == Blocks.dirt || var12 == Blocks.clay) {
                            par0.setBlockState(var11, this.field_150546_dev.tenacity.getDefaultState(), 2);
                        }
                    }
                }
            }
        }

        return true;
    }
}
