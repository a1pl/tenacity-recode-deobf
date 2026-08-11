package net.minecraft.item;

import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ItemSign extends Item {
    public ItemSign() {
        this.maxStackSize = 16;
        this.setCreativeTab(CreativeTabs.tabDecorations);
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
        if (par4 == EnumFacing.DOWN) {
            return false;
        }

        if (!par2.getBlockState(par3).getBlock().getMaterial().isSolid()) {
            return false;
        }

        par3 = par3.offset(par4);
        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (!Blocks.standing_sign.canPlaceBlockAt(par2, par3)) {
            return false;
        }

        if (par2.isRemote) {
            return true;
        }

        if (par4 == EnumFacing.UP) {
            int var9 = MathHelper.floor_double((par1.rotationYaw + 180.0F) * 16.0F / 360.0F + 0.5) & 15;
            par2.setBlockState(
                par3, Blocks.standing_sign.getDefaultState().withProperty(BlockStandingSign.ROTATION, var9), 3
            );
        } else {
            par2.setBlockState(par3, Blocks.wall_sign.getDefaultState().withProperty(BlockWallSign.FACING, par4), 3);
        }

        par0.stackSize--;
        TileEntity var11 = par2.getTileEntity(par3);
        if (var11 instanceof TileEntitySign && !ItemBlock.setTileEntityNBT(par2, par1, par3, par0)) {
            par1.openEditSign((TileEntitySign)var11);
        }

        return true;
    }
}
