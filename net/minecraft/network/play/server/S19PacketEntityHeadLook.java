package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S19PacketEntityHeadLook implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private byte yaw;

    public S19PacketEntityHeadLook() {
    }

    public S19PacketEntityHeadLook(Entity par0, byte par1) {
        this.entityId = par0.getEntityId();
        this.yaw = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.yaw = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.yaw);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityHeadLook(this);
    }

    public Entity getEntity(World par0) {
        return par0 == null ? null : par0.getEntityByID(this.entityId);
    }

    public byte getYaw() {
        return this.yaw;
    }
}
