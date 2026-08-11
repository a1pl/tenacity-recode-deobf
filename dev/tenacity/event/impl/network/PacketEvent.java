package dev.tenacity.event.impl.network;


import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.network.Packet;

public class PacketEvent extends CancellableEvent {
    private Packet<?> f2327;

    public PacketEvent(Packet<?> par0) {
        this.f2327 = par0;
    }

    public Packet<?> getPacket() {
        return this.f2327;
    }

    public void setPacket(Packet<?> par0) {
        this.f2327 = par0;
    }

    public int getPacketID() {
        return this.getPacket().getID();
    }
}
