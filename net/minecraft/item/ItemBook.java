package net.minecraft.item;

public class ItemBook extends Item {
    @Override
    public boolean isItemTool(ItemStack par0) {
        return par0.stackSize == 1;
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }
}
