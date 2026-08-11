package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S48PacketResourcePackSend implements Packet<INetHandlerPlayClient> {
    private String url;
    private String hash;

    public S48PacketResourcePackSend() {
    }

    public S48PacketResourcePackSend(String par0, String par1) {
        this.url = par0;
        this.hash = par1;
        if (par1.length() > 40) {
            throw new IllegalArgumentException("Hash is too long (max 40, was " + par1.length() + ")");
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.url = par0.readStringFromBuffer(32767);
        this.hash = par0.readStringFromBuffer(40);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.url);
        par0.writeString(this.hash);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleResourcePack(this);
    }

    public String getURL() {
        return this.url;
    }

    public String getHash() {
        return this.hash;
    }
}
