package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S2CPacketSpawnGlobalEntity implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private int x;
    private int y;
    private int z;
    private int type;

    public S2CPacketSpawnGlobalEntity() {
    }

    public S2CPacketSpawnGlobalEntity(Entity par0) {
        this.entityId = par0.getEntityId();
        this.x = MathHelper.floor_double(par0.posX * 32.0);
        this.y = MathHelper.floor_double(par0.posY * 32.0);
        this.z = MathHelper.floor_double(par0.posZ * 32.0);
        if (par0 instanceof EntityLightningBolt) {
            this.type = 1;
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.type = par0.readByte();
        this.x = par0.readInt();
        this.y = par0.readInt();
        this.z = par0.readInt();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.type);
        par0.writeInt(this.x);
        par0.writeInt(this.y);
        par0.writeInt(this.z);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnGlobalEntity(this);
    }

    public int func_149052_c() {
        return this.entityId;
    }

    public int func_149051_d() {
        return this.x;
    }

    public int func_149050_e() {
        return this.y;
    }

    public int func_149049_f() {
        return this.z;
    }

    public int func_149053_g() {
        return this.type;
    }
}
