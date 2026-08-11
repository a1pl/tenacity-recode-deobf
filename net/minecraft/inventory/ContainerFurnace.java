package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;

public class ContainerFurnace extends Container {
    private final IInventory tileFurnace;
    private int cookTime;
    private int totalCookTime;
    private int furnaceBurnTime;
    private int currentItemBurnTime;

    public ContainerFurnace(InventoryPlayer par0, IInventory par1) {
        this.tileFurnace = par1;
        this.addSlotToContainer(new Slot(par1, 0, 56, 17));
        this.addSlotToContainer(new SlotFurnaceFuel(par1, 1, 56, 53));
        this.addSlotToContainer(new SlotFurnaceOutput(par0.player, par1, 2, 116, 35));

        for (int var3 = 0; var3 < 3; var3++) {
            for (int var4 = 0; var4 < 9; var4++) {
                this.addSlotToContainer(new Slot(par0, var4 + var3 * 9 + 9, 8 + var4 * 18, 84 + var3 * 18));
            }
        }

        for (int var5 = 0; var5 < 9; var5++) {
            this.addSlotToContainer(new Slot(par0, var5, 8 + var5 * 18, 142));
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting par0) {
        super.onCraftGuiOpened(par0);
        par0.sendAllWindowProperties(this, this.tileFurnace);
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();

        for (int var1 = 0; var1 < this.crafters.size(); var1++) {
            ICrafting var2 = this.crafters.get(var1);
            if (this.cookTime != this.tileFurnace.getField(2)) {
                var2.sendProgressBarUpdate(this, 2, this.tileFurnace.getField(2));
            }

            if (this.furnaceBurnTime != this.tileFurnace.getField(0)) {
                var2.sendProgressBarUpdate(this, 0, this.tileFurnace.getField(0));
            }

            if (this.currentItemBurnTime != this.tileFurnace.getField(1)) {
                var2.sendProgressBarUpdate(this, 1, this.tileFurnace.getField(1));
            }

            if (this.totalCookTime != this.tileFurnace.getField(3)) {
                var2.sendProgressBarUpdate(this, 3, this.tileFurnace.getField(3));
            }
        }

        this.cookTime = this.tileFurnace.getField(2);
        this.furnaceBurnTime = this.tileFurnace.getField(0);
        this.currentItemBurnTime = this.tileFurnace.getField(1);
        this.totalCookTime = this.tileFurnace.getField(3);
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
        this.tileFurnace.setField(par0, par1);
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.tileFurnace.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 2) {
                if (!this.mergeItemStack(var5, 3, 39, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
            } else if (par1 != 1 && par1 != 0) {
                if (FurnaceRecipes.instance().getSmeltingResult(var5) != null) {
                    if (!this.mergeItemStack(var5, 0, 1, false)) {
                        return null;
                    }
                } else if (TileEntityFurnace.isItemFuel(var5)) {
                    if (!this.mergeItemStack(var5, 1, 2, false)) {
                        return null;
                    }
                } else if (par1 >= 3 && par1 < 30) {
                    if (!this.mergeItemStack(var5, 30, 39, false)) {
                        return null;
                    }
                } else if (par1 >= 30 && par1 < 39 && !this.mergeItemStack(var5, 3, 30, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 3, 39, false)) {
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
