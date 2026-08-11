package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C17PacketCustomPayload implements Packet<INetHandlerPlayServer> {
    private String channel;
    private PacketBuffer data;

    public C17PacketCustomPayload() {
    }

    public C17PacketCustomPayload(String par0, PacketBuffer par1) {
        this.channel = par0;
        this.data = par1;
        if (par1.writerIndex() > 32767) {
            throw new IllegalArgumentException("Payload may not be larger than 32767 bytes");
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.channel = par0.readStringFromBuffer(20);
        int var2 = par0.readableBytes();
        if (var2 >= 0 && var2 <= 32767) {
            this.data = new PacketBuffer(par0.readBytes(var2));
        } else {
            throw new IOException("Payload may not be larger than 32767 bytes");
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.channel);
        par0.writeBytes(this.data);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processVanilla250Packet(this);
        if (this.data != null) {
            if (this.data.refCnt() > 0) {
                this.data.release();
            }

            this.data = null;
        }
    }

    public String getChannelName() {
        return this.channel;
    }

    public PacketBuffer getBufferData() {
        return this.data;
    }

    @Override
    public int getID() {
        return 23;
    }
}
