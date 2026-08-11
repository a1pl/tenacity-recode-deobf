package net.minecraft.block;

import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockWallSign extends BlockSign {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);

    public BlockWallSign() {
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        EnumFacing var3 = par0.getBlockState(par1).getValue(FACING);
        float var4 = 0.28125F;
        float var5 = 0.78125F;
        float var6 = 0.0F;
        float var7 = 1.0F;
        float var8 = 0.125F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        switch (var3) {
            case NORTH:
                this.setBlockBounds(var6, var4, 1.0F - var8, var7, var5, 1.0F);
                break;
            case SOUTH:
                this.setBlockBounds(var6, var4, 0.0F, var7, var5, var8);
                break;
            case WEST:
                this.setBlockBounds(1.0F - var8, var4, var6, 1.0F, var5, var7);
                break;
            case EAST:
                this.setBlockBounds(0.0F, var4, var6, var8, var5, var7);
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        EnumFacing var5 = par2.getValue(FACING);
        if (!par0.getBlockState(par1.offset(var5.getOpposite())).getBlock().getMaterial().isSolid()) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }

        super.onNeighborBlockChange(par0, par1, par2, par3);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        EnumFacing var2 = EnumFacing.getFront(par0);
        if (var2.getAxis() == EnumFacing.Axis.Y) {
            var2 = EnumFacing.NORTH;
        }

        return this.getDefaultState().withProperty(FACING, var2);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(FACING).getIndex();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING);
    }
}
