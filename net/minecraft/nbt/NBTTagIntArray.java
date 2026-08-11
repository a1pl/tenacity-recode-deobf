package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;

public class NBTTagIntArray extends NBTBase {
    private int[] intArray;

    NBTTagIntArray() {
    }

    public NBTTagIntArray(int[] par0) {
        this.intArray = par0;
    }

    @Override
    void write(DataOutput par0) throws IOException {
        par0.writeInt(this.intArray.length);

        for (int var2 = 0; var2 < this.intArray.length; var2++) {
            par0.writeInt(this.intArray[var2]);
        }
    }

    @Override
    void read(DataInput par0, int par1, NBTSizeTracker par2) throws IOException {
        par2.read(192L);
        int var4 = par0.readInt();
        par2.read(32 * var4);
        this.intArray = new int[var4];

        for (int var5 = 0; var5 < var4; var5++) {
            this.intArray[var5] = par0.readInt();
        }
    }

    @Override
    public byte getId() {
        return 11;
    }

    @Override
    public String toString() {
        String var1 = "[";

        for (int var5 : this.intArray) {
            var1 = var1 + var5 + ",";
        }

        return var1 + "]";
    }

    @Override
    public NBTBase copy() {
        int[] var1 = new int[this.intArray.length];
        System.arraycopy(this.intArray, 0, var1, 0, this.intArray.length);
        return new NBTTagIntArray(var1);
    }

    @Override
    public boolean equals(Object par0) {
        return super.equals(par0) ? Arrays.equals(this.intArray, ((NBTTagIntArray)par0).intArray) : false;
    }

    @Override
    public int hashCode() {
        return super.hashCode() ^ Arrays.hashCode(this.intArray);
    }

    public int[] getIntArray() {
        return this.intArray;
    }
}
