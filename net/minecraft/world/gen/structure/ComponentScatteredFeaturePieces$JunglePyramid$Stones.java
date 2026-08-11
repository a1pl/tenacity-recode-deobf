package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.init.Blocks;

class ComponentScatteredFeaturePieces$JunglePyramid$Stones extends StructureComponent.BlockSelector {
    private ComponentScatteredFeaturePieces$JunglePyramid$Stones() {
    }

    @Override
    public void selectBlocks(Random par0, int par1, int par2, int par3, boolean par4) {
        if (par0.nextFloat() < 0.4F) {
            this.blockstate = Blocks.cobblestone.getDefaultState();
        } else {
            this.blockstate = Blocks.mossy_cobblestone.getDefaultState();
        }
    }
}
