package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class InventoryMerchant implements IInventory {
    private final IMerchant theMerchant;
    private ItemStack[] theInventory = new ItemStack[3];
    private final EntityPlayer thePlayer;
    private MerchantRecipe currentRecipe;
    private int currentRecipeIndex;

    public InventoryMerchant(EntityPlayer par0, IMerchant par1) {
        this.thePlayer = par0;
        this.theMerchant = par1;
    }

    @Override
    public int getSizeInventory() {
        return this.theInventory.length;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.theInventory[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.theInventory[par0] != null) {
            if (par0 == 2) {
                ItemStack var5 = this.theInventory[par0];
                this.theInventory[par0] = null;
                return var5;
            }

            if (this.theInventory[par0].stackSize <= par1) {
                ItemStack var4 = this.theInventory[par0];
                this.theInventory[par0] = null;
                if (this.inventoryResetNeededOnSlotChange(par0)) {
                    this.resetRecipeAndSlots();
                }

                return var4;
            } else {
                ItemStack var3 = this.theInventory[par0].splitStack(par1);
                if (this.theInventory[par0].stackSize == 0) {
                    this.theInventory[par0] = null;
                }

                if (this.inventoryResetNeededOnSlotChange(par0)) {
                    this.resetRecipeAndSlots();
                }

                return var3;
            }
        } else {
            return null;
        }
    }

    private boolean inventoryResetNeededOnSlotChange(int par0) {
        return par0 == 0 || par0 == 1;
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.theInventory[par0] != null) {
            ItemStack var2 = this.theInventory[par0];
            this.theInventory[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.theInventory[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }

        if (this.inventoryResetNeededOnSlotChange(par0)) {
            this.resetRecipeAndSlots();
        }
    }

    @Override
    public String getName() {
        return "mob.villager";
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.hasCustomName()
            ? new ChatComponentText(this.getName())
            : new ChatComponentTranslation(this.getName());
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.theMerchant.getCustomer() == par0;
    }

    @Override
    public void openInventory(EntityPlayer par0) {
    }

    @Override
    public void closeInventory(EntityPlayer par0) {
    }

    @Override
    public boolean isItemValidForSlot(int par0, ItemStack par1) {
        return true;
    }

    @Override
    public void markDirty() {
        this.resetRecipeAndSlots();
    }

    public void resetRecipeAndSlots() {
        this.currentRecipe = null;
        ItemStack var1 = this.theInventory[0];
        ItemStack var2 = this.theInventory[1];
        if (var1 == null) {
            var1 = var2;
            var2 = null;
        }

        if (var1 == null) {
            this.setInventorySlotContents(2, (ItemStack)null);
        } else {
            MerchantRecipeList var3 = this.theMerchant.getRecipes(this.thePlayer);
            if (var3 != null) {
                MerchantRecipe var4 = var3.canRecipeBeUsed(var1, var2, this.currentRecipeIndex);
                if (var4 != null && !var4.isRecipeDisabled()) {
                    this.currentRecipe = var4;
                    this.setInventorySlotContents(2, var4.getItemToSell().copy());
                } else if (var2 != null) {
                    var4 = var3.canRecipeBeUsed(var2, var1, this.currentRecipeIndex);
                    if (var4 != null && !var4.isRecipeDisabled()) {
                        this.currentRecipe = var4;
                        this.setInventorySlotContents(2, var4.getItemToSell().copy());
                    } else {
                        this.setInventorySlotContents(2, (ItemStack)null);
                    }
                } else {
                    this.setInventorySlotContents(2, (ItemStack)null);
                }
            }
        }

        this.theMerchant.verifySellingItem(this.getStackInSlot(2));
    }

    public MerchantRecipe getCurrentRecipe() {
        return this.currentRecipe;
    }

    public void setCurrentRecipeIndex(int par0) {
        this.currentRecipeIndex = par0;
        this.resetRecipeAndSlots();
    }

    @Override
    public int getField(int par0) {
        return 0;
    }

    @Override
    public void setField(int par0, int par1) {
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    @Override
    public void clear() {
        for (int var1 = 0; var1 < this.theInventory.length; var1++) {
            this.theInventory[var1] = null;
        }
    }
}
