package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class WorldGenAbstractTree extends WorldGenerator {
    public WorldGenAbstractTree(boolean par0) {
        super(par0);
    }

    protected boolean func_150523_a(Block par0) {
        Material var2 = par0.getMaterial();
        return var2 == Material.air
            || var2 == Material.leaves
            || par0 == Blocks.grass
            || par0 == Blocks.dirt
            || par0 == Blocks.log
            || par0 == Blocks.log2
            || par0 == Blocks.sapling
            || par0 == Blocks.vine;
    }

    public void func_180711_a(World par0, Random par1, BlockPos par2) {
    }

    protected void func_175921_a(World par0, BlockPos par1) {
        if (par0.getBlockState(par1).getBlock() != Blocks.dirt) {
            this.setBlockAndNotifyAdequately(par0, par1, Blocks.dirt.getDefaultState());
        }
    }
}
