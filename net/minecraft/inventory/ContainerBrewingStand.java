package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.AchievementList;

public class ContainerBrewingStand extends Container {
    private IInventory tileBrewingStand;
    private final Slot theSlot;
    private int brewTime;

    public ContainerBrewingStand(InventoryPlayer par0, IInventory par1) {
        this.tileBrewingStand = par1;
        this.addSlotToContainer(new ContainerBrewingStand.Potion(par0.player, par1, 0, 56, 46));
        this.addSlotToContainer(new ContainerBrewingStand.Potion(par0.player, par1, 1, 79, 53));
        this.addSlotToContainer(new ContainerBrewingStand.Potion(par0.player, par1, 2, 102, 46));
        this.theSlot = this.addSlotToContainer(new ContainerBrewingStand.Ingredient(par1, 3, 79, 17));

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
        par0.sendAllWindowProperties(this, this.tileBrewingStand);
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();

        for (int var1 = 0; var1 < this.crafters.size(); var1++) {
            ICrafting var2 = this.crafters.get(var1);
            if (this.brewTime != this.tileBrewingStand.getField(0)) {
                var2.sendProgressBarUpdate(this, 0, this.tileBrewingStand.getField(0));
            }
        }

        this.brewTime = this.tileBrewingStand.getField(0);
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
        this.tileBrewingStand.setField(par0, par1);
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.tileBrewingStand.isUseableByPlayer(par0);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if ((par1 < 0 || par1 > 2) && par1 != 3) {
                if (!this.theSlot.getHasStack() && this.theSlot.isItemValid(var5)) {
                    if (!this.mergeItemStack(var5, 3, 4, false)) {
                        return null;
                    }
                } else if (ContainerBrewingStand.Potion.canHoldPotion(var3)) {
                    if (!this.mergeItemStack(var5, 0, 3, false)) {
                        return null;
                    }
                } else if (par1 >= 4 && par1 < 31) {
                    if (!this.mergeItemStack(var5, 31, 40, false)) {
                        return null;
                    }
                } else if (par1 >= 31 && par1 < 40) {
                    if (!this.mergeItemStack(var5, 4, 31, false)) {
                        return null;
                    }
                } else if (!this.mergeItemStack(var5, 4, 40, false)) {
                    return null;
                }
            } else {
                if (!this.mergeItemStack(var5, 4, 40, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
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

    class Ingredient extends Slot {
        public Ingredient(IInventory par1, int par2, int par3, int par4) {
            super(par1, par2, par3, par4);
        }

        @Override
        public boolean isItemValid(ItemStack par0) {
            return par0 != null ? par0.getItem().isPotionIngredient(par0) : false;
        }

        @Override
        public int getSlotStackLimit() {
            return 64;
        }
    }

    static class Potion extends Slot {
        private EntityPlayer player;

        public Potion(EntityPlayer par0, IInventory par1, int par2, int par3, int par4) {
            super(par1, par2, par3, par4);
            this.player = par0;
        }

        @Override
        public boolean isItemValid(ItemStack par0) {
            return canHoldPotion(par0);
        }

        @Override
        public int getSlotStackLimit() {
            return 1;
        }

        @Override
        public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
            if (par1.getItem() == Items.potionitem && par1.getMetadata() > 0) {
                this.player.triggerAchievement(AchievementList.potion);
            }

            super.onPickupFromSlot(par0, par1);
        }

        public static boolean canHoldPotion(ItemStack par0) {
            return par0 != null && (par0.getItem() == Items.potionitem || par0.getItem() == Items.glass_bottle);
        }
    }
}
