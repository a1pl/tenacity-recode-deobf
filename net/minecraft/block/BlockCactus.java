package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockCactus extends Block {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 15);

    protected BlockCactus() {
        super(Material.cactus);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0));
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        BlockPos var5 = par1.up();
        if (par0.isAirBlock(var5)) {
            int var6 = 1;

            while (par0.getBlockState(par1.down(var6)).getBlock() == this) {
                var6++;
            }

            if (var6 < 3) {
                int var7 = par2.getValue(AGE);
                if (var7 == 15) {
                    par0.setBlockState(var5, this.getDefaultState());
                    IBlockState var8 = par2.withProperty(AGE, 0);
                    par0.setBlockState(par1, var8, 4);
                    this.onNeighborBlockChange(par0, var5, var8, this);
                } else {
                    par0.setBlockState(par1, par2.withProperty(AGE, var7 + 1), 4);
                }
            }
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        float var4 = 0.0625F;
        return new AxisAlignedBB(
            par1.getX() + var4,
            par1.getY(),
            par1.getZ() + var4,
            par1.getX() + 1 - var4,
            par1.getY() + 1 - var4,
            par1.getZ() + 1 - var4
        );
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        float var3 = 0.0625F;
        return new AxisAlignedBB(
            par1.getX() + var3,
            par1.getY(),
            par1.getZ() + var3,
            par1.getX() + 1 - var3,
            par1.getY() + 1,
            par1.getZ() + 1 - var3
        );
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) ? this.canBlockStay(par0, par1) : false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.canBlockStay(par0, par1)) {
            par0.destroyBlock(par1, true);
        }
    }

    public boolean canBlockStay(World par0, BlockPos par1) {
        for (EnumFacing var4 : EnumFacing.Plane.HORIZONTAL) {
            if (par0.getBlockState(par1.offset(var4)).getBlock().getMaterial().isSolid()) {
                return false;
            }
        }

        Block var5 = par0.getBlockState(par1.down()).getBlock();
        return var5 == Blocks.cactus || var5 == Blocks.sand;
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        par3.attackEntityFrom(DamageSource.cactus, 1.0F);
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
