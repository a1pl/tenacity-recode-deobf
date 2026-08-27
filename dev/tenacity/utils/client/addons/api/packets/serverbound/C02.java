package dev.tenacity.utils.client.addons.api.packets.serverbound;

import dev.tenacity.utils.client.addons.api.objects.Entity;
import dev.tenacity.utils.client.addons.api.objects.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C02PacketUseEntity;

public class C02 extends CPacket {

    private static final Minecraft mc = Minecraft.getMinecraft();

    public Entity entity;
    public String action;
    public Vec3 hitVec;

    public C02(Entity entity, String action, Vec3 hitVec) {
        super(null);
        this.entity = entity;
        this.action = action;
        this.hitVec = hitVec;
    }

    public C02(C02PacketUseEntity packet) {
        super(packet);
        net.minecraft.entity.Entity target = packet.getEntityFromWorld(mc.theWorld);
        this.entity = target == null ? null : Entity.convert(target);
        this.action = packet.getAction().name();
        if (packet.getHitVec() != null) {
            this.hitVec = new Vec3(packet.getHitVec().xCoord, packet.getHitVec().yCoord, packet.getHitVec().zCoord);
        }
    }

    @Override
    public C02PacketUseEntity convert() {
        C02PacketUseEntity.Action action = C02PacketUseEntity.Action.valueOf(this.action);
        if (this.hitVec != null && action == C02PacketUseEntity.Action.INTERACT_AT) {
            return new C02PacketUseEntity(this.entity.entity, new net.minecraft.util.Vec3(this.hitVec.x, this.hitVec.y, this.hitVec.z));
        }
        return new C02PacketUseEntity(this.entity.entity, action);
    }
}
