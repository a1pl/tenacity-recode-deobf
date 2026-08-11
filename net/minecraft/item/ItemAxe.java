package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

public class ItemAxe extends ItemTool {
    private static final Set<Block> EFFECTIVE_ON = Sets.newHashSet(
        new Block[]{
            Blocks.planks,
            Blocks.bookshelf,
            Blocks.log,
            Blocks.log2,
            Blocks.chest,
            Blocks.pumpkin,
            Blocks.lit_pumpkin,
            Blocks.melon_block,
            Blocks.ladder
        }
    );

    protected ItemAxe(Item.ToolMaterial par0) {
        super(3.0F, par0, EFFECTIVE_ON);
    }

    @Override
    public float getStrVsBlock(ItemStack par0, Block par1) {
        return par1.getMaterial() != Material.wood
                && par1.getMaterial() != Material.plants
                && par1.getMaterial() != Material.vine
            ? super.getStrVsBlock(par0, par1)
            : this.efficiencyOnProperMaterial;
    }
}
