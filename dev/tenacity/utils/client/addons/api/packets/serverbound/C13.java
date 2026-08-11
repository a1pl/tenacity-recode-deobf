package dev.tenacity.utils.client.addons.api.packets.serverbound;

import net.minecraft.network.play.client.C13PacketPlayerAbilities;

public class C13 extends CPacket {

    public boolean invulnerable;
    public boolean flying;
    public boolean allowFlying;
    public boolean creativeMode;
    public float flySpeed;
    public float walkSpeed;

    public C13(boolean invulnerable, boolean flying, boolean allowFlying, boolean creativeMode, float flySpeed, float walkSpeed) {
        super(null);
        this.invulnerable = invulnerable;
        this.flying = flying;
        this.allowFlying = allowFlying;
        this.creativeMode = creativeMode;
        this.flySpeed = flySpeed;
        this.walkSpeed = walkSpeed;
    }

    public C13(C13PacketPlayerAbilities packet) {
        super(packet);
        this.invulnerable = packet.isDisabledDamage();
        this.flying = packet.isFlying();
        this.allowFlying = packet.isAllowFlying();
        this.creativeMode = packet.isCreativeMode();
        this.flySpeed = packet.getFlySpeed();
        this.walkSpeed = packet.getWalkSpeed();
    }

    @Override
    public C13PacketPlayerAbilities convert() {
        return new C13PacketPlayerAbilities(this.flySpeed, this.walkSpeed, this.flying, this.allowFlying, this.creativeMode, this.invulnerable);
    }
}
