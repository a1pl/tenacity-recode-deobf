package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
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

public class BlockTrapDoor extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool OPEN = PropertyBool.create("open");
    public static final PropertyEnum<BlockTrapDoor.DoorHalf> HALF = PropertyEnum.create(
        "half", BlockTrapDoor.DoorHalf.class
    );

    protected BlockTrapDoor(Material par0) {
        super(par0);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(OPEN, false)
                .withProperty(HALF, BlockTrapDoor.DoorHalf.BOTTOM)
        );
        float var2 = 0.5F;
        float var3 = 1.0F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        this.setCreativeTab(CreativeTabs.tabRedstone);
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
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return !par0.getBlockState(par1).getValue(OPEN);
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getSelectedBoundingBox(par0, par1);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getCollisionBoundingBox(par0, par1, par2);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBounds(par0.getBlockState(par1));
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.1875F;
        this.setBlockBounds(0.0F, 0.40625F, 0.0F, 1.0F, 0.59375F, 1.0F);
    }

    public void setBounds(IBlockState par0) {
        if (par0.getBlock() == this) {
            boolean var2 = par0.getValue(HALF) == BlockTrapDoor.DoorHalf.TOP;
            Boolean var3 = par0.getValue(OPEN);
            EnumFacing var4 = par0.getValue(FACING);
            float var5 = 0.1875F;
            if (var2) {
                this.setBlockBounds(0.0F, 0.8125F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
                this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.1875F, 1.0F);
            }

            if (var3) {
                if (var4 == EnumFacing.NORTH) {
                    this.setBlockBounds(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
                }

                if (var4 == EnumFacing.SOUTH) {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
                }

                if (var4 == EnumFacing.WEST) {
                    this.setBlockBounds(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                }

                if (var4 == EnumFacing.EAST) {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
                }
            }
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
        if (this.blockMaterial == Material.iron) {
            return true;
        }

        par2 = par2.cycleProperty(OPEN);
        par0.setBlockState(par1, par2, 2);
        par0.playAuxSFXAtEntity(par3, par2.getValue(OPEN) ? 1003 : 1006, par1, 0);
        return true;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            BlockPos var5 = par1.offset(par2.getValue(FACING).getOpposite());
            if (!isValidSupportBlock(par0.getBlockState(var5).getBlock())) {
                par0.setBlockToAir(par1);
                this.dropBlockAsItem(par0, par1, par2, 0);
            } else {
                boolean var6 = par0.isBlockPowered(par1);
                if (var6 || par3.canProvidePower()) {
                    boolean var7 = par2.getValue(OPEN);
                    if (var7 != var6) {
                        par0.setBlockState(par1, par2.withProperty(OPEN, var6), 2);
                        par0.playAuxSFXAtEntity((EntityPlayer)null, var6 ? 1003 : 1006, par1, 0);
                    }
                }
            }
        }
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.collisionRayTrace(par0, par1, par2, par3);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = this.getDefaultState();
        if (par2.getAxis().isHorizontal()) {
            var9 = var9.withProperty(FACING, par2).withProperty(OPEN, false);
            var9 = var9.withProperty(HALF, par4 > 0.5F ? BlockTrapDoor.DoorHalf.TOP : BlockTrapDoor.DoorHalf.BOTTOM);
        }

        return var9;
    }

    @Override
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return !par2.getAxis().isVertical()
            && isValidSupportBlock(par0.getBlockState(par1.offset(par2.getOpposite())).getBlock());
    }

    protected static EnumFacing getFacing(int par0) {
        switch (par0 & 3) {
            case 0:
                return EnumFacing.NORTH;
            case 1:
                return EnumFacing.SOUTH;
            case 2:
                return EnumFacing.WEST;
            case 3:
            default:
                return EnumFacing.EAST;
        }
    }

    protected static int getMetaForFacing(EnumFacing par0) {
        switch (par0) {
            case NORTH:
                return 0;
            case SOUTH:
                return 1;
            case WEST:
                return 2;
            case EAST:
            default:
                return 3;
        }
    }

    private static boolean isValidSupportBlock(Block par0) {
        return par0.blockMaterial.isOpaque() && par0.isFullCube()
            || par0 == Blocks.glowstone
            || par0 instanceof BlockSlab
            || par0 instanceof BlockStairs;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, getFacing(par0))
            .withProperty(OPEN, (par0 & 4) != 0)
            .withProperty(HALF, (par0 & 8) == 0 ? BlockTrapDoor.DoorHalf.BOTTOM : BlockTrapDoor.DoorHalf.TOP);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= getMetaForFacing(par0.getValue(FACING));
        if (par0.getValue(OPEN)) {
            var2 |= 4;
        }

        if (par0.getValue(HALF) == BlockTrapDoor.DoorHalf.TOP) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, OPEN, HALF);
    }

    public enum DoorHalf implements IStringSerializable {
        TOP("top"),
        BOTTOM("bottom");

        private final String name;

        DoorHalf(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
