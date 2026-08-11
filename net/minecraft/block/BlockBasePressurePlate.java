package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockBasePressurePlate extends Block {
    protected BlockBasePressurePlate(Material par0) {
        this(par0, par0.getMaterialMapColor());
    }

    protected BlockBasePressurePlate(Material par0, MapColor par1) {
        super(par0, par1);
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.setTickRandomly(true);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBlockBoundsBasedOnState0(par0.getBlockState(par1));
    }

    protected void setBlockBoundsBasedOnState0(IBlockState par0) {
        boolean var2 = this.getRedstoneStrength(par0) > 0;
        float var3 = 0.0625F;
        if (var2) {
            this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.03125F, 0.9375F);
        } else {
            this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.0625F, 0.9375F);
        }
    }

    @Override
    public int tickRate(World par0) {
        return 20;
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
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return true;
    }

    @Override
    public boolean canSpawnInBlock() {
        return true;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return this.canBePlacedOn(par0, par1.down());
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.canBePlacedOn(par0, par1.down())) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    private boolean canBePlacedOn(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1)
            || par0.getBlockState(par1).getBlock() instanceof BlockFence;
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            int var5 = this.getRedstoneStrength(par2);
            if (var5 > 0) {
                this.updateState(par0, par1, par2, var5);
            }
        }
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (!par0.isRemote) {
            int var5 = this.getRedstoneStrength(par2);
            if (var5 == 0) {
                this.updateState(par0, par1, par2, var5);
            }
        }
    }

    protected void updateState(World par0, BlockPos par1, IBlockState par2, int par3) {
        int var5 = this.computeRedstoneStrength(par0, par1);
        boolean var6 = par3 > 0;
        boolean var7 = var5 > 0;
        if (par3 != var5) {
            par2 = this.setRedstoneStrength(par2, var5);
            par0.setBlockState(par1, par2, 2);
            this.updateNeighbors(par0, par1);
            par0.markBlockRangeForRenderUpdate(par1, par1);
        }

        if (!var7 && var6) {
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.1, par1.getZ() + 0.5, "random.click", 0.3F, 0.5F);
        } else if (var7 && !var6) {
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.1, par1.getZ() + 0.5, "random.click", 0.3F, 0.6F);
        }

        if (var7) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }
    }

    protected AxisAlignedBB getSensitiveAABB(BlockPos par0) {
        float var2 = 0.125F;
        return new AxisAlignedBB(
            par0.getX() + 0.125F,
            par0.getY(),
            par0.getZ() + 0.125F,
            par0.getX() + 1 - 0.125F,
            par0.getY() + 0.25,
            par0.getZ() + 1 - 0.125F
        );
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (this.getRedstoneStrength(par2) > 0) {
            this.updateNeighbors(par0, par1);
        }

        super.breakBlock(par0, par1, par2);
    }

    protected void updateNeighbors(World par0, BlockPos par1) {
        par0.notifyNeighborsOfStateChange(par1, this);
        par0.notifyNeighborsOfStateChange(par1.down(), this);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return this.getRedstoneStrength(par2);
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par3 == EnumFacing.UP ? this.getRedstoneStrength(par2) : 0;
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.5F;
        float var2 = 0.125F;
        float var3 = 0.5F;
        this.setBlockBounds(0.0F, 0.375F, 0.0F, 1.0F, 0.625F, 1.0F);
    }

    @Override
    public int getMobilityFlag() {
        return 1;
    }

    protected abstract int computeRedstoneStrength(World par0, BlockPos par1);

    protected abstract int getRedstoneStrength(IBlockState par0);

    protected abstract IBlockState setRedstoneStrength(IBlockState par0, int par1);
}
