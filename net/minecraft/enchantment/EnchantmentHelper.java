package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.WeightedRandom;

public class EnchantmentHelper {
    private static final Random enchantmentRand = new Random();
    private static final EnchantmentHelper.ModifierDamage enchantmentModifierDamage = new EnchantmentHelper.ModifierDamage(
        
    );
    private static final EnchantmentHelper.ModifierLiving enchantmentModifierLiving = new EnchantmentHelper.ModifierLiving(
        
    );
    private static final EnchantmentHelper.HurtIterator ENCHANTMENT_ITERATOR_HURT = new EnchantmentHelper.HurtIterator();
    private static final EnchantmentHelper.DamageIterator ENCHANTMENT_ITERATOR_DAMAGE = new EnchantmentHelper.DamageIterator(
        
    );

    public static int getEnchantmentLevel(int par0, ItemStack par1) {
        if (par1 == null) {
            return 0;
        }

        NBTTagList var2 = par1.getEnchantmentTagList();
        if (var2 == null) {
            return 0;
        }

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            short var4 = var2.getCompoundTagAt(var3).getShort("id");
            short var5 = var2.getCompoundTagAt(var3).getShort("lvl");
            if (var4 == par0) {
                return var5;
            }
        }

        return 0;
    }

    public static Map<Integer, Integer> getEnchantments(ItemStack par0) {
        LinkedHashMap var1 = Maps.newLinkedHashMap();
        NBTTagList var2 = par0.getItem() == Items.enchanted_book
            ? Items.enchanted_book.getEnchantments(par0)
            : par0.getEnchantmentTagList();
        if (var2 != null) {
            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                short var4 = var2.getCompoundTagAt(var3).getShort("id");
                short var5 = var2.getCompoundTagAt(var3).getShort("lvl");
                var1.put(Integer.valueOf(var4), Integer.valueOf(var5));
            }
        }

        return var1;
    }

    public static void setEnchantments(Map<Integer, Integer> par0, ItemStack par1) {
        NBTTagList var2 = new NBTTagList();

        for (int var4 : par0.keySet()) {
            Enchantment var5 = Enchantment.getEnchantmentById(var4);
            if (var5 != null) {
                NBTTagCompound var6 = new NBTTagCompound();
                var6.setShort("id", (short)var4);
                var6.setShort("lvl", (short)((Integer)par0.get(var4)).intValue());
                var2.appendTag(var6);
                if (par1.getItem() == Items.enchanted_book) {
                    Items.enchanted_book.addEnchantment(par1, new EnchantmentData(var5, (Integer)par0.get(var4)));
                }
            }
        }

        if (var2.tagCount() > 0) {
            if (par1.getItem() != Items.enchanted_book) {
                par1.setTagInfo("ench", var2);
            }
        } else if (par1.hasTagCompound()) {
            par1.getTagCompound().removeTag("ench");
        }
    }

    public static int getMaxEnchantmentLevel(int par0, ItemStack[] par1) {
        if (par1 == null) {
            return 0;
        }

        int var2 = 0;

        for (ItemStack var6 : par1) {
            int var7 = getEnchantmentLevel(par0, var6);
            if (var7 > var2) {
                var2 = var7;
            }
        }

        return var2;
    }

    private static void applyEnchantmentModifier(EnchantmentHelper.IModifier par0, ItemStack par1) {
        if (par1 != null) {
            NBTTagList var2 = par1.getEnchantmentTagList();
            if (var2 != null) {
                for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                    short var4 = var2.getCompoundTagAt(var3).getShort("id");
                    short var5 = var2.getCompoundTagAt(var3).getShort("lvl");
                    if (Enchantment.getEnchantmentById(var4) != null) {
                        par0.calculateModifier(Enchantment.getEnchantmentById(var4), var5);
                    }
                }
            }
        }
    }

    private static void applyEnchantmentModifierArray(EnchantmentHelper.IModifier par0, ItemStack[] par1) {
        for (ItemStack var5 : par1) {
            applyEnchantmentModifier(par0, var5);
        }
    }

    public static int getEnchantmentModifierDamage(ItemStack[] par0, DamageSource par1) {
        enchantmentModifierDamage.damageModifier = 0;
        enchantmentModifierDamage.source = par1;
        applyEnchantmentModifierArray(enchantmentModifierDamage, par0);
        if (enchantmentModifierDamage.damageModifier > 25) {
            enchantmentModifierDamage.damageModifier = 25;
        } else if (enchantmentModifierDamage.damageModifier < 0) {
            enchantmentModifierDamage.damageModifier = 0;
        }

        return (enchantmentModifierDamage.damageModifier + 1 >> 1)
            + enchantmentRand.nextInt((enchantmentModifierDamage.damageModifier >> 1) + 1);
    }

    public static float getModifierForCreature(ItemStack par0, EnumCreatureAttribute par1) {
        enchantmentModifierLiving.livingModifier = 0.0F;
        enchantmentModifierLiving.entityLiving = par1;
        applyEnchantmentModifier(enchantmentModifierLiving, par0);
        return enchantmentModifierLiving.livingModifier;
    }

    public static void applyThornEnchantments(EntityLivingBase par0, Entity par1) {
        ENCHANTMENT_ITERATOR_HURT.attacker = par1;
        ENCHANTMENT_ITERATOR_HURT.user = par0;
        if (par0 != null) {
            applyEnchantmentModifierArray(ENCHANTMENT_ITERATOR_HURT, par0.getInventory());
        }

        if (par1 instanceof EntityPlayer) {
            applyEnchantmentModifier(ENCHANTMENT_ITERATOR_HURT, par0.getHeldItem());
        }
    }

    public static void applyArthropodEnchantments(EntityLivingBase par0, Entity par1) {
        ENCHANTMENT_ITERATOR_DAMAGE.user = par0;
        ENCHANTMENT_ITERATOR_DAMAGE.target = par1;
        if (par0 != null) {
            applyEnchantmentModifierArray(ENCHANTMENT_ITERATOR_DAMAGE, par0.getInventory());
        }

        if (par0 instanceof EntityPlayer) {
            applyEnchantmentModifier(ENCHANTMENT_ITERATOR_DAMAGE, par0.getHeldItem());
        }
    }

    public static int getKnockbackModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.knockback.effectId, par0.getHeldItem());
    }

    public static int getFireAspectModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.fireAspect.effectId, par0.getHeldItem());
    }

    public static int getRespiration(Entity par0) {
        return getMaxEnchantmentLevel(Enchantment.respiration.effectId, par0.getInventory());
    }

    public static int getDepthStriderModifier(Entity par0) {
        return getMaxEnchantmentLevel(Enchantment.depthStrider.effectId, par0.getInventory());
    }

    public static int getEfficiencyModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.efficiency.effectId, par0.getHeldItem());
    }

    public static boolean getSilkTouchModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.silkTouch.effectId, par0.getHeldItem()) > 0;
    }

    public static int getFortuneModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.fortune.effectId, par0.getHeldItem());
    }

    public static int getLuckOfSeaModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.luckOfTheSea.effectId, par0.getHeldItem());
    }

    public static int getLureModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.lure.effectId, par0.getHeldItem());
    }

    public static int getLootingModifier(EntityLivingBase par0) {
        return getEnchantmentLevel(Enchantment.looting.effectId, par0.getHeldItem());
    }

    public static boolean getAquaAffinityModifier(EntityLivingBase par0) {
        return getMaxEnchantmentLevel(Enchantment.aquaAffinity.effectId, par0.getInventory()) > 0;
    }

    public static ItemStack getEnchantedItem(Enchantment par0, EntityLivingBase par1) {
        for (ItemStack var5 : par1.getInventory()) {
            if (var5 != null && getEnchantmentLevel(par0.effectId, var5) > 0) {
                return var5;
            }
        }

        return null;
    }

    public static int calcItemStackEnchantability(Random par0, int par1, int par2, ItemStack par3) {
        Item var4 = par3.getItem();
        int var5 = var4.getItemEnchantability();
        if (var5 <= 0) {
            return 0;
        }

        if (par2 > 15) {
            par2 = 15;
        }

        int var6 = par0.nextInt(8) + 1 + (par2 >> 1) + par0.nextInt(par2 + 1);
        return par1 == 0 ? Math.max(var6 / 3, 1) : (par1 == 1 ? var6 * 2 / 3 + 1 : Math.max(var6, par2 * 2));
    }

    public static ItemStack addRandomEnchantment(Random par0, ItemStack par1, int par2) {
        List var3 = buildEnchantmentList(par0, par1, par2);
        boolean var4 = par1.getItem() == Items.book;
        if (var4) {
            par1.setItem(Items.enchanted_book);
        }

        if (var3 != null) {
            for (EnchantmentData var6 : var3) {
                if (var4) {
                    Items.enchanted_book.addEnchantment(par1, var6);
                } else {
                    par1.addEnchantment(var6.enchantmentobj, var6.enchantmentLevel);
                }
            }
        }

        return par1;
    }

    public static List<EnchantmentData> buildEnchantmentList(Random par0, ItemStack par1, int par2) {
        Item var3 = par1.getItem();
        int var4 = var3.getItemEnchantability();
        if (var4 <= 0) {
            return null;
        }

        var4 /= 2;
        var4 = 1 + par0.nextInt((var4 >> 1) + 1) + par0.nextInt((var4 >> 1) + 1);
        int var5 = var4 + par2;
        float var6 = (par0.nextFloat() + par0.nextFloat() - 1.0F) * 0.15F;
        int var7 = (int)(var5 * (1.0F + var6) + 0.5F);
        if (var7 < 1) {
            var7 = 1;
        }

        ArrayList var8 = null;
        Map var9 = mapEnchantmentData(var7, par1);
        if (var9 != null && !var9.isEmpty()) {
            EnchantmentData var10 = WeightedRandom.getRandomItem(par0, var9.values());
            if (var10 != null) {
                var8 = Lists.newArrayList();
                var8.add(var10);

                for (int var11 = var7; par0.nextInt(50) <= var11; var11 >>= 1) {
                    Iterator var12 = var9.keySet().iterator();

                    while (var12.hasNext()) {
                        Integer var13 = (Integer)var12.next();
                        boolean var14 = true;

                        for (EnchantmentData var16 : var8) {
                            if (!var16.enchantmentobj.canApplyTogether(Enchantment.getEnchantmentById(var13))) {
                                var14 = false;
                                break;
                            }
                        }

                        if (!var14) {
                            var12.remove();
                        }
                    }

                    if (!var9.isEmpty()) {
                        EnchantmentData var19 = WeightedRandom.getRandomItem(par0, var9.values());
                        var8.add(var19);
                    }
                }
            }
        }

        return var8;
    }

    public static Map<Integer, EnchantmentData> mapEnchantmentData(int par0, ItemStack par1) {
        Item var2 = par1.getItem();
        HashMap var3 = null;
        boolean var4 = par1.getItem() == Items.book;

        for (Enchantment var8 : Enchantment.enchantmentsBookList) {
            if (var8 != null && (var8.type.canEnchantItem(var2) || var4)) {
                for (int var9 = var8.getMinLevel(); var9 <= var8.getMaxLevel(); var9++) {
                    if (par0 >= var8.getMinEnchantability(var9) && par0 <= var8.getMaxEnchantability(var9)) {
                        if (var3 == null) {
                            var3 = Maps.newHashMap();
                        }

                        var3.put(var8.effectId, new EnchantmentData(var8, var9));
                    }
                }
            }
        }

        return var3;
    }

    static final class DamageIterator implements EnchantmentHelper.IModifier {
        public EntityLivingBase user;
        public Entity target;

        private DamageIterator() {
        }

        @Override
        public void calculateModifier(Enchantment par0, int par1) {
            par0.onEntityDamaged(this.user, this.target, par1);
        }
    }

    static final class HurtIterator implements EnchantmentHelper.IModifier {
        public EntityLivingBase user;
        public Entity attacker;

        private HurtIterator() {
        }

        @Override
        public void calculateModifier(Enchantment par0, int par1) {
            par0.onUserHurt(this.user, this.attacker, par1);
        }
    }

    interface IModifier {
        void calculateModifier(Enchantment par0, int par1);
    }

    static final class ModifierDamage implements EnchantmentHelper.IModifier {
        public int damageModifier;
        public DamageSource source;

        private ModifierDamage() {
        }

        @Override
        public void calculateModifier(Enchantment par0, int par1) {
            this.damageModifier = this.damageModifier + par0.calcModifierDamage(par1, this.source);
        }
    }

    static final class ModifierLiving implements EnchantmentHelper.IModifier {
        public float livingModifier;
        public EnumCreatureAttribute entityLiving;

        private ModifierLiving() {
        }

        @Override
        public void calculateModifier(Enchantment par0, int par1) {
            this.livingModifier = this.livingModifier + par0.calcDamageByCreature(par1, this.entityLiving);
        }
    }
}
