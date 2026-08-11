package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0FPacketConfirmTransaction implements Packet<INetHandlerPlayServer> {
    private int windowId;
    private short uid;
    private boolean accepted;

    public C0FPacketConfirmTransaction() {
    }

    public C0FPacketConfirmTransaction(int par0, short par1, boolean par2) {
        this.windowId = par0;
        this.uid = par1;
        this.accepted = par2;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processConfirmTransaction(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readByte();
        this.uid = par0.readShort();
        this.accepted = par0.readByte() != 0;
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeShort(this.uid);
        par0.writeByte(this.accepted ? 1 : 0);
    }

    public int getWindowId() {
        return this.windowId;
    }

    public short getUid() {
        return this.uid;
    }

    public void setWindowId(int par0) {
        this.windowId = par0;
    }

    public void setUid(short par0) {
        this.uid = par0;
    }

    @Override
    public int getID() {
        return 5;
    }
}
