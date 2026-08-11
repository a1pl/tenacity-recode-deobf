package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemGlassBottle extends Item {
    public ItemGlassBottle() {
        this.setCreativeTab(CreativeTabs.tabBrewing);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        MovingObjectPosition var4 = this.getMovingObjectPositionFromPlayer(par1, par2, true);
        if (var4 == null) {
            return par0;
        }

        if (var4.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var5 = var4.getBlockPos();
            if (!par1.isBlockModifiable(par2, var5)) {
                return par0;
            }

            if (!par2.canPlayerEdit(var5.offset(var4.sideHit), var4.sideHit, par0)) {
                return par0;
            }

            if (par1.getBlockState(var5).getBlock().getMaterial() == Material.water) {
                par0.stackSize--;
                par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
                if (par0.stackSize <= 0) {
                    return new ItemStack(Items.potionitem);
                }

                if (!par2.inventory.addItemStackToInventory(new ItemStack(Items.potionitem))) {
                    par2.dropPlayerItemWithRandomChoice(new ItemStack(Items.potionitem, 1, 0), false);
                }
            }
        }

        return par0;
    }
}
