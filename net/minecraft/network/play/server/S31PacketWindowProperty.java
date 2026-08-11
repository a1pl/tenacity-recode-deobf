package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S31PacketWindowProperty implements Packet<INetHandlerPlayClient> {
    private int windowId;
    private int varIndex;
    private int varValue;

    public S31PacketWindowProperty() {
    }

    public S31PacketWindowProperty(int par0, int par1, int par2) {
        this.windowId = par0;
        this.varIndex = par1;
        this.varValue = par2;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleWindowProperty(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readUnsignedByte();
        this.varIndex = par0.readShort();
        this.varValue = par0.readShort();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeShort(this.varIndex);
        par0.writeShort(this.varValue);
    }

    public int getWindowId() {
        return this.windowId;
    }

    public int getVarIndex() {
        return this.varIndex;
    }

    public int getVarValue() {
        return this.varValue;
    }
}
