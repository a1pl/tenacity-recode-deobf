package net.minecraft.util;

public class IntHashMap<V> {
    private transient IntHashMap.Entry<V>[] slots = new IntHashMap.Entry[16];
    private transient int count;
    private int threshold = 12;
    private final float growFactor = 0.75F;

    private static int computeHash(int par0) {
        par0 = par0 ^ par0 >>> 20 ^ par0 >>> 12;
        return par0 ^ par0 >>> 7 ^ par0 >>> 4;
    }

    private static int getSlotIndex(int par0, int par1) {
        return par0 & par1 - 1;
    }

    public V lookup(int par0) {
        int var2 = computeHash(par0);

        for (IntHashMap.Entry var3 = this.slots[getSlotIndex(var2, this.slots.length)];
            var3 != null;
            var3 = var3.nextEntry
        ) {
            if (var3.hashEntry == par0) {
                return var3.valueEntry;
            }
        }

        return null;
    }

    public boolean containsItem(int par0) {
        return this.lookupEntry(par0) != null;
    }

    final IntHashMap.Entry<V> lookupEntry(int par0) {
        int var2 = computeHash(par0);

        for (IntHashMap.Entry var3 = this.slots[getSlotIndex(var2, this.slots.length)];
            var3 != null;
            var3 = var3.nextEntry
        ) {
            if (var3.hashEntry == par0) {
                return var3;
            }
        }

        return null;
    }

    public void addKey(int par0, V par1) {
        int var3 = computeHash(par0);
        int var4 = getSlotIndex(var3, this.slots.length);

        for (IntHashMap.Entry var5 = this.slots[var4]; var5 != null; var5 = var5.nextEntry) {
            if (var5.hashEntry == par0) {
                var5.valueEntry = (V)par1;
                return;
            }
        }

        this.insert(var3, par0, (V)par1, var4);
    }

    private void grow(int par0) {
        IntHashMap.Entry[] var2 = this.slots;
        int var3 = var2.length;
        if (var3 == 1073741824) {
            this.threshold = Integer.MAX_VALUE;
        } else {
            IntHashMap.Entry[] var4 = new IntHashMap.Entry[par0];
            this.copyTo(var4);
            this.slots = var4;
            this.threshold = (int)(par0 * 0.75F);
        }
    }

    private void copyTo(IntHashMap.Entry<V>[] par0) {
        IntHashMap.Entry[] var2 = this.slots;
        int var3 = par0.length;

        for (int var4 = 0; var4 < var2.length; var4++) {
            IntHashMap.Entry var5 = var2[var4];
            if (var5 != null) {
                var2[var4] = null;

                while (true) {
                    IntHashMap.Entry var6 = var5.nextEntry;
                    int var7 = getSlotIndex(var5.slotHash, var3);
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

    public V removeObject(int par0) {
        IntHashMap.Entry var2 = this.removeEntry(par0);
        return var2 == null ? null : var2.valueEntry;
    }

    final IntHashMap.Entry<V> removeEntry(int par0) {
        int var2 = computeHash(par0);
        int var3 = getSlotIndex(var2, this.slots.length);
        IntHashMap.Entry var4 = this.slots[var3];
        IntHashMap.Entry var5 = var4;

        while (var5 != null) {
            IntHashMap.Entry var6 = var5.nextEntry;
            if (var5.hashEntry == par0) {
                this.count--;
                if (var4 == var5) {
                    this.slots[var3] = var6;
                } else {
                    var4.nextEntry = var6;
                }

                return var5;
            }

            var4 = var5;
            var5 = var6;
        }

        return var5;
    }

    public void clearMap() {
        IntHashMap.Entry[] var1 = this.slots;

        for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = null;
        }

        this.count = 0;
    }

    private void insert(int par0, int par1, V par2, int par3) {
        IntHashMap.Entry var5 = this.slots[par3];
        this.slots[par3] = new IntHashMap.Entry<>(par0, par1, (V)par2, var5);
        if (this.count++ >= this.threshold) {
            this.grow(2 * this.slots.length);
        }
    }

    static class Entry<V> {
        final int hashEntry;
        V valueEntry;
        IntHashMap.Entry<V> nextEntry;
        final int slotHash;

        Entry(int par0, int par1, V par2, IntHashMap.Entry<V> par3) {
            this.valueEntry = (V)par2;
            this.nextEntry = par3;
            this.hashEntry = par1;
            this.slotHash = par0;
        }

        public final int getHash() {
            return this.hashEntry;
        }

        public final V getValue() {
            return this.valueEntry;
        }

        @Override
        public final boolean equals(Object par0) {
            if (!(par0 instanceof IntHashMap.Entry)) {
                return false;
            }

            IntHashMap.Entry var2 = (IntHashMap.Entry)par0;
            Integer var3 = this.getHash();
            Integer var4 = var2.getHash();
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
            return IntHashMap.computeHash(this.hashEntry);
        }

        @Override
        public final String toString() {
            return this.getHash() + "=" + this.getValue();
        }
    }
}
