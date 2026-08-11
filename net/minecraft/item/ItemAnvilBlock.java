package net.minecraft.item;

import net.minecraft.block.Block;

public class ItemAnvilBlock extends ItemMultiTexture {
    public ItemAnvilBlock(Block par0) {
        super(par0, par0, new String[]{"intact", "slightlyDamaged", "veryDamaged"});
    }

    @Override
    public int getMetadata(int par0) {
        return par0 << 2;
    }
}
