package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockLilyPad extends BlockBush {
    protected BlockLilyPad() {
        float var1 = 0.5F;
        float var2 = 0.015625F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var2, 0.5F + var1);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        if (par5 == null || !(par5 instanceof EntityBoat)) {
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return new AxisAlignedBB(
            par1.getX() + this.minX,
            par1.getY() + this.minY,
            par1.getZ() + this.minZ,
            par1.getX() + this.maxX,
            par1.getY() + this.maxY,
            par1.getZ() + this.maxZ
        );
    }

    @Override
    public int getBlockColor() {
        return 7455580;
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        return 7455580;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return 2129968;
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.water;
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        if (par1.getY() >= 0 && par1.getY() < 256) {
            IBlockState var4 = par0.getBlockState(par1.down());
            return var4.getBlock().getMaterial() == Material.water && var4.getValue(BlockLiquid.LEVEL) == 0;
        } else {
            return false;
        }
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return 0;
    }
}
