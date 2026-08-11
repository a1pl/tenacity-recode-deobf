package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemBow extends Item {
    public static final String[] bowPullIconNameArray = new String[]{"pulling_0", "pulling_1", "pulling_2"};

    public ItemBow() {
        this.maxStackSize = 1;
        this.setMaxDamage(384);
        this.setCreativeTab(CreativeTabs.tabCombat);
    }

    @Override
    public void onPlayerStoppedUsing(ItemStack par0, World par1, EntityPlayer par2, int par3) {
        boolean var5 = par2.capabilities.isCreativeMode
            || EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, par0) > 0;
        if (var5 || par2.inventory.hasItem(Items.arrow)) {
            int var6 = this.getMaxItemUseDuration(par0) - par3;
            float var7 = var6 / 20.0F;
            var7 = (var7 * var7 + var7 * 2.0F) / 3.0F;
            if (var7 < 0.1) {
                return;
            }

            if (var7 > 1.0F) {
                var7 = 1.0F;
            }

            EntityArrow var8 = new EntityArrow(par1, par2, var7 * 2.0F);
            if (var7 == 1.0F) {
                var8.setIsCritical(true);
            }

            int var9 = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, par0);
            if (var9 > 0) {
                var8.setDamage(var8.getDamage() + var9 * 0.5 + 0.5);
            }

            int var10 = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, par0);
            if (var10 > 0) {
                var8.setKnockbackStrength(var10);
            }

            if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, par0) > 0) {
                var8.setFire(100);
            }

            par0.damageItem(1, par2);
            par1.playSoundAtEntity(par2, "random.bow", 1.0F, 1.0F / (itemRand.nextFloat() * 0.4F + 1.2F) + var7 * 0.5F);
            if (var5) {
                var8.canBePickedUp = 2;
            } else {
                par2.inventory.consumeInventoryItem(Items.arrow);
            }

            par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            if (!par1.isRemote) {
                par1.spawnEntityInWorld(var8);
            }
        }
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack par0, World par1, EntityPlayer par2) {
        return par0;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack par0) {
        return 72000;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack par0) {
        return EnumAction.BOW;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (par2.capabilities.isCreativeMode || par2.inventory.hasItem(Items.arrow)) {
            par2.setItemInUse(par0, this.getMaxItemUseDuration(par0));
        }

        return par0;
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }
}
