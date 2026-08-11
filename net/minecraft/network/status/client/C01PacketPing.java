package net.minecraft.network.status.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.status.INetHandlerStatusServer;

public class C01PacketPing implements Packet<INetHandlerStatusServer> {
    private long clientTime;

    public C01PacketPing() {
    }

    public C01PacketPing(long par0) {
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

    public void processPacket(INetHandlerStatusServer par0) {
        par0.processPing(this);
    }

    public long getClientTime() {
        return this.clientTime;
    }

    @Override
    public int getID() {
        return 3;
    }
}
