package dev.tenacity.utils.client.addons.api.packets.clientbound;

import net.minecraft.network.Packet;

import java.util.Objects;

public class SPacket {

    public String name;
    public Packet<?> packet;

    public SPacket(Packet<?> packet) {
        this.packet = packet;
        this.name = packet.getClass().getSimpleName();
    }

    @Override
    public int hashCode() {
        return packet.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof SPacket) {
            return Objects.equals(((SPacket) obj).packet, packet);
        }
        if (obj instanceof Packet) {
            return Objects.equals(packet, obj);
        }
        return false;
    }
}
