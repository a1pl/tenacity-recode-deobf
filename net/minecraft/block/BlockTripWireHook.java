package net.minecraft.block;

import com.google.common.base.MoreObjects;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTripWireHook extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    public static final PropertyBool ATTACHED = PropertyBool.create("attached");
    public static final PropertyBool SUSPENDED = PropertyBool.create("suspended");

    public BlockTripWireHook() {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(POWERED, false)
                .withProperty(ATTACHED, false)
                .withProperty(SUSPENDED, false)
        );
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.setTickRandomly(true);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(SUSPENDED, !World.doesBlockHaveSolidTopSurface(par1, par2.down()));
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
        return par2.getAxis().isHorizontal()
            && par0.getBlockState(par1.offset(par2.getOpposite())).getBlock().isNormalCube();
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        for (EnumFacing var4 : EnumFacing.Plane.HORIZONTAL) {
            if (par0.getBlockState(par1.offset(var4)).getBlock().isNormalCube()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = this.getDefaultState()
            .withProperty(POWERED, false)
            .withProperty(ATTACHED, false)
            .withProperty(SUSPENDED, false);
        if (par2.getAxis().isHorizontal()) {
            var9 = var9.withProperty(FACING, par2);
        }

        return var9;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        this.func_176260_a(par0, par1, par2, false, false, -1, (IBlockState)null);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (par3 != this && this.checkForDrop(par0, par1, par2)) {
            EnumFacing var5 = par2.getValue(FACING);
            if (!par0.getBlockState(par1.offset(var5.getOpposite())).getBlock().isNormalCube()) {
                this.dropBlockAsItem(par0, par1, par2, 0);
                par0.setBlockToAir(par1);
            }
        }
    }

    public void func_176260_a(
        World par0, BlockPos par1, IBlockState par2, boolean par3, boolean par4, int par5, IBlockState par6
    ) {
        EnumFacing var8 = par2.getValue(FACING);
        boolean var9 = par2.getValue(ATTACHED);
        boolean var10 = par2.getValue(POWERED);
        boolean var11 = !World.doesBlockHaveSolidTopSurface(par0, par1.down());
        boolean var12 = !par3;
        boolean var13 = false;
        int var14 = 0;
        IBlockState[] var15 = new IBlockState[42];

        for (int var16 = 1; var16 < 42; var16++) {
            BlockPos var17 = par1.offset(var8, var16);
            IBlockState var18 = par0.getBlockState(var17);
            if (var18.getBlock() == Blocks.tripwire_hook) {
                if (var18.getValue(FACING) == var8.getOpposite()) {
                    var14 = var16;
                }
                break;
            }

            if (var18.getBlock() != Blocks.tripwire && var16 != par5) {
                var15[var16] = null;
                var12 = false;
            } else {
                if (var16 == par5) {
                    var18 = (IBlockState)MoreObjects.firstNonNull(par6, var18);
                }

                boolean var19 = !var18.getValue(BlockTripWire.DISARMED);
                boolean var20 = var18.getValue(BlockTripWire.POWERED);
                boolean var21 = var18.getValue(BlockTripWire.SUSPENDED);
                var12 &= var21 == var11;
                var13 |= var19 && var20;
                var15[var16] = var18;
                if (var16 == par5) {
                    par0.scheduleUpdate(par1, this, this.tickRate(par0));
                    var12 &= var19;
                }
            }
        }

        var12 &= var14 > 1;
        var13 &= var12;
        IBlockState var24 = this.getDefaultState().withProperty(ATTACHED, var12).withProperty(POWERED, var13);
        if (var14 > 0) {
            BlockPos var25 = par1.offset(var8, var14);
            EnumFacing var27 = var8.getOpposite();
            par0.setBlockState(var25, var24.withProperty(FACING, var27), 3);
            this.func_176262_b(par0, var25, var27);
            this.func_180694_a(par0, var25, var12, var13, var9, var10);
        }

        this.func_180694_a(par0, par1, var12, var13, var9, var10);
        if (!par3) {
            par0.setBlockState(par1, var24.withProperty(FACING, var8), 3);
            if (par4) {
                this.func_176262_b(par0, par1, var8);
            }
        }

        if (var9 != var12) {
            for (int var26 = 1; var26 < var14; var26++) {
                BlockPos var28 = par1.offset(var8, var26);
                IBlockState var29 = var15[var26];
                if (var29 != null && par0.getBlockState(var28).getBlock() != Blocks.air) {
                    par0.setBlockState(var28, var29.withProperty(ATTACHED, var12), 3);
                }
            }
        }
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        this.func_176260_a(par0, par1, par2, false, true, -1, (IBlockState)null);
    }

    private void func_180694_a(World par0, BlockPos par1, boolean par2, boolean par3, boolean par4, boolean par5) {
        if (par3 && !par5) {
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.1, par1.getZ() + 0.5, "random.click", 0.4F, 0.6F);
        } else if (!par3 && par5) {
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.1, par1.getZ() + 0.5, "random.click", 0.4F, 0.5F);
        } else if (par2 && !par4) {
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.1, par1.getZ() + 0.5, "random.click", 0.4F, 0.7F);
        } else if (!par2 && par4) {
            par0.playSoundEffect(
                par1.getX() + 0.5,
                par1.getY() + 0.1,
                par1.getZ() + 0.5,
                "random.bowhit",
                0.4F,
                1.2F / (par0.rand.nextFloat() * 0.2F + 0.9F)
            );
        }
    }

    private void func_176262_b(World par0, BlockPos par1, EnumFacing par2) {
        par0.notifyNeighborsOfStateChange(par1, this);
        par0.notifyNeighborsOfStateChange(par1.offset(par2.getOpposite()), this);
    }

    private boolean checkForDrop(World par0, BlockPos par1, IBlockState par2) {
        if (!this.canPlaceBlockAt(par0, par1)) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
            return false;
        } else {
            return true;
        }
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.1875F;
        switch ((EnumFacing)par0.getBlockState(par1).getValue(FACING)) {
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
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        boolean var4 = par2.getValue(ATTACHED);
        boolean var5 = par2.getValue(POWERED);
        if (var4 || var5) {
            this.func_176260_a(par0, par1, par2, true, false, -1, (IBlockState)null);
        }

        if (var5) {
            par0.notifyNeighborsOfStateChange(par1, this);
            par0.notifyNeighborsOfStateChange(par1.offset(par2.getValue(FACING).getOpposite()), this);
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par2.getValue(POWERED) ? 15 : 0;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !par2.getValue(POWERED) ? 0 : (par2.getValue(FACING) == par3 ? 15 : 0);
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT_MIPPED;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, EnumFacing.getHorizontal(par0 & 3))
            .withProperty(POWERED, (par0 & 8) > 0)
            .withProperty(ATTACHED, (par0 & 4) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        if (par0.getValue(ATTACHED)) {
            var2 |= 4;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, POWERED, ATTACHED, SUSPENDED);
    }
}
