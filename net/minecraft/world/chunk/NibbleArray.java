package net.minecraft.world.chunk;

public class NibbleArray {
    private final byte[] data;

    public NibbleArray() {
        this.data = new byte[2048];
    }

    public NibbleArray(byte[] par0) {
        this.data = par0;
        if (par0.length != 2048) {
            throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + par0.length);
        }
    }

    public int get(int par0, int par1, int par2) {
        return this.getFromIndex(this.getCoordinateIndex(par0, par1, par2));
    }

    public void set(int par0, int par1, int par2, int par3) {
        this.setIndex(this.getCoordinateIndex(par0, par1, par2), par3);
    }

    private int getCoordinateIndex(int par0, int par1, int par2) {
        return par1 << 8 | par2 << 4 | par0;
    }

    public int getFromIndex(int par0) {
        int var2 = this.getNibbleIndex(par0);
        return this.isLowerNibble(par0) ? this.data[var2] & 15 : this.data[var2] >> 4 & 15;
    }

    public void setIndex(int par0, int par1) {
        int var3 = this.getNibbleIndex(par0);
        if (this.isLowerNibble(par0)) {
            this.data[var3] = (byte)(this.data[var3] & 240 | par1 & 15);
        } else {
            this.data[var3] = (byte)(this.data[var3] & 15 | (par1 & 15) << 4);
        }
    }

    private boolean isLowerNibble(int par0) {
        return (par0 & 1) == 0;
    }

    private int getNibbleIndex(int par0) {
        return par0 >> 1;
    }

    public byte[] getData() {
        return this.data;
    }
}
