package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ShapelessRecipes implements IRecipe {
    private final ItemStack recipeOutput;
    private final List<ItemStack> recipeItems;

    public ShapelessRecipes(ItemStack par0, List<ItemStack> par1) {
        this.recipeOutput = par0;
        this.recipeItems = par1;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return this.recipeOutput;
    }

    @Override
    public ItemStack[] getRemainingItems(InventoryCrafting par0) {
        ItemStack[] var2 = new ItemStack[par0.getSizeInventory()];

        for (int var3 = 0; var3 < var2.length; var3++) {
            ItemStack var4 = par0.getStackInSlot(var3);
            if (var4 != null && var4.getItem().hasContainerItem()) {
                var2[var3] = new ItemStack(var4.getItem().getContainerItem());
            }
        }

        return var2;
    }

    @Override
    public boolean matches(InventoryCrafting par0, World par1) {
        ArrayList var3 = Lists.newArrayList(this.recipeItems);

        for (int var4 = 0; var4 < par0.getHeight(); var4++) {
            for (int var5 = 0; var5 < par0.getWidth(); var5++) {
                ItemStack var6 = par0.getStackInRowAndColumn(var5, var4);
                if (var6 != null) {
                    boolean var7 = false;

                    for (ItemStack var9 : var3) {
                        if (var6.getItem() == var9.getItem()
                            && (var9.getMetadata() == 32767 || var6.getMetadata() == var9.getMetadata())) {
                            var7 = true;
                            var3.remove(var9);
                            break;
                        }
                    }

                    if (!var7) {
                        return false;
                    }
                }
            }
        }

        return var3.isEmpty();
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting par0) {
        return this.recipeOutput.copy();
    }

    @Override
    public int getRecipeSize() {
        return this.recipeItems.size();
    }
}
