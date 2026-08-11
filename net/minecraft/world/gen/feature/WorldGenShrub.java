package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenShrub extends WorldGenTrees {
    private final IBlockState leavesMetadata;
    private final IBlockState woodMetadata;

    public WorldGenShrub(IBlockState par0, IBlockState par1) {
        super(false);
        this.woodMetadata = par0;
        this.leavesMetadata = par1;
    }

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

        Block var5 = par0.getBlockState(par2).getBlock();
        if (var5 == Blocks.dirt || var5 == Blocks.grass) {
            par2 = par2.up();
            this.setBlockAndNotifyAdequately(par0, par2, this.woodMetadata);

            for (int var6 = par2.getY(); var6 <= par2.getY() + 2; var6++) {
                int var7 = var6 - par2.getY();
                int var8 = 2 - var7;

                for (int var9 = par2.getX() - var8; var9 <= par2.getX() + var8; var9++) {
                    int var10 = var9 - par2.getX();

                    for (int var11 = par2.getZ() - var8; var11 <= par2.getZ() + var8; var11++) {
                        int var12 = var11 - par2.getZ();
                        if (Math.abs(var10) != var8 || Math.abs(var12) != var8 || par1.nextInt(2) != 0) {
                            BlockPos var13 = new BlockPos(var9, var6, var11);
                            if (!par0.getBlockState(var13).getBlock().isFullBlock()) {
                                this.setBlockAndNotifyAdequately(par0, var13, this.leavesMetadata);
                            }
                        }
                    }
                }
            }
        }

        return true;
    }
}
