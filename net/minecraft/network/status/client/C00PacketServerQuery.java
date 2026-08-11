package net.minecraft.network.status.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusServer;

public class C00PacketServerQuery implements Packet<INetHandlerStatusServer> {
    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
    }

    public void processPacket(INetHandlerStatusServer par0) {
        par0.processServerQuery(this);
    }

    @Override
    public int getID() {
        return 2;
    }
}
