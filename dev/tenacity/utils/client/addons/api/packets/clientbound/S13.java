package dev.tenacity.utils.client.addons.api.packets.clientbound;

import net.minecraft.network.play.server.S13PacketDestroyEntities;

public class S13 extends SPacket {

    public int[] entityIDs;

    public S13(S13PacketDestroyEntities packet) {
        super(packet);
        this.entityIDs = packet.getEntityIDs();
    }

    public S13(int... ids) {
        super(new S13PacketDestroyEntities(ids));
        this.entityIDs = ids;
    }
}
