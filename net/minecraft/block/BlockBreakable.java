package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockBreakable extends Block {
    private boolean ignoreSimilarity;

    protected BlockBreakable(Material par0, boolean par1) {
        this(par0, par1, par0.getMaterialMapColor());
    }

    protected BlockBreakable(Material par0, boolean par1, MapColor par2) {
        super(par0, par2);
        this.ignoreSimilarity = par1;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        IBlockState var4 = par0.getBlockState(par1);
        Block var5 = var4.getBlock();
        if (this == Blocks.glass || this == Blocks.stained_glass) {
            if (par0.getBlockState(par1.offset(par2.getOpposite())) != var4) {
                return true;
            }

            if (var5 == this) {
                return false;
            }
        }

        return !this.ignoreSimilarity && var5 == this ? false : super.shouldSideBeRendered(par0, par1, par2);
    }
}
