package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S49PacketUpdateEntityNBT implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private NBTTagCompound tagCompound;

    public S49PacketUpdateEntityNBT() {
    }

    public S49PacketUpdateEntityNBT(int par0, NBTTagCompound par1) {
        this.entityId = par0;
        this.tagCompound = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.tagCompound = par0.readNBTTagCompoundFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeNBTTagCompoundToBuffer(this.tagCompound);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityNBT(this);
    }

    public NBTTagCompound getTagCompound() {
        return this.tagCompound;
    }

    public Entity getEntity(World par0) {
        return par0 == null ? null : par0.getEntityByID(this.entityId);
    }
}
