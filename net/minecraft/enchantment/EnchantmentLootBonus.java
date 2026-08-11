package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class EnchantmentLootBonus extends Enchantment {
    protected EnchantmentLootBonus(int par0, ResourceLocation par1, int par2, EnumEnchantmentType par3) {
        super(par0, par1, par2, par3);
        if (par3 == EnumEnchantmentType.DIGGER) {
            this.setName("lootBonusDigger");
        } else if (par3 == EnumEnchantmentType.FISHING_ROD) {
            this.setName("lootBonusFishing");
        } else {
            this.setName("lootBonus");
        }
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

    @Override
    public boolean canApplyTogether(Enchantment par0) {
        return super.canApplyTogether(par0) && par0.effectId != silkTouch.effectId;
    }
}
