package net.minecraft.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemFirework extends Item {
    @Override
    public boolean onItemUse(
        ItemStack par0,
        EntityPlayer par1,
        World par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (!par2.isRemote) {
            EntityFireworkRocket var9 = new EntityFireworkRocket(
                par2, par3.getX() + par5, par3.getY() + par6, par3.getZ() + par7, par0
            );
            par2.spawnEntityInWorld(var9);
            if (!par1.capabilities.isCreativeMode) {
                par0.stackSize--;
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        if (par0.hasTagCompound()) {
            NBTTagCompound var5 = par0.getTagCompound().getCompoundTag("Fireworks");
            if (var5 != null) {
                if (var5.hasKey("Flight", 99)) {
                    par2.add(StatCollector.translateToLocal("item.fireworks.flight") + " " + var5.getByte("Flight"));
                }

                NBTTagList var6 = var5.getTagList("Explosions", 10);
                if (var6 != null && var6.tagCount() > 0) {
                    for (int var7 = 0; var7 < var6.tagCount(); var7++) {
                        NBTTagCompound var8 = var6.getCompoundTagAt(var7);
                        ArrayList var9 = Lists.newArrayList();
                        ItemFireworkCharge.addExplosionInfo(var8, var9);
                        if (var9.size() > 0) {
                            for (int var10 = 1; var10 < var9.size(); var10++) {
                                var9.set(var10, "  " + (String)var9.get(var10));
                            }

                            par2.addAll(var9);
                        }
                    }
                }
            }
        }
    }
}
