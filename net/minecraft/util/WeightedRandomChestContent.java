package net.minecraft.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityDispenser;

public class WeightedRandomChestContent extends WeightedRandom.Item {
    private ItemStack theItemId;
    private int minStackSize;
    private int maxStackSize;

    public WeightedRandomChestContent(Item par0, int par1, int par2, int par3, int par4) {
        super(par4);
        this.theItemId = new ItemStack(par0, 1, par1);
        this.minStackSize = par2;
        this.maxStackSize = par3;
    }

    public WeightedRandomChestContent(ItemStack par0, int par1, int par2, int par3) {
        super(par3);
        this.theItemId = par0;
        this.minStackSize = par1;
        this.maxStackSize = par2;
    }

    public static void generateChestContents(
        Random par0, List<WeightedRandomChestContent> par1, IInventory par2, int par3
    ) {
        for (int var4 = 0; var4 < par3; var4++) {
            WeightedRandomChestContent var5 = WeightedRandom.getRandomItem(par0, par1);
            int var6 = var5.minStackSize + par0.nextInt(var5.maxStackSize - var5.minStackSize + 1);
            if (var5.theItemId.getMaxStackSize() >= var6) {
                ItemStack var9 = var5.theItemId.copy();
                var9.stackSize = var6;
                par2.setInventorySlotContents(par0.nextInt(par2.getSizeInventory()), var9);
            } else {
                for (int var7 = 0; var7 < var6; var7++) {
                    ItemStack var8 = var5.theItemId.copy();
                    var8.stackSize = 1;
                    par2.setInventorySlotContents(par0.nextInt(par2.getSizeInventory()), var8);
                }
            }
        }
    }

    public static void generateDispenserContents(
        Random par0, List<WeightedRandomChestContent> par1, TileEntityDispenser par2, int par3
    ) {
        for (int var4 = 0; var4 < par3; var4++) {
            WeightedRandomChestContent var5 = WeightedRandom.getRandomItem(par0, par1);
            int var6 = var5.minStackSize + par0.nextInt(var5.maxStackSize - var5.minStackSize + 1);
            if (var5.theItemId.getMaxStackSize() >= var6) {
                ItemStack var9 = var5.theItemId.copy();
                var9.stackSize = var6;
                par2.setInventorySlotContents(par0.nextInt(par2.getSizeInventory()), var9);
            } else {
                for (int var7 = 0; var7 < var6; var7++) {
                    ItemStack var8 = var5.theItemId.copy();
                    var8.stackSize = 1;
                    par2.setInventorySlotContents(par0.nextInt(par2.getSizeInventory()), var8);
                }
            }
        }
    }

    public static List<WeightedRandomChestContent> func_177629_a(
        List<WeightedRandomChestContent> par0, WeightedRandomChestContent... par1
    ) {
        ArrayList var2 = Lists.newArrayList(par0);
        Collections.addAll(var2, par1);
        return var2;
    }
}
