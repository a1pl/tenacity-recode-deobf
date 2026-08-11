package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;

public class ItemSaddle extends Item {
    public ItemSaddle() {
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabTransport);
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack par0, EntityPlayer par1, EntityLivingBase par2) {
        if (par2 instanceof EntityPig) {
            EntityPig var4 = (EntityPig)par2;
            if (!var4.getSaddled() && !var4.isChild()) {
                var4.setSaddled(true);
                var4.worldObj.playSoundAtEntity(var4, "mob.horse.leather", 0.5F, 1.0F);
                par0.stackSize--;
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean hitEntity(ItemStack par0, EntityLivingBase par1, EntityLivingBase par2) {
        this.itemInteractionForEntity(par0, (EntityPlayer)null, par1);
        return true;
    }
}
