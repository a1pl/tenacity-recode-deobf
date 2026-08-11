package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.dispenser.PositionImpl;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.RegistryDefaulted;
import net.minecraft.world.World;

public class BlockDispenser extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing");
    public static final PropertyBool TRIGGERED = PropertyBool.create("triggered");
    public static final RegistryDefaulted<Item, IBehaviorDispenseItem> dispenseBehaviorRegistry = new RegistryDefaulted<>(
        new BehaviorDefaultDispenseItem()
    );
    protected Random rand = new Random();

    protected BlockDispenser() {
        super(Material.rock);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(TRIGGERED, false)
        );
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public int tickRate(World par0) {
        return 4;
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        super.onBlockAdded(par0, par1, par2);
        this.setDefaultDirection(par0, par1, par2);
    }

    private void setDefaultDirection(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            EnumFacing var4 = par2.getValue(FACING);
            boolean var5 = par0.getBlockState(par1.north()).getBlock().isFullBlock();
            boolean var6 = par0.getBlockState(par1.south()).getBlock().isFullBlock();
            if (var4 == EnumFacing.NORTH && var5 && !var6) {
                var4 = EnumFacing.SOUTH;
            } else if (var4 == EnumFacing.SOUTH && var6 && !var5) {
                var4 = EnumFacing.NORTH;
            } else {
                boolean var7 = par0.getBlockState(par1.west()).getBlock().isFullBlock();
                boolean var8 = par0.getBlockState(par1.east()).getBlock().isFullBlock();
                if (var4 == EnumFacing.WEST && var7 && !var8) {
                    var4 = EnumFacing.EAST;
                } else if (var4 == EnumFacing.EAST && var8 && !var7) {
                    var4 = EnumFacing.WEST;
                }
            }

            par0.setBlockState(par1, par2.withProperty(FACING, var4).withProperty(TRIGGERED, false), 2);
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
        if (var9 instanceof TileEntityDispenser) {
            par3.displayGUIChest((TileEntityDispenser)var9);
            if (var9 instanceof TileEntityDropper) {
                par3.triggerAchievement(StatList.field_181731_O);
            } else {
                par3.triggerAchievement(StatList.field_181733_Q);
            }
        }

        return true;
    }

    protected void dispense(World par0, BlockPos par1) {
        BlockSourceImpl var3 = new BlockSourceImpl(par0, par1);
        TileEntityDispenser var4 = var3.getBlockTileEntity();
        if (var4 != null) {
            int var5 = var4.getDispenseSlot();
            if (var5 < 0) {
                par0.playAuxSFX(1001, par1, 0);
            } else {
                ItemStack var6 = var4.getStackInSlot(var5);
                IBehaviorDispenseItem var7 = this.getBehavior(var6);
                if (var7 != IBehaviorDispenseItem.itemDispenseBehaviorProvider) {
                    ItemStack var8 = var7.dispense(var3, var6);
                    var4.setInventorySlotContents(var5, var8.stackSize <= 0 ? null : var8);
                }
            }
        }
    }

    protected IBehaviorDispenseItem getBehavior(ItemStack par0) {
        return dispenseBehaviorRegistry.getObject(par0 == null ? null : par0.getItem());
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        boolean var5 = par0.isBlockPowered(par1) || par0.isBlockPowered(par1.up());
        boolean var6 = par2.getValue(TRIGGERED);
        if (var5 && !var6) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
            par0.setBlockState(par1, par2.withProperty(TRIGGERED, true), 4);
        } else if (!var5 && var6) {
            par0.setBlockState(par1, par2.withProperty(TRIGGERED, false), 4);
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            this.dispense(par0, par1);
        }
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityDispenser();
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState()
            .withProperty(FACING, BlockPistonBase.getFacingFromEntity(par0, par1, par7))
            .withProperty(TRIGGERED, false);
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        par0.setBlockState(par1, par2.withProperty(FACING, BlockPistonBase.getFacingFromEntity(par0, par1, par3)), 2);
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityDispenser) {
                ((TileEntityDispenser)var6).setCustomName(par4.getDisplayName());
            }
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof TileEntityDispenser) {
            InventoryHelper.dropInventoryItems(par0, par1, (TileEntityDispenser)var4);
            par0.updateComparatorOutputLevel(par1, this);
        }

        super.breakBlock(par0, par1, par2);
    }

    public static IPosition getDispensePosition(IBlockSource par0) {
        EnumFacing var1 = getFacing(par0.getBlockMetadata());
        double var2 = par0.getX() + 0.7 * var1.getFrontOffsetX();
        double var4 = par0.getY() + 0.7 * var1.getFrontOffsetY();
        double var6 = par0.getZ() + 0.7 * var1.getFrontOffsetZ();
        return new PositionImpl(var2, var4, var6);
    }

    public static EnumFacing getFacing(int par0) {
        return EnumFacing.getFront(par0 & 7);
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
    public int getRenderType() {
        return 3;
    }

    @Override
    public IBlockState getStateForEntityRender(IBlockState par0) {
        return this.getDefaultState().withProperty(FACING, EnumFacing.SOUTH);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(FACING, getFacing(par0)).withProperty(TRIGGERED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getIndex();
        if (par0.getValue(TRIGGERED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, TRIGGERED);
    }
}
