package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonMoving extends BlockContainer {
    public static final PropertyDirection FACING = BlockPistonExtension.FACING;
    public static final PropertyEnum<BlockPistonExtension.EnumPistonType> TYPE = BlockPistonExtension.TYPE;

    public BlockPistonMoving() {
        super(Material.piston);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(TYPE, BlockPistonExtension.EnumPistonType.DEFAULT)
        );
        this.setHardness(-1.0F);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return null;
    }

    public static TileEntity newTileEntity(IBlockState par0, EnumFacing par1, boolean par2, boolean par3) {
        return new TileEntityPiston(par0, par1, par2, par3);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof TileEntityPiston) {
            ((TileEntityPiston)var4).clearPistonTileEntity();
        } else {
            super.breakBlock(par0, par1, par2);
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return false;
    }

    @Override
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return false;
    }

    @Override
    public void onBlockDestroyedByPlayer(World par0, BlockPos par1, IBlockState par2) {
        BlockPos var4 = par1.offset(par2.getValue(FACING).getOpposite());
        IBlockState var5 = par0.getBlockState(var4);
        if (var5.getBlock() instanceof BlockPistonBase && var5.getValue(BlockPistonBase.EXTENDED)) {
            par0.setBlockToAir(var4);
        }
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
        if (!par0.isRemote && par0.getTileEntity(par1) == null) {
            par0.setBlockToAir(par1);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote) {
            TileEntityPiston var6 = this.getTileEntity(par0, par1);
            if (var6 != null) {
                IBlockState var7 = var6.getPistonState();
                var7.getBlock().dropBlockAsItem(par0, par1, var7, 0);
            }
        }
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        return null;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            par0.getTileEntity(par1);
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        TileEntityPiston var4 = this.getTileEntity(par0, par1);
        if (var4 == null) {
            return null;
        }

        float var5 = var4.getProgress(0.0F);
        if (var4.isExtending()) {
            var5 = 1.0F - var5;
        }

        return this.getBoundingBox(par0, par1, var4.getPistonState(), var5, var4.getFacing());
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        TileEntityPiston var3 = this.getTileEntity(par0, par1);
        if (var3 != null) {
            IBlockState var4 = var3.getPistonState();
            Block var5 = var4.getBlock();
            if (var5 == this || var5.getMaterial() == Material.air) {
                return;
            }

            float var6 = var3.getProgress(0.0F);
            if (var3.isExtending()) {
                var6 = 1.0F - var6;
            }

            var5.setBlockBoundsBasedOnState(par0, par1);
            if (var5 == Blocks.piston || var5 == Blocks.sticky_piston) {
                var6 = 0.0F;
            }

            EnumFacing var7 = var3.getFacing();
            this.minX = var5.getBlockBoundsMinX() - var7.getFrontOffsetX() * var6;
            this.minY = var5.getBlockBoundsMinY() - var7.getFrontOffsetY() * var6;
            this.minZ = var5.getBlockBoundsMinZ() - var7.getFrontOffsetZ() * var6;
            this.maxX = var5.getBlockBoundsMaxX() - var7.getFrontOffsetX() * var6;
            this.maxY = var5.getBlockBoundsMaxY() - var7.getFrontOffsetY() * var6;
            this.maxZ = var5.getBlockBoundsMaxZ() - var7.getFrontOffsetZ() * var6;
        }
    }

    public AxisAlignedBB getBoundingBox(World par0, BlockPos par1, IBlockState par2, float par3, EnumFacing par4) {
        if (par2.getBlock() != this && par2.getBlock().getMaterial() != Material.air) {
            AxisAlignedBB var6 = par2.getBlock().getCollisionBoundingBox(par0, par1, par2);
            if (var6 == null) {
                return null;
            }

            double var7 = var6.minX;
            double var9 = var6.minY;
            double var11 = var6.minZ;
            double var13 = var6.maxX;
            double var15 = var6.maxY;
            double var17 = var6.maxZ;
            if (par4.getFrontOffsetX() < 0) {
                var7 -= par4.getFrontOffsetX() * par3;
            } else {
                var13 -= par4.getFrontOffsetX() * par3;
            }

            if (par4.getFrontOffsetY() < 0) {
                var9 -= par4.getFrontOffsetY() * par3;
            } else {
                var15 -= par4.getFrontOffsetY() * par3;
            }

            if (par4.getFrontOffsetZ() < 0) {
                var11 -= par4.getFrontOffsetZ() * par3;
            } else {
                var17 -= par4.getFrontOffsetZ() * par3;
            }

            return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
        } else {
            return null;
        }
    }

    private TileEntityPiston getTileEntity(IBlockAccess par0, BlockPos par1) {
        TileEntity var3 = par0.getTileEntity(par1);
        return var3 instanceof TileEntityPiston ? (TileEntityPiston)var3 : null;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return null;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, BlockPistonExtension.getFacing(par0))
            .withProperty(
                TYPE,
                (par0 & 8) > 0
                    ? BlockPistonExtension.EnumPistonType.STICKY
                    : BlockPistonExtension.EnumPistonType.DEFAULT
            );
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getIndex();
        if (par0.getValue(TYPE) == BlockPistonExtension.EnumPistonType.STICKY) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, TYPE);
    }
}
