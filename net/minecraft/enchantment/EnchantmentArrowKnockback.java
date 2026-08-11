package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowKnockback extends Enchantment {
    public EnchantmentArrowKnockback(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.BOW);
        this.setName("arrowKnockback");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 12 + (par0 - 1) * 20;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 25;
    }

    @Override
    public int getMaxLevel() {
        return 2;
    }
}
