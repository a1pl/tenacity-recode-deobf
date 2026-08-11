package net.minecraft.item;

import net.minecraft.block.Block;

public class ItemPiston extends ItemBlock {
    public ItemPiston(Block par0) {
        super(par0);
    }

    @Override
    public int getMetadata(int par0) {
        return 7;
    }
}
