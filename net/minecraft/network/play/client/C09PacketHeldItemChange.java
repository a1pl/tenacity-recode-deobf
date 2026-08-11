package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C09PacketHeldItemChange implements Packet<INetHandlerPlayServer> {
    private int slotId;

    public C09PacketHeldItemChange() {
    }

    public C09PacketHeldItemChange(int par0) {
        this.slotId = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.slotId = par0.readShort();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeShort(this.slotId);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processHeldItemChange(this);
    }

    public int getSlotId() {
        return this.slotId;
    }

    @Override
    public int getID() {
        return 15;
    }
}
