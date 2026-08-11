package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S0BPacketAnimation implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private int type;

    public S0BPacketAnimation() {
    }

    public S0BPacketAnimation(Entity par0, int par1) {
        this.entityId = par0.getEntityId();
        this.type = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.type = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.type);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleAnimation(this);
    }

    public int getEntityID() {
        return this.entityId;
    }

    public int getAnimationType() {
        return this.type;
    }
}
