package net.minecraft.network.status.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusClient;

public class S01PacketPong implements Packet<INetHandlerStatusClient> {
    private long clientTime;

    public S01PacketPong() {
    }

    public S01PacketPong(long par0) {
        this.clientTime = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.clientTime = par0.readLong();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeLong(this.clientTime);
    }

    public void processPacket(INetHandlerStatusClient par0) {
        par0.handlePong(this);
    }
}
