package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentKnockback extends Enchantment {
    protected EnchantmentKnockback(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.WEAPON);
        this.setName("knockback");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 5 + 20 * (par0 - 1);
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return super.getMinEnchantability(par0) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 2;
    }
}
