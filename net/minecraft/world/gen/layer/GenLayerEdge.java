package net.minecraft.world.gen.layer;

public class GenLayerEdge extends GenLayer {
    private final GenLayerEdge.Mode field_151627_c;

    public GenLayerEdge(long par0, GenLayer par1, GenLayerEdge.Mode par2) {
        super(par0);
        this.parent = par2;
        this.field_151627_c = par2;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        switch (this.field_151627_c) {
            case COOL_WARM:
            default:
                return this.getIntsCoolWarm(par0, par1, par2, par3);
            case HEAT_ICE:
                return this.getIntsHeatIce(par0, par1, par2, par3);
            case SPECIAL:
                return this.getIntsSpecial(par0, par1, par2, par3);
        }
    }

    private int[] getIntsCoolWarm(int par0, int par1, int par2, int par3) {
        int var5 = par0 - 1;
        int var6 = par1 - 1;
        int var7 = 1 + par2 + 1;
        int var8 = 1 + par3 + 1;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int[] var10 = IntCache.getIntCache(par2 * par3);

        for (int var11 = 0; var11 < par3; var11++) {
            for (int var12 = 0; var12 < par2; var12++) {
                this.initChunkSeed(var12 + par0, var11 + par1);
                int var13 = var9[var12 + 1 + (var11 + 1) * var7];
                if (var13 == 1) {
                    int var14 = var9[var12 + 1 + (var11 + 1 - 1) * var7];
                    int var15 = var9[var12 + 1 + 1 + (var11 + 1) * var7];
                    int var16 = var9[var12 + 1 - 1 + (var11 + 1) * var7];
                    int var17 = var9[var12 + 1 + (var11 + 1 + 1) * var7];
                    boolean var18 = var14 == 3 || var15 == 3 || var16 == 3 || var17 == 3;
                    boolean var19 = var14 == 4 || var15 == 4 || var16 == 4 || var17 == 4;
                    if (var18 || var19) {
                        var13 = 2;
                    }
                }

                var10[var12 + var11 * par2] = var13;
            }
        }

        return var10;
    }

    private int[] getIntsHeatIce(int par0, int par1, int par2, int par3) {
        int var5 = par0 - 1;
        int var6 = par1 - 1;
        int var7 = 1 + par2 + 1;
        int var8 = 1 + par3 + 1;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int[] var10 = IntCache.getIntCache(par2 * par3);

        for (int var11 = 0; var11 < par3; var11++) {
            for (int var12 = 0; var12 < par2; var12++) {
                int var13 = var9[var12 + 1 + (var11 + 1) * var7];
                if (var13 == 4) {
                    int var14 = var9[var12 + 1 + (var11 + 1 - 1) * var7];
                    int var15 = var9[var12 + 1 + 1 + (var11 + 1) * var7];
                    int var16 = var9[var12 + 1 - 1 + (var11 + 1) * var7];
                    int var17 = var9[var12 + 1 + (var11 + 1 + 1) * var7];
                    boolean var18 = var14 == 2 || var15 == 2 || var16 == 2 || var17 == 2;
                    boolean var19 = var14 == 1 || var15 == 1 || var16 == 1 || var17 == 1;
                    if (var19 || var18) {
                        var13 = 3;
                    }
                }

                var10[var12 + var11 * par2] = var13;
            }
        }

        return var10;
    }

    private int[] getIntsSpecial(int par0, int par1, int par2, int par3) {
        int[] var5 = this.parent.getInts(par0, par1, par2, par3);
        int[] var6 = IntCache.getIntCache(par2 * par3);

        for (int var7 = 0; var7 < par3; var7++) {
            for (int var8 = 0; var8 < par2; var8++) {
                this.initChunkSeed(var8 + par0, var7 + par1);
                int var9 = var5[var8 + var7 * par2];
                if (var9 != 0 && this.nextInt(13) == 0) {
                    var9 |= 1 + this.nextInt(15) << 8 & 3840;
                }

                var6[var8 + var7 * par2] = var9;
            }
        }

        return var6;
    }

    public enum Mode {
        COOL_WARM,
        HEAT_ICE,
        SPECIAL;
    }
}
