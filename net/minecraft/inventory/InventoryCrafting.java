package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class InventoryCrafting implements IInventory {
    private final ItemStack[] stackList;
    private final int inventoryWidth;
    private final int inventoryHeight;
    private final Container eventHandler;

    public InventoryCrafting(Container par0, int par1, int par2) {
        int var4 = par1 * par2;
        this.stackList = new ItemStack[var4];
        this.eventHandler = par0;
        this.inventoryWidth = par1;
        this.inventoryHeight = par2;
    }

    @Override
    public int getSizeInventory() {
        return this.stackList.length;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return par0 >= this.getSizeInventory() ? null : this.stackList[par0];
    }

    public ItemStack getStackInRowAndColumn(int par0, int par1) {
        return par0 >= 0 && par0 < this.inventoryWidth && par1 >= 0 && par1 <= this.inventoryHeight
            ? this.getStackInSlot(par0 + par1 * this.inventoryWidth)
            : null;
    }

    @Override
    public String getName() {
        return "container.crafting";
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
    public ItemStack removeStackFromSlot(int par0) {
        if (this.stackList[par0] != null) {
            ItemStack var2 = this.stackList[par0];
            this.stackList[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.stackList[par0] != null) {
            if (this.stackList[par0].stackSize <= par1) {
                ItemStack var4 = this.stackList[par0];
                this.stackList[par0] = null;
                this.eventHandler.onCraftMatrixChanged(this);
                return var4;
            }

            ItemStack var3 = this.stackList[par0].splitStack(par1);
            if (this.stackList[par0].stackSize == 0) {
                this.stackList[par0] = null;
            }

            this.eventHandler.onCraftMatrixChanged(this);
            return var3;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.stackList[par0] = par1;
        this.eventHandler.onCraftMatrixChanged(this);
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void markDirty() {
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return true;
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
        for (int var1 = 0; var1 < this.stackList.length; var1++) {
            this.stackList[var1] = null;
        }
    }

    public int getHeight() {
        return this.inventoryHeight;
    }

    public int getWidth() {
        return this.inventoryWidth;
    }
}
