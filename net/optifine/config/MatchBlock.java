package net.optifine.config;

import net.minecraft.block.state.BlockStateBase;
import net.minecraft.src.Config;

public class MatchBlock {
    private int blockId = -1;
    private int[] metadatas = null;

    public MatchBlock(int par0) {
        this.blockId = par0;
    }

    public MatchBlock(int par0, int par1) {
        this.blockId = par0;
        if (par1 >= 0 && par1 <= 15) {
            this.metadatas = new int[]{par1};
        }
    }

    public MatchBlock(int par0, int[] par1) {
        this.blockId = par0;
        this.metadatas = par1;
    }

    public int getBlockId() {
        return this.blockId;
    }

    public int[] getMetadatas() {
        return this.metadatas;
    }

    public boolean matches(BlockStateBase par0) {
        return par0.getBlockId() != this.blockId ? false : Matches.metadata(par0.getMetadata(), this.metadatas);
    }

    public boolean matches(int par0, int par1) {
        return par0 != this.blockId ? false : Matches.metadata(par1, this.metadatas);
    }

    public void addMetadata(int par0) {
        if (this.metadatas != null && par0 >= 0 && par0 <= 15) {
            for (int var2 = 0; var2 < this.metadatas.length; var2++) {
                if (this.metadatas[var2] == par0) {
                    return;
                }
            }

            this.metadatas = Config.addIntToArray(this.metadatas, par0);
        }
    }

    @Override
    public String toString() {
        return "" + this.blockId + ":" + Config.arrayToString(this.metadatas);
    }
}
