package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.EnumParticleTypes;

public class S2APacketParticles implements Packet<INetHandlerPlayClient> {
    private EnumParticleTypes particleType;
    private float xCoord;
    private float yCoord;
    private float zCoord;
    private float xOffset;
    private float yOffset;
    private float zOffset;
    private float particleSpeed;
    private int particleCount;
    private boolean longDistance;
    private int[] particleArguments;

    public S2APacketParticles() {
    }

    public S2APacketParticles(
        EnumParticleTypes par0,
        boolean par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8,
        int par9,
        int... par10
    ) {
        this.particleType = par0;
        this.longDistance = par1;
        this.xCoord = par2;
        this.yCoord = par3;
        this.zCoord = par4;
        this.xOffset = par5;
        this.yOffset = par6;
        this.zOffset = par7;
        this.particleSpeed = par8;
        this.particleCount = par9;
        this.particleArguments = par10;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.particleType = EnumParticleTypes.getParticleFromId(par0.readInt());
        if (this.particleType == null) {
            this.particleType = EnumParticleTypes.BARRIER;
        }

        this.longDistance = par0.readBoolean();
        this.xCoord = par0.readFloat();
        this.yCoord = par0.readFloat();
        this.zCoord = par0.readFloat();
        this.xOffset = par0.readFloat();
        this.yOffset = par0.readFloat();
        this.zOffset = par0.readFloat();
        this.particleSpeed = par0.readFloat();
        this.particleCount = par0.readInt();
        int var2 = this.particleType.getArgumentCount();
        this.particleArguments = new int[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            this.particleArguments[var3] = par0.readVarIntFromBuffer();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.particleType.getParticleID());
        par0.writeBoolean(this.longDistance);
        par0.writeFloat(this.xCoord);
        par0.writeFloat(this.yCoord);
        par0.writeFloat(this.zCoord);
        par0.writeFloat(this.xOffset);
        par0.writeFloat(this.yOffset);
        par0.writeFloat(this.zOffset);
        par0.writeFloat(this.particleSpeed);
        par0.writeInt(this.particleCount);
        int var2 = this.particleType.getArgumentCount();

        for (int var3 = 0; var3 < var2; var3++) {
            par0.writeVarIntToBuffer(this.particleArguments[var3]);
        }
    }

    public EnumParticleTypes getParticleType() {
        return this.particleType;
    }

    public boolean isLongDistance() {
        return this.longDistance;
    }

    public double getXCoordinate() {
        return this.xCoord;
    }

    public double getYCoordinate() {
        return this.yCoord;
    }

    public double getZCoordinate() {
        return this.zCoord;
    }

    public float getXOffset() {
        return this.xOffset;
    }

    public float getYOffset() {
        return this.yOffset;
    }

    public float getZOffset() {
        return this.zOffset;
    }

    public float getParticleSpeed() {
        return this.particleSpeed;
    }

    public int getParticleCount() {
        return this.particleCount;
    }

    public int[] getParticleArgs() {
        return this.particleArguments;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleParticles(this);
    }
}
