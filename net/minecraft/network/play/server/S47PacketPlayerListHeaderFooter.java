package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S47PacketPlayerListHeaderFooter implements Packet<INetHandlerPlayClient> {
    private IChatComponent header;
    private IChatComponent footer;

    public S47PacketPlayerListHeaderFooter() {
    }

    public S47PacketPlayerListHeaderFooter(IChatComponent par0) {
        this.header = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.header = par0.readChatComponent();
        this.footer = par0.readChatComponent();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeChatComponent(this.header);
        par0.writeChatComponent(this.footer);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handlePlayerListHeaderFooter(this);
    }

    public IChatComponent getHeader() {
        return this.header;
    }

    public IChatComponent getFooter() {
        return this.footer;
    }
}
