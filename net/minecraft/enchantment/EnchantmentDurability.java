package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDurability extends Enchantment {
    protected EnchantmentDurability(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.BREAKABLE);
        this.setName("durability");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 5 + (par0 - 1) * 8;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return super.getMinEnchantability(par0) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public boolean canApply(ItemStack par0) {
        return par0.isItemStackDamageable() ? true : super.canApply(par0);
    }

    public static boolean negateDamage(ItemStack par0, int par1, Random par2) {
        return par0.getItem() instanceof ItemArmor && par2.nextFloat() < 0.6F ? false : par2.nextInt(par1 + 1) > 0;
    }
}
