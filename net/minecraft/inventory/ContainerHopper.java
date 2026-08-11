package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;

public class ContainerHopper extends Container {
    private final IInventory hopperInventory;

    public ContainerHopper(InventoryPlayer par0, IInventory par1, EntityPlayer par2) {
        this.hopperInventory = par1;
        par1.openInventory(par2);
        byte var4 = 51;

        for (int var5 = 0; var5 < par1.getSizeInventory(); var5++) {
            this.addSlotToContainer(new Slot(par1, var5, 44 + var5 * 18, 20));
        }

        for (int var7 = 0; var7 < 3; var7++) {
            for (int var6 = 0; var6 < 9; var6++) {
                this.addSlotToContainer(new Slot(par0, var6 + var7 * 9 + 9, 8 + var6 * 18, var7 * 18 + var4));
            }
        }

        for (int var8 = 0; var8 < 9; var8++) {
            this.addSlotToContainer(new Slot(par0, var8, 8 + var8 * 18, 58 + var4));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.hopperInventory.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 < this.hopperInventory.getSizeInventory()) {
                if (!this.mergeItemStack(
                    var5, this.hopperInventory.getSizeInventory(), this.inventorySlots.size(), true
                )) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 0, this.hopperInventory.getSizeInventory(), false)) {
                return null;
            }

            if (var5.stackSize == 0) {
                var4.putStack((ItemStack)null);
            } else {
                var4.onSlotChanged();
            }
        }

        return var3;
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        this.hopperInventory.closeInventory(par0);
    }
}
