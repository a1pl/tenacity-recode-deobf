package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S13PacketDestroyEntities implements Packet<INetHandlerPlayClient> {
    private int[] entityIDs;

    public S13PacketDestroyEntities() {
    }

    public S13PacketDestroyEntities(int... par0) {
        this.entityIDs = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityIDs = new int[par0.readVarIntFromBuffer()];

        for (int var2 = 0; var2 < this.entityIDs.length; var2++) {
            this.entityIDs[var2] = par0.readVarIntFromBuffer();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityIDs.length);

        for (int var2 = 0; var2 < this.entityIDs.length; var2++) {
            par0.writeVarIntToBuffer(this.entityIDs[var2]);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleDestroyEntities(this);
    }

    public int[] getEntityIDs() {
        return this.entityIDs;
    }
}
