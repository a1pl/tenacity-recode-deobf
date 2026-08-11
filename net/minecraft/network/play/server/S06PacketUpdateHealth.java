package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S06PacketUpdateHealth implements Packet<INetHandlerPlayClient> {
    private float health;
    private int foodLevel;
    private float saturationLevel;

    public S06PacketUpdateHealth() {
    }

    public S06PacketUpdateHealth(float par0, int par1, float par2) {
        this.health = par0;
        this.foodLevel = par1;
        this.saturationLevel = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.health = par0.readFloat();
        this.foodLevel = par0.readVarIntFromBuffer();
        this.saturationLevel = par0.readFloat();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeFloat(this.health);
        par0.writeVarIntToBuffer(this.foodLevel);
        par0.writeFloat(this.saturationLevel);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleUpdateHealth(this);
    }

    public float getHealth() {
        return this.health;
    }

    public int getFoodLevel() {
        return this.foodLevel;
    }

    public float getSaturationLevel() {
        return this.saturationLevel;
    }
}
