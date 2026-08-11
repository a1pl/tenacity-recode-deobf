package net.minecraft.item;

import net.minecraft.block.BlockLeaves;

public class ItemLeaves extends ItemBlock {
    private final BlockLeaves leaves;

    public ItemLeaves(BlockLeaves par0) {
        super(par0);
        this.leaves = par0;
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int par0) {
        return par0 | 4;
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        return this.leaves.getRenderColor(this.leaves.getStateFromMeta(par0.getMetadata()));
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return super.getUnlocalizedName() + "." + this.leaves.getWoodType(par0.getMetadata()).getUnlocalizedName();
    }
}
