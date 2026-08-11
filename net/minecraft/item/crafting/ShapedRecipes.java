package net.minecraft.item.crafting;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ShapedRecipes implements IRecipe {
    private final int recipeWidth;
    private final int recipeHeight;
    private final ItemStack[] recipeItems;
    private final ItemStack recipeOutput;
    private boolean copyIngredientNBT;

    public ShapedRecipes(int par0, int par1, ItemStack[] par2, ItemStack par3) {
        this.recipeWidth = par0;
        this.recipeHeight = par1;
        this.recipeItems = par2;
        this.recipeOutput = par3;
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
        for (int var3 = 0; var3 <= 3 - this.recipeWidth; var3++) {
            for (int var4 = 0; var4 <= 3 - this.recipeHeight; var4++) {
                if (this.checkMatch(par0, var3, var4, true)) {
                    return true;
                }

                if (this.checkMatch(par0, var3, var4, false)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean checkMatch(InventoryCrafting par0, int par1, int par2, boolean par3) {
        for (int var5 = 0; var5 < 3; var5++) {
            for (int var6 = 0; var6 < 3; var6++) {
                int var7 = var5 - par1;
                int var8 = var6 - par2;
                ItemStack var9 = null;
                if (var7 >= 0 && var8 >= 0 && var7 < this.recipeWidth && var8 < this.recipeHeight) {
                    if (par3) {
                        var9 = this.recipeItems[this.recipeWidth - var7 - 1 + var8 * this.recipeWidth];
                    } else {
                        var9 = this.recipeItems[var7 + var8 * this.recipeWidth];
                    }
                }

                ItemStack var10 = par0.getStackInRowAndColumn(var5, var6);
                if (var10 != null || var9 != null) {
                    if (var10 == null && var9 != null || var10 != null && var9 == null) {
                        return false;
                    }

                    if (var9.getItem() != var10.getItem()) {
                        return false;
                    }

                    if (var9.getMetadata() != 32767 && var9.getMetadata() != var10.getMetadata()) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting par0) {
        ItemStack var2 = this.getRecipeOutput().copy();
        if (this.copyIngredientNBT) {
            for (int var3 = 0; var3 < par0.getSizeInventory(); var3++) {
                ItemStack var4 = par0.getStackInSlot(var3);
                if (var4 != null && var4.hasTagCompound()) {
                    var2.setTagCompound((NBTTagCompound)var4.getTagCompound().copy());
                }
            }
        }

        return var2;
    }

    @Override
    public int getRecipeSize() {
        return this.recipeWidth * this.recipeHeight;
    }
}
