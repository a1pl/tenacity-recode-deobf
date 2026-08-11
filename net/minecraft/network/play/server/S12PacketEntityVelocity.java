package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S12PacketEntityVelocity implements Packet<INetHandlerPlayClient> {
    public int entityID;
    public int motionX;
    public int motionY;
    public int motionZ;

    public S12PacketEntityVelocity() {
    }

    public S12PacketEntityVelocity(Entity par0) {
        this(par0.getEntityId(), par0.motionX, par0.motionY, par0.motionZ);
    }

    public S12PacketEntityVelocity(int par0, double par1, double par2, double par3) {
        this.entityID = par0;
        double var8 = 3.9;
        if (par1 < -var8) {
            par1 = -var8;
        }

        if (par3 < -var8) {
            par3 = -var8;
        }

        if (par3 < -var8) {
            par3 = -var8;
        }

        if (par1 > var8) {
            par1 = var8;
        }

        if (par3 > var8) {
            par3 = var8;
        }

        if (par3 > var8) {
            par3 = var8;
        }

        this.motionX = (int)(par1 * 8000.0);
        this.motionY = (int)(par3 * 8000.0);
        this.motionZ = (int)(par3 * 8000.0);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityID = par0.readVarIntFromBuffer();
        this.motionX = par0.readShort();
        this.motionY = par0.readShort();
        this.motionZ = par0.readShort();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityID);
        par0.writeShort(this.motionX);
        par0.writeShort(this.motionY);
        par0.writeShort(this.motionZ);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityVelocity(this);
    }

    public int getEntityID() {
        return this.entityID;
    }

    public int getMotionX() {
        return this.motionX;
    }

    public int getMotionY() {
        return this.motionY;
    }

    public int getMotionZ() {
        return this.motionZ;
    }

    @Override
    public int getID() {
        return 33;
    }
}
