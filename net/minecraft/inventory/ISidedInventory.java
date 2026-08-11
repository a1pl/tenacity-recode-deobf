package net.minecraft.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public interface ISidedInventory extends IInventory {
    int[] getSlotsForFace(EnumFacing par0);

    boolean canInsertItem(int par0, ItemStack par1, EnumFacing par2);

    boolean canExtractItem(int par0, ItemStack par1, EnumFacing par2);
}
