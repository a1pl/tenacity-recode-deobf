package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1BPacketEntityAttach implements Packet<INetHandlerPlayClient> {
    private int leash;
    private int entityId;
    private int vehicleEntityId;

    public S1BPacketEntityAttach() {
    }

    public S1BPacketEntityAttach(int par0, Entity par1, Entity par2) {
        this.leash = par0;
        this.entityId = par1.getEntityId();
        this.vehicleEntityId = par2 != null ? par2.getEntityId() : -1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readInt();
        this.vehicleEntityId = par0.readInt();
        this.leash = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.entityId);
        par0.writeInt(this.vehicleEntityId);
        par0.writeByte(this.leash);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityAttach(this);
    }

    public int getLeash() {
        return this.leash;
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getVehicleEntityId() {
        return this.vehicleEntityId;
    }
}
