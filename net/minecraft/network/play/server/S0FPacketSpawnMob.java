package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S0FPacketSpawnMob implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private int type;
    private int x;
    private int y;
    private int z;
    private int velocityX;
    private int velocityY;
    private int velocityZ;
    private byte yaw;
    private byte pitch;
    private byte headPitch;
    private DataWatcher field_149043_l;
    private List<DataWatcher.WatchableObject> watcher;

    public S0FPacketSpawnMob() {
    }

    public S0FPacketSpawnMob(EntityLivingBase par0) {
        this.entityId = par0.getEntityId();
        this.type = (byte)EntityList.getEntityID(par0);
        this.x = MathHelper.floor_double(par0.posX * 32.0);
        this.y = MathHelper.floor_double(par0.posY * 32.0);
        this.z = MathHelper.floor_double(par0.posZ * 32.0);
        this.yaw = (byte)(par0.rotationYaw * 256.0F / 360.0F);
        this.pitch = (byte)(par0.rotationPitch * 256.0F / 360.0F);
        this.headPitch = (byte)(par0.rotationYawHead * 256.0F / 360.0F);
        double var2 = 3.9;
        double var4 = par0.motionX;
        double var6 = par0.motionY;
        double var8 = par0.motionZ;
        if (var4 < -var2) {
            var4 = -var2;
        }

        if (var6 < -var2) {
            var6 = -var2;
        }

        if (var8 < -var2) {
            var8 = -var2;
        }

        if (var4 > var2) {
            var4 = var2;
        }

        if (var6 > var2) {
            var6 = var2;
        }

        if (var8 > var2) {
            var8 = var2;
        }

        this.velocityX = (int)(var4 * 8000.0);
        this.velocityY = (int)(var6 * 8000.0);
        this.velocityZ = (int)(var8 * 8000.0);
        this.field_149043_l = par0.getDataWatcher();
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.type = par0.readByte() & 255;
        this.x = par0.readInt();
        this.y = par0.readInt();
        this.z = par0.readInt();
        this.yaw = par0.readByte();
        this.pitch = par0.readByte();
        this.headPitch = par0.readByte();
        this.velocityX = par0.readShort();
        this.velocityY = par0.readShort();
        this.velocityZ = par0.readShort();
        this.watcher = DataWatcher.readWatchedListFromPacketBuffer(par0);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.type & 0xFF);
        par0.writeInt(this.x);
        par0.writeInt(this.y);
        par0.writeInt(this.z);
        par0.writeByte(this.yaw);
        par0.writeByte(this.pitch);
        par0.writeByte(this.headPitch);
        par0.writeShort(this.velocityX);
        par0.writeShort(this.velocityY);
        par0.writeShort(this.velocityZ);
        this.field_149043_l.writeTo(par0);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnMob(this);
    }

    public List<DataWatcher.WatchableObject> func_149027_c() {
        if (this.watcher == null) {
            this.watcher = this.field_149043_l.getAllWatched();
        }

        return this.watcher;
    }

    public int getEntityID() {
        return this.entityId;
    }

    public int getEntityType() {
        return this.type;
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

    public int getVelocityX() {
        return this.velocityX;
    }

    public int getVelocityY() {
        return this.velocityY;
    }

    public int getVelocityZ() {
        return this.velocityZ;
    }

    public byte getYaw() {
        return this.yaw;
    }

    public byte getPitch() {
        return this.pitch;
    }

    public byte getHeadPitch() {
        return this.headPitch;
    }
}
