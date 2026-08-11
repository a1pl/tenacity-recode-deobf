package net.minecraft.entity.ai.attributes;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.server.management.LowerStringMap;

public abstract class BaseAttributeMap {
    protected final Map<IAttribute, IAttributeInstance> attributes = Maps.newHashMap();
    protected final Map<String, IAttributeInstance> attributesByName = new LowerStringMap<>();
    protected final Multimap<IAttribute, IAttribute> field_180377_c = HashMultimap.create();

    public IAttributeInstance getAttributeInstance(IAttribute par0) {
        return this.attributes.get(par0);
    }

    public IAttributeInstance getAttributeInstanceByName(String par0) {
        return this.attributesByName.get(par0);
    }

    public IAttributeInstance registerAttribute(IAttribute par0) {
        if (this.attributesByName.containsKey(par0.getAttributeUnlocalizedName())) {
            throw new IllegalArgumentException("Attribute is already registered!");
        }

        IAttributeInstance var2 = this.func_180376_c(par0);
        this.attributesByName.put(par0.getAttributeUnlocalizedName(), var2);
        this.attributes.put(par0, var2);

        for (IAttribute var3 = par0.func_180372_d(); var3 != null; var3 = var3.func_180372_d()) {
            this.field_180377_c.put(var3, par0);
        }

        return var2;
    }

    protected abstract IAttributeInstance func_180376_c(IAttribute par0);

    public Collection<IAttributeInstance> getAllAttributes() {
        return this.attributesByName.values();
    }

    public void func_180794_a(IAttributeInstance par0) {
    }

    public void removeAttributeModifiers(Multimap<String, AttributeModifier> par0) {
        for (Entry var3 : par0.entries()) {
            IAttributeInstance var4 = this.getAttributeInstanceByName((String)var3.getKey());
            if (var4 != null) {
                var4.removeModifier((AttributeModifier)var3.getValue());
            }
        }
    }

    public void applyAttributeModifiers(Multimap<String, AttributeModifier> par0) {
        for (Entry var3 : par0.entries()) {
            IAttributeInstance var4 = this.getAttributeInstanceByName((String)var3.getKey());
            if (var4 != null) {
                var4.removeModifier((AttributeModifier)var3.getValue());
                var4.applyModifier((AttributeModifier)var3.getValue());
            }
        }
    }
}
