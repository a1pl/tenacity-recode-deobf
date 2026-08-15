package dev.tenacity.utils.client.addons.api.packets.serverbound;

import net.minecraft.network.play.client.C16PacketClientStatus;

public class C16 extends CPacket {

    public String status;

    public C16(String status) {
        super(null);
        this.status = status;
    }

    public C16(C16PacketClientStatus packet) {
        super(packet);
        this.status = packet.getStatus().name();
    }

    @Override
    public C16PacketClientStatus convert() {
        return new C16PacketClientStatus(C16PacketClientStatus.EnumState.valueOf(this.status));
    }
}
