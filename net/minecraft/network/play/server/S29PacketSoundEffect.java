package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.Validate;

public class S29PacketSoundEffect implements Packet<INetHandlerPlayClient> {
    private String soundName;
    private int posX;
    private int posY = Integer.MAX_VALUE;
    private int posZ;
    private float soundVolume;
    private int soundPitch;

    public S29PacketSoundEffect() {
    }

    public S29PacketSoundEffect(String par0, double par1, double par2, double par3, float par4, float par5) {
        Validate.notNull(par0, "name", new Object[0]);
        this.soundName = par0;
        this.posX = (int)(par1 * 8.0);
        this.posY = (int)(par3 * 8.0);
        this.posZ = (int)(par5 * 8.0);
        this.soundVolume = par4;
        this.soundPitch = (int)(par5 * 63.0F);
        par5 = MathHelper.clamp_float(par5, 0.0F, 255.0F);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.soundName = par0.readStringFromBuffer(256);
        this.posX = par0.readInt();
        this.posY = par0.readInt();
        this.posZ = par0.readInt();
        this.soundVolume = par0.readFloat();
        this.soundPitch = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.soundName);
        par0.writeInt(this.posX);
        par0.writeInt(this.posY);
        par0.writeInt(this.posZ);
        par0.writeFloat(this.soundVolume);
        par0.writeByte(this.soundPitch);
    }

    public String getSoundName() {
        return this.soundName;
    }

    public double getX() {
        return this.posX / 8.0F;
    }

    public double getY() {
        return this.posY / 8.0F;
    }

    public double getZ() {
        return this.posZ / 8.0F;
    }

    public float getVolume() {
        return this.soundVolume;
    }

    public float getPitch() {
        return this.soundPitch / 63.0F;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSoundEffect(this);
    }
}
