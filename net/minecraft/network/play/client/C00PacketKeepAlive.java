package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C00PacketKeepAlive implements Packet<INetHandlerPlayServer> {
    private int key;

    public C00PacketKeepAlive() {
    }

    public C00PacketKeepAlive(int par0) {
        this.key = par0;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processKeepAlive(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.key = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.key);
    }

    public int getKey() {
        return this.key;
    }

    public void setKey(int par0) {
        this.key = par0;
    }

    @Override
    public int getID() {
        return 6;
    }
}
