package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ItemBed extends Item {
    public ItemBed() {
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
        if (par2.isRemote) {
            return true;
        }

        if (par4 != EnumFacing.UP) {
            return false;
        }

        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        boolean var11 = var10.isReplaceable(par2, par3);
        if (!var11) {
            par3 = par3.up();
        }

        int var12 = MathHelper.floor_double(par1.rotationYaw * 4.0F / 360.0F + 0.5) & 3;
        EnumFacing var13 = EnumFacing.getHorizontal(var12);
        BlockPos var14 = par3.offset(var13);
        if (par1.canPlayerEdit(par3, par4, par0) && par1.canPlayerEdit(var14, par4, par0)) {
            boolean var15 = par2.getBlockState(var14).getBlock().isReplaceable(par2, var14);
            boolean var16 = var11 || par2.isAirBlock(par3);
            boolean var17 = var15 || par2.isAirBlock(var14);
            if (var16
                && var17
                && World.doesBlockHaveSolidTopSurface(par2, par3.down())
                && World.doesBlockHaveSolidTopSurface(par2, var14.down())) {
                IBlockState var18 = Blocks.bed
                    .getDefaultState()
                    .withProperty(BlockBed.OCCUPIED, false)
                    .withProperty(BlockBed.FACING, var13)
                    .withProperty(BlockBed.PART, BlockBed.EnumPartType.FOOT);
                if (par2.setBlockState(par3, var18, 3)) {
                    IBlockState var19 = var18.withProperty(BlockBed.PART, BlockBed.EnumPartType.HEAD);
                    par2.setBlockState(var14, var19, 3);
                }

                par0.stackSize--;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
