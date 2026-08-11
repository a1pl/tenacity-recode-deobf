package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentFireAspect extends Enchantment {
    protected EnchantmentFireAspect(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.WEAPON);
        this.setName("fire");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 10 + 20 * (par0 - 1);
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
