package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ContainerWorkbench extends Container {
    public InventoryCrafting craftMatrix = new InventoryCrafting(this, 3, 3);
    public IInventory craftResult = new InventoryCraftResult();
    private World worldObj;
    private BlockPos pos;

    public ContainerWorkbench(InventoryPlayer par0, World par1, BlockPos par2) {
        this.worldObj = par1;
        this.pos = par2;
        this.addSlotToContainer(new SlotCrafting(par0.player, this.craftMatrix, this.craftResult, 0, 124, 35));

        for (int var4 = 0; var4 < 3; var4++) {
            for (int var5 = 0; var5 < 3; var5++) {
                this.addSlotToContainer(new Slot(this.craftMatrix, var5 + var4 * 3, 30 + var5 * 18, 17 + var4 * 18));
            }
        }

        for (int var6 = 0; var6 < 3; var6++) {
            for (int var8 = 0; var8 < 9; var8++) {
                this.addSlotToContainer(new Slot(par0, var8 + var6 * 9 + 9, 8 + var8 * 18, 84 + var6 * 18));
            }
        }

        for (int var7 = 0; var7 < 9; var7++) {
            this.addSlotToContainer(new Slot(par0, var7, 8 + var7 * 18, 142));
        }

        this.onCraftMatrixChanged(this.craftMatrix);
    }

    @Override
    public void onCraftMatrixChanged(IInventory par0) {
        this.craftResult
            .setInventorySlotContents(
                0, CraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, this.worldObj)
            );
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        if (!this.worldObj.isRemote) {
            for (int var2 = 0; var2 < 9; var2++) {
                ItemStack var3 = this.craftMatrix.removeStackFromSlot(var2);
                if (var3 != null) {
                    par0.dropPlayerItemWithRandomChoice(var3, false);
                }
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.worldObj.getBlockState(this.pos).getBlock() != Blocks.crafting_table
            ? false
            : par0.getDistanceSq(this.pos.getX() + 0.5, this.pos.getY() + 0.5, this.pos.getZ() + 0.5) <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 0) {
                if (!this.mergeItemStack(var5, 10, 46, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
            } else if (par1 >= 10 && par1 < 37) {
                if (!this.mergeItemStack(var5, 37, 46, false)) {
                    return null;
                }
            } else if (par1 >= 37 && par1 < 46) {
                if (!this.mergeItemStack(var5, 10, 37, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 10, 46, false)) {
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
