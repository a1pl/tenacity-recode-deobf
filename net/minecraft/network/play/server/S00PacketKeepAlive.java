package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S00PacketKeepAlive implements Packet<INetHandlerPlayClient> {
    private int id;

    public S00PacketKeepAlive() {
    }

    public S00PacketKeepAlive(int par0) {
        this.id = par0;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleKeepAlive(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.id = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.id);
    }

    public int func_149134_c() {
        return this.id;
    }

    @Override
    public int getID() {
        return 26;
    }
}
