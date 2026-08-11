package net.minecraft.world.gen.layer;

public class GenLayerZoom extends GenLayer {
    public GenLayerZoom(long par0, GenLayer par1) {
        super(par0);
        super.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        int var5 = par0 >> 1;
        int var6 = par1 >> 1;
        int var7 = (par2 >> 1) + 2;
        int var8 = (par3 >> 1) + 2;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int var10 = var7 - 1 << 1;
        int var11 = var8 - 1 << 1;
        int[] var12 = IntCache.getIntCache(var10 * var11);

        for (int var13 = 0; var13 < var8 - 1; var13++) {
            int var14 = (var13 << 1) * var10;
            int var15 = 0;
            int var16 = var9[var15 + 0 + (var13 + 0) * var7];
            int var17 = var9[var15 + 0 + (var13 + 1) * var7];

            while (var15 < var7 - 1) {
                this.initChunkSeed(var15 + var5 << 1, var13 + var6 << 1);
                int var18 = var9[var15 + 1 + (var13 + 0) * var7];
                int var19 = var9[var15 + 1 + (var13 + 1) * var7];
                var12[var14] = var16;
                var12[var14++ + var10] = this.selectRandom2(var16, var17);
                var12[var14] = this.selectRandom2(var16, var18);
                var12[var14++ + var10] = this.selectModeOrRandom(var16, var18, var17, var19);
                var16 = var18;
                var17 = var19;
                var15++;
            }
        }

        int[] var20 = IntCache.getIntCache(par2 * par3);

        for (int var22 = 0; var22 < par3; var22++) {
            System.arraycopy(var12, (var22 + (par1 & 1)) * var10 + (par0 & 1), var20, var22 * par2, par2);
        }

        return var20;
    }

    public static GenLayer magnify(long par0, GenLayer par1, int par2) {
        GenLayer var4 = par2;

        for (int var5 = 0; var5 < par2; var5++) {
            var4 = new GenLayerZoom(par0 + var5, var4);
        }

        return var4;
    }

    protected int selectRandom2(int par0, int par1) {
        int var3 = this.nextInt(2);
        return var3 == 0 ? par0 : par1;
    }
}
