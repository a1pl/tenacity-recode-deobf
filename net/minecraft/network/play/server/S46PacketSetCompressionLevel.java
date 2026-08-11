package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S46PacketSetCompressionLevel implements Packet<INetHandlerPlayClient> {
    private int threshold;

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.threshold = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.threshold);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSetCompressionLevel(this);
    }

    public int getThreshold() {
        return this.threshold;
    }
}
