package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S3APacketTabComplete implements Packet<INetHandlerPlayClient> {
    private String[] matches;

    public S3APacketTabComplete() {
    }

    public S3APacketTabComplete(String[] par0) {
        this.matches = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.matches = new String[par0.readVarIntFromBuffer()];

        for (int var2 = 0; var2 < this.matches.length; var2++) {
            this.matches[var2] = par0.readStringFromBuffer(32767);
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.matches.length);

        for (String var5 : this.matches) {
            par0.writeString(var5);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleTabComplete(this);
    }

    public String[] func_149630_c() {
        return this.matches;
    }
}
