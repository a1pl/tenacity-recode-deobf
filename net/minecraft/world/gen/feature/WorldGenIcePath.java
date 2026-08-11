package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenIcePath extends WorldGenerator {
    private Block block = Blocks.packed_ice;
    private int basePathWidth;

    public WorldGenIcePath(int par0) {
        this.basePathWidth = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        while (par0.isAirBlock(par2) && par2.getY() > 2) {
            par2 = par2.down();
        }

        if (par0.getBlockState(par2).getBlock() != Blocks.snow) {
            return false;
        }

        int var4 = par1.nextInt(this.basePathWidth - 2) + 2;
        byte var5 = 1;

        for (int var6 = par2.getX() - var4; var6 <= par2.getX() + var4; var6++) {
            for (int var7 = par2.getZ() - var4; var7 <= par2.getZ() + var4; var7++) {
                int var8 = var6 - par2.getX();
                int var9 = var7 - par2.getZ();
                if (var8 * var8 + var9 * var9 <= var4 * var4) {
                    for (int var10 = par2.getY() - var5; var10 <= par2.getY() + var5; var10++) {
                        BlockPos var11 = new BlockPos(var6, var10, var7);
                        Block var12 = par0.getBlockState(var11).getBlock();
                        if (var12 == Blocks.dirt || var12 == Blocks.snow || var12 == Blocks.ice) {
                            par0.setBlockState(var11, this.block.getDefaultState(), 2);
                        }
                    }
                }
            }
        }

        return true;
    }
}
