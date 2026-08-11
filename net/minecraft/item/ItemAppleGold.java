package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemAppleGold extends ItemFood {
    public ItemAppleGold(int par0, float par1, boolean par2) {
        super(par0, par1, par2);
        this.setHasSubtypes(true);
    }

    @Override
    public boolean hasEffect(ItemStack par0) {
        return par0.getMetadata() > 0;
    }

    @Override
    public EnumRarity getRarity(ItemStack par0) {
        return par0.getMetadata() == 0 ? EnumRarity.RARE : EnumRarity.EPIC;
    }

    @Override
    protected void onFoodEaten(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par1.isRemote) {
            par2.addPotionEffect(new PotionEffect(Potion.absorption.id, 2400, 0));
        }

        if (par0.getMetadata() > 0) {
            if (!par1.isRemote) {
                par2.addPotionEffect(new PotionEffect(Potion.regeneration.id, 600, 4));
                par2.addPotionEffect(new PotionEffect(Potion.resistance.id, 6000, 0));
                par2.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 6000, 0));
            }
        } else {
            super.onFoodEaten(par0, par1, par2);
        }
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, 0));
        par2.add(new ItemStack(par0, 1, 1));
    }
}
