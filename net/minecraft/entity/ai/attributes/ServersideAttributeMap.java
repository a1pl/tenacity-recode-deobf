package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.management.LowerStringMap;

public class ServersideAttributeMap extends BaseAttributeMap {
    private final Set<IAttributeInstance> attributeInstanceSet = Sets.newHashSet();
    protected final Map<String, IAttributeInstance> descriptionToAttributeInstanceMap = new LowerStringMap<>();

    public ModifiableAttributeInstance getAttributeInstance(IAttribute par0) {
        return (ModifiableAttributeInstance)super.getAttributeInstance(par0);
    }

    public ModifiableAttributeInstance getAttributeInstanceByName(String par0) {
        IAttributeInstance var2 = super.getAttributeInstanceByName(par0);
        if (var2 == null) {
            var2 = this.descriptionToAttributeInstanceMap.get(par0);
        }

        return (ModifiableAttributeInstance)var2;
    }

    @Override
    public IAttributeInstance registerAttribute(IAttribute par0) {
        IAttributeInstance var2 = super.registerAttribute(par0);
        if (par0 instanceof RangedAttribute && ((RangedAttribute)par0).getDescription() != null) {
            this.descriptionToAttributeInstanceMap.put(((RangedAttribute)par0).getDescription(), var2);
        }

        return var2;
    }

    @Override
    protected IAttributeInstance func_180376_c(IAttribute par0) {
        return new ModifiableAttributeInstance(this, par0);
    }

    @Override
    public void func_180794_a(IAttributeInstance par0) {
        if (par0.getAttribute().getShouldWatch()) {
            this.attributeInstanceSet.add(par0);
        }

        for (IAttribute var3 : this.field_180377_c.get(par0.getAttribute())) {
            ModifiableAttributeInstance var4 = this.getAttributeInstance(var3);
            if (var4 != null) {
                var4.flagForUpdate();
            }
        }
    }

    public Set<IAttributeInstance> getAttributeInstanceSet() {
        return this.attributeInstanceSet;
    }

    public Collection<IAttributeInstance> getWatchedAttributes() {
        HashSet var1 = Sets.newHashSet();

        for (IAttributeInstance var3 : this.getAllAttributes()) {
            if (var3.getAttribute().getShouldWatch()) {
                var1.add(var3);
            }
        }

        return var1;
    }
}
