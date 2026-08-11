package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.potion.PotionEffect;

public class S1DPacketEntityEffect implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private byte effectId;
    private byte amplifier;
    private int duration;
    private byte hideParticles;

    public S1DPacketEntityEffect() {
    }

    public S1DPacketEntityEffect(int par0, PotionEffect par1) {
        this.entityId = par0;
        this.effectId = (byte)(par1.getPotionID() & 0xFF);
        this.amplifier = (byte)(par1.getAmplifier() & 0xFF);
        if (par1.getDuration() > 32767) {
            this.duration = 32767;
        } else {
            this.duration = par1.getDuration();
        }

        this.hideParticles = (byte)(par1.getIsShowParticles() ? 1 : 0);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.effectId = par0.readByte();
        this.amplifier = par0.readByte();
        this.duration = par0.readVarIntFromBuffer();
        this.hideParticles = par0.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeByte(this.effectId);
        par0.writeByte(this.amplifier);
        par0.writeVarIntToBuffer(this.duration);
        par0.writeByte(this.hideParticles);
    }

    public boolean func_149429_c() {
        return this.duration == 32767;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityEffect(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public byte getEffectId() {
        return this.effectId;
    }

    public byte getAmplifier() {
        return this.amplifier;
    }

    public int getDuration() {
        return this.duration;
    }

    public boolean func_179707_f() {
        return this.hideParticles != 0;
    }
}
