package net.minecraft.network;

import java.io.IOException;

public interface Packet<T extends INetHandler> {
    void readPacketData(PacketBuffer par0) throws IOException;

    void writePacketData(PacketBuffer par0) throws IOException;

    void processPacket(T par0);

    default int getID() {
        return 99;
    }
}
