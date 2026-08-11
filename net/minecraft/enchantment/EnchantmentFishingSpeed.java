package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentFishingSpeed extends Enchantment {
    protected EnchantmentFishingSpeed(int par0, ResourceLocation par1, int par2, EnumEnchantmentType par3) {
        super(par0, par1, par2, par3);
        this.setName("fishingSpeed");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 15 + (par0 - 1) * 9;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return super.getMinEnchantability(par0) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }
}
