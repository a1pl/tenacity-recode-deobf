package dev.tenacity.utils.client.addons.api.packets.clientbound;

import net.minecraft.network.play.server.S18PacketEntityTeleport;

public class S18 extends SPacket {

    public int entityId;
    public int posX;
    public int posY;
    public int posZ;
    public byte yaw;
    public byte pitch;
    public boolean onGround;

    public S18(S18PacketEntityTeleport packet) {
        super(packet);
        this.entityId = packet.getEntityId();
        this.posX = packet.getX();
        this.posY = packet.getY();
        this.posZ = packet.getZ();
        this.yaw = packet.getYaw();
        this.pitch = packet.getPitch();
        this.onGround = packet.getOnGround();
    }

    public S18(int entityId, int posX, int posY, int posZ, byte yaw, byte pitch, boolean onGround) {
        super(new S18PacketEntityTeleport(entityId, posX, posY, posZ, yaw, pitch, onGround));
        this.entityId = entityId;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
    }
}
