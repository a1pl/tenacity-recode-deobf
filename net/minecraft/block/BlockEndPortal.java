package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockEndPortal extends BlockContainer {
    protected BlockEndPortal(Material par0) {
        super(par0);
        this.setLightLevel(1.0F);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityEndPortal();
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.0625F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, var3, 1.0F);
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par2 == EnumFacing.DOWN ? super.shouldSideBeRendered(par0, par1, par2) : false;
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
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
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (par3.ridingEntity == null && par3.riddenByEntity == null && !par0.isRemote) {
            par3.travelToDimension(1);
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        double var5 = par1.getX() + par3.nextFloat();
        double var7 = par1.getY() + 0.8F;
        double var9 = par1.getZ() + par3.nextFloat();
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var5, var7, var9, var11, var13, var15);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return null;
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.blackColor;
    }
}
