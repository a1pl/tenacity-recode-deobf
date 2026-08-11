package net.minecraft.util;

import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Cartesian {
    public static <T> Iterable<T[]> cartesianProduct(Class<T> par0, Iterable<? extends Iterable<? extends T>> par1) {
        return new Cartesian.Product<>(par0, toArray(Iterable.class, par1));
    }

    public static <T> Iterable<List<T>> cartesianProduct(Iterable<? extends Iterable<? extends T>> par0) {
        return arraysAsLists(cartesianProduct(Object.class, par0));
    }

    private static <T> Iterable<List<T>> arraysAsLists(Iterable<Object[]> par0) {
        return Iterables.transform(par0, new Cartesian.GetList());
    }

    private static <T> T[] toArray(Class<? super T> par0, Iterable<? extends T> par1) {
        ArrayList var2 = Lists.newArrayList();

        for (Object var4 : par1) {
            var2.add(var4);
        }

        return (T[])var2.toArray(createArray(par0, var2.size()));
    }

    private static <T> T[] createArray(Class<? super T> par0, int par1) {
        return (T[])((Object[])Array.newInstance(par0, par1));
    }

    static class GetList<T> implements Function<Object[], List<T>> {
        private GetList() {
        }

        public List<T> apply(Object[] par0) {
            return Arrays.asList((T[])par0);
        }
    }

    static class Product<T> implements Iterable<T[]> {
        private final Class<T> clazz;
        private final Iterable<? extends T>[] iterables;

        private Product(Class<T> par0, Iterable<? extends T>[] par1) {
            this.clazz = par0;
            this.iterables = par1;
        }

        @Override
        public Iterator<T[]> iterator() {
            return (Iterator<T[]>)(this.iterables.length <= 0
                ? Collections.singletonList((T)Cartesian.createArray(this.clazz, 0)).iterator()
                : new Cartesian$Product$ProductIterator(this.clazz, this.iterables));
        }
    }
}
