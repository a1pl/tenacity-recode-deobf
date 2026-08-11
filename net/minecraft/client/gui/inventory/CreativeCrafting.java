package net.minecraft.client.gui.inventory;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class CreativeCrafting implements ICrafting {
    private final Minecraft mc;

    public CreativeCrafting(Minecraft par0) {
        this.mc = par0;
    }

    @Override
    public void updateCraftingInventory(Container par0, List<ItemStack> par1) {
    }

    @Override
    public void sendSlotContents(Container par0, int par1, ItemStack par2) {
        this.mc.playerController.sendSlotPacket(par2, par1);
    }

    @Override
    public void sendProgressBarUpdate(Container par0, int par1, int par2) {
    }

    @Override
    public void sendAllWindowProperties(Container par0, IInventory par1) {
    }
}
