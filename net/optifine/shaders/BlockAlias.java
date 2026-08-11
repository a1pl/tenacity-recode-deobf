package net.optifine.shaders;

import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.src.Config;
import net.optifine.config.MatchBlock;

public class BlockAlias {
    private int blockAliasId;
    private MatchBlock[] matchBlocks;

    public BlockAlias(int par0, MatchBlock[] par1) {
        this.blockAliasId = par0;
        this.matchBlocks = par1;
    }

    public int getBlockAliasId() {
        return this.blockAliasId;
    }

    public boolean matches(int par0, int par1) {
        for (int var3 = 0; var3 < this.matchBlocks.length; var3++) {
            MatchBlock var4 = this.matchBlocks[var3];
            if (var4.matches(par0, par1)) {
                return true;
            }
        }

        return false;
    }

    public int[] getMatchBlockIds() {
        HashSet var1 = new HashSet();

        for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
            MatchBlock var3 = this.matchBlocks[var2];
            int var4 = var3.getBlockId();
            var1.add(var4);
        }

        Integer[] var5 = var1.toArray(new Integer[var1.size()]);
        return Config.toPrimitive(var5);
    }

    public MatchBlock[] getMatchBlocks(int par0) {
        ArrayList var2 = new ArrayList();

        for (int var3 = 0; var3 < this.matchBlocks.length; var3++) {
            MatchBlock var4 = this.matchBlocks[var3];
            if (var4.getBlockId() == par0) {
                var2.add(var4);
            }
        }

        return var2.toArray(new MatchBlock[var2.size()]);
    }

    @Override
    public String toString() {
        return "block." + this.blockAliasId + "=" + Config.arrayToString(this.matchBlocks);
    }
}
