package net.minecraft.world.storage;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;

public interface IPlayerFileData {
    void writePlayerData(EntityPlayer par0);

    NBTTagCompound readPlayerData(EntityPlayer par0);

    String[] getAvailablePlayerDat();
}
