package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityFurnace;

public class SlotFurnaceFuel extends Slot {
    public SlotFurnaceFuel(IInventory par0, int par1, int par2, int par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public boolean isItemValid(ItemStack par0) {
        return TileEntityFurnace.isItemFuel(par0) || isBucket(par0);
    }

    @Override
    public int getItemStackLimit(ItemStack par0) {
        return isBucket(par0) ? 1 : super.getItemStackLimit(par0);
    }

    public static boolean isBucket(ItemStack par0) {
        return par0 != null && par0.getItem() != null && par0.getItem() == Items.bucket;
    }
}
