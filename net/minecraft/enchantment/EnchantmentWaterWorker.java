package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentWaterWorker extends Enchantment {
    public EnchantmentWaterWorker(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.ARMOR_HEAD);
        this.setName("waterWorker");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 1;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 40;
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }
}
