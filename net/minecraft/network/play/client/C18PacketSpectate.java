package net.minecraft.network.play.client;

import java.io.IOException;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.world.WorldServer;

public class C18PacketSpectate implements Packet<INetHandlerPlayServer> {
    private UUID id;

    public C18PacketSpectate() {
    }

    public C18PacketSpectate(UUID par0) {
        this.id = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.id = par0.readUuid();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeUuid(this.id);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.handleSpectate(this);
    }

    public Entity getEntity(WorldServer par0) {
        return par0.getEntityFromUuid(this.id);
    }

    @Override
    public int getID() {
        return 24;
    }
}
