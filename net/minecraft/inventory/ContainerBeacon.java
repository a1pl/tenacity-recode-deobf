package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ContainerBeacon extends Container {
    private IInventory tileBeacon;
    private final ContainerBeacon.BeaconSlot beaconSlot;

    public ContainerBeacon(IInventory par0, IInventory par1) {
        this.tileBeacon = par1;
        this.addSlotToContainer(this.beaconSlot = new ContainerBeacon.BeaconSlot(par1, 0, 136, 110));
        byte var3 = 36;
        short var4 = 137;

        for (int var5 = 0; var5 < 3; var5++) {
            for (int var6 = 0; var6 < 9; var6++) {
                this.addSlotToContainer(new Slot(par0, var6 + var5 * 9 + 9, var3 + var6 * 18, var4 + var5 * 18));
            }
        }

        for (int var7 = 0; var7 < 9; var7++) {
            this.addSlotToContainer(new Slot(par0, var7, var3 + var7 * 18, 58 + var4));
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting par0) {
        super.onCraftGuiOpened(par0);
        par0.sendAllWindowProperties(this, this.tileBeacon);
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
        this.tileBeacon.setField(par0, par1);
    }

    public IInventory func_180611_e() {
        return this.tileBeacon;
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        if (par0 != null && !par0.worldObj.isRemote) {
            ItemStack var2 = this.beaconSlot.decrStackSize(this.beaconSlot.getSlotStackLimit());
            if (var2 != null) {
                par0.dropPlayerItemWithRandomChoice(var2, false);
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.tileBeacon.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 0) {
                if (!this.mergeItemStack(var5, 1, 37, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
            } else if (!this.beaconSlot.getHasStack() && this.beaconSlot.isItemValid(var5) && var5.stackSize == 1) {
                if (!this.mergeItemStack(var5, 0, 1, false)) {
                    return null;
                }
            } else if (par1 >= 1 && par1 < 28) {
                if (!this.mergeItemStack(var5, 28, 37, false)) {
                    return null;
                }
            } else if (par1 >= 28 && par1 < 37) {
                if (!this.mergeItemStack(var5, 1, 28, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 1, 37, false)) {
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

    class BeaconSlot extends Slot {
        public BeaconSlot(IInventory par1, int par2, int par3, int par4) {
            super(par1, par2, par3, par4);
        }

        @Override
        public boolean isItemValid(ItemStack par0) {
            return par0 == null
                ? false
                : par0.getItem() == Items.emerald
                    || par0.getItem() == Items.diamond
                    || par0.getItem() == Items.gold_ingot
                    || par0.getItem() == Items.iron_ingot;
        }

        @Override
        public int getSlotStackLimit() {
            return 1;
        }
    }
}
