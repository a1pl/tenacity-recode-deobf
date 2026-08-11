package net.optifine.util;

public class CacheLocal {
    private int maxX = 18;
    private int maxY = 128;
    private int maxZ = 18;
    private int offsetX = 0;
    private int offsetY = 0;
    private int offsetZ = 0;
    private int[][][] cache = (int[][][])null;
    private int[] lastZs = null;
    private int lastDz = 0;

    public CacheLocal(int par0, int par1, int par2) {
        this.maxX = par0;
        this.maxY = par1;
        this.maxZ = par2;
        this.cache = new int[par0][par1][par2];
        this.resetCache();
    }

    public void resetCache() {
        for (int var1 = 0; var1 < this.maxX; var1++) {
            int[][] var2 = this.cache[var1];

            for (int var3 = 0; var3 < this.maxY; var3++) {
                int[] var4 = var2[var3];

                for (int var5 = 0; var5 < this.maxZ; var5++) {
                    var4[var5] = -1;
                }
            }
        }
    }

    public void setOffset(int par0, int par1, int par2) {
        this.offsetX = par0;
        this.offsetY = par1;
        this.offsetZ = par2;
        this.resetCache();
    }

    public int get(int par0, int par1, int par2) {
        try {
            this.lastZs = this.cache[par0 - this.offsetX][par1 - this.offsetY];
            this.lastDz = par2 - this.offsetZ;
            return this.lastZs[this.lastDz];
        } catch (ArrayIndexOutOfBoundsException var5) {
            var5.printStackTrace();
            return -1;
        }
    }

    public void setLast(int par0) {
        try {
            this.lastZs[this.lastDz] = par0;
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }
}
