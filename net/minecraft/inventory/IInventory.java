package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IWorldNameable;

public interface IInventory extends IWorldNameable {
    int getSizeInventory();

    ItemStack getStackInSlot(int par0);

    ItemStack decrStackSize(int par0, int par1);

    ItemStack removeStackFromSlot(int par0);

    void setInventorySlotContents(int par0, ItemStack par1);

    int getInventoryStackLimit();

    void markDirty();

    boolean isUseableByPlayer(EntityPlayer par0);

    void openInventory(EntityPlayer par0);

    void closeInventory(EntityPlayer par0);

    boolean isItemValidForSlot(int par0, ItemStack par1);

    int getField(int par0);

    void setField(int par0, int par1);

    int getFieldCount();

    void clear();
}
