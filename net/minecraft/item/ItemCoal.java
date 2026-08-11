package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;

public class ItemCoal extends Item {
    public ItemCoal() {
        this.setHasSubtypes(true);
        this.setMaxDamage(0);
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return par0.getMetadata() == 1 ? "item.charcoal" : "item.coal";
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, 0));
        par2.add(new ItemStack(par0, 1, 1));
    }
}
