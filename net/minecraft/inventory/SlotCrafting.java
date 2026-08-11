package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.stats.AchievementList;

public class SlotCrafting extends Slot {
    private final InventoryCrafting craftMatrix;
    private final EntityPlayer thePlayer;
    private int amountCrafted;

    public SlotCrafting(EntityPlayer par0, InventoryCrafting par1, IInventory par2, int par3, int par4, int par5) {
        super(par2, par3, par4, par5);
        this.thePlayer = par0;
        this.craftMatrix = par1;
    }

    @Override
    public boolean isItemValid(ItemStack par0) {
        return false;
    }

    @Override
    public ItemStack decrStackSize(int par0) {
        if (this.getHasStack()) {
            this.amountCrafted = this.amountCrafted + Math.min(par0, this.getStack().stackSize);
        }

        return super.decrStackSize(par0);
    }

    @Override
    protected void onCrafting(ItemStack par0, int par1) {
        this.amountCrafted += par1;
        this.onCrafting(par0);
    }

    @Override
    protected void onCrafting(ItemStack par0) {
        if (this.amountCrafted > 0) {
            par0.onCrafting(this.thePlayer.worldObj, this.thePlayer, this.amountCrafted);
        }

        this.amountCrafted = 0;
        if (par0.getItem() == Item.getItemFromBlock(Blocks.crafting_table)) {
            this.thePlayer.triggerAchievement(AchievementList.buildWorkBench);
        }

        if (par0.getItem() instanceof ItemPickaxe) {
            this.thePlayer.triggerAchievement(AchievementList.buildPickaxe);
        }

        if (par0.getItem() == Item.getItemFromBlock(Blocks.furnace)) {
            this.thePlayer.triggerAchievement(AchievementList.buildFurnace);
        }

        if (par0.getItem() instanceof ItemHoe) {
            this.thePlayer.triggerAchievement(AchievementList.buildHoe);
        }

        if (par0.getItem() == Items.bread) {
            this.thePlayer.triggerAchievement(AchievementList.makeBread);
        }

        if (par0.getItem() == Items.cake) {
            this.thePlayer.triggerAchievement(AchievementList.bakeCake);
        }

        if (par0.getItem() instanceof ItemPickaxe
            && ((ItemPickaxe)par0.getItem()).getToolMaterial() != Item.ToolMaterial.WOOD) {
            this.thePlayer.triggerAchievement(AchievementList.buildBetterPickaxe);
        }

        if (par0.getItem() instanceof ItemSword) {
            this.thePlayer.triggerAchievement(AchievementList.buildSword);
        }

        if (par0.getItem() == Item.getItemFromBlock(Blocks.enchanting_table)) {
            this.thePlayer.triggerAchievement(AchievementList.enchantments);
        }

        if (par0.getItem() == Item.getItemFromBlock(Blocks.bookshelf)) {
            this.thePlayer.triggerAchievement(AchievementList.bookcase);
        }

        if (par0.getItem() == Items.golden_apple && par0.getMetadata() == 1) {
            this.thePlayer.triggerAchievement(AchievementList.overpowered);
        }
    }

    @Override
    public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
        this.onCrafting(par1);
        ItemStack[] var3 = CraftingManager.getInstance().func_180303_b(this.craftMatrix, par0.worldObj);

        for (int var4 = 0; var4 < var3.length; var4++) {
            ItemStack var5 = this.craftMatrix.getStackInSlot(var4);
            ItemStack var6 = var3[var4];
            if (var5 != null) {
                this.craftMatrix.decrStackSize(var4, 1);
            }

            if (var6 != null) {
                if (this.craftMatrix.getStackInSlot(var4) == null) {
                    this.craftMatrix.setInventorySlotContents(var4, var6);
                } else if (!this.thePlayer.inventory.addItemStackToInventory(var6)) {
                    this.thePlayer.dropPlayerItemWithRandomChoice(var6, false);
                }
            }
        }
    }
}
