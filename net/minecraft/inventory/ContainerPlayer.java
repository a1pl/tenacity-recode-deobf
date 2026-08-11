package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class ContainerPlayer extends Container {
    public InventoryCrafting craftMatrix = new InventoryCrafting(this, 2, 2);
    public IInventory craftResult = new InventoryCraftResult();
    public boolean isLocalWorld;
    private final EntityPlayer thePlayer;

    public ContainerPlayer(InventoryPlayer par0, boolean par1, EntityPlayer par2) {
        this.isLocalWorld = par1;
        this.thePlayer = par2;
        this.addSlotToContainer(new SlotCrafting(par0.player, this.craftMatrix, this.craftResult, 0, 144, 36));

        for (int var4 = 0; var4 < 2; var4++) {
            for (int var5 = 0; var5 < 2; var5++) {
                this.addSlotToContainer(new Slot(this.craftMatrix, var5 + var4 * 2, 88 + var5 * 18, 26 + var4 * 18));
            }
        }

        for (int var6 = 0; var6 < 4; var6++) {
            final int var9 = var6;
            this.addSlotToContainer(
                new Slot(par0, par0.getSizeInventory() - 1 - var6, 8, 8 + var6 * 18) {
                    @Override
                    public int getSlotStackLimit() {
                        return 1;
                    }

                    @Override
                    public boolean isItemValid(ItemStack par0) {
                        return par0 == null
                            ? false
                            : (
                                par0.getItem() instanceof ItemArmor
                                    ? ((ItemArmor)par0.getItem()).armorType == var9
                                    : (
                                        par0.getItem() != Item.getItemFromBlock(Blocks.pumpkin)
                                                && par0.getItem() != Items.skull
                                            ? false
                                            : var9 == 0
                                    )
                            );
                    }

                    @Override
                    public String getSlotTexture() {
                        return ItemArmor.EMPTY_SLOT_NAMES[var9];
                    }
                }
            );
        }

        for (int var7 = 0; var7 < 3; var7++) {
            for (int var10 = 0; var10 < 9; var10++) {
                this.addSlotToContainer(new Slot(par0, var10 + (var7 + 1) * 9, 8 + var10 * 18, 84 + var7 * 18));
            }
        }

        for (int var8 = 0; var8 < 9; var8++) {
            this.addSlotToContainer(new Slot(par0, var8, 8 + var8 * 18, 142));
        }

        this.onCraftMatrixChanged(this.craftMatrix);
    }

    @Override
    public void onCraftMatrixChanged(IInventory par0) {
        this.craftResult
            .setInventorySlotContents(
                0, CraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, this.thePlayer.worldObj)
            );
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);

        for (int var2 = 0; var2 < 4; var2++) {
            ItemStack var3 = this.craftMatrix.removeStackFromSlot(var2);
            if (var3 != null) {
                par0.dropPlayerItemWithRandomChoice(var3, false);
            }
        }

        this.craftResult.setInventorySlotContents(0, (ItemStack)null);
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return true;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 0) {
                if (!this.mergeItemStack(var5, 9, 45, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
            } else if (par1 >= 1 && par1 < 5) {
                if (!this.mergeItemStack(var5, 9, 45, false)) {
                    return null;
                }
            } else if (par1 >= 5 && par1 < 9) {
                if (!this.mergeItemStack(var5, 9, 45, false)) {
                    return null;
                }
            } else if (var3.getItem() instanceof ItemArmor
                && !this.inventorySlots.get(5 + ((ItemArmor)var3.getItem()).armorType).getHasStack()) {
                int var6 = 5 + ((ItemArmor)var3.getItem()).armorType;
                if (!this.mergeItemStack(var5, var6, var6 + 1, false)) {
                    return null;
                }
            } else if (par1 >= 9 && par1 < 36) {
                if (!this.mergeItemStack(var5, 36, 45, false)) {
                    return null;
                }
            } else if (par1 >= 36 && par1 < 45) {
                if (!this.mergeItemStack(var5, 9, 36, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 9, 45, false)) {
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
    public boolean canMergeSlot(ItemStack par0, Slot par1) {
        return par1.inventory != this.craftResult && super.canMergeSlot(par0, par1);
    }
}
