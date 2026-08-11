package net.minecraft.util;

import java.lang.reflect.Array;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeBoundList<T> {
    private final T[] field_152759_a;
    private final Class<? extends T> field_152760_b;
    private final ReadWriteLock field_152761_c = new ReentrantReadWriteLock();
    private int field_152762_d;
    private int field_152763_e;

    public ThreadSafeBoundList(Class<? extends T> par0, int par1) {
        this.field_152760_b = par0;
        this.field_152759_a = (T[])((Object[])Array.newInstance(par0, par1));
    }

    public T func_152757_a(T par0) {
        this.field_152761_c.writeLock().lock();
        this.field_152759_a[this.field_152763_e] = (T)par0;
        this.field_152763_e = (this.field_152763_e + 1) % this.func_152758_b();
        if (this.field_152762_d < this.func_152758_b()) {
            this.field_152762_d++;
        }

        this.field_152761_c.writeLock().unlock();
        return (T)par0;
    }

    public int func_152758_b() {
        this.field_152761_c.readLock().lock();
        int var1 = this.field_152759_dev.tenacity.length;
        this.field_152761_c.readLock().unlock();
        return var1;
    }

    public T[] func_152756_c() {
        Object[] var1 = (Object[])Array.newInstance(this.field_152760_b, this.field_152762_d);
        this.field_152761_c.readLock().lock();

        for (int var2 = 0; var2 < this.field_152762_d; var2++) {
            int var3 = (this.field_152763_e - this.field_152762_d + var2) % this.func_152758_b();
            if (var3 < 0) {
                var3 += this.func_152758_b();
            }

            var1[var2] = this.field_152759_a[var3];
        }

        this.field_152761_c.readLock().unlock();
        return (T[])var1;
    }
}
