package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemLilyPad extends ItemColored {
    public ItemLilyPad(Block par0) {
        super(par0, false);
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

            BlockPos var6 = var5.up();
            IBlockState var7 = par1.getBlockState(var5);
            if (var7.getBlock().getMaterial() == Material.water
                && var7.getValue(BlockLiquid.LEVEL) == 0
                && par1.isAirBlock(var6)) {
                par1.setBlockState(var6, Blocks.waterlily.getDefaultState());
                if (!par2.capabilities.isCreativeMode) {
                    par0.stackSize--;
                }

                par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            }
        }

        return par0;
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        return Blocks.waterlily.getRenderColor(Blocks.waterlily.getStateFromMeta(par0.getMetadata()));
    }
}
