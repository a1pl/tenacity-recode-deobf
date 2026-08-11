package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowInfinite extends Enchantment {
    public EnchantmentArrowInfinite(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.BOW);
        this.setName("arrowInfinite");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 20;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return 50;
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }
}
