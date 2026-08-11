package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowDamage extends Enchantment {
    public EnchantmentArrowDamage(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.BOW);
        this.setName("arrowDamage");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 1 + (par0 - 1) * 10;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 15;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }
}
