package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;

public class EnchantmentThorns extends Enchantment {
    public EnchantmentThorns(int par0, ResourceLocation par1, int par2) {
        super(par0, par1, par2, EnumEnchantmentType.ARMOR_TORSO);
        this.setName("thorns");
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
        return 3;
    }

    @Override
    public boolean canApply(ItemStack par0) {
        return par0.getItem() instanceof ItemArmor ? true : super.canApply(par0);
    }

    @Override
    public void onUserHurt(EntityLivingBase par0, Entity par1, int par2) {
        Random var4 = par0.getRNG();
        ItemStack var5 = EnchantmentHelper.getEnchantedItem(Enchantment.thorns, par0);
        if (func_92094_a(par2, var4)) {
            if (par1 != null) {
                par1.attackEntityFrom(DamageSource.causeThornsDamage(par0), func_92095_b(par2, var4));
                par1.playSound("damage.thorns", 0.5F, 1.0F);
            }

            if (var5 != null) {
                var5.damageItem(3, par0);
            }
        } else if (var5 != null) {
            var5.damageItem(1, par0);
        }
    }

    public static boolean func_92094_a(int par0, Random par1) {
        return par0 <= 0 ? false : par1.nextFloat() < 0.15F * par0;
    }

    public static int func_92095_b(int par0, Random par1) {
        return par0 > 10 ? par0 - 10 : 1 + par1.nextInt(4);
    }
}
