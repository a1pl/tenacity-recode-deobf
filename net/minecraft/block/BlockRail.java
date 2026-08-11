package net.minecraft.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRail extends BlockRailBase {
    public static final PropertyEnum<BlockRailBase.EnumRailDirection> SHAPE = PropertyEnum.create(
        "shape", BlockRailBase.EnumRailDirection.class
    );

    protected BlockRail() {
        super(false);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(SHAPE, BlockRailBase.EnumRailDirection.NORTH_SOUTH)
        );
    }

    @Override
    protected void onNeighborChangedInternal(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (par3.canProvidePower() && new BlockRailBase.Rail(par0, par1, par2).countAdjacentRails() == 3) {
            this.func_176564_a(par0, par1, par2, false);
        }
    }

    @Override
    public IProperty<BlockRailBase.EnumRailDirection> getShapeProperty() {
        return SHAPE;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(SHAPE, BlockRailBase.EnumRailDirection.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(SHAPE).getMetadata();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, SHAPE);
    }
}
