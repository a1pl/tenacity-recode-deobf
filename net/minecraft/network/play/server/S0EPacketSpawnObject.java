package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S0EPacketSpawnObject implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private int x;
    private int y;
    private int z;
    private int speedX;
    private int speedY;
    private int speedZ;
    private int pitch;
    private int yaw;
    private int type;
    private int field_149020_k;

    public S0EPacketSpawnObject() {
    }

    public S0EPacketSpawnObject(Entity par0, int par1) {
        this(par0, par1, 0);
    }

    public S0EPacketSpawnObject(Entity par0, int par1, int par2) {
        this.entityId = par0.getEntityId();
        this.x = MathHelper.floor_double(par0.posX * 32.0);
        this.y = MathHelper.floor_double(par0.posY * 32.0);
        this.z = MathHelper.floor_double(par0.posZ * 32.0);
        this.pitch = MathHelper.floor_float(par0.rotationPitch * 256.0F / 360.0F);
        this.yaw = MathHelper.floor_float(par0.rotationYaw * 256.0F / 360.0F);
        this.type = par1;
        this.field_149020_k = par2;
        if (par2 > 0) {
            double var4 = par0.motionX;
            double var6 = par0.motionY;
            double var8 = par0.motionZ;
            double var10 = 3.9;
            if (var4 < -var10) {
                var4 = -var10;
            }

            if (var6 < -var10) {
                var6 = -var10;
            }

            if (var8 < -var10) {
                var8 = -var10;
            }

            if (var4 > var10) {
                var4 = var10;
            }

            if (var6 > var10) {
                var6 = var10;
            }

            if (var8 > var10) {
                var8 = var10;
            }

            this.speedX = (int)(var4 * 8000.0);
            this.speedY = (int)(var6 * 8000.0);
            this.speedZ = (int)(var8 * 8000.0);
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.type = par0.readByte();
        this.x = par0.readInt();
        this.y = par0.readInt();
        this.z = par0.readInt();
        this.pitch = par0.readByte();
        this.yaw = par0.readByte();
        this.field_149020_k = par0.readInt();
        if (this.field_149020_k > 0) {
            this.speedX = par0.readShort();
            this.speedY = par0.readShort();
            this.speedZ = par0.readShort();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.type);
        par0.writeInt(this.x);
        par0.writeInt(this.y);
        par0.writeInt(this.z);
        par0.writeByte(this.pitch);
        par0.writeByte(this.yaw);
        par0.writeInt(this.field_149020_k);
        if (this.field_149020_k > 0) {
            par0.writeShort(this.speedX);
            par0.writeShort(this.speedY);
            par0.writeShort(this.speedZ);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnObject(this);
    }

    public int getEntityID() {
        return this.entityId;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getZ() {
        return this.z;
    }

    public int getSpeedX() {
        return this.speedX;
    }

    public int getSpeedY() {
        return this.speedY;
    }

    public int getSpeedZ() {
        return this.speedZ;
    }

    public int getPitch() {
        return this.pitch;
    }

    public int getYaw() {
        return this.yaw;
    }

    public int getType() {
        return this.type;
    }

    public int func_149009_m() {
        return this.field_149020_k;
    }

    public void setX(int par0) {
        this.x = par0;
    }

    public void setY(int par0) {
        this.y = par0;
    }

    public void setZ(int par0) {
        this.z = par0;
    }

    public void setSpeedX(int par0) {
        this.speedX = par0;
    }

    public void setSpeedY(int par0) {
        this.speedY = par0;
    }

    public void setSpeedZ(int par0) {
        this.speedZ = par0;
    }

    public void func_149002_g(int par0) {
        this.field_149020_k = par0;
    }
}
