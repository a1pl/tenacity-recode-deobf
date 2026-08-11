package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class ItemEmptyMap extends ItemMapBase {
    protected ItemEmptyMap() {
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        ItemStack var4 = new ItemStack(Items.filled_map, 1, par1.getUniqueDataId("map"));
        String var5 = "map_" + var4.getMetadata();
        MapData var6 = new MapData(var5);
        par1.setItemData(var5, var6);
        var6.scale = 0;
        var6.calculateMapCenter(par2.posX, par2.posZ, var6.scale);
        var6.dimension = (byte)par1.provider.getDimensionId();
        var6.markDirty();
        par0.stackSize--;
        if (par0.stackSize <= 0) {
            return var4;
        }

        if (!par2.inventory.addItemStackToInventory(var4.copy())) {
            par2.dropPlayerItemWithRandomChoice(var4, false);
        }

        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }
}
