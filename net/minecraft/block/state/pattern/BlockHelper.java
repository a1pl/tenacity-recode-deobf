package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public class BlockHelper implements Predicate<IBlockState> {
    private final Block block;

    private BlockHelper(Block par0) {
        this.block = par0;
    }

    public static BlockHelper forBlock(Block par0) {
        return new BlockHelper(par0);
    }

    public boolean apply(IBlockState par0) {
        return par0 != null && par0.getBlock() == this.block;
    }
}
