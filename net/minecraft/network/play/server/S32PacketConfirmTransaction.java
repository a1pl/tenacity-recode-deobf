package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S32PacketConfirmTransaction implements Packet<INetHandlerPlayClient> {
    private int windowId;
    private short actionNumber;
    private boolean field_148893_c;

    public S32PacketConfirmTransaction() {
    }

    public S32PacketConfirmTransaction(int par0, short par1, boolean par2) {
        this.windowId = par0;
        this.actionNumber = par1;
        this.field_148893_c = par2;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleConfirmTransaction(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readUnsignedByte();
        this.actionNumber = par0.readShort();
        this.field_148893_c = par0.readBoolean();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeShort(this.actionNumber);
        par0.writeBoolean(this.field_148893_c);
    }

    public int getWindowId() {
        return this.windowId;
    }

    public short getActionNumber() {
        return this.actionNumber;
    }

    public boolean func_148888_e() {
        return this.field_148893_c;
    }

    public void setActionNumber(short par0) {
        this.actionNumber = par0;
    }

    @Override
    public int getID() {
        return 35;
    }
}
