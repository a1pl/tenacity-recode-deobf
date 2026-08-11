package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class BlockTorch extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", new Predicate<EnumFacing>() {
        public boolean apply(EnumFacing par0) {
            return par0 != EnumFacing.DOWN;
        }
    });

    protected BlockTorch() {
        super(Material.circuits);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.UP));
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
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

    private boolean canPlaceOn(World par0, BlockPos par1) {
        if (World.doesBlockHaveSolidTopSurface(par0, par1)) {
            return true;
        }

        Block var3 = par0.getBlockState(par1).getBlock();
        return var3 instanceof BlockFence
            || var3 == Blocks.glass
            || var3 == Blocks.cobblestone_wall
            || var3 == Blocks.stained_glass;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        for (EnumFacing var4 : FACING.getAllowedValues()) {
            if (this.canPlaceAt(par0, par1, var4)) {
                return true;
            }
        }

        return false;
    }

    private boolean canPlaceAt(World par0, BlockPos par1, EnumFacing par2) {
        BlockPos var4 = par1.offset(par2.getOpposite());
        boolean var5 = par2.getAxis().isHorizontal();
        return var5 && par0.isBlockNormalCube(var4, true) || par2.equals(EnumFacing.UP) && this.canPlaceOn(par0, var4);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        if (this.canPlaceAt(par0, par1, par2)) {
            return this.getDefaultState().withProperty(FACING, par2);
        }

        for (EnumFacing var10 : EnumFacing.Plane.HORIZONTAL) {
            if (par0.isBlockNormalCube(par1.offset(var10.getOpposite()), true)) {
                return this.getDefaultState().withProperty(FACING, var10);
            }
        }

        return this.getDefaultState();
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.checkForDrop(par0, par1, par2);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.onNeighborChangeInternal(par0, par1, par2);
    }

    protected boolean onNeighborChangeInternal(World par0, BlockPos par1, IBlockState par2) {
        if (!this.checkForDrop(par0, par1, par2)) {
            return true;
        }

        EnumFacing var4 = par2.getValue(FACING);
        EnumFacing.Axis var5 = var4.getAxis();
        EnumFacing var6 = var4.getOpposite();
        boolean var7 = false;
        if (var5.isHorizontal() && !par0.isBlockNormalCube(par1.offset(var6), true)) {
            var7 = true;
        } else if (var5.isVertical() && !this.canPlaceOn(par0, par1.offset(var6))) {
            var7 = true;
        }

        if (var7) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
            return true;
        } else {
            return false;
        }
    }

    protected boolean checkForDrop(World par0, BlockPos par1, IBlockState par2) {
        if (par2.getBlock() == this && this.canPlaceAt(par0, par1, par2.getValue(FACING))) {
            return true;
        }

        if (par0.getBlockState(par1).getBlock() == this) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }

        return false;
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        EnumFacing var5 = par0.getBlockState(par1).getValue(FACING);
        float var6 = 0.15F;
        if (var5 == EnumFacing.EAST) {
            this.setBlockBounds(0.0F, 0.2F, 0.5F - var6, var6 * 2.0F, 0.8F, 0.5F + var6);
        } else if (var5 == EnumFacing.WEST) {
            this.setBlockBounds(1.0F - var6 * 2.0F, 0.2F, 0.5F - var6, 1.0F, 0.8F, 0.5F + var6);
        } else if (var5 == EnumFacing.SOUTH) {
            this.setBlockBounds(0.5F - var6, 0.2F, 0.0F, 0.5F + var6, 0.8F, var6 * 2.0F);
        } else if (var5 == EnumFacing.NORTH) {
            this.setBlockBounds(0.5F - var6, 0.2F, 1.0F - var6 * 2.0F, 0.5F + var6, 0.8F, 1.0F);
        } else {
            var6 = 0.1F;
            this.setBlockBounds(0.5F - var6, 0.0F, 0.5F - var6, 0.5F + var6, 0.6F, 0.5F + var6);
        }

        return super.collisionRayTrace(par0, par1, par2, par3);
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        EnumFacing var5 = par2.getValue(FACING);
        double var6 = par1.getX() + 0.5;
        double var8 = par1.getY() + 0.7;
        double var10 = par1.getZ() + 0.5;
        double var12 = 0.22;
        double var14 = 0.27;
        if (var5.getAxis().isHorizontal()) {
            EnumFacing var16 = var5.getOpposite();
            par0.spawnParticle(
                EnumParticleTypes.SMOKE_NORMAL,
                var6 + var14 * var16.getFrontOffsetX(),
                var8 + var12,
                var10 + var14 * var16.getFrontOffsetZ(),
                0.0,
                0.0,
                0.0
            );
            par0.spawnParticle(
                EnumParticleTypes.FLAME,
                var6 + var14 * var16.getFrontOffsetX(),
                var8 + var12,
                var10 + var14 * var16.getFrontOffsetZ(),
                0.0,
                0.0,
                0.0
            );
        } else {
            par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var6, var8, var10, 0.0, 0.0, 0.0);
            par0.spawnParticle(EnumParticleTypes.FLAME, var6, var8, var10, 0.0, 0.0, 0.0);
        }
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState();
        switch (par0) {
            case 1:
                var2 = var2.withProperty(FACING, EnumFacing.EAST);
                break;
            case 2:
                var2 = var2.withProperty(FACING, EnumFacing.WEST);
                break;
            case 3:
                var2 = var2.withProperty(FACING, EnumFacing.SOUTH);
                break;
            case 4:
                var2 = var2.withProperty(FACING, EnumFacing.NORTH);
                break;
            case 5:
            default:
                var2 = var2.withProperty(FACING, EnumFacing.UP);
        }

        return var2;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        switch ((EnumFacing)par0.getValue(FACING)) {
            case EAST:
                var2 |= 1;
                break;
            case WEST:
                var2 |= 2;
                break;
            case SOUTH:
                var2 |= 3;
                break;
            case NORTH:
                var2 |= 4;
                break;
            case DOWN:
            case UP:
            default:
                var2 |= 5;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING);
    }
}
