package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1FPacketSetExperience implements Packet<INetHandlerPlayClient> {
    private float field_149401_a;
    private int totalExperience;
    private int level;

    public S1FPacketSetExperience() {
    }

    public S1FPacketSetExperience(float par0, int par1, int par2) {
        this.field_149401_a = par0;
        this.totalExperience = par1;
        this.level = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.field_149401_a = par0.readFloat();
        this.level = par0.readVarIntFromBuffer();
        this.totalExperience = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeFloat(this.field_149401_a);
        par0.writeVarIntToBuffer(this.level);
        par0.writeVarIntToBuffer(this.totalExperience);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSetExperience(this);
    }

    public float func_149397_c() {
        return this.field_149401_a;
    }

    public int getTotalExperience() {
        return this.totalExperience;
    }

    public int getLevel() {
        return this.level;
    }
}
