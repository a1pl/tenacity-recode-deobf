package net.minecraft.inventory;

import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ContainerHorseInventory extends Container {
    private IInventory horseInventory;
    private EntityHorse theHorse;

    public ContainerHorseInventory(IInventory par0, IInventory par1, EntityHorse par2, EntityPlayer par3) {
        this.horseInventory = par1;
        this.theHorse = par2;
        byte var5 = 3;
        par1.openInventory(par3);
        int var6 = (var5 - 4) * 18;
        this.addSlotToContainer(new Slot(par1, 0, 8, 18) {
            @Override
            public boolean isItemValid(ItemStack par0) {
                return super.isItemValid(par0) && par0.getItem() == Items.saddle && !this.getHasStack();
            }
        });
        this.addSlotToContainer(new Slot(par1, 1, 8, 36) {
            @Override
            public boolean isItemValid(ItemStack par0) {
                return super.isItemValid(par0) && par2.canWearArmor() && EntityHorse.isArmorItem(par0.getItem());
            }

            @Override
            public boolean canBeHovered() {
                return par2.canWearArmor();
            }
        });
        if (par2.isChested()) {
            for (int var7 = 0; var7 < var5; var7++) {
                for (int var8 = 0; var8 < 5; var8++) {
                    this.addSlotToContainer(new Slot(par1, 2 + var8 + var7 * 5, 80 + var8 * 18, 18 + var7 * 18));
                }
            }
        }

        for (int var9 = 0; var9 < 3; var9++) {
            for (int var11 = 0; var11 < 9; var11++) {
                this.addSlotToContainer(new Slot(par0, var11 + var9 * 9 + 9, 8 + var11 * 18, 102 + var9 * 18 + var6));
            }
        }

        for (int var10 = 0; var10 < 9; var10++) {
            this.addSlotToContainer(new Slot(par0, var10, 8 + var10 * 18, 160 + var6));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.horseInventory.isUseableByPlayer(par0)
            && this.theHorse.isEntityAlive()
            && this.theHorse.getDistanceToEntity(par0) < 8.0F;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 < this.horseInventory.getSizeInventory()) {
                if (!this.mergeItemStack(var5, this.horseInventory.getSizeInventory(), this.inventorySlots.size(), true)
                    )
                 {
                    return null;
                }
            } else if (this.getSlot(1).isItemValid(var5) && !this.getSlot(1).getHasStack()) {
                if (!this.mergeItemStack(var5, 1, 2, false)) {
                    return null;
                }
            } else if (this.getSlot(0).isItemValid(var5)) {
                if (!this.mergeItemStack(var5, 0, 1, false)) {
                    return null;
                }
            } else if (this.horseInventory.getSizeInventory() <= 2
                || !this.mergeItemStack(var5, 2, this.horseInventory.getSizeInventory(), false)) {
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
        this.horseInventory.closeInventory(par0);
    }
}
