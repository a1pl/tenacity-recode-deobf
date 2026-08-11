package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockLadder extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);

    protected BlockLadder() {
        super(Material.circuits);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getCollisionBoundingBox(par0, par1, par2);
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getSelectedBoundingBox(par0, par1);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        if (var3.getBlock() == this) {
            float var4 = 0.125F;
            switch ((EnumFacing)var3.getValue(FACING)) {
                case NORTH:
                    this.setBlockBounds(0.0F, 0.0F, 1.0F - var4, 1.0F, 1.0F, 1.0F);
                    break;
                case SOUTH:
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var4);
                    break;
                case WEST:
                    this.setBlockBounds(1.0F - var4, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                    break;
                case EAST:
                default:
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, var4, 1.0F, 1.0F);
            }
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
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return par0.getBlockState(par1.west()).getBlock().isNormalCube()
            ? true
            : (
                par0.getBlockState(par1.east()).getBlock().isNormalCube()
                    ? true
                    : (
                        par0.getBlockState(par1.north()).getBlock().isNormalCube()
                            ? true
                            : par0.getBlockState(par1.south()).getBlock().isNormalCube()
                    )
            );
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        if (par2.getAxis().isHorizontal() && this.canBlockStay(par0, par1, par2)) {
            return this.getDefaultState().withProperty(FACING, par2);
        }

        for (EnumFacing var10 : EnumFacing.Plane.HORIZONTAL) {
            if (this.canBlockStay(par0, par1, var10)) {
                return this.getDefaultState().withProperty(FACING, var10);
            }
        }

        return this.getDefaultState();
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        EnumFacing var5 = par2.getValue(FACING);
        if (!this.canBlockStay(par0, par1, var5)) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }

        super.onNeighborBlockChange(par0, par1, par2, par3);
    }

    protected boolean canBlockStay(World par0, BlockPos par1, EnumFacing par2) {
        return par0.getBlockState(par1.offset(par2.getOpposite())).getBlock().isNormalCube();
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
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
