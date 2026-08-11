package net.minecraft.entity.ai.attributes;

import java.util.Collection;
import java.util.UUID;

public interface IAttributeInstance {
    IAttribute getAttribute();

    double getBaseValue();

    void setBaseValue(double par0);

    Collection<AttributeModifier> getModifiersByOperation(int par0);

    Collection<AttributeModifier> func_111122_c();

    boolean hasModifier(AttributeModifier par0);

    AttributeModifier getModifier(UUID par0);

    void applyModifier(AttributeModifier par0);

    void removeModifier(AttributeModifier par0);

    void removeAllModifiers();

    double getAttributeValue();
}
