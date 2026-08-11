package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S40PacketDisconnect implements Packet<INetHandlerPlayClient> {
    private IChatComponent reason;

    public S40PacketDisconnect() {
    }

    public S40PacketDisconnect(IChatComponent par0) {
        this.reason = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.reason = par0.readChatComponent();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeChatComponent(this.reason);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleDisconnect(this);
    }

    public IChatComponent getReason() {
        return this.reason;
    }
}
