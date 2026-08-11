package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S09PacketHeldItemChange implements Packet<INetHandlerPlayClient> {
    private int heldItemHotbarIndex;

    public S09PacketHeldItemChange() {
    }

    public S09PacketHeldItemChange(int par0) {
        this.heldItemHotbarIndex = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.heldItemHotbarIndex = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.heldItemHotbarIndex);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleHeldItemChange(this);
    }

    public int getHeldItemHotbarIndex() {
        return this.heldItemHotbarIndex;
    }

    @Override
    public int getID() {
        return 32;
    }
}
