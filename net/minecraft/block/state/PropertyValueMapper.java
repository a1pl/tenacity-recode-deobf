package net.minecraft.block.state;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.properties.IProperty;

public class PropertyValueMapper {
    public static boolean ENABLED = true;
    private static final Map<IProperty, PropertyValueMapper.Entry> entryCache = new IdentityHashMap<>();
    private static final Map<BlockState, PropertyValueMapper> mapperCache = new IdentityHashMap<>();
    private final PropertyValueMapper.Entry[] sortedEntries;
    private final Map<IProperty, Integer> bitPositions;
    final IBlockState[] stateMap;

    public static PropertyValueMapper getOrCreate(BlockState par0) {
        PropertyValueMapper var1 = mapperCache.get(par0);
        if (var1 == null) {
            var1 = new PropertyValueMapper(par0);
            mapperCache.put(par0, var1);
        }

        return var1;
    }

    static PropertyValueMapper.Entry getEntry(IProperty par0) {
        PropertyValueMapper.Entry var1 = entryCache.get(par0);
        if (var1 == null) {
            var1 = new PropertyValueMapper.Entry(par0);
            entryCache.put(par0, var1);
        }

        return var1;
    }

    private PropertyValueMapper(BlockState par0) {
        Collection var2 = par0.getProperties();
        ArrayList var3 = new ArrayList(var2);
        var3.sort(new Comparator<IProperty>() {
            public int compare(IProperty par0, IProperty par1) {
                PropertyValueMapper.Entry var3x = PropertyValueMapper.getEntry(par0);
                PropertyValueMapper.Entry var4 = PropertyValueMapper.getEntry(par1);
                int var5 = var3x.bitSize - par0.getAllowedValues().size();
                int var6 = var4.bitSize - par1.getAllowedValues().size();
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

    int generateValue(IBlockState par0) {
        int var2 = 0;
        int var3 = 0;

        for (PropertyValueMapper.Entry var7 : this.sortedEntries) {
            int var8 = var7.get(par0.getValue(var7.property));
            var2 |= var8 << var3;
            var3 += var7.bits;
        }

        this.stateMap[var2] = par0;
        return var2;
    }

    IBlockState withProperty(int par0, IProperty<?> par1, Object par2) {
        PropertyValueMapper.Entry var4 = getEntry(par1);
        Integer var5 = this.bitPositions.get(par1);
        if (var5 != null && var4 != null) {
            int var6 = var5;
            int var7 = var4.get(par2);
            if (var7 < 0) {
                return null;
            }

            int var8 = var4.bitSize - 1 << var6;
            int var9 = par0 & ~var8 | var7 << var6;
            return this.stateMap[var9];
        } else {
            return null;
        }
    }

    IBlockState getByValue(int par0) {
        return this.stateMap[par0];
    }

    public static class Entry {
        final IProperty property;
        final int bitSize;
        final int bits;
        final HashMap<Object, Integer> valueToIndex;

        Entry(IProperty par0) {
            this.property = par0;
            int var2 = par0.getAllowedValues().size();
            this.bitSize = roundUpPowerOfTwo(var2);
            int var3 = 0;

            for (int var4 = this.bitSize; var4 != 0; var4 >>= 1) {
                var3++;
            }

            this.bits = var3;
            this.valueToIndex = new HashMap<>(var2);
            int var5 = 0;

            for (Object var7 : par0.getAllowedValues()) {
                this.valueToIndex.put(var7, var5++);
            }
        }

        public int get(Object par0) {
            Integer var2 = this.valueToIndex.get(par0);
            return var2 != null ? var2 : -1;
        }

        private static int roundUpPowerOfTwo(int par0) {
            if (par0 <= 0) {
                return 1;
            }

            int var1 = Integer.highestOneBit(par0);
            return var1 == par0 ? par0 : var1 << 1;
        }
    }
}
