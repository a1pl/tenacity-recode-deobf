package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class RecipeBookCloning implements IRecipe {
    @Override
    public boolean matches(InventoryCrafting par0, World par1) {
        int var3 = 0;
        ItemStack var4 = null;

        for (int var5 = 0; var5 < par0.getSizeInventory(); var5++) {
            ItemStack var6 = par0.getStackInSlot(var5);
            if (var6 != null) {
                if (var6.getItem() == Items.written_book) {
                    if (var4 != null) {
                        return false;
                    }

                    var4 = var6;
                } else {
                    if (var6.getItem() != Items.writable_book) {
                        return false;
                    }

                    var3++;
                }
            }
        }

        return var4 != null && var3 > 0;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting par0) {
        int var2 = 0;
        ItemStack var3 = null;

        for (int var4 = 0; var4 < par0.getSizeInventory(); var4++) {
            ItemStack var5 = par0.getStackInSlot(var4);
            if (var5 != null) {
                if (var5.getItem() == Items.written_book) {
                    if (var3 != null) {
                        return null;
                    }

                    var3 = var5;
                } else {
                    if (var5.getItem() != Items.writable_book) {
                        return null;
                    }

                    var2++;
                }
            }
        }

        if (var3 != null && var2 >= 1 && ItemEditableBook.getGeneration(var3) < 2) {
            ItemStack var6 = new ItemStack(Items.written_book, var2);
            var6.setTagCompound((NBTTagCompound)var3.getTagCompound().copy());
            var6.getTagCompound().setInteger("generation", ItemEditableBook.getGeneration(var3) + 1);
            if (var3.hasDisplayName()) {
                var6.setStackDisplayName(var3.getDisplayName());
            }

            return var6;
        } else {
            return null;
        }
    }

    @Override
    public int getRecipeSize() {
        return 9;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return null;
    }

    @Override
    public ItemStack[] getRemainingItems(InventoryCrafting par0) {
        ItemStack[] var2 = new ItemStack[par0.getSizeInventory()];

        for (int var3 = 0; var3 < var2.length; var3++) {
            ItemStack var4 = par0.getStackInSlot(var3);
            if (var4 != null && var4.getItem() instanceof ItemEditableBook) {
                var2[var3] = var4;
                break;
            }
        }

        return var2;
    }
}
