package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class Slot {
    private final int slotIndex;
    public final IInventory inventory;
    public int slotNumber;
    public int xDisplayPosition;
    public int yDisplayPosition;

    public Slot(IInventory par0, int par1, int par2, int par3) {
        this.inventory = par0;
        this.slotIndex = par1;
        this.xDisplayPosition = par2;
        this.yDisplayPosition = par3;
    }

    public void onSlotChange(ItemStack par0, ItemStack par1) {
        if (par0 != null && par1 != null && par0.getItem() == par1.getItem()) {
            int var3 = par1.stackSize - par0.stackSize;
            if (var3 > 0) {
                this.onCrafting(par0, var3);
            }
        }
    }

    protected void onCrafting(ItemStack par0, int par1) {
    }

    protected void onCrafting(ItemStack par0) {
    }

    public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
        this.onSlotChanged();
    }

    public boolean isItemValid(ItemStack par0) {
        return true;
    }

    public ItemStack getStack() {
        return this.inventory.getStackInSlot(this.slotIndex);
    }

    public boolean getHasStack() {
        return this.getStack() != null;
    }

    public void putStack(ItemStack par0) {
        this.inventory.setInventorySlotContents(this.slotIndex, par0);
        this.onSlotChanged();
    }

    public void onSlotChanged() {
        this.inventory.markDirty();
    }

    public int getSlotStackLimit() {
        return this.inventory.getInventoryStackLimit();
    }

    public int getItemStackLimit(ItemStack par0) {
        return this.getSlotStackLimit();
    }

    public String getSlotTexture() {
        return null;
    }

    public ItemStack decrStackSize(int par0) {
        return this.inventory.decrStackSize(this.slotIndex, par0);
    }

    public boolean isHere(IInventory par0, int par1) {
        return par0 == this.inventory && par1 == this.slotIndex;
    }

    public boolean canTakeStack(EntityPlayer par0) {
        return true;
    }

    public boolean canBeHovered() {
        return true;
    }
}
