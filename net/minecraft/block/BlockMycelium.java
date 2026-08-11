package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockMycelium extends Block {
    public static final PropertyBool SNOWY = PropertyBool.create("snowy");

    protected BlockMycelium() {
        super(Material.grass, MapColor.purpleColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(SNOWY, false));
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        Block var4 = par1.getBlockState(par2.up()).getBlock();
        return par0.withProperty(SNOWY, var4 == Blocks.snow || var4 == Blocks.snow_layer);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            if (par0.getLightFromNeighbors(par1.up()) < 4
                && par0.getBlockState(par1.up()).getBlock().getLightOpacity() > 2) {
                par0.setBlockState(
                    par1, Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT)
                );
            } else if (par0.getLightFromNeighbors(par1.up()) >= 9) {
                for (int var5 = 0; var5 < 4; var5++) {
                    BlockPos var6 = par1.add(par3.nextInt(3) - 1, par3.nextInt(5) - 3, par3.nextInt(3) - 1);
                    IBlockState var7 = par0.getBlockState(var6);
                    Block var8 = par0.getBlockState(var6.up()).getBlock();
                    if (var7.getBlock() == Blocks.dirt
                        && var7.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.DIRT
                        && par0.getLightFromNeighbors(var6.up()) >= 4
                        && var8.getLightOpacity() <= 2) {
                        par0.setBlockState(var6, this.getDefaultState());
                    }
                }
            }
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        super.randomDisplayTick(par0, par1, par2, par3);
        if (par3.nextInt(10) == 0) {
            par0.spawnParticle(
                EnumParticleTypes.TOWN_AURA,
                par1.getX() + par3.nextFloat(),
                par1.getY() + 1.1F,
                par1.getZ() + par3.nextFloat(),
                0.0,
                0.0,
                0.0
            );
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
    public int getMetaFromState(IBlockState par0) {
        return 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, SNOWY);
    }
}
