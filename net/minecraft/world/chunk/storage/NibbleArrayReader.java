package net.minecraft.world.chunk.storage;

public class NibbleArrayReader {
    public final byte[] data;
    private final int depthBits;
    private final int depthBitsPlusFour;

    public NibbleArrayReader(byte[] par0, int par1) {
        this.data = par0;
        this.depthBits = par1;
        this.depthBitsPlusFour = par1 + 4;
    }

    public int get(int par0, int par1, int par2) {
        int var4 = par0 << this.depthBitsPlusFour | par2 << this.depthBits | par1;
        int var5 = var4 >> 1;
        int var6 = var4 & 1;
        return var6 == 0 ? this.data[var5] & 15 : this.data[var5] >> 4 & 15;
    }
}
