package net.optifine.util;

public class IntArray {
    private int[] array = null;
    private int position = 0;
    private int limit = 0;

    public IntArray(int par0) {
        this.array = new int[par0];
    }

    public void put(int par0) {
        this.array[this.position] = par0;
        this.position++;
        if (this.limit < this.position) {
            this.limit = this.position;
        }
    }

    public void put(int par0, int par1) {
        this.array[par0] = par1;
        if (this.limit < par0) {
            this.limit = par0;
        }
    }

    public void position(int par0) {
        this.position = par0;
    }

    public void put(int[] par0) {
        int var2 = par0.length;

        for (int var3 = 0; var3 < var2; var3++) {
            this.array[this.position] = par0[var3];
            this.position++;
        }

        if (this.limit < this.position) {
            this.limit = this.position;
        }
    }

    public int get(int par0) {
        return this.array[par0];
    }

    public int[] getArray() {
        return this.array;
    }

    public void clear() {
        this.position = 0;
        this.limit = 0;
    }

    public int getLimit() {
        return this.limit;
    }

    public int getPosition() {
        return this.position;
    }
}
