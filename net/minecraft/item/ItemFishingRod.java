package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemFishingRod extends Item {
    public ItemFishingRod() {
        this.setMaxDamage(64);
        this.setMaxStackSize(1);
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    @Override
    public boolean shouldRotateAroundWhenRendering() {
        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (par2.fishEntity != null) {
            int var4 = par2.fishEntity.handleHookRetraction();
            par0.damageItem(var4, par2);
            par2.swingItem();
        } else {
            par1.playSoundAtEntity(par2, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
            if (!par1.isRemote) {
                par1.spawnEntityInWorld(new EntityFishHook(par1, par2));
            }

            par2.swingItem();
            par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        }

        return par0;
    }

    @Override
    public boolean isItemTool(ItemStack par0) {
        return super.isItemTool(par0);
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }
}
