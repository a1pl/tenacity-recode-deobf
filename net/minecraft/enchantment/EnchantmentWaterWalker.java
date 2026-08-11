package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentWaterWalker extends Enchantment {
    public EnchantmentWaterWalker(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.ARMOR_FEET);
        this.setName("waterWalker");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return par0 * 10;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 15;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }
}
