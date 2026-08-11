package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRailPowered extends BlockRailBase {
    public static final PropertyEnum<BlockRailBase.EnumRailDirection> SHAPE = PropertyEnum.create(
        "shape",
        BlockRailBase.EnumRailDirection.class,
        new Predicate<BlockRailBase.EnumRailDirection>() {
            public boolean apply(BlockRailBase.EnumRailDirection par0) {
                return par0 != BlockRailBase.EnumRailDirection.NORTH_EAST
                    && par0 != BlockRailBase.EnumRailDirection.NORTH_WEST
                    && par0 != BlockRailBase.EnumRailDirection.SOUTH_EAST
                    && par0 != BlockRailBase.EnumRailDirection.SOUTH_WEST;
            }
        }
    );
    public static final PropertyBool POWERED = PropertyBool.create("powered");

    protected BlockRailPowered() {
        super(true);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(SHAPE, BlockRailBase.EnumRailDirection.NORTH_SOUTH)
                .withProperty(POWERED, false)
        );
    }

    protected boolean func_176566_a(World par0, BlockPos par1, IBlockState par2, boolean par3, int par4) {
        if (par4 >= 8) {
            return false;
        }

        int var6 = par1.getX();
        int var7 = par1.getY();
        int var8 = par1.getZ();
        boolean var9 = true;
        BlockRailBase.EnumRailDirection var10 = par2.getValue(SHAPE);
        switch (var10) {
            case NORTH_SOUTH:
                if (par3) {
                    var8++;
                } else {
                    var8--;
                }
                break;
            case EAST_WEST:
                if (par3) {
                    var6--;
                } else {
                    var6++;
                }
                break;
            case ASCENDING_EAST:
                if (par3) {
                    var6--;
                } else {
                    var6++;
                    var7++;
                    var9 = false;
                }

                var10 = BlockRailBase.EnumRailDirection.EAST_WEST;
                break;
            case ASCENDING_WEST:
                if (par3) {
                    var6--;
                    var7++;
                    var9 = false;
                } else {
                    var6++;
                }

                var10 = BlockRailBase.EnumRailDirection.EAST_WEST;
                break;
            case ASCENDING_NORTH:
                if (par3) {
                    var8++;
                } else {
                    var8--;
                    var7++;
                    var9 = false;
                }

                var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
                break;
            case ASCENDING_SOUTH:
                if (par3) {
                    var8++;
                    var7++;
                    var9 = false;
                } else {
                    var8--;
                }

                var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
        }

        return this.func_176567_a(par0, new BlockPos(var6, var7, var8), par3, par4, var10)
            ? true
            : var9 && this.func_176567_a(par0, new BlockPos(var6, var7 - 1, var8), par3, par4, var10);
    }

    protected boolean func_176567_a(
        World par0, BlockPos par1, boolean par2, int par3, BlockRailBase.EnumRailDirection par4
    ) {
        IBlockState var6 = par0.getBlockState(par1);
        if (var6.getBlock() != this) {
            return false;
        }

        BlockRailBase.EnumRailDirection var7 = var6.getValue(SHAPE);
        return par4 != BlockRailBase.EnumRailDirection.EAST_WEST
                || var7 != BlockRailBase.EnumRailDirection.NORTH_SOUTH
                    && var7 != BlockRailBase.EnumRailDirection.ASCENDING_NORTH
                    && var7 != BlockRailBase.EnumRailDirection.ASCENDING_SOUTH
            ? (
                par4 != BlockRailBase.EnumRailDirection.NORTH_SOUTH
                        || var7 != BlockRailBase.EnumRailDirection.EAST_WEST
                            && var7 != BlockRailBase.EnumRailDirection.ASCENDING_EAST
                            && var7 != BlockRailBase.EnumRailDirection.ASCENDING_WEST
                    ? (
                        var6.getValue(POWERED)
                            ? (par0.isBlockPowered(par1) ? true : this.func_176566_a(par0, par1, var6, par2, par3 + 1))
                            : false
                    )
                    : false
            )
            : false;
    }

    @Override
    protected void onNeighborChangedInternal(World par0, BlockPos par1, IBlockState par2, Block par3) {
        boolean var5 = par2.getValue(POWERED);
        boolean var6 = par0.isBlockPowered(par1)
            || this.func_176566_a(par0, par1, par2, true, 0)
            || this.func_176566_a(par0, par1, par2, false, 0);
        if (var6 != var5) {
            par0.setBlockState(par1, par2.withProperty(POWERED, var6), 3);
            par0.notifyNeighborsOfStateChange(par1.down(), this);
            if (par2.getValue(SHAPE).isAscending()) {
                par0.notifyNeighborsOfStateChange(par1.up(), this);
            }
        }
    }

    @Override
    public IProperty<BlockRailBase.EnumRailDirection> getShapeProperty() {
        return SHAPE;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(SHAPE, BlockRailBase.EnumRailDirection.byMetadata(par0 & 7))
            .withProperty(POWERED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(SHAPE).getMetadata();
        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, SHAPE, POWERED);
    }
}
