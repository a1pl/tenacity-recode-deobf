package dev.tenacity;

import net.minecraft.network.Packet;

public class C373 extends C121 {
    private Packet<?> f2327;

    public C373(Packet<?> par0) {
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
