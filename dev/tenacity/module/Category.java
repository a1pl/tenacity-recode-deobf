package dev.tenacity.module;

import net.minecraft.network.play.client.C16PacketClientStatus;

public class Category extends CPacket {

    public String status;

    public Category(String status) {
        super(null);
        this.status = status;
    }

    public Category(C16PacketClientStatus packet) {
        super(packet);
        this.status = packet.getStatus().name();
    }

    @Override
    public C16PacketClientStatus convert() {
        return new C16PacketClientStatus(C16PacketClientStatus.EnumState.valueOf(this.status));
    }
}
