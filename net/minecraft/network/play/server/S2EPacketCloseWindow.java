package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S2EPacketCloseWindow implements Packet<INetHandlerPlayClient> {
    private int windowId;

    public S2EPacketCloseWindow() {
    }

    public S2EPacketCloseWindow(int par0) {
        this.windowId = par0;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        if (!(Minecraft.getMinecraft().currentScreen instanceof GuiChat)) {
            par0.handleCloseWindow(this);
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
    }

    @Override
    public int getID() {
        return 28;
    }
}
