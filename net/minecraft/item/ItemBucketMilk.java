package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemBucketMilk extends Item {
    public ItemBucketMilk() {
        this.setMaxStackSize(1);
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par2.capabilities.isCreativeMode) {
            par0.stackSize--;
        }

        if (!par1.isRemote) {
            par2.clearActivePotions();
        }

        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0.stackSize <= 0 ? new ItemStack(Items.bucket) : par0;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack par0) {
        return 32;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack par0) {
        return EnumAction.DRINK;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        par2.setItemInUse(par0, this.getMaxItemUseDuration(par0));
        return par0;
    }
}
