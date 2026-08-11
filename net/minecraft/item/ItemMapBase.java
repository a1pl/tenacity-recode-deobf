package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class ItemMapBase extends Item {
    @Override
    public boolean isMap() {
        return true;
    }

    public Packet createMapDataPacket(ItemStack par0, World par1, EntityPlayer par2) {
        return null;
    }
}
