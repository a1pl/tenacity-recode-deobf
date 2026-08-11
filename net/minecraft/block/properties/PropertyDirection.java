package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.util.EnumFacing;

public class PropertyDirection extends PropertyEnum<EnumFacing> {
    protected PropertyDirection(String par0, Collection<EnumFacing> par1) {
        super(par0, EnumFacing.class, par1);
    }

    public static PropertyDirection create(String par0) {
        return create(par0, Predicates.alwaysTrue());
    }

    public static PropertyDirection create(String par0, Predicate<EnumFacing> par1) {
        return create(par0, Collections2.filter(Lists.newArrayList(EnumFacing.values()), par1));
    }

    public static PropertyDirection create(String par0, Collection<EnumFacing> par1) {
        return new PropertyDirection(par0, par1);
    }
}
