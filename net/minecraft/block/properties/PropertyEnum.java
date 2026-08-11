package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import net.minecraft.util.IStringSerializable;

public class PropertyEnum<T extends Enum<T> & IStringSerializable> extends PropertyHelper<T> {
    private final ImmutableSet<T> allowedValues;
    private final Map<String, T> nameToValue = Maps.newHashMap();

    protected PropertyEnum(String par0, Class<T> par1, Collection<T> par2) {
        super(par0, par1);
        this.allowedValues = ImmutableSet.copyOf(par2);

        for (Enum var5 : par2) {
            String var6 = ((IStringSerializable)var5).getName();
            if (this.nameToValue.containsKey(var6)) {
                throw new IllegalArgumentException("Multiple values have the same name '" + var6 + "'");
            }

            this.nameToValue.put(var6, (T)var5);
        }
    }

    @Override
    public Collection<T> getAllowedValues() {
        return this.allowedValues;
    }

    public String getName(T par0) {
        return ((IStringSerializable)par0).getName();
    }

    public static <T extends Enum<T> & IStringSerializable> PropertyEnum<T> create(String par0, Class<T> par1) {
        return create(par0, par1, Predicates.alwaysTrue());
    }

    public static <T extends Enum<T> & IStringSerializable> PropertyEnum<T> create(
        String par0, Class<T> par1, Predicate<T> par2
    ) {
        return create(par0, par1, Collections2.filter(Lists.newArrayList(par1.getEnumConstants()), par2));
    }

    public static <T extends Enum<T> & IStringSerializable> PropertyEnum<T> create(
        String par0, Class<T> par1, T... par2
    ) {
        return create(par0, par1, Lists.newArrayList(par2));
    }

    public static <T extends Enum<T> & IStringSerializable> PropertyEnum<T> create(
        String par0, Class<T> par1, Collection<T> par2
    ) {
        return new PropertyEnum<>(par0, par1, par2);
    }
}
