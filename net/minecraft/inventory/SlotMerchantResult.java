package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.village.MerchantRecipe;

public class SlotMerchantResult extends Slot {
    private final InventoryMerchant theMerchantInventory;
    private EntityPlayer thePlayer;
    private int field_75231_g;
    private final IMerchant theMerchant;

    public SlotMerchantResult(EntityPlayer par0, IMerchant par1, InventoryMerchant par2, int par3, int par4, int par5) {
        super(par2, par3, par4, par5);
        this.thePlayer = par0;
        this.theMerchant = par1;
        this.theMerchantInventory = par2;
    }

    @Override
    public boolean isItemValid(ItemStack par0) {
        return false;
    }

    @Override
    public ItemStack decrStackSize(int par0) {
        if (this.getHasStack()) {
            this.field_75231_g = this.field_75231_g + Math.min(par0, this.getStack().stackSize);
        }

        return super.decrStackSize(par0);
    }

    @Override
    protected void onCrafting(ItemStack par0, int par1) {
        this.field_75231_g += par1;
        this.onCrafting(par0);
    }

    @Override
    protected void onCrafting(ItemStack par0) {
        par0.onCrafting(this.thePlayer.worldObj, this.thePlayer, this.field_75231_g);
        this.field_75231_g = 0;
    }

    @Override
    public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
        this.onCrafting(par1);
        MerchantRecipe var3 = this.theMerchantInventory.getCurrentRecipe();
        if (var3 != null) {
            ItemStack var4 = this.theMerchantInventory.getStackInSlot(0);
            ItemStack var5 = this.theMerchantInventory.getStackInSlot(1);
            if (this.doTrade(var3, var4, var5) || this.doTrade(var3, var5, var4)) {
                this.theMerchant.useRecipe(var3);
                par0.triggerAchievement(StatList.timesTradedWithVillagerStat);
                if (var4 != null && var4.stackSize <= 0) {
                    var4 = null;
                }

                if (var5 != null && var5.stackSize <= 0) {
                    var5 = null;
                }

                this.theMerchantInventory.setInventorySlotContents(0, var4);
                this.theMerchantInventory.setInventorySlotContents(1, var5);
            }
        }
    }

    private boolean doTrade(MerchantRecipe par0, ItemStack par1, ItemStack par2) {
        ItemStack var4 = par0.getItemToBuy();
        ItemStack var5 = par0.getSecondItemToBuy();
        if (par1 != null && par1.getItem() == var4.getItem()) {
            if (var5 != null && par2 != null && var5.getItem() == par2.getItem()) {
                par1.stackSize = par1.stackSize - var4.stackSize;
                par2.stackSize = par2.stackSize - var5.stackSize;
                return true;
            }

            if (var5 == null && par2 == null) {
                par1.stackSize = par1.stackSize - var4.stackSize;
                return true;
            }
        }

        return false;
    }
}
