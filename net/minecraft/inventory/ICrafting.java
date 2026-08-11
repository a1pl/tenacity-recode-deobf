package net.minecraft.inventory;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface ICrafting {
    void updateCraftingInventory(Container par0, List<ItemStack> par1);

    void sendSlotContents(Container par0, int par1, ItemStack par2);

    void sendProgressBarUpdate(Container par0, int par1, int par2);

    void sendAllWindowProperties(Container par0, IInventory par1);
}
