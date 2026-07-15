package net.minecraft.util;

import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class Cartesian {
   public static <T> Iterable<T[]> cartesianProduct(Class<T> var0, Iterable<? extends Iterable<? extends T>> var1) {
      return new Cartesian.Product<>(var0, toArray(Iterable.class, var1));
   }

   public static <T> Iterable<List<T>> cartesianProduct(Iterable<? extends Iterable<? extends T>> var0) {
      return arraysAsLists(cartesianProduct(Object.class, var0));
   }

   private static <T> Iterable<List<T>> arraysAsLists(Iterable<Object[]> var0) {
      return Iterables.transform(var0, new Cartesian.GetList());
   }

   private static <T> T[] toArray(Class<? super T> var0, Iterable<? extends T> var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Object var4 : var1) {
         var2.add(var4);
      }

      return (T[])var2.toArray(createArray(var0, var2.size()));
   }

   private static <T> T[] createArray(Class<? super T> var0, int var1) {
      return (T[])((Object[])Array.newInstance(var0, var1));
   }

   static class GetList<T> implements Function<Object[], List<T>> {
      private GetList() {
      }

      public List<T> apply(Object[] var1) {
         return Arrays.asList((T[])var1);
      }
   }

   static class Product<T> implements Iterable<T[]> {
      private final Class<T> clazz;
      private final Iterable<? extends T>[] iterables;

      private Product(Class<T> var1, Iterable<? extends T>[] var2) {
         this.clazz = var1;
         this.iterables = var2;
      }

      @Override
      public Iterator<T[]> iterator() {
         return (Iterator<T[]>)(this.iterables.length <= 0
            ? Collections.singletonList(Cartesian.createArray(this.clazz, 0)).iterator()
            : new Cartesian.Product.ProductIterator(this.clazz, this.iterables));
      }

      static class ProductIterator<T> extends UnmodifiableIterator<T[]> {
         private int index = -2;
         private final Iterable<? extends T>[] iterables;
         private final Iterator<? extends T>[] iterators;
         private final T[] results;

         private ProductIterator(Class<T> var1, Iterable<? extends T>[] var2) {
            this.iterables = var2;
            this.iterators = Cartesian.createArray(Iterator.class, this.iterables.length);

            for (int var3 = 0; var3 < this.iterables.length; var3++) {
               this.iterators[var3] = var2[var3].iterator();
            }

            this.results = (T[])Cartesian.createArray(var1, this.iterators.length);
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
            } else {
               while (this.index < this.iterators.length) {
                  this.results[this.index] = (T)this.iterators[this.index].next();
                  this.index++;
               }

               return (T[])((Object[])this.results.clone());
            }
         }
      }
   }
}
