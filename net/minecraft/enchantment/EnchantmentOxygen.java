package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentOxygen extends Enchantment {
    public EnchantmentOxygen(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.ARMOR_HEAD);
        this.setName("oxygen");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 10 * par0;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 30;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }
}
