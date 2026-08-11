package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDoor extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool OPEN = PropertyBool.create("open");
    public static final PropertyEnum<BlockDoor.EnumHingePosition> HINGE = PropertyEnum.create(
        "hinge", BlockDoor.EnumHingePosition.class
    );
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    public static final PropertyEnum<BlockDoor.EnumDoorHalf> HALF = PropertyEnum.create(
        "half", BlockDoor.EnumDoorHalf.class
    );

    protected BlockDoor(Material par0) {
        super(par0);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(OPEN, false)
                .withProperty(HINGE, BlockDoor.EnumHingePosition.LEFT)
                .withProperty(POWERED, false)
                .withProperty(HALF, BlockDoor.EnumDoorHalf.LOWER)
        );
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal((this.getUnlocalizedName() + ".name").replaceAll("tile", "item"));
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return isOpen(combineMetadata(par0, par1));
    }

    @Override
    public boolean isFullCube() {
        return false;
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
        this.setBoundBasedOnMeta(combineMetadata(par0, par1));
    }

    private void setBoundBasedOnMeta(int par0) {
        float var2 = 0.1875F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F);
        EnumFacing var3 = getFacing(par0);
        boolean var4 = isOpen(par0);
        boolean var5 = isHingeLeft(par0);
        if (var4) {
            if (var3 == EnumFacing.EAST) {
                if (!var5) {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var2);
                } else {
                    this.setBlockBounds(0.0F, 0.0F, 1.0F - var2, 1.0F, 1.0F, 1.0F);
                }
            } else if (var3 == EnumFacing.SOUTH) {
                if (!var5) {
                    this.setBlockBounds(1.0F - var2, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                } else {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, var2, 1.0F, 1.0F);
                }
            } else if (var3 == EnumFacing.WEST) {
                if (!var5) {
                    this.setBlockBounds(0.0F, 0.0F, 1.0F - var2, 1.0F, 1.0F, 1.0F);
                } else {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var2);
                }
            } else if (var3 == EnumFacing.NORTH) {
                if (!var5) {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, var2, 1.0F, 1.0F);
                } else {
                    this.setBlockBounds(1.0F - var2, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        } else if (var3 == EnumFacing.EAST) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, var2, 1.0F, 1.0F);
        } else if (var3 == EnumFacing.SOUTH) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var2);
        } else if (var3 == EnumFacing.WEST) {
            this.setBlockBounds(1.0F - var2, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        } else if (var3 == EnumFacing.NORTH) {
            this.setBlockBounds(0.0F, 0.0F, 1.0F - var2, 1.0F, 1.0F, 1.0F);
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

        BlockPos var9 = par2.getValue(HALF) == BlockDoor.EnumDoorHalf.LOWER ? par1 : par1.down();
        IBlockState var10 = par1.equals(var9) ? par2 : par0.getBlockState(var9);
        if (var10.getBlock() != this) {
            return false;
        }

        par2 = var10.cycleProperty(OPEN);
        par0.setBlockState(var9, par2, 2);
        par0.markBlockRangeForRenderUpdate(var9, par1);
        par0.playAuxSFXAtEntity(par3, par2.getValue(OPEN) ? 1003 : 1006, par1, 0);
        return true;
    }

    public void toggleDoor(World par0, BlockPos par1, boolean par2) {
        IBlockState var4 = par0.getBlockState(par1);
        if (var4.getBlock() == this) {
            BlockPos var5 = var4.getValue(HALF) == BlockDoor.EnumDoorHalf.LOWER ? par1 : par1.down();
            IBlockState var6 = par1 == var5 ? var4 : par0.getBlockState(var5);
            if (var6.getBlock() == this && var6.getValue(OPEN) != par2) {
                par0.setBlockState(var5, var6.withProperty(OPEN, par2), 2);
                par0.markBlockRangeForRenderUpdate(var5, par1);
                par0.playAuxSFXAtEntity((EntityPlayer)null, par2 ? 1003 : 1006, par1, 0);
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (par2.getValue(HALF) == BlockDoor.EnumDoorHalf.UPPER) {
            BlockPos var5 = par1.down();
            IBlockState var6 = par0.getBlockState(var5);
            if (var6.getBlock() != this) {
                par0.setBlockToAir(par1);
            } else if (par3 != this) {
                this.onNeighborBlockChange(par0, var5, var6, par3);
            }
        } else {
            boolean var9 = false;
            BlockPos var10 = par1.up();
            IBlockState var7 = par0.getBlockState(var10);
            if (var7.getBlock() != this) {
                par0.setBlockToAir(par1);
                var9 = true;
            }

            if (!World.doesBlockHaveSolidTopSurface(par0, par1.down())) {
                par0.setBlockToAir(par1);
                var9 = true;
                if (var7.getBlock() == this) {
                    par0.setBlockToAir(var10);
                }
            }

            if (var9) {
                if (!par0.isRemote) {
                    this.dropBlockAsItem(par0, par1, par2, 0);
                }
            } else {
                boolean var8 = par0.isBlockPowered(par1) || par0.isBlockPowered(var10);
                if ((var8 || par3.canProvidePower()) && par3 != this && var8 != var7.getValue(POWERED)) {
                    par0.setBlockState(var10, var7.withProperty(POWERED, var8), 2);
                    if (var8 != par2.getValue(OPEN)) {
                        par0.setBlockState(par1, par2.withProperty(OPEN, var8), 2);
                        par0.markBlockRangeForRenderUpdate(par1, par1);
                        par0.playAuxSFXAtEntity((EntityPlayer)null, var8 ? 1003 : 1006, par1, 0);
                    }
                }
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return par0.getValue(HALF) == BlockDoor.EnumDoorHalf.UPPER ? null : this.getItem();
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.collisionRayTrace(par0, par1, par2, par3);
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return par1.getY() >= 255
            ? false
            : World.doesBlockHaveSolidTopSurface(par0, par1.down())
                && super.canPlaceBlockAt(par0, par1)
                && super.canPlaceBlockAt(par0, par1.up());
    }

    @Override
    public int getMobilityFlag() {
        return 1;
    }

    public static int combineMetadata(IBlockAccess par0, BlockPos par1) {
        IBlockState var2 = par0.getBlockState(par1);
        int var3 = var2.getBlock().getMetaFromState(var2);
        boolean var4 = isTop(var3);
        IBlockState var5 = par0.getBlockState(par1.down());
        int var6 = var5.getBlock().getMetaFromState(var5);
        int var7 = var4 ? var6 : var3;
        IBlockState var8 = par0.getBlockState(par1.up());
        int var9 = var8.getBlock().getMetaFromState(var8);
        int var10 = var4 ? var3 : var9;
        boolean var11 = (var10 & 1) != 0;
        boolean var12 = (var10 & 2) != 0;
        return removeHalfBit(var7) | (var4 ? 8 : 0) | (var11 ? 16 : 0) | (var12 ? 32 : 0);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return this.getItem();
    }

    private Item getItem() {
        return this == Blocks.iron_door
            ? Items.iron_door
            : (
                this == Blocks.spruce_door
                    ? Items.spruce_door
                    : (
                        this == Blocks.birch_door
                            ? Items.birch_door
                            : (
                                this == Blocks.jungle_door
                                    ? Items.jungle_door
                                    : (
                                        this == Blocks.acacia_door
                                            ? Items.acacia_door
                                            : (this == Blocks.dark_oak_door ? Items.dark_oak_door : Items.oak_door)
                                    )
                            )
                    )
            );
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        BlockPos var5 = par1.down();
        if (par3.capabilities.isCreativeMode
            && par2.getValue(HALF) == BlockDoor.EnumDoorHalf.UPPER
            && par0.getBlockState(var5).getBlock() == this) {
            par0.setBlockToAir(var5);
        }
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        if (par0.getValue(HALF) == BlockDoor.EnumDoorHalf.LOWER) {
            IBlockState var4 = par1.getBlockState(par2.up());
            if (var4.getBlock() == this) {
                par0 = par0.withProperty(HINGE, var4.getValue(HINGE)).withProperty(POWERED, var4.getValue(POWERED));
            }
        } else {
            IBlockState var5 = par1.getBlockState(par2.down());
            if (var5.getBlock() == this) {
                par0 = par0.withProperty(FACING, var5.getValue(FACING)).withProperty(OPEN, var5.getValue(OPEN));
            }
        }

        return par0;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return (par0 & 8) > 0
            ? this.getDefaultState()
                .withProperty(HALF, BlockDoor.EnumDoorHalf.UPPER)
                .withProperty(
                    HINGE, (par0 & 1) > 0 ? BlockDoor.EnumHingePosition.RIGHT : BlockDoor.EnumHingePosition.LEFT
                )
                .withProperty(POWERED, (par0 & 2) > 0)
            : this.getDefaultState()
                .withProperty(HALF, BlockDoor.EnumDoorHalf.LOWER)
                .withProperty(FACING, EnumFacing.getHorizontal(par0 & 3).rotateYCCW())
                .withProperty(OPEN, (par0 & 4) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        if (par0.getValue(HALF) == BlockDoor.EnumDoorHalf.UPPER) {
            var2 |= 8;
            if (par0.getValue(HINGE) == BlockDoor.EnumHingePosition.RIGHT) {
                var2 |= 1;
            }

            if (par0.getValue(POWERED)) {
                var2 |= 2;
            }
        } else {
            var2 |= par0.getValue(FACING).rotateY().getHorizontalIndex();
            if (par0.getValue(OPEN)) {
                var2 |= 4;
            }
        }

        return var2;
    }

    protected static int removeHalfBit(int par0) {
        return par0 & 7;
    }

    public static boolean isOpen(IBlockAccess par0, BlockPos par1) {
        return isOpen(combineMetadata(par0, par1));
    }

    public static EnumFacing getFacing(IBlockAccess par0, BlockPos par1) {
        return getFacing(combineMetadata(par0, par1));
    }

    public static EnumFacing getFacing(int par0) {
        return EnumFacing.getHorizontal(par0 & 3).rotateYCCW();
    }

    protected static boolean isOpen(int par0) {
        return (par0 & 4) != 0;
    }

    protected static boolean isTop(int par0) {
        return (par0 & 8) != 0;
    }

    protected static boolean isHingeLeft(int par0) {
        return (par0 & 16) != 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, HALF, FACING, OPEN, HINGE, POWERED);
    }

    public enum EnumDoorHalf implements IStringSerializable {
        UPPER,
        LOWER;

        @Override
        public String toString() {
            return this.getName();
        }

        @Override
        public String getName() {
            return this == UPPER ? "upper" : "lower";
        }
    }

    public enum EnumHingePosition implements IStringSerializable {
        LEFT,
        RIGHT;

        @Override
        public String toString() {
            return this.getName();
        }

        @Override
        public String getName() {
            return this == LEFT ? "left" : "right";
        }
    }
}
