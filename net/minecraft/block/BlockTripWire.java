package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTripWire extends Block {
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    public static final PropertyBool SUSPENDED = PropertyBool.create("suspended");
    public static final PropertyBool ATTACHED = PropertyBool.create("attached");
    public static final PropertyBool DISARMED = PropertyBool.create("disarmed");
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool WEST = PropertyBool.create("west");

    public BlockTripWire() {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(POWERED, false)
                .withProperty(SUSPENDED, false)
                .withProperty(ATTACHED, false)
                .withProperty(DISARMED, false)
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
        );
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.15625F, 1.0F);
        this.setTickRandomly(true);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(NORTH, isConnectedTo(par1, par2, par0, EnumFacing.NORTH))
            .withProperty(EAST, isConnectedTo(par1, par2, par0, EnumFacing.EAST))
            .withProperty(SOUTH, isConnectedTo(par1, par2, par0, EnumFacing.SOUTH))
            .withProperty(WEST, isConnectedTo(par1, par2, par0, EnumFacing.WEST));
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
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.string;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.string;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        boolean var5 = par2.getValue(SUSPENDED);
        boolean var6 = !World.doesBlockHaveSolidTopSurface(par0, par1.down());
        if (var5 != var6) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        boolean var4 = var3.getValue(ATTACHED);
        boolean var5 = var3.getValue(SUSPENDED);
        if (!var5) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.09375F, 1.0F);
        } else if (!var4) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
        } else {
            this.setBlockBounds(0.0F, 0.0625F, 0.0F, 1.0F, 0.15625F, 1.0F);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        par2 = par2.withProperty(SUSPENDED, !World.doesBlockHaveSolidTopSurface(par0, par1.down()));
        par0.setBlockState(par1, par2, 3);
        this.notifyHook(par0, par1, par2);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        this.notifyHook(par0, par1, par2.withProperty(POWERED, true));
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        if (!par0.isRemote
            && par3.getCurrentEquippedItem() != null
            && par3.getCurrentEquippedItem().getItem() == Items.shears) {
            par0.setBlockState(par1, par2.withProperty(DISARMED, true), 4);
        }
    }

    private void notifyHook(World par0, BlockPos par1, IBlockState par2) {
        for (EnumFacing var7 : new EnumFacing[]{EnumFacing.SOUTH, EnumFacing.WEST}) {
            for (int var8 = 1; var8 < 42; var8++) {
                BlockPos var9 = par1.offset(var7, var8);
                IBlockState var10 = par0.getBlockState(var9);
                if (var10.getBlock() == Blocks.tripwire_hook) {
                    if (var10.getValue(BlockTripWireHook.FACING) == var7.getOpposite()) {
                        Blocks.tripwire_hook.func_176260_a(par0, var9, var10, false, true, var8, par2);
                    }
                    break;
                }

                if (var10.getBlock() != Blocks.tripwire) {
                    break;
                }
            }
        }
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (!par0.isRemote && !par2.getValue(POWERED)) {
            this.updateState(par0, par1);
        }
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && par0.getBlockState(par1).getValue(POWERED)) {
            this.updateState(par0, par1);
        }
    }

    private void updateState(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        boolean var4 = var3.getValue(POWERED);
        boolean var5 = false;
        List var6 = par0.getEntitiesWithinAABBExcludingEntity(
            (Entity)null,
            new AxisAlignedBB(
                par1.getX() + this.minX,
                par1.getY() + this.minY,
                par1.getZ() + this.minZ,
                par1.getX() + this.maxX,
                par1.getY() + this.maxY,
                par1.getZ() + this.maxZ
            )
        );
        if (!var6.isEmpty()) {
            for (Entity var8 : var6) {
                if (!var8.doesEntityNotTriggerPressurePlate()) {
                    var5 = true;
                    break;
                }
            }
        }

        if (var5 != var4) {
            var3 = var3.withProperty(POWERED, var5);
            par0.setBlockState(par1, var3, 3);
            this.notifyHook(par0, par1, var3);
        }

        if (var5) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }
    }

    public static boolean isConnectedTo(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        BlockPos var4 = par1.offset(par3);
        IBlockState var5 = par0.getBlockState(var4);
        Block var6 = var5.getBlock();
        if (var6 == Blocks.tripwire_hook) {
            EnumFacing var9 = par3.getOpposite();
            return var5.getValue(BlockTripWireHook.FACING) == var9;
        } else if (var6 == Blocks.tripwire) {
            boolean var7 = par2.getValue(SUSPENDED);
            boolean var8 = var5.getValue(SUSPENDED);
            return var7 == var8;
        } else {
            return false;
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(POWERED, (par0 & 1) > 0)
            .withProperty(SUSPENDED, (par0 & 2) > 0)
            .withProperty(ATTACHED, (par0 & 4) > 0)
            .withProperty(DISARMED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2 = 0;
        if (par0.getValue(POWERED)) {
            var2 |= 1;
        }

        if (par0.getValue(SUSPENDED)) {
            var2 |= 2;
        }

        if (par0.getValue(ATTACHED)) {
            var2 |= 4;
        }

        if (par0.getValue(DISARMED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, POWERED, SUSPENDED, ATTACHED, DISARMED, NORTH, EAST, WEST, SOUTH);
    }
}
