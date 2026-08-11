package net.minecraft.block;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRedstoneWire extends Block {
    public static final PropertyEnum<BlockRedstoneWire.EnumAttachPosition> NORTH = PropertyEnum.create(
        "north", BlockRedstoneWire.EnumAttachPosition.class
    );
    public static final PropertyEnum<BlockRedstoneWire.EnumAttachPosition> EAST = PropertyEnum.create(
        "east", BlockRedstoneWire.EnumAttachPosition.class
    );
    public static final PropertyEnum<BlockRedstoneWire.EnumAttachPosition> SOUTH = PropertyEnum.create(
        "south", BlockRedstoneWire.EnumAttachPosition.class
    );
    public static final PropertyEnum<BlockRedstoneWire.EnumAttachPosition> WEST = PropertyEnum.create(
        "west", BlockRedstoneWire.EnumAttachPosition.class
    );
    public static final PropertyInteger POWER = PropertyInteger.create("power", 0, 15);
    private boolean canProvidePower = true;
    private final Set<BlockPos> blocksNeedingUpdate = Sets.newHashSet();

    public BlockRedstoneWire() {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(NORTH, BlockRedstoneWire.EnumAttachPosition.NONE)
                .withProperty(EAST, BlockRedstoneWire.EnumAttachPosition.NONE)
                .withProperty(SOUTH, BlockRedstoneWire.EnumAttachPosition.NONE)
                .withProperty(WEST, BlockRedstoneWire.EnumAttachPosition.NONE)
                .withProperty(POWER, 0)
        );
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        par0 = par0.withProperty(WEST, this.getAttachPosition(par1, par2, EnumFacing.WEST));
        par0 = par0.withProperty(EAST, this.getAttachPosition(par1, par2, EnumFacing.EAST));
        par0 = par0.withProperty(NORTH, this.getAttachPosition(par1, par2, EnumFacing.NORTH));
        return par0.withProperty(SOUTH, this.getAttachPosition(par1, par2, EnumFacing.SOUTH));
    }

    private BlockRedstoneWire.EnumAttachPosition getAttachPosition(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        BlockPos var4 = par1.offset(par2);
        Block var5 = par0.getBlockState(par1.offset(par2)).getBlock();
        if (!canConnectTo(par0.getBlockState(var4), par2)
            && (var5.isBlockNormalCube() || !canConnectUpwardsTo(par0.getBlockState(var4.down())))) {
            Block var6 = par0.getBlockState(par1.up()).getBlock();
            return !var6.isBlockNormalCube()
                    && var5.isBlockNormalCube()
                    && canConnectUpwardsTo(par0.getBlockState(var4.up()))
                ? BlockRedstoneWire.EnumAttachPosition.UP
                : BlockRedstoneWire.EnumAttachPosition.NONE;
        } else {
            return BlockRedstoneWire.EnumAttachPosition.SIDE;
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        IBlockState var4 = par0.getBlockState(par1);
        return var4.getBlock() != this
            ? super.colorMultiplier(par0, par1, par2)
            : this.colorMultiplier(var4.getValue(POWER));
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down())
            || par0.getBlockState(par1.down()).getBlock() == Blocks.glowstone;
    }

    private IBlockState updateSurroundingRedstone(World par0, BlockPos par1, IBlockState par2) {
        par2 = this.calculateCurrentChanges(par0, par1, par1, par2);
        ArrayList var4 = Lists.newArrayList(this.blocksNeedingUpdate);
        this.blocksNeedingUpdate.clear();

        for (BlockPos var6 : var4) {
            par0.notifyNeighborsOfStateChange(var6, this);
        }

        return par2;
    }

    private IBlockState calculateCurrentChanges(World par0, BlockPos par1, BlockPos par2, IBlockState par3) {
        IBlockState var5 = par3;
        int var6 = par3.getValue(POWER);
        int var7 = 0;
        var7 = this.getMaxCurrentStrength(par0, par2, var7);
        this.canProvidePower = false;
        int var8 = par0.isBlockIndirectlyGettingPowered(par1);
        this.canProvidePower = true;
        if (var8 > 0 && var8 > var7 - 1) {
            var7 = var8;
        }

        int var9 = 0;

        for (EnumFacing var11 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var12 = par1.offset(var11);
            boolean var13 = var12.getX() != par2.getX() || var12.getZ() != par2.getZ();
            if (var13) {
                var9 = this.getMaxCurrentStrength(par0, var12, var9);
            }

            if (par0.getBlockState(var12).getBlock().isNormalCube()
                && !par0.getBlockState(par1.up()).getBlock().isNormalCube()) {
                if (var13 && par1.getY() >= par2.getY()) {
                    var9 = this.getMaxCurrentStrength(par0, var12.up(), var9);
                }
            } else if (!par0.getBlockState(var12).getBlock().isNormalCube() && var13 && par1.getY() <= par2.getY()) {
                var9 = this.getMaxCurrentStrength(par0, var12.down(), var9);
            }
        }

        if (var9 > var7) {
            var7 = var9 - 1;
        } else if (var7 > 0) {
            var7--;
        } else {
            var7 = 0;
        }

        if (var8 > var7 - 1) {
            var7 = var8;
        }

        if (var6 != var7) {
            par3 = par3.withProperty(POWER, var7);
            if (par0.getBlockState(par1) == var5) {
                par0.setBlockState(par1, par3, 2);
            }

            this.blocksNeedingUpdate.add(par1);

            for (EnumFacing var19 : EnumFacing.values()) {
                this.blocksNeedingUpdate.add(par1.offset(var19));
            }
        }

        return par3;
    }

    private void notifyWireNeighborsOfStateChange(World par0, BlockPos par1) {
        if (par0.getBlockState(par1).getBlock() == this) {
            par0.notifyNeighborsOfStateChange(par1, this);

            for (EnumFacing var6 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var6), this);
            }
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            this.updateSurroundingRedstone(par0, par1, par2);

            for (EnumFacing var5 : EnumFacing.Plane.VERTICAL) {
                par0.notifyNeighborsOfStateChange(par1.offset(var5), this);
            }

            for (EnumFacing var9 : EnumFacing.Plane.HORIZONTAL) {
                this.notifyWireNeighborsOfStateChange(par0, par1.offset(var9));
            }

            for (EnumFacing var10 : EnumFacing.Plane.HORIZONTAL) {
                BlockPos var6 = par1.offset(var10);
                if (par0.getBlockState(var6).getBlock().isNormalCube()) {
                    this.notifyWireNeighborsOfStateChange(par0, var6.up());
                } else {
                    this.notifyWireNeighborsOfStateChange(par0, var6.down());
                }
            }
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        if (!par0.isRemote) {
            for (EnumFacing var7 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var7), this);
            }

            this.updateSurroundingRedstone(par0, par1, par2);

            for (EnumFacing var10 : EnumFacing.Plane.HORIZONTAL) {
                this.notifyWireNeighborsOfStateChange(par0, par1.offset(var10));
            }

            for (EnumFacing var11 : EnumFacing.Plane.HORIZONTAL) {
                BlockPos var12 = par1.offset(var11);
                if (par0.getBlockState(var12).getBlock().isNormalCube()) {
                    this.notifyWireNeighborsOfStateChange(par0, var12.up());
                } else {
                    this.notifyWireNeighborsOfStateChange(par0, var12.down());
                }
            }
        }
    }

    private int getMaxCurrentStrength(World par0, BlockPos par1, int par2) {
        if (par0.getBlockState(par1).getBlock() != this) {
            return par2;
        }

        int var4 = par0.getBlockState(par1).getValue(POWER);
        return var4 > par2 ? var4 : par2;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            if (this.canPlaceBlockAt(par0, par1)) {
                this.updateSurroundingRedstone(par0, par1, par2);
            } else {
                this.dropBlockAsItem(par0, par1, par2, 0);
                par0.setBlockToAir(par1);
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.redstone;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !this.canProvidePower ? 0 : this.getWeakPower(par0, par1, par2, par3);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        if (!this.canProvidePower) {
            return 0;
        }

        int var5 = par2.getValue(POWER);
        if (var5 == 0) {
            return 0;
        }

        if (par3 == EnumFacing.UP) {
            return var5;
        }

        EnumSet var6 = EnumSet.noneOf(EnumFacing.class);

        for (EnumFacing var8 : EnumFacing.Plane.HORIZONTAL) {
            if (this.func_176339_d(par0, par1, var8)) {
                var6.add(var8);
            }
        }

        if (par3.getAxis().isHorizontal() && var6.isEmpty()) {
            return var5;
        } else {
            return var6.contains(par3) && !var6.contains(par3.rotateYCCW()) && !var6.contains(par3.rotateY())
                ? var5
                : 0;
        }
    }

    private boolean func_176339_d(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        BlockPos var4 = par1.offset(par2);
        IBlockState var5 = par0.getBlockState(var4);
        Block var6 = var5.getBlock();
        boolean var7 = var6.isNormalCube();
        boolean var8 = par0.getBlockState(par1.up()).getBlock().isNormalCube();
        return !var8 && var7 && canConnectUpwardsTo(par0, var4.up())
            ? true
            : (
                canConnectTo(var5, par2)
                    ? true
                    : (
                        var6 == Blocks.powered_repeater && var5.getValue(BlockRedstoneDiode.FACING) == par2
                            ? true
                            : !var7 && canConnectUpwardsTo(par0, var4.down())
                    )
            );
    }

    protected static boolean canConnectUpwardsTo(IBlockAccess par0, BlockPos par1) {
        return canConnectUpwardsTo(par0.getBlockState(par1));
    }

    protected static boolean canConnectUpwardsTo(IBlockState par0) {
        return canConnectTo(par0, (EnumFacing)null);
    }

    protected static boolean canConnectTo(IBlockState par0, EnumFacing par1) {
        Block var2 = par0.getBlock();
        if (var2 == Blocks.redstone_wire) {
            return true;
        } else if (Blocks.unpowered_repeater.isAssociated(var2)) {
            EnumFacing var3 = par0.getValue(BlockRedstoneRepeater.FACING);
            return var3 == par1 || var3.getOpposite() == par1;
        } else {
            return var2.canProvidePower() && par1 != null;
        }
    }

    @Override
    public boolean canProvidePower() {
        return this.canProvidePower;
    }

    private int colorMultiplier(int par0) {
        float var2 = par0 / 15.0F;
        float var3 = var2 * 0.6F + 0.4F;
        if (par0 == 0) {
            var3 = 0.3F;
        }

        float var4 = var2 * var2 * 0.7F - 0.5F;
        float var5 = var2 * var2 * 0.6F - 0.7F;
        if (var4 < 0.0F) {
            var4 = 0.0F;
        }

        if (var5 < 0.0F) {
            var5 = 0.0F;
        }

        int var6 = MathHelper.clamp_int((int)(var3 * 255.0F), 0, 255);
        int var7 = MathHelper.clamp_int((int)(var4 * 255.0F), 0, 255);
        int var8 = MathHelper.clamp_int((int)(var5 * 255.0F), 0, 255);
        return 0xFF000000 | var6 << 16 | var7 << 8 | var8;
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        int var5 = par2.getValue(POWER);
        if (var5 != 0) {
            double var6 = par1.getX() + 0.5 + (par3.nextFloat() - 0.5) * 0.2;
            double var8 = par1.getY() + 0.0625F;
            double var10 = par1.getZ() + 0.5 + (par3.nextFloat() - 0.5) * 0.2;
            float var12 = var5 / 15.0F;
            float var13 = var12 * 0.6F + 0.4F;
            float var14 = Math.max(0.0F, var12 * var12 * 0.7F - 0.5F);
            float var15 = Math.max(0.0F, var12 * var12 * 0.6F - 0.7F);
            par0.spawnParticle(EnumParticleTypes.REDSTONE, var6, var8, var10, var13, var14, var15);
        }
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.redstone;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(POWER, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(POWER);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, NORTH, EAST, SOUTH, WEST, POWER);
    }

    enum EnumAttachPosition implements IStringSerializable {
        UP("up"),
        SIDE("side"),
        NONE("none");

        private final String name;

        EnumAttachPosition(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.getName();
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
