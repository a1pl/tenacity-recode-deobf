package net.minecraft.inventory;

import net.minecraft.util.IChatComponent;

public class AnimalChest extends InventoryBasic {
    public AnimalChest(String par0, int par1) {
        super(par0, false, par1);
    }

    public AnimalChest(IChatComponent par0, int par1) {
        super(par0, par1);
    }
}
