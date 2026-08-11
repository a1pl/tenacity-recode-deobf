package net.minecraft.world.chunk;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public class ChunkPrimer {
    private final short[] data = new short[65536];
    private final IBlockState defaultState = Blocks.air.getDefaultState();

    public IBlockState getBlockState(int par0, int par1, int par2) {
        int var4 = par0 << 12 | par2 << 8 | par1;
        return this.getBlockState(var4);
    }

    public IBlockState getBlockState(int par0) {
        if (par0 >= 0 && par0 < this.data.length) {
            IBlockState var2 = Block.BLOCK_STATE_IDS.getByValue(this.data[par0]);
            return var2 != null ? var2 : this.defaultState;
        } else {
            throw new IndexOutOfBoundsException("The coordinate is out of range");
        }
    }

    public void setBlockState(int par0, int par1, int par2, IBlockState par3) {
        int var5 = par0 << 12 | par2 << 8 | par1;
        this.setBlockState(var5, par3);
    }

    public void setBlockState(int par0, IBlockState par1) {
        if (par0 >= 0 && par0 < this.data.length) {
            this.data[par0] = (short)Block.BLOCK_STATE_IDS.get(par1);
        } else {
            throw new IndexOutOfBoundsException("The coordinate is out of range");
        }
    }
}
