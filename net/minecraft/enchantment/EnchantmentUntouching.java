package net.minecraft.enchantment;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentUntouching extends Enchantment {
    protected EnchantmentUntouching(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.DIGGER);
        this.setName("untouching");
    }

    @Override
    public int getMinEnchantability(int par0) {
        return 15;
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return super.getMinEnchantability(par0) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    public boolean canApplyTogether(Enchantment par0) {
        return super.canApplyTogether(par0) && par0.effectId != fortune.effectId;
    }

    @Override
    public boolean canApply(ItemStack par0) {
        return par0.getItem() == Items.shears ? true : super.canApply(par0);
    }
}
