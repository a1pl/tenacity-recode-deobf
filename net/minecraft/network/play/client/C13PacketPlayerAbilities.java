package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C13PacketPlayerAbilities implements Packet<INetHandlerPlayServer> {
    private boolean invulnerable;
    private boolean flying;
    private boolean allowFlying;
    private boolean creativeMode;
    private float flySpeed;
    private float walkSpeed;

    public C13PacketPlayerAbilities() {
    }

    public C13PacketPlayerAbilities(PlayerCapabilities par0) {
        this.setInvulnerable(par0.disableDamage);
        this.setFlying(par0.isFlying);
        this.setAllowFlying(par0.allowFlying);
        this.setCreativeMode(par0.isCreativeMode);
        this.setFlySpeed(par0.getFlySpeed());
        this.setWalkSpeed(par0.getWalkSpeed());
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        byte var2 = par0.readByte();
        this.setInvulnerable((var2 & 1) > 0);
        this.setFlying((var2 & 2) > 0);
        this.setAllowFlying((var2 & 4) > 0);
        this.setCreativeMode((var2 & 8) > 0);
        this.setFlySpeed(par0.readFloat());
        this.setWalkSpeed(par0.readFloat());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        byte var2 = 0;
        if (this.isInvulnerable()) {
            var2 = (byte)(var2 | 1);
        }

        if (this.isFlying()) {
            var2 = (byte)(var2 | 2);
        }

        if (this.isAllowFlying()) {
            var2 = (byte)(var2 | 4);
        }

        if (this.isCreativeMode()) {
            var2 = (byte)(var2 | 8);
        }

        par0.writeByte(var2);
        par0.writeFloat(this.flySpeed);
        par0.writeFloat(this.walkSpeed);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processPlayerAbilities(this);
    }

    public boolean isInvulnerable() {
        return this.invulnerable;
    }

    public void setInvulnerable(boolean par0) {
        this.invulnerable = par0;
    }

    public boolean isFlying() {
        return this.flying;
    }

    public void setFlying(boolean par0) {
        this.flying = par0;
    }

    public boolean isAllowFlying() {
        return this.allowFlying;
    }

    public void setAllowFlying(boolean par0) {
        this.allowFlying = par0;
    }

    public boolean isCreativeMode() {
        return this.creativeMode;
    }

    public void setCreativeMode(boolean par0) {
        this.creativeMode = par0;
    }

    public void setFlySpeed(float par0) {
        this.flySpeed = par0;
    }

    public void setWalkSpeed(float par0) {
        this.walkSpeed = par0;
    }

    @Override
    public int getID() {
        return 19;
    }
}
