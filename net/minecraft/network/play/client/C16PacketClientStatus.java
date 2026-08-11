package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C16PacketClientStatus implements Packet<INetHandlerPlayServer> {
    private C16PacketClientStatus.EnumState status;

    public C16PacketClientStatus() {
    }

    public C16PacketClientStatus(C16PacketClientStatus.EnumState par0) {
        this.status = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.status = par0.readEnumValue(C16PacketClientStatus.EnumState.class);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.status);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processClientStatus(this);
    }

    public C16PacketClientStatus.EnumState getStatus() {
        return this.status;
    }

    @Override
    public int getID() {
        return 22;
    }

    public enum EnumState {
        PERFORM_RESPAWN(0),
        REQUEST_STATS(1),
        OPEN_INVENTORY_ACHIEVEMENT(2);

        private final int id;

        EnumState(int par2) {
            this.id = par2;
        }

        public int getId() {
            return this.id;
        }
    }
}
