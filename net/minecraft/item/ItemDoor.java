package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemDoor extends Item {
    private Block block;

    public ItemDoor(Block par0) {
        this.block = par0;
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
        if (par4 != EnumFacing.UP) {
            return false;
        }

        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        if (!var10.isReplaceable(par2, par3)) {
            par3 = par3.offset(par4);
        }

        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (!this.block.canPlaceBlockAt(par2, par3)) {
            return false;
        }

        placeDoor(par2, par3, EnumFacing.fromAngle(par1.rotationYaw), this.block);
        par0.stackSize--;
        return true;
    }

    public static void placeDoor(World par0, BlockPos par1, EnumFacing par2, Block par3) {
        BlockPos var4 = par1.offset(par2.rotateY());
        BlockPos var5 = par1.offset(par2.rotateYCCW());
        int var6 = (par0.getBlockState(var5).getBlock().isNormalCube() ? 1 : 0)
            + (par0.getBlockState(var5.up()).getBlock().isNormalCube() ? 1 : 0);
        int var7 = (par0.getBlockState(var4).getBlock().isNormalCube() ? 1 : 0)
            + (par0.getBlockState(var4.up()).getBlock().isNormalCube() ? 1 : 0);
        boolean var8 = par0.getBlockState(var5).getBlock() == par3 || par0.getBlockState(var5.up()).getBlock() == par3;
        boolean var9 = par0.getBlockState(var4).getBlock() == par3 || par0.getBlockState(var4.up()).getBlock() == par3;
        boolean var10 = false;
        if (var8 && !var9 || var7 > var6) {
            var10 = true;
        }

        BlockPos var11 = par1.up();
        IBlockState var12 = par3.getDefaultState()
            .withProperty(BlockDoor.FACING, par2)
            .withProperty(BlockDoor.HINGE, var10 ? BlockDoor.EnumHingePosition.RIGHT : BlockDoor.EnumHingePosition.LEFT);
        par0.setBlockState(par1, var12.withProperty(BlockDoor.HALF, BlockDoor.EnumDoorHalf.LOWER), 2);
        par0.setBlockState(var11, var12.withProperty(BlockDoor.HALF, BlockDoor.EnumDoorHalf.UPPER), 2);
        par0.notifyNeighborsOfStateChange(par1, par3);
        par0.notifyNeighborsOfStateChange(var11, par3);
    }
}
