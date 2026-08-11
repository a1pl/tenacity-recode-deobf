package net.minecraft.enchantment;

import net.minecraft.util.WeightedRandom;

public class EnchantmentData extends WeightedRandom.Item {
    public final Enchantment enchantmentobj;
    public final int enchantmentLevel;

    public EnchantmentData(Enchantment par0, int par1) {
        super(par0.getWeight());
        this.enchantmentobj = par0;
        this.enchantmentLevel = par1;
    }
}
