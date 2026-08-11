package dev.tenacity.event.impl.network;

import dev.tenacity.event.impl.network.PacketEvent;
import net.minecraft.network.Packet;

public class SendPacketEvent extends PacketEvent {
    public SendPacketEvent(Packet<?> par0) {
        super(par0);
    }
}
