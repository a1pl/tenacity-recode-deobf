package net.minecraft.dispenser;

import net.minecraft.item.ItemStack;

public interface IBehaviorDispenseItem {
    IBehaviorDispenseItem itemDispenseBehaviorProvider = new IBehaviorDispenseItem() {
        @Override
        public ItemStack dispense(IBlockSource par0, ItemStack par1) {
            return par1;
        }
    };

    ItemStack dispense(IBlockSource par0, ItemStack par1);
}
