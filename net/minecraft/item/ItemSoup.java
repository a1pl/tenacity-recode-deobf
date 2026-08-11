package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ItemSoup extends ItemFood {
    public ItemSoup(int par0) {
        super(par0, false);
        this.setMaxStackSize(1);
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack par0, World par1, EntityPlayer par2) {
        super.onItemUseFinish(par0, par1, par2);
        return new ItemStack(Items.bowl);
    }
}
