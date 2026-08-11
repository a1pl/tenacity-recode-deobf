package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0DPacketCloseWindow implements Packet<INetHandlerPlayServer> {
    private int windowId;

    public C0DPacketCloseWindow() {
    }

    public C0DPacketCloseWindow(int par0) {
        this.windowId = par0;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processCloseWindow(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
    }

    public int getWindowId() {
        return this.windowId;
    }

    @Override
    public int getID() {
        return 3;
    }
}
