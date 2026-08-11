package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemExpBottle extends Item {
    public ItemExpBottle() {
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public boolean hasEffect(ItemStack par0) {
        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par2.capabilities.isCreativeMode) {
            par0.stackSize--;
        }

        par1.playSoundAtEntity(par2, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
        if (!par1.isRemote) {
            par1.spawnEntityInWorld(new EntityExpBottle(par1, par2));
        }

        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }
}
