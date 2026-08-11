package net.minecraft.item;

import net.minecraft.block.Block;

public class ItemColored extends ItemBlock {
    private final Block coloredBlock;
    private String[] subtypeNames;

    public ItemColored(Block par0, boolean par1) {
        super(par0);
        this.coloredBlock = par0;
        if (par1) {
            this.setMaxDamage(0);
            this.setHasSubtypes(true);
        }
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        return this.coloredBlock.getRenderColor(this.coloredBlock.getStateFromMeta(par0.getMetadata()));
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }

    public ItemColored setSubtypeNames(String[] par0) {
        this.subtypeNames = par0;
        return this;
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        if (this.subtypeNames == null) {
            return super.getUnlocalizedName(par0);
        }

        int var2 = par0.getMetadata();
        return var2 >= 0 && var2 < this.subtypeNames.length
            ? super.getUnlocalizedName(par0) + "." + this.subtypeNames[var2]
            : super.getUnlocalizedName(par0);
    }
}
