package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.World;

public class S14PacketEntity implements Packet<INetHandlerPlayClient> {
    protected int entityId;
    protected byte posX;
    protected byte posY;
    protected byte posZ;
    protected byte yaw;
    protected byte pitch;
    protected boolean onGround;
    protected boolean field_149069_g;

    public S14PacketEntity() {
    }

    public S14PacketEntity(int par0) {
        this.entityId = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityMovement(this);
    }

    @Override
    public String toString() {
        return "Entity_" + super.toString();
    }

    public Entity getEntity(World par0) {
        return par0 == null ? null : par0.getEntityByID(this.entityId);
    }

    public byte func_149062_c() {
        return this.posX;
    }

    public byte func_149061_d() {
        return this.posY;
    }

    public byte func_149064_e() {
        return this.posZ;
    }

    public byte func_149066_f() {
        return this.yaw;
    }

    public byte func_149063_g() {
        return this.pitch;
    }

    public boolean func_149060_h() {
        return this.field_149069_g;
    }

    public boolean getOnGround() {
        return this.onGround;
    }

    public static class S15PacketEntityRelMove extends S14PacketEntity {
        public S15PacketEntityRelMove() {
        }

        public S15PacketEntityRelMove(int par0, byte par1, byte par2, byte par3, boolean par4) {
            super(par0);
            this.posX = par1;
            this.posY = par2;
            this.posZ = par3;
            this.onGround = par4;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            super.readPacketData(par0);
            this.posX = par0.readByte();
            this.posY = par0.readByte();
            this.posZ = par0.readByte();
            this.onGround = par0.readBoolean();
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            super.writePacketData(par0);
            par0.writeByte(this.posX);
            par0.writeByte(this.posY);
            par0.writeByte(this.posZ);
            par0.writeBoolean(this.onGround);
        }
    }

    public static class S16PacketEntityLook extends S14PacketEntity {
        public S16PacketEntityLook() {
            this.field_149069_g = true;
        }

        public S16PacketEntityLook(int par0, byte par1, byte par2, boolean par3) {
            super(par0);
            this.yaw = par1;
            this.pitch = par2;
            this.field_149069_g = true;
            this.onGround = par3;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            super.readPacketData(par0);
            this.yaw = par0.readByte();
            this.pitch = par0.readByte();
            this.onGround = par0.readBoolean();
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            super.writePacketData(par0);
            par0.writeByte(this.yaw);
            par0.writeByte(this.pitch);
            par0.writeBoolean(this.onGround);
        }
    }

    public static class S17PacketEntityLookMove extends S14PacketEntity {
        public S17PacketEntityLookMove() {
            this.field_149069_g = true;
        }

        public S17PacketEntityLookMove(int par0, byte par1, byte par2, byte par3, byte par4, byte par5, boolean par6) {
            super(par0);
            this.posX = par1;
            this.posY = par2;
            this.posZ = par3;
            this.yaw = par4;
            this.pitch = par5;
            this.onGround = par6;
            this.field_149069_g = true;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            super.readPacketData(par0);
            this.posX = par0.readByte();
            this.posY = par0.readByte();
            this.posZ = par0.readByte();
            this.yaw = par0.readByte();
            this.pitch = par0.readByte();
            this.onGround = par0.readBoolean();
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            super.writePacketData(par0);
            par0.writeByte(this.posX);
            par0.writeByte(this.posY);
            par0.writeByte(this.posZ);
            par0.writeByte(this.yaw);
            par0.writeByte(this.pitch);
            par0.writeBoolean(this.onGround);
        }
    }
}
