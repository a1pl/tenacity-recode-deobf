package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

public class ItemPickaxe extends ItemTool {
    private static final Set<Block> EFFECTIVE_ON = Sets.newHashSet(
        new Block[]{
            Blocks.activator_rail,
            Blocks.coal_ore,
            Blocks.cobblestone,
            Blocks.detector_rail,
            Blocks.diamond_block,
            Blocks.diamond_ore,
            Blocks.double_stone_slab,
            Blocks.golden_rail,
            Blocks.gold_block,
            Blocks.gold_ore,
            Blocks.ice,
            Blocks.iron_block,
            Blocks.iron_ore,
            Blocks.lapis_block,
            Blocks.lapis_ore,
            Blocks.lit_redstone_ore,
            Blocks.mossy_cobblestone,
            Blocks.netherrack,
            Blocks.packed_ice,
            Blocks.rail,
            Blocks.redstone_ore,
            Blocks.sandstone,
            Blocks.red_sandstone,
            Blocks.stone,
            Blocks.stone_slab
        }
    );

    protected ItemPickaxe(Item.ToolMaterial par0) {
        super(2.0F, par0, EFFECTIVE_ON);
    }

    @Override
    public boolean canHarvestBlock(Block par0) {
        return par0 == Blocks.obsidian
            ? this.toolMaterial.getHarvestLevel() == 3
            : (
                par0 == Blocks.diamond_block || par0 == Blocks.diamond_ore
                    ? this.toolMaterial.getHarvestLevel() >= 2
                    : (
                        par0 == Blocks.emerald_ore || par0 == Blocks.emerald_block
                            ? this.toolMaterial.getHarvestLevel() >= 2
                            : (
                                par0 == Blocks.gold_block || par0 == Blocks.gold_ore
                                    ? this.toolMaterial.getHarvestLevel() >= 2
                                    : (
                                        par0 == Blocks.iron_block || par0 == Blocks.iron_ore
                                            ? this.toolMaterial.getHarvestLevel() >= 1
                                            : (
                                                par0 == Blocks.lapis_block || par0 == Blocks.lapis_ore
                                                    ? this.toolMaterial.getHarvestLevel() >= 1
                                                    : (
                                                        par0 != Blocks.redstone_ore && par0 != Blocks.lit_redstone_ore
                                                            ? (
                                                                par0.getMaterial() == Material.rock
                                                                    ? true
                                                                    : (
                                                                        par0.getMaterial() == Material.iron
                                                                            ? true
                                                                            : par0.getMaterial() == Material.anvil
                                                                    )
                                                            )
                                                            : this.toolMaterial.getHarvestLevel() >= 2
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public float getStrVsBlock(ItemStack par0, Block par1) {
        return par1.getMaterial() != Material.iron
                && par1.getMaterial() != Material.anvil
                && par1.getMaterial() != Material.rock
            ? super.getStrVsBlock(par0, par1)
            : this.efficiencyOnProperMaterial;
    }
}
