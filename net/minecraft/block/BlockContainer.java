package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public abstract class BlockContainer extends Block implements ITileEntityProvider {
    protected BlockContainer(Material par0) {
        this(par0, par0.getMaterialMapColor());
    }

    protected BlockContainer(Material par0, MapColor par1) {
        super(par0, par1);
        this.isBlockContainer = true;
    }

    protected boolean isInvalidNeighbor(World par0, BlockPos par1, EnumFacing par2) {
        return par0.getBlockState(par1.offset(par2)).getBlock().getMaterial() == Material.cactus;
    }

    protected boolean hasInvalidNeighbor(World par0, BlockPos par1) {
        return this.isInvalidNeighbor(par0, par1, EnumFacing.NORTH)
            || this.isInvalidNeighbor(par0, par1, EnumFacing.SOUTH)
            || this.isInvalidNeighbor(par0, par1, EnumFacing.WEST)
            || this.isInvalidNeighbor(par0, par1, EnumFacing.EAST);
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        par0.removeTileEntity(par1);
    }

    @Override
    public boolean onBlockEventReceived(World par0, BlockPos par1, IBlockState par2, int par3, int par4) {
        super.onBlockEventReceived(par0, par1, par2, par3, par4);
        TileEntity var6 = par0.getTileEntity(par1);
        return var6 == null ? false : var6.receiveClientEvent(par3, par4);
    }
}
