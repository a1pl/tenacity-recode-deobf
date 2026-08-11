package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.MathHelper;

public class BlockSeaLantern extends Block {
    public BlockSeaLantern(Material par0) {
        super(par0);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public int quantityDropped(Random par0) {
        return 2 + par0.nextInt(2);
    }

    @Override
    public int quantityDroppedWithBonus(int par0, Random par1) {
        return MathHelper.clamp_int(this.quantityDropped(par1) + par1.nextInt(par0 + 1), 1, 5);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.prismarine_crystals;
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.quartzColor;
    }

    @Override
    protected boolean canSilkHarvest() {
        return true;
    }
}
