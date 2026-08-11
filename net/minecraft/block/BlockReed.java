package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockReed extends Block {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 15);

    protected BlockReed() {
        super(Material.plants);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0));
        float var1 = 0.375F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 1.0F, 0.5F + var1);
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if ((par0.getBlockState(par1.down()).getBlock() == Blocks.reeds || this.checkForDrop(par0, par1, par2))
            && par0.isAirBlock(par1.up())) {
            int var5 = 1;

            while (par0.getBlockState(par1.down(var5)).getBlock() == this) {
                var5++;
            }

            if (var5 < 3) {
                int var6 = par2.getValue(AGE);
                if (var6 == 15) {
                    par0.setBlockState(par1.up(), this.getDefaultState());
                    par0.setBlockState(par1, par2.withProperty(AGE, 0), 4);
                } else {
                    par0.setBlockState(par1, par2.withProperty(AGE, var6 + 1), 4);
                }
            }
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        Block var3 = par0.getBlockState(par1.down()).getBlock();
        if (var3 == this) {
            return true;
        }

        if (var3 != Blocks.grass && var3 != Blocks.dirt && var3 != Blocks.sand) {
            return false;
        }

        for (EnumFacing var5 : EnumFacing.Plane.HORIZONTAL) {
            if (par0.getBlockState(par1.offset(var5).down()).getBlock().getMaterial() == Material.water) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.checkForDrop(par0, par1, par2);
    }

    protected final boolean checkForDrop(World par0, BlockPos par1, IBlockState par2) {
        if (this.canBlockStay(par0, par1)) {
            return true;
        }

        this.dropBlockAsItem(par0, par1, par2, 0);
        par0.setBlockToAir(par1);
        return false;
    }

    public boolean canBlockStay(World par0, BlockPos par1) {
        return this.canPlaceBlockAt(par0, par1);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.reeds;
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
    public Item getItem(World par0, BlockPos par1) {
        return Items.reeds;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return par0.getBiomeGenForCoords(par1).getGrassColorAtPos(par1);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(AGE, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(AGE);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AGE);
    }
}
