package dev.tenacity.event.impl.network;

import dev.tenacity.event.impl.network.PacketEvent;
import net.minecraft.network.Packet;

public class ReceivePacketEvent extends PacketEvent {
    public ReceivePacketEvent(Packet<?> par0) {
        super(par0);
    }
}
