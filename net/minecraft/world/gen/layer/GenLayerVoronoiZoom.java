package net.minecraft.world.gen.layer;

public class GenLayerVoronoiZoom extends GenLayer {
    public GenLayerVoronoiZoom(long par0, GenLayer par1) {
        super(par0);
        super.parent = par1;
    }

    @Override
    public int[] getInts(int par0, int par1, int par2, int par3) {
        par0 -= 2;
        par1 -= 2;
        int var5 = par0 >> 2;
        int var6 = par1 >> 2;
        int var7 = (par2 >> 2) + 2;
        int var8 = (par3 >> 2) + 2;
        int[] var9 = this.parent.getInts(var5, var6, var7, var8);
        int var10 = var7 - 1 << 2;
        int var11 = var8 - 1 << 2;
        int[] var12 = IntCache.getIntCache(var10 * var11);

        for (int var13 = 0; var13 < var8 - 1; var13++) {
            int var14 = 0;
            int var15 = var9[var14 + 0 + (var13 + 0) * var7];
            int var16 = var9[var14 + 0 + (var13 + 1) * var7];

            while (var14 < var7 - 1) {
                double var17 = 3.6;
                this.initChunkSeed(var14 + var5 << 2, var13 + var6 << 2);
                double var19 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double var21 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                this.initChunkSeed(var14 + var5 + 1 << 2, var13 + var6 << 2);
                double var23 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double var25 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                this.initChunkSeed(var14 + var5 << 2, var13 + var6 + 1 << 2);
                double var27 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double var29 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                this.initChunkSeed(var14 + var5 + 1 << 2, var13 + var6 + 1 << 2);
                double var31 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double var33 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                int var35 = var9[var14 + 1 + (var13 + 0) * var7] & 0xFF;
                int var36 = var9[var14 + 1 + (var13 + 1) * var7] & 0xFF;

                for (int var37 = 0; var37 < 4; var37++) {
                    int var38 = ((var13 << 2) + var37) * var10 + (var14 << 2);

                    for (int var39 = 0; var39 < 4; var39++) {
                        double var40 = (var37 - var21) * (var37 - var21) + (var39 - var19) * (var39 - var19);
                        double var42 = (var37 - var25) * (var37 - var25) + (var39 - var23) * (var39 - var23);
                        double var44 = (var37 - var29) * (var37 - var29) + (var39 - var27) * (var39 - var27);
                        double var46 = (var37 - var33) * (var37 - var33) + (var39 - var31) * (var39 - var31);
                        if (var40 < var42 && var40 < var44 && var40 < var46) {
                            var12[var38++] = var15;
                        } else if (var42 < var40 && var42 < var44 && var42 < var46) {
                            var12[var38++] = var35;
                        } else if (var44 < var40 && var44 < var42 && var44 < var46) {
                            var12[var38++] = var16;
                        } else {
                            var12[var38++] = var36;
                        }
                    }
                }

                var15 = var35;
                var16 = var36;
                var14++;
            }
        }

        int[] var50 = IntCache.getIntCache(par2 * par3);

        for (int var51 = 0; var51 < par3; var51++) {
            System.arraycopy(var12, (var51 + (par1 & 3)) * var10 + (par0 & 3), var50, var51 * par2, par2);
        }

        return var50;
    }
}
