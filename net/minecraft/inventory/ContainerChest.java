package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ContainerChest extends Container {
    private IInventory lowerChestInventory;
    private int numRows;

    public ContainerChest(IInventory par0, IInventory par1, EntityPlayer par2) {
        this.lowerChestInventory = par1;
        this.numRows = par1.getSizeInventory() / 9;
        par1.openInventory(par2);
        int var4 = (this.numRows - 4) * 18;

        for (int var5 = 0; var5 < this.numRows; var5++) {
            for (int var6 = 0; var6 < 9; var6++) {
                this.addSlotToContainer(new Slot(par1, var6 + var5 * 9, 8 + var6 * 18, 18 + var5 * 18));
            }
        }

        for (int var7 = 0; var7 < 3; var7++) {
            for (int var9 = 0; var9 < 9; var9++) {
                this.addSlotToContainer(new Slot(par0, var9 + var7 * 9 + 9, 8 + var9 * 18, 103 + var7 * 18 + var4));
            }
        }

        for (int var8 = 0; var8 < 9; var8++) {
            this.addSlotToContainer(new Slot(par0, var8, 8 + var8 * 18, 161 + var4));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.lowerChestInventory.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 < this.numRows * 9) {
                if (!this.mergeItemStack(var5, this.numRows * 9, this.inventorySlots.size(), true)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 0, this.numRows * 9, false)) {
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
        this.lowerChestInventory.closeInventory(par0);
    }

    public IInventory getLowerChestInventory() {
        return this.lowerChestInventory;
    }
}
