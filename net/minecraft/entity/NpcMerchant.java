package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class NpcMerchant implements IMerchant {
    private InventoryMerchant theMerchantInventory;
    private EntityPlayer customer;
    private MerchantRecipeList recipeList;
    private IChatComponent field_175548_d;

    public NpcMerchant(EntityPlayer par0, IChatComponent par1) {
        this.customer = par0;
        this.field_175548_d = par1;
        this.theMerchantInventory = new InventoryMerchant(par0, this);
    }

    @Override
    public EntityPlayer getCustomer() {
        return this.customer;
    }

    @Override
    public void setCustomer(EntityPlayer par0) {
    }

    @Override
    public MerchantRecipeList getRecipes(EntityPlayer par0) {
        return this.recipeList;
    }

    @Override
    public void setRecipes(MerchantRecipeList par0) {
        this.recipeList = par0;
    }

    @Override
    public void useRecipe(MerchantRecipe par0) {
        par0.incrementToolUses();
    }

    @Override
    public void verifySellingItem(ItemStack par0) {
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.field_175548_d != null ? this.field_175548_d : new ChatComponentTranslation("entity.Villager.name");
    }
}
