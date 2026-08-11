package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S11PacketSpawnExperienceOrb implements Packet<INetHandlerPlayClient> {
    private int entityID;
    private int posX;
    private int posY;
    private int posZ;
    private int xpValue;

    public S11PacketSpawnExperienceOrb() {
    }

    public S11PacketSpawnExperienceOrb(EntityXPOrb par0) {
        this.entityID = par0.getEntityId();
        this.posX = MathHelper.floor_double(par0.posX * 32.0);
        this.posY = MathHelper.floor_double(par0.posY * 32.0);
        this.posZ = MathHelper.floor_double(par0.posZ * 32.0);
        this.xpValue = par0.getXpValue();
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityID = par0.readVarIntFromBuffer();
        this.posX = par0.readInt();
        this.posY = par0.readInt();
        this.posZ = par0.readInt();
        this.xpValue = par0.readShort();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityID);
        par0.writeInt(this.posX);
        par0.writeInt(this.posY);
        par0.writeInt(this.posZ);
        par0.writeShort(this.xpValue);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnExperienceOrb(this);
    }

    public int getEntityID() {
        return this.entityID;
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

    public int getXPValue() {
        return this.xpValue;
    }
}
