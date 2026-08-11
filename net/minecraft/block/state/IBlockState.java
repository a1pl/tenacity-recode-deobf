package net.minecraft.block.state;

import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;

public interface IBlockState {
    Collection<IProperty> getPropertyNames();

    <T extends Comparable<T>> T getValue(IProperty<T> par0);

    <T extends Comparable<T>, V extends T> IBlockState withProperty(IProperty<T> par0, V par1);

    <T extends Comparable<T>> IBlockState cycleProperty(IProperty<T> par0);

    ImmutableMap<IProperty, Comparable> getProperties();

    Block getBlock();
}
