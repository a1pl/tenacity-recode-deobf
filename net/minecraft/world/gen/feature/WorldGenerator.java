package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class WorldGenerator {
    private final boolean doBlockNotify;

    public WorldGenerator() {
        this(false);
    }

    public WorldGenerator(boolean par0) {
        this.doBlockNotify = par0;
    }

    public abstract boolean generate(World par0, Random par1, BlockPos par2);

    public void func_175904_e() {
    }

    protected void setBlockAndNotifyAdequately(World par0, BlockPos par1, IBlockState par2) {
        if (this.doBlockNotify) {
            par0.setBlockState(par1, par2, 3);
        } else {
            par0.setBlockState(par1, par2, 2);
        }
    }
}
