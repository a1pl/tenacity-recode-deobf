package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ModifiableAttributeInstance implements IAttributeInstance {
    private final BaseAttributeMap attributeMap;
    private final IAttribute genericAttribute;
    private final Map<Integer, Set<AttributeModifier>> mapByOperation = Maps.newHashMap();
    private final Map<String, Set<AttributeModifier>> mapByName = Maps.newHashMap();
    private final Map<UUID, AttributeModifier> mapByUUID = Maps.newHashMap();
    private double baseValue;
    private boolean needsUpdate = true;
    private double cachedValue;

    public ModifiableAttributeInstance(BaseAttributeMap par0, IAttribute par1) {
        this.attributeMap = par0;
        this.genericAttribute = par1;
        this.baseValue = par1.getDefaultValue();

        for (int var3 = 0; var3 < 3; var3++) {
            this.mapByOperation.put(var3, Sets.newHashSet());
        }
    }

    @Override
    public IAttribute getAttribute() {
        return this.genericAttribute;
    }

    @Override
    public double getBaseValue() {
        return this.baseValue;
    }

    @Override
    public void setBaseValue(double par0) {
        if (par0 != this.getBaseValue()) {
            this.baseValue = par0;
            this.flagForUpdate();
        }
    }

    @Override
    public Collection<AttributeModifier> getModifiersByOperation(int par0) {
        return this.mapByOperation.get(par0);
    }

    @Override
    public Collection<AttributeModifier> func_111122_c() {
        HashSet var1 = Sets.newHashSet();

        for (int var2 = 0; var2 < 3; var2++) {
            var1.addAll(this.getModifiersByOperation(var2));
        }

        return var1;
    }

    @Override
    public AttributeModifier getModifier(UUID par0) {
        return this.mapByUUID.get(par0);
    }

    @Override
    public boolean hasModifier(AttributeModifier par0) {
        return this.mapByUUID.get(par0.getID()) != null;
    }

    @Override
    public void applyModifier(AttributeModifier par0) {
        if (this.getModifier(par0.getID()) != null) {
            throw new IllegalArgumentException("Modifier is already applied on this attribute!");
        }

        Set var2 = this.mapByName.get(par0.getName());
        if (var2 == null) {
            var2 = Sets.newHashSet();
            this.mapByName.put(par0.getName(), var2);
        }

        this.mapByOperation.get(par0.getOperation()).add(par0);
        var2.add(par0);
        this.mapByUUID.put(par0.getID(), par0);
        this.flagForUpdate();
    }

    protected void flagForUpdate() {
        this.needsUpdate = true;
        this.attributeMap.func_180794_a(this);
    }

    @Override
    public void removeModifier(AttributeModifier par0) {
        for (int var2 = 0; var2 < 3; var2++) {
            Set var3 = this.mapByOperation.get(var2);
            var3.remove(par0);
        }

        Set var4 = this.mapByName.get(par0.getName());
        if (var4 != null) {
            var4.remove(par0);
            if (var4.isEmpty()) {
                this.mapByName.remove(par0.getName());
            }
        }

        this.mapByUUID.remove(par0.getID());
        this.flagForUpdate();
    }

    @Override
    public void removeAllModifiers() {
        Collection var1 = this.func_111122_c();
        if (var1 != null) {
            for (AttributeModifier var3 : Lists.newArrayList(var1)) {
                this.removeModifier(var3);
            }
        }
    }

    @Override
    public double getAttributeValue() {
        if (this.needsUpdate) {
            this.cachedValue = this.computeValue();
            this.needsUpdate = false;
        }

        return this.cachedValue;
    }

    private double computeValue() {
        double var1 = this.getBaseValue();

        for (AttributeModifier var4 : this.func_180375_b(0)) {
            var1 += var4.getAmount();
        }

        double var7 = var1;

        for (AttributeModifier var6 : this.func_180375_b(1)) {
            var7 += var1 * var6.getAmount();
        }

        for (AttributeModifier var9 : this.func_180375_b(2)) {
            var7 *= 1.0 + var9.getAmount();
        }

        return this.genericAttribute.clampValue(var7);
    }

    private Collection<AttributeModifier> func_180375_b(int par0) {
        HashSet var2 = Sets.newHashSet(this.getModifiersByOperation(par0));

        for (IAttribute var3 = this.genericAttribute.func_180372_d(); var3 != null; var3 = var3.func_180372_d()) {
            IAttributeInstance var4 = this.attributeMap.getAttributeInstance(var3);
            if (var4 != null) {
                var2.addAll(var4.getModifiersByOperation(par0));
            }
        }

        return var2;
    }
}
