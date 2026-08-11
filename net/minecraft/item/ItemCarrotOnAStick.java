package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemCarrotOnAStick extends Item {
    public ItemCarrotOnAStick() {
        this.setCreativeTab(CreativeTabs.tabTransport);
        this.setMaxStackSize(1);
        this.setMaxDamage(25);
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
        if (par2.isRiding() && par2.ridingEntity instanceof EntityPig) {
            EntityPig var4 = (EntityPig)par2.ridingEntity;
            if (var4.getAIControlledByPlayer().isControlledByPlayer() && par0.getMaxDamage() - par0.getMetadata() >= 7) {
                var4.getAIControlledByPlayer().boostSpeed();
                par0.damageItem(7, par2);
                if (par0.stackSize == 0) {
                    ItemStack var5 = new ItemStack(Items.fishing_rod);
                    var5.setTagCompound(par0.getTagCompound());
                    return var5;
                }
            }
        }

        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }
}
