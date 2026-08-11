package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0APacketAnimation implements Packet<INetHandlerPlayServer> {
    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.handleAnimation(this);
    }

    @Override
    public int getID() {
        return 0;
    }
}
