package net.minecraft.enchantment;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDigging extends Enchantment {
    protected EnchantmentDigging(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.DIGGER);
        this.setName("digging");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 1 + 10 * (par0 - 1);
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return super.getMinEnchantability(par0) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public boolean canApply(ItemStack par0) {
        return par0.getItem() == Items.shears ? true : super.canApply(par0);
    }
}
