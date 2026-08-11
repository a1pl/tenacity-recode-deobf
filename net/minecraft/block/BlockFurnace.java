package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockFurnace extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    private final boolean isBurning;
    private static boolean keepInventory;

    protected BlockFurnace(boolean par0) {
        super(Material.rock);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        this.isBurning = par0;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.furnace);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.setDefaultFacing(par0, par1, par2);
    }

    private void setDefaultFacing(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            Block var4 = par0.getBlockState(par1.north()).getBlock();
            Block var5 = par0.getBlockState(par1.south()).getBlock();
            Block var6 = par0.getBlockState(par1.west()).getBlock();
            Block var7 = par0.getBlockState(par1.east()).getBlock();
            EnumFacing var8 = par2.getValue(FACING);
            if (var8 == EnumFacing.NORTH && var4.isFullBlock() && !var5.isFullBlock()) {
                var8 = EnumFacing.SOUTH;
            } else if (var8 == EnumFacing.SOUTH && var5.isFullBlock() && !var4.isFullBlock()) {
                var8 = EnumFacing.NORTH;
            } else if (var8 == EnumFacing.WEST && var6.isFullBlock() && !var7.isFullBlock()) {
                var8 = EnumFacing.EAST;
            } else if (var8 == EnumFacing.EAST && var7.isFullBlock() && !var6.isFullBlock()) {
                var8 = EnumFacing.WEST;
            }

            par0.setBlockState(par1, par2.withProperty(FACING, var8), 2);
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.isBurning) {
            EnumFacing var5 = par2.getValue(FACING);
            double var6 = par1.getX() + 0.5;
            double var8 = par1.getY() + par3.nextDouble() * 6.0 / 16.0;
            double var10 = par1.getZ() + 0.5;
            double var12 = 0.52;
            double var14 = par3.nextDouble() * 0.6 - 0.3;
            switch (var5) {
                case WEST:
                    par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var6 - var12, var8, var10 + var14, 0.0, 0.0, 0.0);
                    par0.spawnParticle(EnumParticleTypes.FLAME, var6 - var12, var8, var10 + var14, 0.0, 0.0, 0.0);
                    break;
                case EAST:
                    par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var6 + var12, var8, var10 + var14, 0.0, 0.0, 0.0);
                    par0.spawnParticle(EnumParticleTypes.FLAME, var6 + var12, var8, var10 + var14, 0.0, 0.0, 0.0);
                    break;
                case NORTH:
                    par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var6 + var14, var8, var10 - var12, 0.0, 0.0, 0.0);
                    par0.spawnParticle(EnumParticleTypes.FLAME, var6 + var14, var8, var10 - var12, 0.0, 0.0, 0.0);
                    break;
                case SOUTH:
                    par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var6 + var14, var8, var10 + var12, 0.0, 0.0, 0.0);
                    par0.spawnParticle(EnumParticleTypes.FLAME, var6 + var14, var8, var10 + var12, 0.0, 0.0, 0.0);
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
        if (par0.isRemote) {
            return true;
        }

        TileEntity var9 = par0.getTileEntity(par1);
        if (var9 instanceof TileEntityFurnace) {
            par3.displayGUIChest((TileEntityFurnace)var9);
            par3.triggerAchievement(StatList.field_181741_Y);
        }

        return true;
    }

    public static void setState(boolean par0, World par1, BlockPos par2) {
        IBlockState var3 = par1.getBlockState(par2);
        TileEntity var4 = par1.getTileEntity(par2);
        keepInventory = true;
        if (par0) {
            par1.setBlockState(
                par2, Blocks.lit_furnace.getDefaultState().withProperty(FACING, var3.getValue(FACING)), 3
            );
            par1.setBlockState(
                par2, Blocks.lit_furnace.getDefaultState().withProperty(FACING, var3.getValue(FACING)), 3
            );
        } else {
            par1.setBlockState(par2, Blocks.furnace.getDefaultState().withProperty(FACING, var3.getValue(FACING)), 3);
            par1.setBlockState(par2, Blocks.furnace.getDefaultState().withProperty(FACING, var3.getValue(FACING)), 3);
        }

        keepInventory = false;
        if (var4 != null) {
            var4.validate();
            par1.setTileEntity(par2, var4);
        }
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityFurnace();
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(FACING, par7.getHorizontalFacing().getOpposite());
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        par0.setBlockState(par1, par2.withProperty(FACING, par3.getHorizontalFacing().getOpposite()), 2);
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityFurnace) {
                ((TileEntityFurnace)var6).setCustomInventoryName(par4.getDisplayName());
            }
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (!keepInventory) {
            TileEntity var4 = par0.getTileEntity(par1);
            if (var4 instanceof TileEntityFurnace) {
                InventoryHelper.dropInventoryItems(par0, par1, (TileEntityFurnace)var4);
                par0.updateComparatorOutputLevel(par1, this);
            }
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return Container.calcRedstone(par0.getTileEntity(par1));
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.furnace);
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public IBlockState getStateForEntityRender(IBlockState par0) {
        return this.getDefaultState().withProperty(FACING, EnumFacing.SOUTH);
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
