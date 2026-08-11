package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public interface IMerchant {
    void setCustomer(EntityPlayer par0);

    EntityPlayer getCustomer();

    MerchantRecipeList getRecipes(EntityPlayer par0);

    void setRecipes(MerchantRecipeList par0);

    void useRecipe(MerchantRecipe par0);

    void verifySellingItem(ItemStack par0);

    IChatComponent getDisplayName();
}
