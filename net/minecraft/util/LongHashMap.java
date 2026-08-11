package net.minecraft.util;

public class LongHashMap<V> {
    private transient LongHashMap.Entry<V>[] hashArray = new LongHashMap.Entry[4096];
    private transient int numHashElements;
    private int mask;
    private int capacity = 3072;
    private final float percentUseable = 0.75F;
    private transient volatile int modCount;

    public LongHashMap() {
        this.mask = this.hashArray.length - 1;
    }

    private static int getHashedKey(long par0) {
        return (int)(par0 ^ par0 >>> 27);
    }

    private static int hash(int par0) {
        par0 = par0 ^ par0 >>> 20 ^ par0 >>> 12;
        return par0 ^ par0 >>> 7 ^ par0 >>> 4;
    }

    private static int getHashIndex(int par0, int par1) {
        return par0 & par1;
    }

    public int getNumHashElements() {
        return this.numHashElements;
    }

    public V getValueByKey(long par0) {
        int var3 = getHashedKey(par0);

        for (LongHashMap.Entry var4 = this.hashArray[getHashIndex(var3, this.mask)];
            var4 != null;
            var4 = var4.nextEntry
        ) {
            if (var4.key == par0) {
                return var4.value;
            }
        }

        return null;
    }

    public boolean containsItem(long par0) {
        return this.getEntry(par0) != null;
    }

    final LongHashMap.Entry<V> getEntry(long par0) {
        int var3 = getHashedKey(par0);

        for (LongHashMap.Entry var4 = this.hashArray[getHashIndex(var3, this.mask)];
            var4 != null;
            var4 = var4.nextEntry
        ) {
            if (var4.key == par0) {
                return var4;
            }
        }

        return null;
    }

    public void add(long par0, V par1) {
        int var4 = getHashedKey(par0);
        int var5 = getHashIndex(var4, this.mask);

        for (LongHashMap.Entry var6 = this.hashArray[var5]; var6 != null; var6 = var6.nextEntry) {
            if (var6.key == par0) {
                var6.value = (V)par1;
                return;
            }
        }

        this.modCount++;
        this.createKey(var4, par0, (V)par1, var5);
    }

    private void resizeTable(int par0) {
        LongHashMap.Entry[] var2 = this.hashArray;
        int var3 = var2.length;
        if (var3 == 1073741824) {
            this.capacity = Integer.MAX_VALUE;
        } else {
            LongHashMap.Entry[] var4 = new LongHashMap.Entry[par0];
            this.copyHashTableTo(var4);
            this.hashArray = var4;
            this.mask = this.hashArray.length - 1;
            float var5 = par0;
            this.getClass();
            this.capacity = (int)(var5 * 0.75F);
        }
    }

    private void copyHashTableTo(LongHashMap.Entry<V>[] par0) {
        LongHashMap.Entry[] var2 = this.hashArray;
        int var3 = par0.length;

        for (int var4 = 0; var4 < var2.length; var4++) {
            LongHashMap.Entry var5 = var2[var4];
            if (var5 != null) {
                var2[var4] = null;

                while (true) {
                    LongHashMap.Entry var6 = var5.nextEntry;
                    int var7 = getHashIndex(var5.hash, var3 - 1);
                    var5.nextEntry = par0[var7];
                    par0[var7] = var5;
                    var5 = var6;
                    if (var6 == null) {
                        break;
                    }
                }
            }
        }
    }

    public V remove(long par0) {
        LongHashMap.Entry var3 = this.removeKey(par0);
        return var3 == null ? null : var3.value;
    }

    final LongHashMap.Entry<V> removeKey(long par0) {
        int var3 = getHashedKey(par0);
        int var4 = getHashIndex(var3, this.mask);
        LongHashMap.Entry var5 = this.hashArray[var4];
        LongHashMap.Entry var6 = var5;

        while (var6 != null) {
            LongHashMap.Entry var7 = var6.nextEntry;
            if (var6.key == par0) {
                this.modCount++;
                this.numHashElements--;
                if (var5 == var6) {
                    this.hashArray[var4] = var7;
                } else {
                    var5.nextEntry = var7;
                }

                return var6;
            }

            var5 = var6;
            var6 = var7;
        }

        return var6;
    }

    private void createKey(int par0, long par1, V par2, int par3) {
        LongHashMap.Entry var6 = this.hashArray[par3];
        this.hashArray[par3] = new LongHashMap.Entry<>(par0, par1, (V)par3, var6);
        if (this.numHashElements++ >= this.capacity) {
            this.resizeTable(2 * this.hashArray.length);
        }
    }

    public double getKeyDistribution() {
        int var1 = 0;

        for (int var2 = 0; var2 < this.hashArray.length; var2++) {
            if (this.hashArray[var2] != null) {
                var1++;
            }
        }

        return 1.0 * var1 / this.numHashElements;
    }

    static class Entry<V> {
        final long key;
        V value;
        LongHashMap.Entry<V> nextEntry;
        final int hash;

        Entry(int par0, long par1, V par2, LongHashMap.Entry<V> par3) {
            this.value = (V)par3;
            this.nextEntry = par31;
            this.key = par1;
            this.hash = par0;
        }

        public final long getKey() {
            return this.key;
        }

        public final V getValue() {
            return this.value;
        }

        @Override
        public final boolean equals(Object par0) {
            if (!(par0 instanceof LongHashMap.Entry)) {
                return false;
            }

            LongHashMap.Entry var2 = (LongHashMap.Entry)par0;
            Long var3 = this.getKey();
            Long var4 = var2.getKey();
            if (var3 == var4 || var3 != null && var3.equals(var4)) {
                Object var5 = this.getValue();
                Object var6 = var2.getValue();
                if (var5 == var6 || var5 != null && var5.equals(var6)) {
                    return true;
                }
            }

            return false;
        }

        @Override
        public final int hashCode() {
            return LongHashMap.getHashedKey(this.key);
        }

        @Override
        public final String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }
}
