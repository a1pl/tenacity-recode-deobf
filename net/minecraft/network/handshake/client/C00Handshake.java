package net.minecraft.network.handshake.client;

import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.handshake.INetHandlerHandshakeServer;

public class C00Handshake implements Packet<INetHandlerHandshakeServer> {
    private int protocolVersion;
    private String ip;
    private int port;
    private EnumConnectionState requestedState;

    public C00Handshake() {
    }

    public C00Handshake(int par0, String par1, int par2, EnumConnectionState par3) {
        this.protocolVersion = par0;
        this.ip = par1;
        this.port = par2;
        this.requestedState = par3;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.protocolVersion = par0.readVarIntFromBuffer();
        this.ip = par0.readStringFromBuffer(255);
        this.port = par0.readUnsignedShort();
        this.requestedState = EnumConnectionState.getById(par0.readVarIntFromBuffer());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.protocolVersion);
        par0.writeString(this.ip);
        par0.writeShort(this.port);
        par0.writeVarIntToBuffer(this.requestedState.getId());
    }

    public void processPacket(INetHandlerHandshakeServer par0) {
        par0.processHandshake(this);
    }

    public EnumConnectionState getRequestedState() {
        return this.requestedState;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    @Override
    public int getID() {
        return 0;
    }
}
