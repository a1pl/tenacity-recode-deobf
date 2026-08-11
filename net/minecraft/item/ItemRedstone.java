package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemRedstone extends Item {
    public ItemRedstone() {
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public boolean onItemUse(
        ItemStack par0,
        EntityPlayer par1,
        World par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        boolean var9 = par2.getBlockState(par3).getBlock().isReplaceable(par2, par3);
        BlockPos var10 = var9 ? par3 : par3.offset(par4);
        if (!par1.canPlayerEdit(var10, par4, par0)) {
            return false;
        } else {
            Block var11 = par2.getBlockState(var10).getBlock();
            if (!par2.canBlockBePlaced(var11, var10, false, par4, (Entity)null, par0)) {
                return false;
            } else if (Blocks.redstone_wire.canPlaceBlockAt(par2, var10)) {
                par0.stackSize--;
                par2.setBlockState(var10, Blocks.redstone_wire.getDefaultState());
                return true;
            } else {
                return false;
            }
        }
    }
}
