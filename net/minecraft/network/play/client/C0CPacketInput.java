package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0CPacketInput implements Packet<INetHandlerPlayServer> {
    private float strafeSpeed;
    private float forwardSpeed;
    private boolean jumping;
    private boolean sneaking;

    public C0CPacketInput() {
    }

    public C0CPacketInput(float par0, float par1, boolean par2, boolean par3) {
        this.strafeSpeed = par0;
        this.forwardSpeed = par1;
        this.jumping = par2;
        this.sneaking = par3;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.strafeSpeed = par0.readFloat();
        this.forwardSpeed = par0.readFloat();
        byte var2 = par0.readByte();
        this.jumping = (var2 & 1) > 0;
        this.sneaking = (var2 & 2) > 0;
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeFloat(this.strafeSpeed);
        par0.writeFloat(this.forwardSpeed);
        byte var2 = 0;
        if (this.jumping) {
            var2 = (byte)(var2 | 1);
        }

        if (this.sneaking) {
            var2 = (byte)(var2 | 2);
        }

        par0.writeByte(var2);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processInput(this);
    }

    public float getStrafeSpeed() {
        return this.strafeSpeed;
    }

    public float getForwardSpeed() {
        return this.forwardSpeed;
    }

    public boolean isJumping() {
        return this.jumping;
    }

    public boolean isSneaking() {
        return this.sneaking;
    }

    @Override
    public int getID() {
        return 2;
    }
}
