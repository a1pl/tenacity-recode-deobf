package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockNetherWart extends BlockBush {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 3);

    protected BlockNetherWart() {
        super(Material.plants, MapColor.redColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0));
        this.setTickRandomly(true);
        float var1 = 0.5F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 0.25F, 0.5F + var1);
        this.setCreativeTab((CreativeTabs)null);
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.soul_sand;
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        return this.canPlaceBlockOn(par0.getBlockState(par1.down()).getBlock());
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        int var5 = par2.getValue(AGE);
        if (var5 < 3 && par3.nextInt(10) == 0) {
            par2 = par2.withProperty(AGE, var5 + 1);
            par0.setBlockState(par1, par2, 2);
        }

        super.updateTick(par0, par1, par2, par3);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote) {
            int var6 = 1;
            if (par2.getValue(AGE) >= 3) {
                var6 = 2 + par0.rand.nextInt(3);
                if (par4 > 0) {
                    var6 += par0.rand.nextInt(par4 + 1);
                }
            }

            for (int var7 = 0; var7 < var6; var7++) {
                spawnAsEntity(par0, par1, new ItemStack(Items.nether_wart));
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.nether_wart;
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
