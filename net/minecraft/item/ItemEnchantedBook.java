package net.minecraft.item;

import java.util.List;
import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.WeightedRandomChestContent;

public class ItemEnchantedBook extends Item {
    @Override
    public boolean hasEffect(ItemStack par0) {
        return true;
    }

    @Override
    public boolean isItemTool(ItemStack par0) {
        return false;
    }

    @Override
    public EnumRarity getRarity(ItemStack par0) {
        return this.getEnchantments(par0).tagCount() > 0 ? EnumRarity.UNCOMMON : super.getRarity(par0);
    }

    public NBTTagList getEnchantments(ItemStack par0) {
        NBTTagCompound var2 = par0.getTagCompound();
        return var2 != null && var2.hasKey("StoredEnchantments", 9)
            ? (NBTTagList)var2.getTag("StoredEnchantments")
            : new NBTTagList();
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        super.addInformation(par0, par1, par2, par3);
        NBTTagList var5 = this.getEnchantments(par0);
        if (var5 != null) {
            for (int var6 = 0; var6 < var5.tagCount(); var6++) {
                short var7 = var5.getCompoundTagAt(var6).getShort("id");
                short var8 = var5.getCompoundTagAt(var6).getShort("lvl");
                if (Enchantment.getEnchantmentById(var7) != null) {
                    par2.add(Enchantment.getEnchantmentById(var7).getTranslatedName(var8));
                }
            }
        }
    }

    public void addEnchantment(ItemStack par0, EnchantmentData par1) {
        NBTTagList var3 = this.getEnchantments(par0);
        boolean var4 = true;

        for (int var5 = 0; var5 < var3.tagCount(); var5++) {
            NBTTagCompound var6 = var3.getCompoundTagAt(var5);
            if (var6.getShort("id") == par1.enchantmentobj.effectId) {
                if (var6.getShort("lvl") < par1.enchantmentLevel) {
                    var6.setShort("lvl", (short)par1.enchantmentLevel);
                }

                var4 = false;
                break;
            }
        }

        if (var4) {
            NBTTagCompound var7 = new NBTTagCompound();
            var7.setShort("id", (short)par1.enchantmentobj.effectId);
            var7.setShort("lvl", (short)par1.enchantmentLevel);
            var3.appendTag(var7);
        }

        if (!par0.hasTagCompound()) {
            par0.setTagCompound(new NBTTagCompound());
        }

        par0.getTagCompound().setTag("StoredEnchantments", var3);
    }

    public ItemStack getEnchantedItemStack(EnchantmentData par0) {
        ItemStack var2 = new ItemStack(this);
        this.addEnchantment(var2, par0);
        return var2;
    }

    public void getAll(Enchantment par0, List<ItemStack> par1) {
        for (int var3 = par0.getMinLevel(); var3 <= par0.getMaxLevel(); var3++) {
            par1.add(this.getEnchantedItemStack(new EnchantmentData(par0, var3)));
        }
    }

    public WeightedRandomChestContent getRandom(Random par0) {
        return this.getRandom(par0, 1, 1, 1);
    }

    public WeightedRandomChestContent getRandom(Random par0, int par1, int par2, int par3) {
        ItemStack var5 = new ItemStack(Items.book, 1, 0);
        EnchantmentHelper.addRandomEnchantment(par0, var5, 30);
        return new WeightedRandomChestContent(var5, par1, par2, par3);
    }
}
