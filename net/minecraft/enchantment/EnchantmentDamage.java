package net.minecraft.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDamage extends Enchantment {
    private static final String[] protectionName = new String[]{"all", "undead", "arthropods"};
    private static final int[] baseEnchantability = new int[]{1, 5, 5};
    private static final int[] levelEnchantability = new int[]{11, 8, 8};
    private static final int[] thresholdEnchantability = new int[]{20, 20, 20};
    public final int damageType;

    public EnchantmentDamage(int par0, ResourceLocation par1, int par2, int par3) {
        super(par0, par1, par2, EnumEnchantmentType.WEAPON);
        this.damageType = par3;
    }

    @Override
    public int getMinEnchantability(int par0) {
        return baseEnchantability[this.damageType] + (par0 - 1) * levelEnchantability[this.damageType];
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + thresholdEnchantability[this.damageType];
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public float calcDamageByCreature(int par0, EnumCreatureAttribute par1) {
        return this.damageType == 0
            ? par0 * 1.25F
            : (
                this.damageType == 1 && par1 == EnumCreatureAttribute.UNDEAD
                    ? par0 * 2.5F
                    : (this.damageType == 2 && par1 == EnumCreatureAttribute.ARTHROPOD ? par0 * 2.5F : 0.0F)
            );
    }

    @Override
    public String getName() {
        return "enchantment.damage." + protectionName[this.damageType];
    }

    @Override
    public boolean canApplyTogether(Enchantment par0) {
        return !(par0 instanceof EnchantmentDamage);
    }

    @Override
    public boolean canApply(ItemStack par0) {
        return par0.getItem() instanceof ItemAxe ? true : super.canApply(par0);
    }

    @Override
    public void onEntityDamaged(EntityLivingBase par0, Entity par1, int par2) {
        if (par1 instanceof EntityLivingBase) {
            EntityLivingBase var4 = (EntityLivingBase)par1;
            if (this.damageType == 2 && var4.getCreatureAttribute() == EnumCreatureAttribute.ARTHROPOD) {
                int var5 = 20 + par0.getRNG().nextInt(10 * par2);
                var4.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, var5, 3));
            }
        }
    }
}
