package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C01PacketChatMessage implements Packet<INetHandlerPlayServer> {
    private String message;

    public C01PacketChatMessage() {
    }

    public C01PacketChatMessage(String par0) {
        if (par0.length() > 100) {
            par0 = par0.substring(0, 100);
        }

        this.message = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.message = par0.readStringFromBuffer(100);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.message);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processChatMessage(this);
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public int getID() {
        return 7;
    }
}
