package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.MoreObjects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.Cartesian;
import net.minecraft.util.MapPopulator;

public class BlockState {
    private static final Joiner COMMA_JOINER = Joiner.on(", ");
    private static final Function<IProperty, String> GET_NAME_FUNC = new Function<IProperty, String>() {
        public String apply(IProperty par0) {
            return par0 == null ? "<NULL>" : par0.getName();
        }
    };
    private final Block block;
    private final ImmutableList<IProperty> properties;
    private final ImmutableList<IBlockState> validStates;

    public BlockState(Block par0, IProperty... par1) {
        this.block = par0;
        Arrays.sort(par1, new Comparator<IProperty>() {
            public int compare(IProperty par0, IProperty par1x) {
                return par0.getName().compareTo(par1x.getName());
            }
        });
        this.properties = ImmutableList.copyOf(par1);
        LinkedHashMap var3 = Maps.newLinkedHashMap();
        ArrayList var4 = Lists.newArrayList();
        PropertyValueMapper var5 = PropertyValueMapper.ENABLED ? PropertyValueMapper.getOrCreate(this) : null;

        for (List var7 : Cartesian.cartesianProduct(this.getAllowedValues())) {
            Map var8 = MapPopulator.createMap(this.properties, var7);
            BlockState.StateImplementation var9 = new BlockState.StateImplementation(par0, ImmutableMap.copyOf(var8));
            if (var5 != null) {
                var9.owner = var5;
            }

            var3.put(var8, var9);
            var4.add(var9);
        }

        for (BlockState.StateImplementation var12 : var4) {
            var12.buildPropertyValueTable(var3);
        }

        this.validStates = ImmutableList.copyOf(var4);
        if (var5 != null && var4.size() > 1) {
            double var11 = (var4.size() * 640.0 - var4.size() * 8.0 - var5.stateMap.length * 4.0) / 1024.0;
            if (var11 > 1.0) {
                System.out
                    .println(
                        "[FoamFix-BlockState] "
                            + par0.getLocalizedName()
                            + ": "
                            + var4.size()
                            + " states, ~"
                            + (int)var11
                            + " KB saved"
                    );
            }
        }
    }

    public ImmutableList<IBlockState> getValidStates() {
        return this.validStates;
    }

    private List<Iterable<Comparable>> getAllowedValues() {
        ArrayList var1 = Lists.newArrayList();

        for (int var2 = 0; var2 < this.properties.size(); var2++) {
            var1.add(((IProperty)this.properties.get(var2)).getAllowedValues());
        }

        return var1;
    }

    public IBlockState getBaseState() {
        return (IBlockState)this.validStates.get(0);
    }

    public Block getBlock() {
        return this.block;
    }

    public Collection<IProperty> getProperties() {
        return this.properties;
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
            .add("block", Block.blockRegistry.getNameForObject(this.block))
            .add("properties", Iterables.transform(this.properties, GET_NAME_FUNC))
            .toString();
    }

    static class StateImplementation extends BlockStateBase {
        private final Block block;
        private final ImmutableMap<IProperty, Comparable> properties;
        PropertyValueMapper owner;
        int value;
        private ImmutableTable<IProperty, Comparable, IBlockState> propertyValueTable;

        private StateImplementation(Block par0, ImmutableMap<IProperty, Comparable> par1) {
            this.block = par0;
            this.properties = par1;
        }

        @Override
        public Collection<IProperty> getPropertyNames() {
            return Collections.unmodifiableCollection(this.properties.keySet());
        }

        @Override
        public <T extends Comparable<T>> T getValue(IProperty<T> par0) {
            if (!this.properties.containsKey(par0)) {
                throw new IllegalArgumentException(
                    "Cannot get property " + par0 + " as it does not exist in " + this.block.getBlockState()
                );
            } else {
                return (T)par0.getValueClass().cast(this.properties.get(par0));
            }
        }

        @Override
        public <T extends Comparable<T>, V extends T> IBlockState withProperty(IProperty<T> par0, V par1) {
            if (!this.properties.containsKey(par0)) {
                throw new IllegalArgumentException(
                    "Cannot set property " + par0 + " as it does not exist in " + this.block.getBlockState()
                );
            } else if (!par0.getAllowedValues().contains(par1)) {
                throw new IllegalArgumentException(
                    "Cannot set property "
                        + par0
                        + " to "
                        + par1
                        + " on block "
                        + Block.blockRegistry.getNameForObject(this.block)
                        + ", it is not an allowed value"
                );
            } else if (this.properties.get(par0) == par1) {
                return this;
            } else {
                return PropertyValueMapper.ENABLED && this.owner != null
                    ? this.owner.withProperty(this.value, par0, par1)
                    : (IBlockState)this.propertyValueTable.get(par0, par1);
            }
        }

        @Override
        public ImmutableMap<IProperty, Comparable> getProperties() {
            return this.properties;
        }

        @Override
        public Block getBlock() {
            return this.block;
        }

        @Override
        public boolean equals(Object par0) {
            return this == par0;
        }

        @Override
        public int hashCode() {
            return this.properties.hashCode();
        }

        public void buildPropertyValueTable(Map<Map<IProperty, Comparable>, BlockState.StateImplementation> par0) {
            if (PropertyValueMapper.ENABLED && this.owner != null) {
                this.value = this.owner.generateValue(this);
            } else {
                if (this.propertyValueTable != null) {
                    throw new IllegalStateException();
                }

                HashBasedTable var2 = HashBasedTable.create();
                UnmodifiableIterator var3 = this.properties.keySet().iterator();

                while (var3.hasNext()) {
                    IProperty var4 = (IProperty)var3.next();

                    for (Comparable var6 : var4.getAllowedValues()) {
                        if (var6 != this.properties.get(var4)) {
                            var2.put(var4, var6, par0.get(this.getPropertiesWithValue(var4, var6)));
                        }
                    }
                }

                this.propertyValueTable = ImmutableTable.copyOf(var2);
            }
        }

        private Map<IProperty, Comparable> getPropertiesWithValue(IProperty par0, Comparable par1) {
            HashMap var3 = Maps.newHashMap(this.properties);
            var3.put(par0, par1);
            return var3;
        }
    }
}
