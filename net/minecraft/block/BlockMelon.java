package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockMelon extends Block {
    protected BlockMelon() {
        super(Material.gourd, MapColor.limeColor);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.melon;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 3 + par0.nextInt(5);
    }

    @Override
    public int quantityDroppedWithBonus(int par0, Random par1) {
        return Math.min(9, this.quantityDropped(par1) + par1.nextInt(1 + par0));
    }
}
