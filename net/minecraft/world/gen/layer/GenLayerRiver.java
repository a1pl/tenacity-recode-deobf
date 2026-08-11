package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerRiver extends GenLayer {
    public GenLayerRiver(long par0, GenLayer par1) {
        super(par0);
        super.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int var5 = par0 - 1;
        int var6 = par1 - 1;
        int var7 = par2 + 2;
        int var8 = par3 + 2;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int[] var10 = IntCache.getIntCache(par2 * par3);

        for (int var11 = 0; var11 < par3; var11++) {
            for (int var12 = 0; var12 < par2; var12++) {
                int var13 = this.func_151630_c(var9[var12 + 0 + (var11 + 1) * var7]);
                int var14 = this.func_151630_c(var9[var12 + 2 + (var11 + 1) * var7]);
                int var15 = this.func_151630_c(var9[var12 + 1 + (var11 + 0) * var7]);
                int var16 = this.func_151630_c(var9[var12 + 1 + (var11 + 2) * var7]);
                int var17 = this.func_151630_c(var9[var12 + 1 + (var11 + 1) * var7]);
                if (var17 == var13 && var17 == var15 && var17 == var14 && var17 == var16) {
                    var10[var12 + var11 * par2] = -1;
                } else {
                    var10[var12 + var11 * par2] = BiomeGenBase.river.biomeID;
                }
            }
        }

        return var10;
    }

    private int func_151630_c(int par0) {
        return par0 >= 2 ? 2 + (par0 & 1) : par0;
    }
}
