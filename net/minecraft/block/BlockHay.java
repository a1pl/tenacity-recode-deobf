package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockHay extends BlockRotatedPillar {
    public BlockHay() {
        super(Material.grass, MapColor.yellowColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.Y));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        EnumFacing.Axis var2 = EnumFacing.Axis.Y;
        int var3 = par0 & 12;
        if (var3 == 4) {
            var2 = EnumFacing.Axis.X;
        } else if (var3 == 8) {
            var2 = EnumFacing.Axis.Z;
        }

        return this.getDefaultState().withProperty(AXIS, var2);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2 = 0;
        EnumFacing.Axis var3 = par0.getValue(AXIS);
        if (var3 == EnumFacing.Axis.X) {
            var2 |= 4;
        } else if (var3 == EnumFacing.Axis.Z) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AXIS);
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Item.getItemFromBlock(this), 1, 0);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return super.onBlockPlaced(par0, par1, par2, par3, par4, par5, par6, par7).withProperty(AXIS, par2.getAxis());
    }
}
