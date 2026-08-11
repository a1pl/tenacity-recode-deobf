package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockRedstoneDiode extends BlockDirectional {
    protected final boolean isRepeaterPowered;

    protected BlockRedstoneDiode(boolean par0) {
        super(Material.circuits);
        this.isRepeaterPowered = par0;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down()) ? super.canPlaceBlockAt(par0, par1) : false;
    }

    public boolean canBlockStay(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down());
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!this.isLocked(par0, par1, par2)) {
            boolean var5 = this.shouldBePowered(par0, par1, par2);
            if (this.isRepeaterPowered && !var5) {
                par0.setBlockState(par1, this.getUnpoweredState(par2), 2);
            } else if (!this.isRepeaterPowered) {
                par0.setBlockState(par1, this.getPoweredState(par2), 2);
                if (!var5) {
                    par0.updateBlockTick(par1, this.getPoweredState(par2).getBlock(), this.getTickDelay(par2), -1);
                }
            }
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par2.getAxis() != EnumFacing.Axis.Y;
    }

    protected boolean isPowered(IBlockState par0) {
        return this.isRepeaterPowered;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return this.getWeakPower(par0, par1, par2, par3);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !this.isPowered(par2) ? 0 : (par2.getValue(FACING) == par3 ? this.getActiveSignal(par0, par1, par2) : 0);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (this.canBlockStay(par0, par1)) {
            this.updateState(par0, par1, par2);
        } else {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);

            for (EnumFacing var8 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var8), this);
            }
        }
    }

    protected void updateState(World par0, BlockPos par1, IBlockState par2) {
        if (!this.isLocked(par0, par1, par2)) {
            boolean var4 = this.shouldBePowered(par0, par1, par2);
            if ((this.isRepeaterPowered && !var4 || !this.isRepeaterPowered && var4)
                && !par0.isBlockTickPending(par1, this)) {
                byte var5 = -1;
                if (this.isFacingTowardsRepeater(par0, par1, par2)) {
                    var5 = -3;
                } else if (this.isRepeaterPowered) {
                    var5 = -2;
                }

                par0.updateBlockTick(par1, this, this.getDelay(par2), var5);
            }
        }
    }

    public boolean isLocked(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        return false;
    }

    protected boolean shouldBePowered(World par0, BlockPos par1, IBlockState par2) {
        return this.calculateInputStrength(par0, par1, par2) > 0;
    }

    protected int calculateInputStrength(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING);
        BlockPos var5 = par1.offset(var4);
        int var6 = par0.getRedstonePower(var5, var4);
        if (var6 >= 15) {
            return var6;
        }

        IBlockState var7 = par0.getBlockState(var5);
        return Math.max(var6, var7.getBlock() == Blocks.redstone_wire ? var7.getValue(BlockRedstoneWire.POWER) : 0);
    }

    protected int getPowerOnSides(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING);
        EnumFacing var5 = var4.rotateY();
        EnumFacing var6 = var4.rotateYCCW();
        return Math.max(
            this.getPowerOnSide(par0, par1.offset(var5), var5), this.getPowerOnSide(par0, par1.offset(var6), var6)
        );
    }

    protected int getPowerOnSide(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        IBlockState var4 = par0.getBlockState(par1);
        Block var5 = var4.getBlock();
        return this.canPowerSide(var5)
            ? (var5 == Blocks.redstone_wire ? var4.getValue(BlockRedstoneWire.POWER) : par0.getStrongPower(par1, par2))
            : 0;
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(FACING, par7.getHorizontalFacing().getOpposite());
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        if (this.shouldBePowered(par0, par1, par2)) {
            par0.scheduleUpdate(par1, this, 1);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.notifyNeighbors(par0, par1, par2);
    }

    protected void notifyNeighbors(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING);
        BlockPos var5 = par1.offset(var4.getOpposite());
        par0.notifyBlockOfStateChange(var5, this);
        par0.notifyNeighborsOfStateExcept(var5, this, var4);
    }

    @Override
    public void onBlockDestroyedByPlayer(World par0, BlockPos par1, IBlockState par2) {
        if (this.isRepeaterPowered) {
            for (EnumFacing var7 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var7), this);
            }
        }

        super.onBlockDestroyedByPlayer(par0, par1, par2);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    protected boolean canPowerSide(Block par0) {
        return par0.canProvidePower();
    }

    protected int getActiveSignal(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        return 15;
    }

    public static boolean isRedstoneRepeaterBlockID(Block par0) {
        return Blocks.unpowered_repeater.isAssociated(par0) || Blocks.unpowered_comparator.isAssociated(par0);
    }

    public boolean isAssociated(Block par0) {
        return par0 == this.getPoweredState(this.getDefaultState()).getBlock()
            || par0 == this.getUnpoweredState(this.getDefaultState()).getBlock();
    }

    public boolean isFacingTowardsRepeater(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING).getOpposite();
        BlockPos var5 = par1.offset(var4);
        return isRedstoneRepeaterBlockID(par0.getBlockState(var5).getBlock())
            ? par0.getBlockState(var5).getValue(FACING) != var4
            : false;
    }

    protected int getTickDelay(IBlockState par0) {
        return this.getDelay(par0);
    }

    protected abstract int getDelay(IBlockState par0);

    protected abstract IBlockState getPoweredState(IBlockState par0);

    protected abstract IBlockState getUnpoweredState(IBlockState par0);

    @Override
    public boolean isAssociatedBlock(Block par0) {
        return this.isAssociated(par0);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }
}
