package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C03PacketPlayer implements Packet<INetHandlerPlayServer> {
    public double x;
    public double y;
    public double z;
    public float yaw;
    public float pitch;
    public boolean onGround;
    public boolean moving;
    public boolean rotating;

    public C03PacketPlayer() {
    }

    public C03PacketPlayer(boolean par0) {
        this.onGround = par0;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processPlayer(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.onGround = par0.readUnsignedByte() != 0;
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.onGround ? 1 : 0);
    }

    public void setX(double par0) {
        this.x = par0;
    }

    public void setY(double par0) {
        this.y = par0;
    }

    public void setZ(double par0) {
        this.z = par0;
    }

    public void setYaw(float par0) {
        this.yaw = par0;
    }

    public void setPitch(float par0) {
        this.pitch = par0;
    }

    public double getPositionX() {
        return this.x;
    }

    public double getPositionY() {
        return this.y;
    }

    public double getPositionZ() {
        return this.z;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public boolean isOnGround() {
        return this.onGround;
    }

    public boolean isMoving() {
        return this.moving;
    }

    public boolean getRotating() {
        return this.rotating;
    }

    public void setMoving(boolean par0) {
        this.moving = par0;
    }

    public void setOnGround(boolean par0) {
        this.onGround = par0;
    }

    @Override
    public int getID() {
        return 9;
    }

    public static class C04PacketPlayerPosition extends C03PacketPlayer {
        public C04PacketPlayerPosition() {
            this.moving = true;
        }

        public C04PacketPlayerPosition(double par0, double par1, double par2, boolean par3) {
            this.x = par0;
            this.y = par2;
            this.z = par2;
            this.onGround = par3;
            this.moving = true;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            this.x = par0.readDouble();
            this.y = par0.readDouble();
            this.z = par0.readDouble();
            super.readPacketData(par0);
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            par0.writeDouble(this.x);
            par0.writeDouble(this.y);
            par0.writeDouble(this.z);
            super.writePacketData(par0);
        }

        @Override
        public int getID() {
            return 10;
        }
    }

    public static class C05PacketPlayerLook extends C03PacketPlayer {
        public C05PacketPlayerLook() {
            this.rotating = true;
        }

        public C05PacketPlayerLook(float par0, float par1, boolean par2) {
            this.yaw = par0;
            this.pitch = par1;
            this.onGround = par2;
            this.rotating = true;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            this.yaw = par0.readFloat();
            this.pitch = par0.readFloat();
            super.readPacketData(par0);
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            par0.writeFloat(this.yaw);
            par0.writeFloat(this.pitch);
            super.writePacketData(par0);
        }

        @Override
        public int getID() {
            return 11;
        }
    }

    public static class C06PacketPlayerPosLook extends C03PacketPlayer {
        public C06PacketPlayerPosLook() {
            this.moving = true;
            this.rotating = true;
        }

        public C06PacketPlayerPosLook(double par0, double par1, double par2, float par3, float par4, boolean par5) {
            this.x = par0;
            this.y = par2;
            this.z = (double)par4;
            this.yaw = par3;
            this.pitch = par4;
            this.onGround = par5;
            this.rotating = true;
            this.moving = true;
        }

        @Override
        public void readPacketData(PacketBuffer par0) throws IOException {
            this.x = par0.readDouble();
            this.y = par0.readDouble();
            this.z = par0.readDouble();
            this.yaw = par0.readFloat();
            this.pitch = par0.readFloat();
            super.readPacketData(par0);
        }

        @Override
        public void writePacketData(PacketBuffer par0) throws IOException {
            par0.writeDouble(this.x);
            par0.writeDouble(this.y);
            par0.writeDouble(this.z);
            par0.writeFloat(this.yaw);
            par0.writeFloat(this.pitch);
            super.writePacketData(par0);
        }

        @Override
        public int getID() {
            return 12;
        }
    }
}
