package net.optifine.util;

import java.util.ArrayList;

public class CompactArrayList {
    private ArrayList list = null;
    private int initialCapacity = 0;
    private float loadFactor = 1.0F;
    private int countValid = 0;

    public CompactArrayList() {
        this(10, 0.75F);
    }

    public CompactArrayList(int par0) {
        this(par0, 0.75F);
    }

    public CompactArrayList(int par0, float par1) {
        this.list = new ArrayList(par0);
        this.initialCapacity = par0;
        this.loadFactor = par1;
    }

    public void add(int par0, Object par1) {
        if (par1 != null) {
            this.countValid++;
        }

        this.list.add(par0, par1);
    }

    public boolean add(Object par0) {
        if (par0 != null) {
            this.countValid++;
        }

        return this.list.add(par0);
    }

    public Object set(int par0, Object par1) {
        Object var3 = this.list.set(par0, par1);
        if (par1 != var3) {
            if (var3 == null) {
                this.countValid++;
            }

            if (par1 == null) {
                this.countValid--;
            }
        }

        return var3;
    }

    public Object remove(int par0) {
        Object var2 = this.list.remove(par0);
        if (var2 != null) {
            this.countValid--;
        }

        return var2;
    }

    public void clear() {
        this.list.clear();
        this.countValid = 0;
    }

    public void compact() {
        if (this.countValid <= 0 && this.list.size() <= 0) {
            this.clear();
        } else if (this.list.size() > this.initialCapacity) {
            float var1 = this.countValid * 1.0F / this.list.size();
            if (var1 <= this.loadFactor) {
                int var2 = 0;

                for (int var3 = 0; var3 < this.list.size(); var3++) {
                    Object var4 = this.list.get(var3);
                    if (var4 != null) {
                        if (var3 != var2) {
                            this.list.set(var2, var4);
                        }

                        var2++;
                    }
                }

                for (int var5 = this.list.size() - 1; var5 >= var2; var5--) {
                    this.list.remove(var5);
                }
            }
        }
    }

    public boolean contains(Object par0) {
        return this.list.contains(par0);
    }

    public Object get(int par0) {
        return this.list.get(par0);
    }

    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    public int size() {
        return this.list.size();
    }

    public int getCountValid() {
        return this.countValid;
    }
}
