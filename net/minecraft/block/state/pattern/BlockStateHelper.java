package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;

public class BlockStateHelper implements Predicate<IBlockState> {
    private final BlockState blockstate;
    private final Map<IProperty, Predicate> propertyPredicates = Maps.newHashMap();

    private BlockStateHelper(BlockState par0) {
        this.blockstate = par0;
    }

    public static BlockStateHelper forBlock(Block par0) {
        return new BlockStateHelper(par0.getBlockState());
    }

    public boolean apply(IBlockState par0) {
        if (par0 != null && par0.getBlock().equals(this.blockstate.getBlock())) {
            for (Entry var3 : this.propertyPredicates.entrySet()) {
                Comparable var4 = par0.getValue((IProperty<Comparable>)var3.getKey());
                if (!((Predicate)var3.getValue()).apply(var4)) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public <V extends Comparable<V>> BlockStateHelper where(IProperty<V> par0, Predicate<? extends V> par1) {
        if (!this.blockstate.getProperties().contains(par0)) {
            throw new IllegalArgumentException(this.blockstate + " cannot support property " + par0);
        }

        this.propertyPredicates.put(par0, par1);
        return this;
    }
}
