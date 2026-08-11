package net.minecraft.item;

import net.minecraft.block.Block;

public class ItemCloth extends ItemBlock {
    public ItemCloth(Block par0) {
        super(par0);
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return super.getUnlocalizedName() + "." + EnumDyeColor.byMetadata(par0.getMetadata()).getUnlocalizedName();
    }
}
