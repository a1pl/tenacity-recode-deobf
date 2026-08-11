package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S19PacketEntityStatus implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private byte logicOpcode;

    public S19PacketEntityStatus() {
    }

    public S19PacketEntityStatus(Entity par0, byte par1) {
        this.entityId = par0.getEntityId();
        this.logicOpcode = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readInt();
        this.logicOpcode = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.entityId);
        par0.writeByte(this.logicOpcode);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityStatus(this);
    }

    public Entity getEntity(World par0) {
        return par0 == null ? null : par0.getEntityByID(this.entityId);
    }

    public byte getOpCode() {
        return this.logicOpcode;
    }

    public int getEntityId() {
        return this.entityId;
    }
}
