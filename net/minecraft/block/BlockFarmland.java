package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFarmland extends Block {
    public static final PropertyInteger MOISTURE = PropertyInteger.create("moisture", 0, 7);

    protected BlockFarmland() {
        super(Material.ground);
        this.setDefaultState(this.blockState.getBaseState().withProperty(MOISTURE, 0));
        this.setTickRandomly(true);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.9375F, 1.0F);
        this.setLightOpacity(255);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return new AxisAlignedBB(
            par1.getX(), par1.getY(), par1.getZ(), par1.getX() + 1, par1.getY() + 1, par1.getZ() + 1
        );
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
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        int var5 = par2.getValue(MOISTURE);
        if (!this.hasWater(par0, par1) && !par0.isRainingAt(par1.up())) {
            if (var5 > 0) {
                par0.setBlockState(par1, par2.withProperty(MOISTURE, var5 - 1), 2);
            } else if (!this.hasCrops(par0, par1)) {
                par0.setBlockState(par1, Blocks.dirt.getDefaultState());
            }
        } else if (var5 < 7) {
            par0.setBlockState(par1, par2.withProperty(MOISTURE, 7), 2);
        }
    }

    @Override
    public void onFallenUpon(World par0, BlockPos par1, Entity par2, float par3) {
        if (par2 instanceof EntityLivingBase) {
            if (!par0.isRemote && par0.rand.nextFloat() < par3 - 0.5F) {
                if (!(par2 instanceof EntityPlayer) && !par0.getGameRules().getBoolean("mobGriefing")) {
                    return;
                }

                par0.setBlockState(par1, Blocks.dirt.getDefaultState());
            }

            super.onFallenUpon(par0, par1, par2, par3);
        }
    }

    private boolean hasCrops(World par0, BlockPos par1) {
        Block var3 = par0.getBlockState(par1.up()).getBlock();
        return var3 instanceof BlockCrops || var3 instanceof BlockStem;
    }

    private boolean hasWater(World par0, BlockPos par1) {
        for (BlockPos.MutableBlockPos var4 : BlockPos.getAllInBoxMutable(par1.add(-4, 0, -4), par1.add(4, 1, 4))) {
            if (par0.getBlockState(var4).getBlock().getMaterial() == Material.water) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        super.onNeighborBlockChange(par0, par1, par2, par3);
        if (par0.getBlockState(par1.up()).getBlock().getMaterial().isSolid()) {
            par0.setBlockState(par1, Blocks.dirt.getDefaultState());
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        switch (par2) {
            case UP:
                return true;
            case NORTH:
            case SOUTH:
            case WEST:
            case EAST:
                Block var4 = par0.getBlockState(par1).getBlock();
                return !var4.isOpaqueCube() && var4 != Blocks.farmland;
            default:
                return super.shouldSideBeRendered(par0, par1, par2);
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Blocks.dirt
            .getItemDropped(
                Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT), par1, par2
            );
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.dirt);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(MOISTURE, par0 & 7);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(MOISTURE);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, MOISTURE);
    }
}
