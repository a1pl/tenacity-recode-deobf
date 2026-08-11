package net.minecraft.world.chunk.storage;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.NibbleArray;

public class ExtendedBlockStorage {
    private int yBase;
    private int blockRefCount;
    private int tickRefCount;
    private char[] data;
    private NibbleArray blocklightArray;
    private NibbleArray skylightArray;

    public ExtendedBlockStorage(int par0, boolean par1) {
        this.yBase = par0;
        this.data = new char[4096];
        this.blocklightArray = new NibbleArray();
        if (par1) {
            this.skylightArray = new NibbleArray();
        }
    }

    public IBlockState get(int par0, int par1, int par2) {
        IBlockState var4 = Block.BLOCK_STATE_IDS.getByValue(this.data[par1 << 8 | par2 << 4 | par0]);
        return var4 != null ? var4 : Blocks.air.getDefaultState();
    }

    public void set(int par0, int par1, int par2, IBlockState par3) {
        IBlockState var5 = this.get(par0, par1, par2);
        Block var6 = var5.getBlock();
        Block var7 = par3.getBlock();
        if (var6 != Blocks.air) {
            this.blockRefCount--;
            if (var6.getTickRandomly()) {
                this.tickRefCount--;
            }
        }

        if (var7 != Blocks.air) {
            this.blockRefCount++;
            if (var7.getTickRandomly()) {
                this.tickRefCount++;
            }
        }

        this.data[par1 << 8 | par2 << 4 | par0] = (char)Block.BLOCK_STATE_IDS.get(par3);
    }

    public Block getBlockByExtId(int par0, int par1, int par2) {
        return this.get(par0, par1, par2).getBlock();
    }

    public int getExtBlockMetadata(int par0, int par1, int par2) {
        IBlockState var4 = this.get(par0, par1, par2);
        return var4.getBlock().getMetaFromState(var4);
    }

    public boolean isEmpty() {
        return this.blockRefCount == 0;
    }

    public boolean getNeedsRandomTick() {
        return this.tickRefCount > 0;
    }

    public int getYLocation() {
        return this.yBase;
    }

    public void setExtSkylightValue(int par0, int par1, int par2, int par3) {
        this.skylightArray.set(par0, par1, par2, par3);
    }

    public int getExtSkylightValue(int par0, int par1, int par2) {
        return this.skylightArray.get(par0, par1, par2);
    }

    public void setExtBlocklightValue(int par0, int par1, int par2, int par3) {
        this.blocklightArray.set(par0, par1, par2, par3);
    }

    public int getExtBlocklightValue(int par0, int par1, int par2) {
        return this.blocklightArray.get(par0, par1, par2);
    }

    public void removeInvalidBlocks() {
        IBlockState var1 = Blocks.air.getDefaultState();
        int var2 = 0;
        int var3 = 0;

        for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
                for (int var6 = 0; var6 < 16; var6++) {
                    Block var7 = this.getBlockByExtId(var6, var4, var5);
                    if (var7 != Blocks.air) {
                        var2++;
                        if (var7.getTickRandomly()) {
                            var3++;
                        }
                    }
                }
            }
        }

        this.blockRefCount = var2;
        this.tickRefCount = var3;
    }

    public char[] getData() {
        return this.data;
    }

    public void setData(char[] par0) {
        this.data = par0;
    }

    public NibbleArray getBlocklightArray() {
        return this.blocklightArray;
    }

    public NibbleArray getSkylightArray() {
        return this.skylightArray;
    }

    public void setBlocklightArray(NibbleArray par0) {
        this.blocklightArray = par0;
    }

    public void setSkylightArray(NibbleArray par0) {
        this.skylightArray = par0;
    }

    public int getBlockRefCount() {
        return this.blockRefCount;
    }
}
