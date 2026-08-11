package dev.tenacity.utils.client.addons.api.packets.serverbound;

import net.minecraft.network.Packet;

import java.util.Objects;

public class CPacket {

    public String name;
    public Packet<?> packet;

    public CPacket(Packet<?> packet) {
        if (packet == null) {
            return;
        }
        this.packet = packet;
        this.name = packet.getClass().getSimpleName();
    }

    public Packet<?> convert() {
        return packet;
    }

    @Override
    public int hashCode() {
        return packet.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CPacket) {
            return Objects.equals(((CPacket) obj).packet, packet);
        }
        if (obj instanceof Packet) {
            return Objects.equals(packet, obj);
        }
        return false;
    }
}
