package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S18PacketEntityTeleport implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private int posX;
    private int posY;
    private int posZ;
    private byte yaw;
    private byte pitch;
    private boolean onGround;

    public S18PacketEntityTeleport() {
    }

    public S18PacketEntityTeleport(Entity par0) {
        this.entityId = par0.getEntityId();
        this.posX = MathHelper.floor_double(par0.posX * 32.0);
        this.posY = MathHelper.floor_double(par0.posY * 32.0);
        this.posZ = MathHelper.floor_double(par0.posZ * 32.0);
        this.yaw = (byte)(par0.rotationYaw * 256.0F / 360.0F);
        this.pitch = (byte)(par0.rotationPitch * 256.0F / 360.0F);
        this.onGround = par0.onGround;
    }

    public S18PacketEntityTeleport(int par0, int par1, int par2, int par3, byte par4, byte par5, boolean par6) {
        this.entityId = par0;
        this.posX = par1;
        this.posY = par2;
        this.posZ = par3;
        this.yaw = par4;
        this.pitch = par5;
        this.onGround = par6;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.posX = par0.readInt();
        this.posY = par0.readInt();
        this.posZ = par0.readInt();
        this.yaw = par0.readByte();
        this.pitch = par0.readByte();
        this.onGround = par0.readBoolean();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeInt(this.posX);
        par0.writeInt(this.posY);
        par0.writeInt(this.posZ);
        par0.writeByte(this.yaw);
        par0.writeByte(this.pitch);
        par0.writeBoolean(this.onGround);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityTeleport(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getX() {
        return this.posX;
    }

    public int getY() {
        return this.posY;
    }

    public int getZ() {
        return this.posZ;
    }

    public byte getYaw() {
        return this.yaw;
    }

    public byte getPitch() {
        return this.pitch;
    }

    public boolean getOnGround() {
        return this.onGround;
    }
}
