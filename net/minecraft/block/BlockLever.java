package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockLever extends Block {
    public static final PropertyEnum<BlockLever.EnumOrientation> FACING = PropertyEnum.create(
        "facing", BlockLever.EnumOrientation.class
    );
    public static final PropertyBool POWERED = PropertyBool.create("powered");

    protected BlockLever() {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, BlockLever.EnumOrientation.NORTH)
                .withProperty(POWERED, false)
        );
        this.setCreativeTab(CreativeTabs.tabRedstone);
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
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return func_181090_a(par0, par1, par2.getOpposite());
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        for (EnumFacing var6 : EnumFacing.values()) {
            if (func_181090_a(par0, par1, var6)) {
                return true;
            }
        }

        return false;
    }

    protected static boolean func_181090_a(World par0, BlockPos par1, EnumFacing par2) {
        return BlockButton.func_181088_a(par0, par1, par2);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = this.getDefaultState().withProperty(POWERED, false);
        if (func_181090_a(par0, par1, par2.getOpposite())) {
            return var9.withProperty(FACING, BlockLever.EnumOrientation.forFacings(par2, par7.getHorizontalFacing()));
        }

        for (EnumFacing var11 : EnumFacing.Plane.HORIZONTAL) {
            if (var11 != par2 && func_181090_a(par0, par1, var11.getOpposite())) {
                return var9.withProperty(
                    FACING, BlockLever.EnumOrientation.forFacings(var11, par7.getHorizontalFacing())
                );
            }
        }

        return World.doesBlockHaveSolidTopSurface(par0, par1.down())
            ? var9.withProperty(
                FACING, BlockLever.EnumOrientation.forFacings(EnumFacing.UP, par7.getHorizontalFacing())
            )
            : var9;
    }

    public static int getMetadataForFacing(EnumFacing par0) {
        switch (par0) {
            case DOWN:
                return 0;
            case UP:
                return 5;
            case NORTH:
                return 4;
            case SOUTH:
                return 3;
            case WEST:
                return 2;
            case EAST:
                return 1;
            default:
                return -1;
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (this.func_181091_e(par0, par1, par2)
            && !func_181090_a(par0, par1, par2.getValue(FACING).getFacing().getOpposite())) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    private boolean func_181091_e(World par0, BlockPos par1, IBlockState par2) {
        if (this.canPlaceBlockAt(par0, par1)) {
            return true;
        }

        this.dropBlockAsItem(par0, par1, par2, 0);
        par0.setBlockToAir(par1);
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.1875F;
        switch ((BlockLever.EnumOrientation)par0.getBlockState(par1).getValue(FACING)) {
            case EAST:
                this.setBlockBounds(0.0F, 0.2F, 0.5F - var3, var3 * 2.0F, 0.8F, 0.5F + var3);
                break;
            case WEST:
                this.setBlockBounds(1.0F - var3 * 2.0F, 0.2F, 0.5F - var3, 1.0F, 0.8F, 0.5F + var3);
                break;
            case SOUTH:
                this.setBlockBounds(0.5F - var3, 0.2F, 0.0F, 0.5F + var3, 0.8F, var3 * 2.0F);
                break;
            case NORTH:
                this.setBlockBounds(0.5F - var3, 0.2F, 1.0F - var3 * 2.0F, 0.5F + var3, 0.8F, 1.0F);
                break;
            case UP_Z:
            case UP_X:
                var3 = 0.25F;
                this.setBlockBounds(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, 0.6F, 0.5F + var3);
                break;
            case DOWN_X:
            case DOWN_Z:
                var3 = 0.25F;
                this.setBlockBounds(0.5F - var3, 0.4F, 0.5F - var3, 0.5F + var3, 1.0F, 0.5F + var3);
        }
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (par0.isRemote) {
            return true;
        }

        par2 = par2.cycleProperty(POWERED);
        par0.setBlockState(par1, par2, 3);
        par0.playSoundEffect(
            par1.getX() + 0.5,
            par1.getY() + 0.5,
            par1.getZ() + 0.5,
            "random.click",
            0.3F,
            par2.getValue(POWERED) ? 0.6F : 0.5F
        );
        par0.notifyNeighborsOfStateChange(par1, this);
        EnumFacing var9 = par2.getValue(FACING).getFacing();
        par0.notifyNeighborsOfStateChange(par1.offset(var9.getOpposite()), this);
        return true;
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (par2.getValue(POWERED)) {
            par0.notifyNeighborsOfStateChange(par1, this);
            EnumFacing var4 = par2.getValue(FACING).getFacing();
            par0.notifyNeighborsOfStateChange(par1.offset(var4.getOpposite()), this);
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par2.getValue(POWERED) ? 15 : 0;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !par2.getValue(POWERED) ? 0 : (par2.getValue(FACING).getFacing() == par3 ? 15 : 0);
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, BlockLever.EnumOrientation.byMetadata(par0 & 7))
            .withProperty(POWERED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getMetadata();
        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, POWERED);
    }

    public enum EnumOrientation implements IStringSerializable {
        DOWN_X(0, "down_x", EnumFacing.DOWN),
        EAST(1, "east", EnumFacing.EAST),
        WEST(2, "west", EnumFacing.WEST),
        SOUTH(3, "south", EnumFacing.SOUTH),
        NORTH(4, "north", EnumFacing.NORTH),
        UP_Z(5, "up_z", EnumFacing.UP),
        UP_X(6, "up_x", EnumFacing.UP),
        DOWN_Z(7, "down_z", EnumFacing.DOWN);

        private static final BlockLever.EnumOrientation[] META_LOOKUP = new BlockLever.EnumOrientation[values().length];
        private final int meta;
        private final String name;
        private final EnumFacing facing;

        EnumOrientation(int par2, String par3, EnumFacing par4) {
            this.meta = par2;
            this.name = par3;
            this.facing = par4;
        }

        public int getMetadata() {
            return this.meta;
        }

        public EnumFacing getFacing() {
            return this.facing;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockLever.EnumOrientation byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        public static BlockLever.EnumOrientation forFacings(EnumFacing par0, EnumFacing par1) {
            switch (par0) {
                case DOWN:
                    switch (par1.getAxis()) {
                        case X:
                            return DOWN_X;
                        case Z:
                            return DOWN_Z;
                        default:
                            throw new IllegalArgumentException("Invalid entityFacing " + par1 + " for facing " + par0);
                    }
                case UP:
                    switch (par1.getAxis()) {
                        case X:
                            return UP_X;
                        case Z:
                            return UP_Z;
                        default:
                            throw new IllegalArgumentException("Invalid entityFacing " + par1 + " for facing " + par0);
                    }
                case NORTH:
                    return NORTH;
                case SOUTH:
                    return SOUTH;
                case WEST:
                    return WEST;
                case EAST:
                    return EAST;
                default:
                    throw new IllegalArgumentException("Invalid facing: " + par0);
            }
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (BlockLever.EnumOrientation var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
