package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;

public class ItemMultiTexture extends ItemBlock {
    protected final Block theBlock;
    protected final Function<ItemStack, String> nameFunction;

    public ItemMultiTexture(Block par0, Block par1, Function<ItemStack, String> par2) {
        super(par0);
        this.theBlock = par1;
        this.nameFunction = par2;
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }

    public ItemMultiTexture(Block par0, Block par1, String[] par2) {
        this(par0, par1, new Function<ItemStack, String>() {
            public String apply(ItemStack par0) {
                int var2 = par0.getMetadata();
                if (var2 < 0 || var2 >= par2.length) {
                    var2 = 0;
                }

                return par2[var2];
            }
        });
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return super.getUnlocalizedName() + "." + (String)this.nameFunction.apply(par0);
    }
}
