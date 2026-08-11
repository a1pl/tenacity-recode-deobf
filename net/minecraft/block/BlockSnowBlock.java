package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

public class BlockSnowBlock extends Block {
    protected BlockSnowBlock() {
        super(Material.craftedSnow);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.snowball;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 4;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par0.getLightFor(EnumSkyBlock.BLOCK, par1) > 11) {
            this.dropBlockAsItem(par0, par1, par0.getBlockState(par1), 0);
            par0.setBlockToAir(par1);
        }
    }
}
