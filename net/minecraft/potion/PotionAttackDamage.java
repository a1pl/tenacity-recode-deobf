package net.minecraft.potion;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.util.ResourceLocation;

public class PotionAttackDamage extends Potion {
    protected PotionAttackDamage(int par0, ResourceLocation par1, boolean par2, int par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public double getAttributeModifierAmount(int par0, AttributeModifier par1) {
        return this.id == Potion.weakness.id ? -0.5F * (par0 + 1) : 1.3 * (par0 + 1);
    }
}
