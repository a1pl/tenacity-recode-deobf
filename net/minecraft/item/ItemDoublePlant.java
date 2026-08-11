package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.world.ColorizerGrass;

public class ItemDoublePlant extends ItemMultiTexture {
    public ItemDoublePlant(Block par0, Block par1, Function<ItemStack, String> par2) {
        super(par0, par1, par2);
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        BlockDoublePlant.EnumPlantType var3 = BlockDoublePlant.EnumPlantType.byMetadata(par0.getMetadata());
        return var3 != BlockDoublePlant.EnumPlantType.GRASS && var3 != BlockDoublePlant.EnumPlantType.FERN
            ? super.getColorFromItemStack(par0, par1)
            : ColorizerGrass.getGrassColor(0.5, 1.0);
    }
}
