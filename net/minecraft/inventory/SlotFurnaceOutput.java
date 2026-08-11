package net.minecraft.inventory;

import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.MathHelper;

public class SlotFurnaceOutput extends Slot {
    private EntityPlayer thePlayer;
    private int field_75228_b;

    public SlotFurnaceOutput(EntityPlayer par0, IInventory par1, int par2, int par3, int par4) {
        super(par1, par2, par3, par4);
        this.thePlayer = par0;
    }

    @Override
    public boolean isItemValid(ItemStack par0) {
        return false;
    }

    @Override
    public ItemStack decrStackSize(int par0) {
        if (this.getHasStack()) {
            this.field_75228_b = this.field_75228_b + Math.min(par0, this.getStack().stackSize);
        }

        return super.decrStackSize(par0);
    }

    @Override
    public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
        this.onCrafting(par1);
        super.onPickupFromSlot(par0, par1);
    }

    @Override
    protected void onCrafting(ItemStack par0, int par1) {
        this.field_75228_b += par1;
        this.onCrafting(par0);
    }

    @Override
    protected void onCrafting(ItemStack par0) {
        par0.onCrafting(this.thePlayer.worldObj, this.thePlayer, this.field_75228_b);
        if (!this.thePlayer.worldObj.isRemote) {
            int var2 = this.field_75228_b;
            float var3 = FurnaceRecipes.instance().getSmeltingExperience(par0);
            if (var3 == 0.0F) {
                var2 = 0;
            } else if (var3 < 1.0F) {
                int var4 = MathHelper.floor_float(var2 * var3);
                if (var4 < MathHelper.ceiling_float_int(var2 * var3) && Math.random() < var2 * var3 - var4) {
                    var4++;
                }

                var2 = var4;
            }

            while (var2 > 0) {
                int var5 = EntityXPOrb.getXPSplit(var2);
                var2 -= var5;
                this.thePlayer
                    .worldObj
                    .spawnEntityInWorld(
                        new EntityXPOrb(
                            this.thePlayer.worldObj,
                            this.thePlayer.posX,
                            this.thePlayer.posY + 0.5,
                            this.thePlayer.posZ + 0.5,
                            var5
                        )
                    );
            }
        }

        this.field_75228_b = 0;
        if (par0.getItem() == Items.iron_ingot) {
            this.thePlayer.triggerAchievement(AchievementList.acquireIron);
        }

        if (par0.getItem() == Items.cooked_fish) {
            this.thePlayer.triggerAchievement(AchievementList.cookFish);
        }
    }
}
