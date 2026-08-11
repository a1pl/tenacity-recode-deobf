package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockRailBase extends Block {
    protected final boolean isPowered;

    public static boolean isRailBlock(World par0, BlockPos par1) {
        return isRailBlock(par0.getBlockState(par1));
    }

    public static boolean isRailBlock(IBlockState par0) {
        Block var1 = par0.getBlock();
        return var1 == Blocks.rail
            || var1 == Blocks.golden_rail
            || var1 == Blocks.detector_rail
            || var1 == Blocks.activator_rail;
    }

    protected BlockRailBase(boolean par0) {
        super(Material.circuits);
        this.isPowered = par0;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
        this.setCreativeTab(CreativeTabs.tabTransport);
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
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.collisionRayTrace(par0, par1, par2, par3);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        BlockRailBase.EnumRailDirection var4 = var3.getBlock() == this ? var3.getValue(this.getShapeProperty()) : null;
        if (var4 != null && var4.isAscending()) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
        }
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down());
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            par2 = this.func_176564_a(par0, par1, par2, true);
            if (this.isPowered) {
                this.onNeighborBlockChange(par0, par1, par2, this);
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            BlockRailBase.EnumRailDirection var5 = par2.getValue(this.getShapeProperty());
            boolean var6 = false;
            if (!World.doesBlockHaveSolidTopSurface(par0, par1.down())) {
                var6 = true;
            }

            if (var5 == BlockRailBase.EnumRailDirection.ASCENDING_EAST
                && !World.doesBlockHaveSolidTopSurface(par0, par1.east())) {
                var6 = true;
            } else if (var5 == BlockRailBase.EnumRailDirection.ASCENDING_WEST
                && !World.doesBlockHaveSolidTopSurface(par0, par1.west())) {
                var6 = true;
            } else if (var5 == BlockRailBase.EnumRailDirection.ASCENDING_NORTH
                && !World.doesBlockHaveSolidTopSurface(par0, par1.north())) {
                var6 = true;
            } else if (var5 == BlockRailBase.EnumRailDirection.ASCENDING_SOUTH
                && !World.doesBlockHaveSolidTopSurface(par0, par1.south())) {
                var6 = true;
            }

            if (var6) {
                this.dropBlockAsItem(par0, par1, par2, 0);
                par0.setBlockToAir(par1);
            } else {
                this.onNeighborChangedInternal(par0, par1, par2, par3);
            }
        }
    }

    protected void onNeighborChangedInternal(World par0, BlockPos par1, IBlockState par2, Block par3) {
    }

    protected IBlockState func_176564_a(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return par0.isRemote
            ? par2
            : new BlockRailBase.Rail(par0, par1, par2).func_180364_a(par0.isBlockPowered(par1), par3).getBlockState();
    }

    @Override
    public int getMobilityFlag() {
        return 0;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        if (par2.getValue(this.getShapeProperty()).isAscending()) {
            par0.notifyNeighborsOfStateChange(par1.up(), this);
        }

        if (this.isPowered) {
            par0.notifyNeighborsOfStateChange(par1, this);
            par0.notifyNeighborsOfStateChange(par1.down(), this);
        }
    }

    public abstract IProperty<BlockRailBase.EnumRailDirection> getShapeProperty();

    public enum EnumRailDirection implements IStringSerializable {
        NORTH_SOUTH(0, "north_south"),
        EAST_WEST(1, "east_west"),
        ASCENDING_EAST(2, "ascending_east"),
        ASCENDING_WEST(3, "ascending_west"),
        ASCENDING_NORTH(4, "ascending_north"),
        ASCENDING_SOUTH(5, "ascending_south"),
        SOUTH_EAST(6, "south_east"),
        SOUTH_WEST(7, "south_west"),
        NORTH_WEST(8, "north_west"),
        NORTH_EAST(9, "north_east");

        private static final BlockRailBase.EnumRailDirection[] META_LOOKUP = new BlockRailBase.EnumRailDirection[values().length];
        private final int meta;
        private final String name;

        EnumRailDirection(int par2, String par3) {
            this.meta = par2;
            this.name = par3;
        }

        public int getMetadata() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public boolean isAscending() {
            return this == ASCENDING_NORTH
                || this == ASCENDING_EAST
                || this == ASCENDING_SOUTH
                || this == ASCENDING_WEST;
        }

        public static BlockRailBase.EnumRailDirection byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (BlockRailBase.EnumRailDirection var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }

    public class Rail {
        private final World world;
        private final BlockPos pos;
        private final BlockRailBase block;
        private IBlockState state;
        private final boolean isPowered;
        private final List<BlockPos> field_150657_g = Lists.newArrayList();

        public Rail(World par1, BlockPos par2, IBlockState par3) {
            this.world = par1;
            this.pos = par2;
            this.state = par3;
            this.block = (BlockRailBase)par3.getBlock();
            BlockRailBase.EnumRailDirection var5 = par3.getValue(BlockRailBase.this.getShapeProperty());
            this.isPowered = this.block.isPowered;
            this.func_180360_a(var5);
        }

        private void func_180360_a(BlockRailBase.EnumRailDirection par0) {
            this.field_150657_g.clear();
            switch (par0) {
                case NORTH_SOUTH:
                    this.field_150657_g.add(this.pos.north());
                    this.field_150657_g.add(this.pos.south());
                    break;
                case EAST_WEST:
                    this.field_150657_g.add(this.pos.west());
                    this.field_150657_g.add(this.pos.east());
                    break;
                case ASCENDING_EAST:
                    this.field_150657_g.add(this.pos.west());
                    this.field_150657_g.add(this.pos.east().up());
                    break;
                case ASCENDING_WEST:
                    this.field_150657_g.add(this.pos.west().up());
                    this.field_150657_g.add(this.pos.east());
                    break;
                case ASCENDING_NORTH:
                    this.field_150657_g.add(this.pos.north().up());
                    this.field_150657_g.add(this.pos.south());
                    break;
                case ASCENDING_SOUTH:
                    this.field_150657_g.add(this.pos.north());
                    this.field_150657_g.add(this.pos.south().up());
                    break;
                case SOUTH_EAST:
                    this.field_150657_g.add(this.pos.east());
                    this.field_150657_g.add(this.pos.south());
                    break;
                case SOUTH_WEST:
                    this.field_150657_g.add(this.pos.west());
                    this.field_150657_g.add(this.pos.south());
                    break;
                case NORTH_WEST:
                    this.field_150657_g.add(this.pos.west());
                    this.field_150657_g.add(this.pos.north());
                    break;
                case NORTH_EAST:
                    this.field_150657_g.add(this.pos.east());
                    this.field_150657_g.add(this.pos.north());
            }
        }

        private void func_150651_b() {
            for (int var1 = 0; var1 < this.field_150657_g.size(); var1++) {
                BlockRailBase.Rail var2 = this.findRailAt(this.field_150657_g.get(var1));
                if (var2 != null && var2.func_150653_a(this)) {
                    this.field_150657_g.set(var1, var2.pos);
                } else {
                    this.field_150657_g.remove(var1--);
                }
            }
        }

        private boolean hasRailAt(BlockPos par0) {
            return BlockRailBase.isRailBlock(this.world, par0)
                || BlockRailBase.isRailBlock(this.world, par0.up())
                || BlockRailBase.isRailBlock(this.world, par0.down());
        }

        private BlockRailBase.Rail findRailAt(BlockPos par0) {
            IBlockState var2 = this.world.getBlockState(par0);
            if (BlockRailBase.isRailBlock(var2)) {
                return BlockRailBase.this.new Rail(this.world, par0, var2);
            }

            BlockPos var3 = par0.up();
            var2 = this.world.getBlockState(var3);
            if (BlockRailBase.isRailBlock(var2)) {
                return BlockRailBase.this.new Rail(this.world, var3, var2);
            }

            var3 = par0.down();
            var2 = this.world.getBlockState(var3);
            return BlockRailBase.isRailBlock(var2) ? BlockRailBase.this.new Rail(this.world, var3, var2) : null;
        }

        private boolean func_150653_a(BlockRailBase.Rail par0) {
            return this.func_180363_c(par0.pos);
        }

        private boolean func_180363_c(BlockPos par0) {
            for (int var2 = 0; var2 < this.field_150657_g.size(); var2++) {
                BlockPos var3 = this.field_150657_g.get(var2);
                if (var3.getX() == par0.getX() && var3.getZ() == par0.getZ()) {
                    return true;
                }
            }

            return false;
        }

        protected int countAdjacentRails() {
            int var1 = 0;

            for (EnumFacing var3 : EnumFacing.Plane.HORIZONTAL) {
                if (this.hasRailAt(this.pos.offset(var3))) {
                    var1++;
                }
            }

            return var1;
        }

        private boolean func_150649_b(BlockRailBase.Rail par0) {
            return this.func_150653_a(par0) || this.field_150657_g.size() != 2;
        }

        private void func_150645_c(BlockRailBase.Rail par0) {
            this.field_150657_g.add(par0.pos);
            BlockPos var2 = this.pos.north();
            BlockPos var3 = this.pos.south();
            BlockPos var4 = this.pos.west();
            BlockPos var5 = this.pos.east();
            boolean var6 = this.func_180363_c(var2);
            boolean var7 = this.func_180363_c(var3);
            boolean var8 = this.func_180363_c(var4);
            boolean var9 = this.func_180363_c(var5);
            BlockRailBase.EnumRailDirection var10 = null;
            if (var6 || var7) {
                var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            }

            if (var8 || var9) {
                var10 = BlockRailBase.EnumRailDirection.EAST_WEST;
            }

            if (!this.isPowered) {
                if (var7 && var9 && !var6 && !var8) {
                    var10 = BlockRailBase.EnumRailDirection.SOUTH_EAST;
                }

                if (var7 && var8 && !var6 && !var9) {
                    var10 = BlockRailBase.EnumRailDirection.SOUTH_WEST;
                }

                if (var6 && var8 && !var7 && !var9) {
                    var10 = BlockRailBase.EnumRailDirection.NORTH_WEST;
                }

                if (var6 && var9 && !var7 && !var8) {
                    var10 = BlockRailBase.EnumRailDirection.NORTH_EAST;
                }
            }

            if (var10 == BlockRailBase.EnumRailDirection.NORTH_SOUTH) {
                if (BlockRailBase.isRailBlock(this.world, var2.up())) {
                    var10 = BlockRailBase.EnumRailDirection.ASCENDING_NORTH;
                }

                if (BlockRailBase.isRailBlock(this.world, var3.up())) {
                    var10 = BlockRailBase.EnumRailDirection.ASCENDING_SOUTH;
                }
            }

            if (var10 == BlockRailBase.EnumRailDirection.EAST_WEST) {
                if (BlockRailBase.isRailBlock(this.world, var5.up())) {
                    var10 = BlockRailBase.EnumRailDirection.ASCENDING_EAST;
                }

                if (BlockRailBase.isRailBlock(this.world, var4.up())) {
                    var10 = BlockRailBase.EnumRailDirection.ASCENDING_WEST;
                }
            }

            if (var10 == null) {
                var10 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            }

            this.state = this.state.withProperty(this.block.getShapeProperty(), var10);
            this.world.setBlockState(this.pos, this.state, 3);
        }

        private boolean func_180361_d(BlockPos par0) {
            BlockRailBase.Rail var2 = this.findRailAt(par0);
            if (var2 == null) {
                return false;
            }

            var2.func_150651_b();
            return var2.func_150649_b(this);
        }

        public BlockRailBase.Rail func_180364_a(boolean par0, boolean par1) {
            BlockPos var3 = this.pos.north();
            BlockPos var4 = this.pos.south();
            BlockPos var5 = this.pos.west();
            BlockPos var6 = this.pos.east();
            boolean var7 = this.func_180361_d(var3);
            boolean var8 = this.func_180361_d(var4);
            boolean var9 = this.func_180361_d(var5);
            boolean var10 = this.func_180361_d(var6);
            BlockRailBase.EnumRailDirection var11 = null;
            if ((var7 || var8) && !var9 && !var10) {
                var11 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            }

            if ((var9 || var10) && !var7 && !var8) {
                var11 = BlockRailBase.EnumRailDirection.EAST_WEST;
            }

            if (!this.isPowered) {
                if (var8 && var10 && !var7 && !var9) {
                    var11 = BlockRailBase.EnumRailDirection.SOUTH_EAST;
                }

                if (var8 && var9 && !var7 && !var10) {
                    var11 = BlockRailBase.EnumRailDirection.SOUTH_WEST;
                }

                if (var7 && var9 && !var8 && !var10) {
                    var11 = BlockRailBase.EnumRailDirection.NORTH_WEST;
                }

                if (var7 && var10 && !var8 && !var9) {
                    var11 = BlockRailBase.EnumRailDirection.NORTH_EAST;
                }
            }

            if (var11 == null) {
                if (var7 || var8) {
                    var11 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
                }

                if (var9 || var10) {
                    var11 = BlockRailBase.EnumRailDirection.EAST_WEST;
                }

                if (!this.isPowered) {
                    if (par0) {
                        if (var8 && var10) {
                            var11 = BlockRailBase.EnumRailDirection.SOUTH_EAST;
                        }

                        if (var9 && var8) {
                            var11 = BlockRailBase.EnumRailDirection.SOUTH_WEST;
                        }

                        if (var10 && var7) {
                            var11 = BlockRailBase.EnumRailDirection.NORTH_EAST;
                        }

                        if (var7 && var9) {
                            var11 = BlockRailBase.EnumRailDirection.NORTH_WEST;
                        }
                    } else {
                        if (var7 && var9) {
                            var11 = BlockRailBase.EnumRailDirection.NORTH_WEST;
                        }

                        if (var10 && var7) {
                            var11 = BlockRailBase.EnumRailDirection.NORTH_EAST;
                        }

                        if (var9 && var8) {
                            var11 = BlockRailBase.EnumRailDirection.SOUTH_WEST;
                        }

                        if (var8 && var10) {
                            var11 = BlockRailBase.EnumRailDirection.SOUTH_EAST;
                        }
                    }
                }
            }

            if (var11 == BlockRailBase.EnumRailDirection.NORTH_SOUTH) {
                if (BlockRailBase.isRailBlock(this.world, var3.up())) {
                    var11 = BlockRailBase.EnumRailDirection.ASCENDING_NORTH;
                }

                if (BlockRailBase.isRailBlock(this.world, var4.up())) {
                    var11 = BlockRailBase.EnumRailDirection.ASCENDING_SOUTH;
                }
            }

            if (var11 == BlockRailBase.EnumRailDirection.EAST_WEST) {
                if (BlockRailBase.isRailBlock(this.world, var6.up())) {
                    var11 = BlockRailBase.EnumRailDirection.ASCENDING_EAST;
                }

                if (BlockRailBase.isRailBlock(this.world, var5.up())) {
                    var11 = BlockRailBase.EnumRailDirection.ASCENDING_WEST;
                }
            }

            if (var11 == null) {
                var11 = BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            }

            this.func_180360_a(var11);
            this.state = this.state.withProperty(this.block.getShapeProperty(), var11);
            if (par1 || this.world.getBlockState(this.pos) != this.state) {
                this.world.setBlockState(this.pos, this.state, 3);

                for (int var12 = 0; var12 < this.field_150657_g.size(); var12++) {
                    BlockRailBase.Rail var13 = this.findRailAt(this.field_150657_g.get(var12));
                    if (var13 != null) {
                        var13.func_150651_b();
                        if (var13.func_150649_b(this)) {
                            var13.func_150645_c(this);
                        }
                    }
                }
            }

            return this;
        }

        public IBlockState getBlockState() {
            return this.state;
        }
    }
}
