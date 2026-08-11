package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S0DPacketCollectItem implements Packet<INetHandlerPlayClient> {
    private int collectedItemEntityId;
    private int entityId;

    public S0DPacketCollectItem() {
    }

    public S0DPacketCollectItem(int par0, int par1) {
        this.collectedItemEntityId = par0;
        this.entityId = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.collectedItemEntityId = par0.readVarIntFromBuffer();
        this.entityId = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.collectedItemEntityId);
        par0.writeVarIntToBuffer(this.entityId);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleCollectItem(this);
    }

    public int getCollectedItemEntityID() {
        return this.collectedItemEntityId;
    }

    public int getEntityID() {
        return this.entityId;
    }
}
