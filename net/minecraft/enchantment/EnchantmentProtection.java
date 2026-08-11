package net.minecraft.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class EnchantmentProtection extends Enchantment {
    private static final String[] protectionName = new String[]{"all", "fire", "fall", "explosion", "projectile"};
    private static final int[] baseEnchantability = new int[]{1, 10, 5, 5, 3};
    private static final int[] levelEnchantability = new int[]{11, 8, 6, 8, 6};
    private static final int[] thresholdEnchantability = new int[]{20, 12, 10, 12, 15};
    public final int protectionType;

    public EnchantmentProtection(int par0, ResourceLocation par1, int par2, int par3) {
        super(par0, par1, par2, EnumEnchantmentType.ARMOR);
        this.protectionType = par3;
        if (par3 == 2) {
            this.type = EnumEnchantmentType.ARMOR_FEET;
        }
    }

    @Override
    public int getMinEnchantability(int par0) {
        return baseEnchantability[this.protectionType] + (par0 - 1) * levelEnchantability[this.protectionType];
    }

    @Override
    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + thresholdEnchantability[this.protectionType];
    }

    @Override
    public int getMaxLevel() {
        return 4;
    }

    @Override
    public int calcModifierDamage(int par0, DamageSource par1) {
        if (par1.canHarmInCreative()) {
            return 0;
        }

        float var3 = (6 + par0 * par0) / 3.0F;
        return this.protectionType == 0
            ? MathHelper.floor_float(var3 * 0.75F)
            : (
                this.protectionType == 1 && par1.isFireDamage()
                    ? MathHelper.floor_float(var3 * 1.25F)
                    : (
                        this.protectionType == 2 && par1 == DamageSource.fall
                            ? MathHelper.floor_float(var3 * 2.5F)
                            : (
                                this.protectionType == 3 && par1.isExplosion()
                                    ? MathHelper.floor_float(var3 * 1.5F)
                                    : (
                                        this.protectionType == 4 && par1.isProjectile()
                                            ? MathHelper.floor_float(var3 * 1.5F)
                                            : 0
                                    )
                            )
                    )
            );
    }

    @Override
    public String getName() {
        return "enchantment.protect." + protectionName[this.protectionType];
    }

    @Override
    public boolean canApplyTogether(Enchantment par0) {
        if (!(par0 instanceof EnchantmentProtection)) {
            return super.canApplyTogether(par0);
        }

        EnchantmentProtection var2 = (EnchantmentProtection)par0;
        return var2.protectionType == this.protectionType
            ? false
            : this.protectionType == 2 || var2.protectionType == 2;
    }

    public static int getFireTimeForEntity(Entity par0, int par1) {
        int var2 = EnchantmentHelper.getMaxEnchantmentLevel(Enchantment.fireProtection.effectId, par0.getInventory());
        if (var2 > 0) {
            par1 -= MathHelper.floor_float((float)par1 * var2 * 0.15F);
        }

        return par1;
    }

    public static double func_92092_a(Entity par0, double par1) {
        int var3 = EnchantmentHelper.getMaxEnchantmentLevel(Enchantment.blastProtection.effectId, par0.getInventory());
        if (var3 > 0) {
            par1 -= MathHelper.floor_double(par1 * (var3 * 0.15F));
        }

        return par1;
    }
}
