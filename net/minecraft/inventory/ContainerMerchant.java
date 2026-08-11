package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerMerchant extends Container {
    private IMerchant theMerchant;
    private InventoryMerchant merchantInventory;
    private final World theWorld;

    public ContainerMerchant(InventoryPlayer par0, IMerchant par1, World par2) {
        this.theMerchant = par1;
        this.theWorld = par2;
        this.merchantInventory = new InventoryMerchant(par0.player, par1);
        this.addSlotToContainer(new Slot(this.merchantInventory, 0, 36, 53));
        this.addSlotToContainer(new Slot(this.merchantInventory, 1, 62, 53));
        this.addSlotToContainer(new SlotMerchantResult(par0.player, par1, this.merchantInventory, 2, 120, 53));

        for (int var4 = 0; var4 < 3; var4++) {
            for (int var5 = 0; var5 < 9; var5++) {
                this.addSlotToContainer(new Slot(par0, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
            }
        }

        for (int var6 = 0; var6 < 9; var6++) {
            this.addSlotToContainer(new Slot(par0, var6, 8 + var6 * 18, 142));
        }
    }

    public InventoryMerchant getMerchantInventory() {
        return this.merchantInventory;
    }

    @Override
    public void onCraftGuiOpened(ICrafting par0) {
        super.onCraftGuiOpened(par0);
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();
    }

    @Override
    public void onCraftMatrixChanged(IInventory par0) {
        this.merchantInventory.resetRecipeAndSlots();
        super.onCraftMatrixChanged(par0);
    }

    public void setCurrentRecipeIndex(int par0) {
        this.merchantInventory.setCurrentRecipeIndex(par0);
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.theMerchant.getCustomer() == par0;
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
            } else if (par1 != 0 && par1 != 1) {
                if (par1 >= 3 && par1 < 30) {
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

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        this.theMerchant.setCustomer((EntityPlayer)null);
        super.onContainerClosed(par0);
        if (!this.theWorld.isRemote) {
            ItemStack var2 = this.merchantInventory.removeStackFromSlot(0);
            if (var2 != null) {
                par0.dropPlayerItemWithRandomChoice(var2, false);
            }

            var2 = this.merchantInventory.removeStackFromSlot(1);
            if (var2 != null) {
                par0.dropPlayerItemWithRandomChoice(var2, false);
            }
        }
    }
}
