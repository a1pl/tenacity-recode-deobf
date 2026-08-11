package net.minecraft.inventory;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class InventoryBasic implements IInventory {
    private String inventoryTitle;
    private int slotsCount;
    private ItemStack[] inventoryContents;
    private List<IInvBasic> changeListeners;
    private boolean hasCustomName;

    public InventoryBasic(String par0, boolean par1, int par2) {
        this.inventoryTitle = par0;
        this.hasCustomName = par1;
        this.slotsCount = par2;
        this.inventoryContents = new ItemStack[par2];
    }

    public InventoryBasic(IChatComponent par0, int par1) {
        this(par0.getUnformattedText(), true, par1);
    }

    public void addInventoryChangeListener(IInvBasic par0) {
        if (this.changeListeners == null) {
            this.changeListeners = Lists.newArrayList();
        }

        this.changeListeners.add(par0);
    }

    public void removeInventoryChangeListener(IInvBasic par0) {
        this.changeListeners.remove(par0);
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return par0 >= 0 && par0 < this.inventoryContents.length ? this.inventoryContents[par0] : null;
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.inventoryContents[par0] != null) {
            if (this.inventoryContents[par0].stackSize <= par1) {
                ItemStack var4 = this.inventoryContents[par0];
                this.inventoryContents[par0] = null;
                this.markDirty();
                return var4;
            }

            ItemStack var3 = this.inventoryContents[par0].splitStack(par1);
            if (this.inventoryContents[par0].stackSize == 0) {
                this.inventoryContents[par0] = null;
            }

            this.markDirty();
            return var3;
        } else {
            return null;
        }
    }

    public ItemStack func_174894_a(ItemStack par0) {
        ItemStack var2 = par0.copy();

        for (int var3 = 0; var3 < this.slotsCount; var3++) {
            ItemStack var4 = this.getStackInSlot(var3);
            if (var4 == null) {
                this.setInventorySlotContents(var3, var2);
                this.markDirty();
                return null;
            }

            if (ItemStack.areItemsEqual(var4, var2)) {
                int var5 = Math.min(this.getInventoryStackLimit(), var4.getMaxStackSize());
                int var6 = Math.min(var2.stackSize, var5 - var4.stackSize);
                if (var6 > 0) {
                    var4.stackSize += var6;
                    var2.stackSize -= var6;
                    if (var2.stackSize <= 0) {
                        this.markDirty();
                        return null;
                    }
                }
            }
        }

        if (var2.stackSize != par0.stackSize) {
            this.markDirty();
        }

        return var2;
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.inventoryContents[par0] != null) {
            ItemStack var2 = this.inventoryContents[par0];
            this.inventoryContents[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.inventoryContents[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }

        this.markDirty();
    }

    @Override
    public int getSizeInventory() {
        return this.slotsCount;
    }

    @Override
    public String getName() {
        return this.inventoryTitle;
    }

    @Override
    public boolean hasCustomName() {
        return this.hasCustomName;
    }

    public void setCustomName(String par0) {
        this.hasCustomName = true;
        this.inventoryTitle = par0;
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
    public void markDirty() {
        if (this.changeListeners != null) {
            for (int var1 = 0; var1 < this.changeListeners.size(); var1++) {
                this.changeListeners.get(var1).onInventoryChanged(this);
            }
        }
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
        for (int var1 = 0; var1 < this.inventoryContents.length; var1++) {
            this.inventoryContents[var1] = null;
        }
    }
}
