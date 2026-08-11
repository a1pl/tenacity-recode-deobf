package net.minecraft.block;

import dev.tenacity.module.impl.render.XRay;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockBush extends Block {
    protected BlockBush() {
        this(Material.plants);
    }

    protected BlockBush(Material par0) {
        this(par0, par0.getMaterialMapColor());
    }

    protected BlockBush(Material par0, MapColor par1) {
        super(par0, par1);
        this.setTickRandomly(true);
        float var3 = 0.2F;
        this.setBlockBounds(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, var3 * 3.0F, 0.5F + var3);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) && this.canPlaceBlockOn(par0.getBlockState(par1.down()).getBlock());
    }

    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.grass || par0 == Blocks.dirt || par0 == Blocks.farmland;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        super.onNeighborBlockChange(par0, par1, par2, par3);
        this.checkAndDropBlock(par0, par1, par2);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        this.checkAndDropBlock(par0, par1, par2);
    }

    protected void checkAndDropBlock(World par0, BlockPos par1, IBlockState par2) {
        if (!this.canBlockStay(par0, par1, par2)) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockState(par1, Blocks.air.getDefaultState(), 3);
        }
    }

    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        return this.canPlaceBlockOn(par0.getBlockState(par1.down()).getBlock());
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
        return XRay.enabled ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.CUTOUT;
    }
}
