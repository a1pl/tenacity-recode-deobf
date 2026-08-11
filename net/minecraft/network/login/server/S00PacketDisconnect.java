package net.minecraft.network.login.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.util.IChatComponent;

public class S00PacketDisconnect implements Packet<INetHandlerLoginClient> {
    private IChatComponent reason;

    public S00PacketDisconnect() {
    }

    public S00PacketDisconnect(IChatComponent par0) {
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

    public void processPacket(INetHandlerLoginClient par0) {
        par0.handleDisconnect(this);
    }

    public IChatComponent func_149603_c() {
        return this.reason;
    }
}
