package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockLeavesBase extends Block {
    protected boolean fancyGraphics;

    protected BlockLeavesBase(Material par0, boolean par1) {
        super(par0);
        this.fancyGraphics = par1;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return !this.fancyGraphics && par0.getBlockState(par1).getBlock() == this
            ? false
            : super.shouldSideBeRendered(par0, par1, par2);
    }
}
