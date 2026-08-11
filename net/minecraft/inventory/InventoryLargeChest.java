package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public class InventoryLargeChest implements ILockableContainer {
    private String name;
    private ILockableContainer upperChest;
    private ILockableContainer lowerChest;

    public InventoryLargeChest(String par0, ILockableContainer par1, ILockableContainer par2) {
        this.name = par0;
        if (par1 == null) {
            par1 = par2;
        }

        if (par2 == null) {
            par2 = par1;
        }

        this.upperChest = par1;
        this.lowerChest = par2;
        if (par1.isLocked()) {
            par2.setLockCode(par1.getLockCode());
        } else if (par2.isLocked()) {
            par1.setLockCode(par2.getLockCode());
        }
    }

    @Override
    public int getSizeInventory() {
        return this.upperChest.getSizeInventory() + this.lowerChest.getSizeInventory();
    }

    public boolean isPartOfLargeChest(IInventory par0) {
        return this.upperChest == par0 || this.lowerChest == par0;
    }

    @Override
    public String getName() {
        return this.upperChest.hasCustomName()
            ? this.upperChest.getName()
            : (this.lowerChest.hasCustomName() ? this.lowerChest.getName() : this.name);
    }

    @Override
    public boolean hasCustomName() {
        return this.upperChest.hasCustomName() || this.lowerChest.hasCustomName();
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.hasCustomName()
            ? new ChatComponentText(this.getName())
            : new ChatComponentTranslation(this.getName());
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return par0 >= this.upperChest.getSizeInventory()
            ? this.lowerChest.getStackInSlot(par0 - this.upperChest.getSizeInventory())
            : this.upperChest.getStackInSlot(par0);
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        return par0 >= this.upperChest.getSizeInventory()
            ? this.lowerChest.decrStackSize(par0 - this.upperChest.getSizeInventory(), par1)
            : this.upperChest.decrStackSize(par0, par1);
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        return par0 >= this.upperChest.getSizeInventory()
            ? this.lowerChest.removeStackFromSlot(par0 - this.upperChest.getSizeInventory())
            : this.upperChest.removeStackFromSlot(par0);
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        if (par0 >= this.upperChest.getSizeInventory()) {
            this.lowerChest.setInventorySlotContents(par0 - this.upperChest.getSizeInventory(), par1);
        } else {
            this.upperChest.setInventorySlotContents(par0, par1);
        }
    }

    @Override
    public int getInventoryStackLimit() {
        return this.upperChest.getInventoryStackLimit();
    }

    @Override
    public void markDirty() {
        this.upperChest.markDirty();
        this.lowerChest.markDirty();
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.upperChest.isUseableByPlayer(par0) && this.lowerChest.isUseableByPlayer(par0);
    }

    @Override
    public void openInventory(EntityPlayer par0) {
        this.upperChest.openInventory(par0);
        this.lowerChest.openInventory(par0);
    }

    @Override
    public void closeInventory(EntityPlayer par0) {
        this.upperChest.closeInventory(par0);
        this.lowerChest.closeInventory(par0);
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
    public boolean isLocked() {
        return this.upperChest.isLocked() || this.lowerChest.isLocked();
    }

    @Override
    public void setLockCode(LockCode par0) {
        this.upperChest.setLockCode(par0);
        this.lowerChest.setLockCode(par0);
    }

    @Override
    public LockCode getLockCode() {
        return this.upperChest.getLockCode();
    }

    @Override
    public String getGuiID() {
        return this.upperChest.getGuiID();
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerChest(par0, this, par1);
    }

    @Override
    public void clear() {
        this.upperChest.clear();
        this.lowerChest.clear();
    }
}
