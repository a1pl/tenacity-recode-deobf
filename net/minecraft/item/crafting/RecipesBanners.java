package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.world.World;

public class RecipesBanners {
    void addRecipes(CraftingManager par0) {
        for (EnumDyeColor var5 : EnumDyeColor.values()) {
            par0.addRecipe(
                new ItemStack(Items.banner, 1, var5.getDyeDamage()),
                "###",
                "###",
                " | ",
                '#',
                new ItemStack(Blocks.wool, 1, var5.getMetadata()),
                '|',
                Items.stick
            );
        }

        par0.addRecipe(new RecipesBanners.RecipeDuplicatePattern());
        par0.addRecipe(new RecipesBanners.RecipeAddPattern());
    }

    static class RecipeAddPattern implements IRecipe {
        private RecipeAddPattern() {
        }

        @Override
        public boolean matches(InventoryCrafting par0, World par1) {
            boolean var3 = false;

            for (int var4 = 0; var4 < par0.getSizeInventory(); var4++) {
                ItemStack var5 = par0.getStackInSlot(var4);
                if (var5 != null && var5.getItem() == Items.banner) {
                    if (var3) {
                        return false;
                    }

                    if (TileEntityBanner.getPatterns(var5) >= 6) {
                        return false;
                    }

                    var3 = true;
                }
            }

            return !var3 ? false : this.func_179533_c(par0) != null;
        }

        @Override
        public ItemStack getCraftingResult(InventoryCrafting par0) {
            ItemStack var2 = null;

            for (int var3 = 0; var3 < par0.getSizeInventory(); var3++) {
                ItemStack var4 = par0.getStackInSlot(var3);
                if (var4 != null && var4.getItem() == Items.banner) {
                    var2 = var4.copy();
                    var2.stackSize = 1;
                    break;
                }
            }

            TileEntityBanner.EnumBannerPattern var8 = this.func_179533_c(par0);
            if (var8 != null) {
                int var9 = 0;

                for (int var5 = 0; var5 < par0.getSizeInventory(); var5++) {
                    ItemStack var6 = par0.getStackInSlot(var5);
                    if (var6 != null && var6.getItem() == Items.dye) {
                        var9 = var6.getMetadata();
                        break;
                    }
                }

                NBTTagCompound var10 = var2.getSubCompound("BlockEntityTag", true);
                NBTTagList var11 = null;
                if (var10.hasKey("Patterns", 9)) {
                    var11 = var10.getTagList("Patterns", 10);
                } else {
                    var11 = new NBTTagList();
                    var10.setTag("Patterns", var11);
                }

                NBTTagCompound var7 = new NBTTagCompound();
                var7.setString("Pattern", var8.getPatternID());
                var7.setInteger("Color", var9);
                var11.appendTag(var7);
            }

            return var2;
        }

        @Override
        public int getRecipeSize() {
            return 10;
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
                if (var4 != null && var4.getItem().hasContainerItem()) {
                    var2[var3] = new ItemStack(var4.getItem().getContainerItem());
                }
            }

            return var2;
        }

        private TileEntityBanner.EnumBannerPattern func_179533_c(InventoryCrafting par0) {
            for (TileEntityBanner.EnumBannerPattern var5 : TileEntityBanner.EnumBannerPattern.values()) {
                if (var5.hasValidCrafting()) {
                    boolean var6 = true;
                    if (var5.hasCraftingStack()) {
                        boolean var7 = false;
                        boolean var8 = false;

                        for (int var9 = 0; var9 < par0.getSizeInventory() && var6; var9++) {
                            ItemStack var10 = par0.getStackInSlot(var9);
                            if (var10 != null && var10.getItem() != Items.banner) {
                                if (var10.getItem() == Items.dye) {
                                    if (var8) {
                                        var6 = false;
                                        break;
                                    }

                                    var8 = true;
                                } else {
                                    if (var7 || !var10.isItemEqual(var5.getCraftingStack())) {
                                        var6 = false;
                                        break;
                                    }

                                    var7 = true;
                                }
                            }
                        }

                        if (!var7) {
                            var6 = false;
                        }
                    } else if (par0.getSizeInventory()
                        == var5.getCraftingLayers().length * var5.getCraftingLayers()[0].length()) {
                        int var12 = -1;

                        for (int var13 = 0; var13 < par0.getSizeInventory() && var6; var13++) {
                            int var14 = var13 / 3;
                            int var15 = var13 % 3;
                            ItemStack var11 = par0.getStackInSlot(var13);
                            if (var11 != null && var11.getItem() != Items.banner) {
                                if (var11.getItem() != Items.dye) {
                                    var6 = false;
                                    break;
                                }

                                if (var12 != -1 && var12 != var11.getMetadata()) {
                                    var6 = false;
                                    break;
                                }

                                if (var5.getCraftingLayers()[var14].charAt(var15) == ' ') {
                                    var6 = false;
                                    break;
                                }

                                var12 = var11.getMetadata();
                            } else if (var5.getCraftingLayers()[var14].charAt(var15) != ' ') {
                                var6 = false;
                                break;
                            }
                        }
                    } else {
                        var6 = false;
                    }

                    if (var6) {
                        return var5;
                    }
                }
            }

            return null;
        }
    }

    static class RecipeDuplicatePattern implements IRecipe {
        private RecipeDuplicatePattern() {
        }

        @Override
        public boolean matches(InventoryCrafting par0, World par1) {
            ItemStack var3 = null;
            ItemStack var4 = null;

            for (int var5 = 0; var5 < par0.getSizeInventory(); var5++) {
                ItemStack var6 = par0.getStackInSlot(var5);
                if (var6 != null) {
                    if (var6.getItem() != Items.banner) {
                        return false;
                    }

                    if (var3 != null && var4 != null) {
                        return false;
                    }

                    int var7 = TileEntityBanner.getBaseColor(var6);
                    boolean var8 = TileEntityBanner.getPatterns(var6) > 0;
                    if (var3 != null) {
                        if (var8) {
                            return false;
                        }

                        if (var7 != TileEntityBanner.getBaseColor(var3)) {
                            return false;
                        }

                        var4 = var6;
                    } else if (var4 != null) {
                        if (!var8) {
                            return false;
                        }

                        if (var7 != TileEntityBanner.getBaseColor(var4)) {
                            return false;
                        }

                        var3 = var6;
                    } else if (var8) {
                        var3 = var6;
                    } else {
                        var4 = var6;
                    }
                }
            }

            return var3 != null && var4 != null;
        }

        @Override
        public ItemStack getCraftingResult(InventoryCrafting par0) {
            for (int var2 = 0; var2 < par0.getSizeInventory(); var2++) {
                ItemStack var3 = par0.getStackInSlot(var2);
                if (var3 != null && TileEntityBanner.getPatterns(var3) > 0) {
                    ItemStack var4 = var3.copy();
                    var4.stackSize = 1;
                    return var4;
                }
            }

            return null;
        }

        @Override
        public int getRecipeSize() {
            return 2;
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
                if (var4 != null) {
                    if (var4.getItem().hasContainerItem()) {
                        var2[var3] = new ItemStack(var4.getItem().getContainerItem());
                    } else if (var4.hasTagCompound() && TileEntityBanner.getPatterns(var4) > 0) {
                        var2[var3] = var4.copy();
                        var2[var3].stackSize = 1;
                    }
                }
            }

            return var2;
        }
    }
}
