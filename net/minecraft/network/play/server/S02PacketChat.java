package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S02PacketChat implements Packet<INetHandlerPlayClient> {
    private IChatComponent chatComponent;
    private byte type;

    public S02PacketChat() {
    }

    public S02PacketChat(IChatComponent par0) {
        this(par0, (byte)1);
    }

    public S02PacketChat(IChatComponent par0, byte par1) {
        this.chatComponent = par0;
        this.type = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.chatComponent = par0.readChatComponent();
        this.type = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeChatComponent(this.chatComponent);
        par0.writeByte(this.type);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleChat(this);
    }

    public IChatComponent getChatComponent() {
        return this.chatComponent;
    }

    public boolean isChat() {
        return this.type == 1 || this.type == 2;
    }

    public byte getType() {
        return this.type;
    }
}
