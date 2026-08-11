package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class ItemNameTag extends Item {
    public ItemNameTag() {
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack par0, EntityPlayer par1, EntityLivingBase par2) {
        if (!par0.hasDisplayName()) {
            return false;
        } else if (par2 instanceof EntityLiving) {
            EntityLiving var4 = (EntityLiving)par2;
            var4.setCustomNameTag(par0.getDisplayName());
            var4.enablePersistence();
            par0.stackSize--;
            return true;
        } else {
            return super.itemInteractionForEntity(par0, par1, par2);
        }
    }
}
