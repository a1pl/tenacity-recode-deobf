package net.minecraft.util;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

class Cartesian$Product$ProductIterator<T> extends UnmodifiableIterator<T[]> {
    private int index = -2;
    private final Iterable<? extends T>[] iterables;
    private final Iterator<? extends T>[] iterators;
    private final T[] results;

    private Cartesian$Product$ProductIterator(Class<T> par0, Iterable<? extends T>[] par1) {
        this.iterables = par1;
        this.iterators = (Iterator<? extends T>[])Cartesian.access$200(Iterator.class, this.iterables.length);

        for (int var3 = 0; var3 < this.iterables.length; var3++) {
            this.iterators[var3] = par1[var3].iterator();
        }

        this.results = (T[])Cartesian.access$200(par0, this.iterators.length);
    }

    private void endOfData() {
        this.index = -1;
        Arrays.fill(this.iterators, null);
        Arrays.fill(this.results, null);
    }

    public boolean hasNext() {
        if (this.index == -2) {
            this.index = 0;

            for (Iterator var4 : this.iterators) {
                if (!var4.hasNext()) {
                    this.endOfData();
                    break;
                }
            }

            return true;
        } else {
            if (this.index >= this.iterators.length) {
                for (this.index = this.iterators.length - 1; this.index >= 0; this.index--) {
                    Iterator var1 = this.iterators[this.index];
                    if (var1.hasNext()) {
                        break;
                    }

                    if (this.index == 0) {
                        this.endOfData();
                        break;
                    }

                    var1 = this.iterables[this.index].iterator();
                    this.iterators[this.index] = var1;
                    if (!var1.hasNext()) {
                        this.endOfData();
                        break;
                    }
                }
            }

            return this.index >= 0;
        }
    }

    public T[] next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }

        while (this.index < this.iterators.length) {
            this.results[this.index] = (T)this.iterators[this.index].next();
            this.index++;
        }

        return (T[])((Object[])this.results.clone());
    }
}
