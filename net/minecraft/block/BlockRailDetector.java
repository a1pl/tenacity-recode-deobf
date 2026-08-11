package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRailDetector extends BlockRailBase {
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

    public BlockRailDetector() {
        super(true);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(POWERED, false)
                .withProperty(SHAPE, BlockRailBase.EnumRailDirection.NORTH_SOUTH)
        );
        this.setTickRandomly(true);
    }

    @Override
    public int tickRate(World par0) {
        return 20;
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (!par0.isRemote && !par2.getValue(POWERED)) {
            this.updatePoweredState(par0, par1, par2);
        }
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && par2.getValue(POWERED)) {
            this.updatePoweredState(par0, par1, par2);
        }
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par2.getValue(POWERED) ? 15 : 0;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !par2.getValue(POWERED) ? 0 : (par3 == EnumFacing.UP ? 15 : 0);
    }

    private void updatePoweredState(World par0, BlockPos par1, IBlockState par2) {
        boolean var4 = par2.getValue(POWERED);
        boolean var5 = false;
        List var6 = this.findMinecarts(par0, par1, EntityMinecart.class);
        if (!var6.isEmpty()) {
            var5 = true;
        }

        if (var5 && !var4) {
            par0.setBlockState(par1, par2.withProperty(POWERED, true), 3);
            par0.notifyNeighborsOfStateChange(par1, this);
            par0.notifyNeighborsOfStateChange(par1.down(), this);
            par0.markBlockRangeForRenderUpdate(par1, par1);
        }

        if (!var5 && var4) {
            par0.setBlockState(par1, par2.withProperty(POWERED, false), 3);
            par0.notifyNeighborsOfStateChange(par1, this);
            par0.notifyNeighborsOfStateChange(par1.down(), this);
            par0.markBlockRangeForRenderUpdate(par1, par1);
        }

        if (var5) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }

        par0.updateComparatorOutputLevel(par1, this);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        super.onBlockAdded(par0, par1, par2);
        this.updatePoweredState(par0, par1, par2);
    }

    @Override
    public IProperty<BlockRailBase.EnumRailDirection> getShapeProperty() {
        return SHAPE;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        if (par0.getBlockState(par1).getValue(POWERED)) {
            List var3 = this.findMinecarts(par0, par1, EntityMinecartCommandBlock.class);
            if (!var3.isEmpty()) {
                return ((EntityMinecartCommandBlock)var3.get(0)).getCommandBlockLogic().getSuccessCount();
            }

            List var4 = this.findMinecarts(par0, par1, EntityMinecart.class, EntitySelectors.selectInventories);
            if (!var4.isEmpty()) {
                return Container.calcRedstoneFromInventory((IInventory)var4.get(0));
            }
        }

        return 0;
    }

    protected <T extends EntityMinecart> List<T> findMinecarts(
        World par0, BlockPos par1, Class<T> par2, Predicate<Entity>... par3
    ) {
        AxisAlignedBB var5 = this.getDectectionBox(par1);
        return par3.length != 1
            ? par0.getEntitiesWithinAABB(par2, var5)
            : par0.getEntitiesWithinAABB(par2, var5, par3[0]);
    }

    private AxisAlignedBB getDectectionBox(BlockPos par0) {
        float var2 = 0.2F;
        return new AxisAlignedBB(
            par0.getX() + 0.2F,
            par0.getY(),
            par0.getZ() + 0.2F,
            par0.getX() + 1 - 0.2F,
            par0.getY() + 1 - 0.2F,
            par0.getZ() + 1 - 0.2F
        );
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
