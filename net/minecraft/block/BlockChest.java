package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.InventoryLargeChest;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;

public class BlockChest extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public final int chestType;

    protected BlockChest(int par0) {
        super(Material.wood);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        this.chestType = par0;
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
    public int getRenderType() {
        return 2;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        if (par0.getBlockState(par1.north()).getBlock() == this) {
            this.setBlockBounds(0.0625F, 0.0F, 0.0F, 0.9375F, 0.875F, 0.9375F);
        } else if (par0.getBlockState(par1.south()).getBlock() == this) {
            this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 1.0F);
        } else if (par0.getBlockState(par1.west()).getBlock() == this) {
            this.setBlockBounds(0.0F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
        } else if (par0.getBlockState(par1.east()).getBlock() == this) {
            this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 1.0F, 0.875F, 0.9375F);
        } else {
            this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.checkForSurroundingChests(par0, par1, par2);

        for (EnumFacing var5 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var6 = par1.offset(var5);
            IBlockState var7 = par0.getBlockState(var6);
            if (var7.getBlock() == this) {
                this.checkForSurroundingChests(par0, var6, var7);
            }
        }
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(FACING, par7.getHorizontalFacing());
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        EnumFacing var6 = EnumFacing.getHorizontal(MathHelper.floor_double(par3.rotationYaw * 4.0F / 360.0F + 0.5) & 3)
            .getOpposite();
        par2 = par2.withProperty(FACING, var6);
        BlockPos var7 = par1.north();
        BlockPos var8 = par1.south();
        BlockPos var9 = par1.west();
        BlockPos var10 = par1.east();
        boolean var11 = this == par0.getBlockState(var7).getBlock();
        boolean var12 = this == par0.getBlockState(var8).getBlock();
        boolean var13 = this == par0.getBlockState(var9).getBlock();
        boolean var14 = this == par0.getBlockState(var10).getBlock();
        if (!var11 && !var12 && !var13 && !var14) {
            par0.setBlockState(par1, par2, 3);
        } else if (var6.getAxis() != EnumFacing.Axis.X || !var11 && !var12) {
            if (var6.getAxis() == EnumFacing.Axis.Z && (var13 || var14)) {
                if (var13) {
                    par0.setBlockState(var9, par2, 3);
                } else {
                    par0.setBlockState(var10, par2, 3);
                }

                par0.setBlockState(par1, par2, 3);
            }
        } else {
            if (var11) {
                par0.setBlockState(var7, par2, 3);
            } else {
                par0.setBlockState(var8, par2, 3);
            }

            par0.setBlockState(par1, par2, 3);
        }

        if (par4.hasDisplayName()) {
            TileEntity var15 = par0.getTileEntity(par1);
            if (var15 instanceof TileEntityChest) {
                ((TileEntityChest)var15).setCustomName(par4.getDisplayName());
            }
        }
    }

    public IBlockState checkForSurroundingChests(World par0, BlockPos par1, IBlockState par2) {
        if (par0.isRemote) {
            return par2;
        }

        IBlockState var4 = par0.getBlockState(par1.north());
        IBlockState var5 = par0.getBlockState(par1.south());
        IBlockState var6 = par0.getBlockState(par1.west());
        IBlockState var7 = par0.getBlockState(par1.east());
        EnumFacing var8 = par2.getValue(FACING);
        Block var9 = var4.getBlock();
        Block var10 = var5.getBlock();
        Block var11 = var6.getBlock();
        Block var12 = var7.getBlock();
        if (var9 != this && var10 != this) {
            boolean var22 = var9.isFullBlock();
            boolean var23 = var10.isFullBlock();
            if (var11 == this || var12 == this) {
                BlockPos var24 = var11 == this ? par1.west() : par1.east();
                IBlockState var25 = par0.getBlockState(var24.north());
                IBlockState var26 = par0.getBlockState(var24.south());
                var8 = EnumFacing.SOUTH;
                EnumFacing var27;
                if (var11 == this) {
                    var27 = var6.getValue(FACING);
                } else {
                    var27 = var7.getValue(FACING);
                }

                if (var27 == EnumFacing.NORTH) {
                    var8 = EnumFacing.NORTH;
                }

                Block var19 = var25.getBlock();
                Block var20 = var26.getBlock();
                if ((var22 || var19.isFullBlock()) && !var23 && !var20.isFullBlock()) {
                    var8 = EnumFacing.SOUTH;
                }

                if ((var23 || var20.isFullBlock()) && !var22 && !var19.isFullBlock()) {
                    var8 = EnumFacing.NORTH;
                }
            }
        } else {
            BlockPos var13 = var9 == this ? par1.north() : par1.south();
            IBlockState var14 = par0.getBlockState(var13.west());
            IBlockState var15 = par0.getBlockState(var13.east());
            var8 = EnumFacing.EAST;
            EnumFacing var16;
            if (var9 == this) {
                var16 = var4.getValue(FACING);
            } else {
                var16 = var5.getValue(FACING);
            }

            if (var16 == EnumFacing.WEST) {
                var8 = EnumFacing.WEST;
            }

            Block var17 = var14.getBlock();
            Block var18 = var15.getBlock();
            if ((var11.isFullBlock() || var17.isFullBlock()) && !var12.isFullBlock() && !var18.isFullBlock()) {
                var8 = EnumFacing.EAST;
            }

            if ((var12.isFullBlock() || var18.isFullBlock()) && !var11.isFullBlock() && !var17.isFullBlock()) {
                var8 = EnumFacing.WEST;
            }
        }

        par2 = par2.withProperty(FACING, var8);
        par0.setBlockState(par1, par2, 3);
        return par2;
    }

    public IBlockState correctFacing(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = null;

        for (EnumFacing var6 : EnumFacing.Plane.HORIZONTAL) {
            IBlockState var7 = par0.getBlockState(par1.offset(var6));
            if (var7.getBlock() == this) {
                return par2;
            }

            if (var7.getBlock().isFullBlock()) {
                if (var4 != null) {
                    var4 = null;
                    break;
                }

                var4 = var6;
            }
        }

        if (var4 != null) {
            return par2.withProperty(FACING, var4.getOpposite());
        }

        EnumFacing var8 = par2.getValue(FACING);
        if (par0.getBlockState(par1.offset(var8)).getBlock().isFullBlock()) {
            var8 = var8.getOpposite();
        }

        if (par0.getBlockState(par1.offset(var8)).getBlock().isFullBlock()) {
            var8 = var8.rotateY();
        }

        if (par0.getBlockState(par1.offset(var8)).getBlock().isFullBlock()) {
            var8 = var8.getOpposite();
        }

        return par2.withProperty(FACING, var8);
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        int var3 = 0;
        BlockPos var4 = par1.west();
        BlockPos var5 = par1.east();
        BlockPos var6 = par1.north();
        BlockPos var7 = par1.south();
        if (par0.getBlockState(var4).getBlock() == this) {
            if (this.isDoubleChest(par0, var4)) {
                return false;
            }

            var3++;
        }

        if (par0.getBlockState(var5).getBlock() == this) {
            if (this.isDoubleChest(par0, var5)) {
                return false;
            }

            var3++;
        }

        if (par0.getBlockState(var6).getBlock() == this) {
            if (this.isDoubleChest(par0, var6)) {
                return false;
            }

            var3++;
        }

        if (par0.getBlockState(var7).getBlock() == this) {
            if (this.isDoubleChest(par0, var7)) {
                return false;
            }

            var3++;
        }

        return var3 <= 1;
    }

    private boolean isDoubleChest(World par0, BlockPos par1) {
        if (par0.getBlockState(par1).getBlock() != this) {
            return false;
        }

        for (EnumFacing var4 : EnumFacing.Plane.HORIZONTAL) {
            if (par0.getBlockState(par1.offset(var4)).getBlock() == this) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        super.onNeighborBlockChange(par0, par1, par2, par3);
        TileEntity var5 = par0.getTileEntity(par1);
        if (var5 instanceof TileEntityChest) {
            var5.updateContainingBlockInfo();
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof IInventory) {
            InventoryHelper.dropInventoryItems(par0, par1, (IInventory)var4);
            par0.updateComparatorOutputLevel(par1, this);
        }

        super.breakBlock(par0, par1, par2);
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

        ILockableContainer var9 = this.getLockableContainer(par0, par1);
        if (var9 != null) {
            par3.displayGUIChest(var9);
            if (this.chestType == 0) {
                par3.triggerAchievement(StatList.field_181723_aa);
            } else if (this.chestType == 1) {
                par3.triggerAchievement(StatList.field_181737_U);
            }
        }

        return true;
    }

    public ILockableContainer getLockableContainer(World par0, BlockPos par1) {
        TileEntity var3 = par0.getTileEntity(par1);
        if (!(var3 instanceof TileEntityChest)) {
            return null;
        }

        IInteractionObject var4 = (TileEntityChest)var3;
        if (this.isBlocked(par0, par1)) {
            return null;
        }

        for (EnumFacing var6 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var7 = par1.offset(var6);
            Block var8 = par0.getBlockState(var7).getBlock();
            if (var8 == this) {
                if (this.isBlocked(par0, var7)) {
                    return null;
                }

                TileEntity var9 = par0.getTileEntity(var7);
                if (var9 instanceof TileEntityChest) {
                    if (var6 != EnumFacing.WEST && var6 != EnumFacing.NORTH) {
                        var4 = new InventoryLargeChest("container.chestDouble", var4, (TileEntityChest)var9);
                    } else {
                        var4 = new InventoryLargeChest("container.chestDouble", (TileEntityChest)var9, var4);
                    }
                }
            }
        }

        return var4;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityChest();
    }

    @Override
    public boolean canProvidePower() {
        return this.chestType == 1;
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        if (!this.canProvidePower()) {
            return 0;
        }

        int var5 = 0;
        TileEntity var6 = par0.getTileEntity(par1);
        if (var6 instanceof TileEntityChest) {
            var5 = ((TileEntityChest)var6).numPlayersUsing;
        }

        return MathHelper.clamp_int(var5, 0, 15);
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par3 == EnumFacing.UP ? this.getWeakPower(par0, par1, par2, par3) : 0;
    }

    private boolean isBlocked(World par0, BlockPos par1) {
        return this.isBelowSolidBlock(par0, par1) || this.isOcelotSittingOnChest(par0, par1);
    }

    private boolean isBelowSolidBlock(World par0, BlockPos par1) {
        return par0.getBlockState(par1.up()).getBlock().isNormalCube();
    }

    private boolean isOcelotSittingOnChest(World par0, BlockPos par1) {
        for (Entity var4 : par0.getEntitiesWithinAABB(
            EntityOcelot.class,
            new AxisAlignedBB(
                par1.getX(), par1.getY() + 1, par1.getZ(), par1.getX() + 1, par1.getY() + 2, par1.getZ() + 1
            )
        )) {
            EntityOcelot var5 = (EntityOcelot)var4;
            if (var5.isSitting()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return Container.calcRedstoneFromInventory(this.getLockableContainer(par0, par1));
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
