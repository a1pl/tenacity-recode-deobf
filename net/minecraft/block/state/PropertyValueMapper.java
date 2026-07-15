package net.minecraft.block.state;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.properties.IProperty;

public class PropertyValueMapper {
   private static final Map<IProperty, PropertyValueMapper.Entry> entryCache = new IdentityHashMap<>();
   private static final Map<BlockState, PropertyValueMapper> mapperCache = new IdentityHashMap<>();
   private final PropertyValueMapper.Entry[] sortedEntries;
   private final Map<IProperty, Integer> bitPositions;
   final IBlockState[] stateMap;

   public static PropertyValueMapper getOrCreate(BlockState var0) {
      PropertyValueMapper var1 = mapperCache.get(var0);
      if (var1 == null) {
         var1 = new PropertyValueMapper(var0);
         mapperCache.put(var0, var1);
      }

      return var1;
   }

   static PropertyValueMapper.Entry getEntry(IProperty var0) {
      PropertyValueMapper.Entry var1 = entryCache.get(var0);
      if (var1 == null) {
         var1 = new PropertyValueMapper.Entry(var0);
         entryCache.put(var0, var1);
      }

      return var1;
   }

   private PropertyValueMapper(BlockState var1) {
      Collection var2 = var1.getProperties();
      ArrayList var3 = new ArrayList(var2);
      var3.sort(new Comparator<IProperty>() {
         public int compare(IProperty var1, IProperty var2x) {
            PropertyValueMapper.Entry var3x = PropertyValueMapper.getEntry(var1);
            PropertyValueMapper.Entry var4 = PropertyValueMapper.getEntry(var2x);
            int var5 = var3x.bitSize - var1.getAllowedValues().size();
            int var6 = var4.bitSize - var2x.getAllowedValues().size();
            return var5 - var6;
         }
      });
      this.sortedEntries = new PropertyValueMapper.Entry[var3.size()];
      this.bitPositions = new IdentityHashMap<>(var3.size());
      int var4 = 0;
      PropertyValueMapper.Entry var5 = null;

      for (int var6 = 0; var6 < var3.size(); var6++) {
         PropertyValueMapper.Entry var7 = getEntry((IProperty)var3.get(var6));
         this.sortedEntries[var6] = var7;
         this.bitPositions.put(var7.property, var4);
         var4 += var7.bits;
         var5 = var7;
      }

      if (var5 == null) {
         this.stateMap = new IBlockState[1];
      } else {
         int var8 = (1 << var4 - var5.bits) * var5.property.getAllowedValues().size();
         this.stateMap = new IBlockState[var8];
      }
   }

   int generateValue(IBlockState var1) {
      int var2 = 0;
      int var3 = 0;

      for (PropertyValueMapper.Entry var7 : this.sortedEntries) {
         int var8 = var7.get(var1.getValue(var7.property));
         var2 |= var8 << var3;
         var3 += var7.bits;
      }

      this.stateMap[var2] = var1;
      return var2;
   }

   IBlockState withProperty(int var1, IProperty<?> var2, Object var3) {
      PropertyValueMapper.Entry var4 = getEntry(var2);
      Integer var5 = this.bitPositions.get(var2);
      if (var5 != null && var4 != null) {
         int var6 = var5;
         int var7 = var4.get(var3);
         if (var7 < 0) {
            return null;
         } else {
            int var8 = var4.bitSize - 1 << var6;
            int var9 = var1 & ~var8 | var7 << var6;
            return this.stateMap[var9];
         }
      } else {
         return null;
      }
   }

   IBlockState getByValue(int var1) {
      return this.stateMap[var1];
   }

   public static class Entry {
      final IProperty property;
      final int bitSize;
      final int bits;
      final HashMap<Object, Integer> valueToIndex;

      Entry(IProperty var1) {
         this.property = var1;
         int var2 = var1.getAllowedValues().size();
         this.bitSize = roundUpPowerOfTwo(var2);
         int var3 = 0;

         for (int var4 = this.bitSize; var4 != 0; var4 >>= 1) {
            var3++;
         }

         this.bits = var3;
         this.valueToIndex = new HashMap<>(var2);
         int var5 = 0;

         for (Object var7 : var1.getAllowedValues()) {
            this.valueToIndex.put(var7, var5++);
         }
      }

      public int get(Object var1) {
         Integer var2 = this.valueToIndex.get(var1);
         return var2 != null ? var2 : -1;
      }

      private static int roundUpPowerOfTwo(int var0) {
         if (var0 <= 0) {
            return 1;
         } else {
            int var1 = Integer.highestOneBit(var0);
            return var1 == var0 ? var0 : var1 << 1;
         }
      }
   }
}
