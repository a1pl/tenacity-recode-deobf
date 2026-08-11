package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemWritableBook extends Item {
    public ItemWritableBook() {
        this.setMaxStackSize(1);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        par2.displayGUIBook(par0);
        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }

    public static boolean isNBTValid(NBTTagCompound par0) {
        if (par0 == null) {
            return false;
        }

        if (!par0.hasKey("pages", 9)) {
            return false;
        }

        NBTTagList var1 = par0.getTagList("pages", 8);

        for (int var2 = 0; var2 < var1.tagCount(); var2++) {
            String var3 = var1.getStringTagAt(var2);
            if (var3 == null) {
                return false;
            }

            if (var3.length() > 32767) {
                return false;
            }
        }

        return true;
    }
}
