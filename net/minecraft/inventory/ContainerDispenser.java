package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ContainerDispenser extends Container {
    private IInventory dispenserInventory;

    public ContainerDispenser(IInventory par0, IInventory par1) {
        this.dispenserInventory = par1;

        for (int var3 = 0; var3 < 3; var3++) {
            for (int var4 = 0; var4 < 3; var4++) {
                this.addSlotToContainer(new Slot(par1, var4 + var3 * 3, 62 + var4 * 18, 17 + var3 * 18));
            }
        }

        for (int var5 = 0; var5 < 3; var5++) {
            for (int var7 = 0; var7 < 9; var7++) {
                this.addSlotToContainer(new Slot(par0, var7 + var5 * 9 + 9, 8 + var7 * 18, 84 + var5 * 18));
            }
        }

        for (int var6 = 0; var6 < 9; var6++) {
            this.addSlotToContainer(new Slot(par0, var6, 8 + var6 * 18, 142));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.dispenserInventory.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 < 9) {
                if (!this.mergeItemStack(var5, 9, 45, true)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 0, 9, false)) {
                return null;
            }

            if (var5.stackSize == 0) {
                var4.putStack((ItemStack)null);
            } else {
                var4.onSlotChanged();
            }

            if (var5.stackSize == var3.stackSize) {
                return null;
            }

            var4.onPickupFromSlot(par0, var5);
        }

        return var3;
    }
}
