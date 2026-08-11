package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockGravel extends BlockFalling {
    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        if (par2 > 3) {
            par2 = 3;
        }

        return par1.nextInt(10 - par2 * 3) == 0 ? Items.flint : Item.getItemFromBlock(this);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.stoneColor;
    }
}
