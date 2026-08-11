package net.minecraft.block;

import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockStandingSign extends BlockSign {
    public static final PropertyInteger ROTATION = PropertyInteger.create("rotation", 0, 15);

    public BlockStandingSign() {
        this.setDefaultState(this.blockState.getBaseState().withProperty(ROTATION, 0));
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.getBlockState(par1.down()).getBlock().getMaterial().isSolid()) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }

        super.onNeighborBlockChange(par0, par1, par2, par3);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(ROTATION, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(ROTATION);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, ROTATION);
    }
}
