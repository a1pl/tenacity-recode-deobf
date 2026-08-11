package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S03PacketTimeUpdate implements Packet<INetHandlerPlayClient> {
    private long totalWorldTime;
    private long worldTime;

    public S03PacketTimeUpdate() {
    }

    public S03PacketTimeUpdate(long par0, long par1, boolean par2) {
        this.totalWorldTime = par0;
        this.worldTime = (long)par2;
        if (!par2) {
            this.worldTime = -this.worldTime;
            if (this.worldTime == 0L) {
                this.worldTime = -1L;
            }
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.totalWorldTime = par0.readLong();
        this.worldTime = par0.readLong();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeLong(this.totalWorldTime);
        par0.writeLong(this.worldTime);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleTimeUpdate(this);
    }

    public long getTotalWorldTime() {
        return this.totalWorldTime;
    }

    public long getWorldTime() {
        return this.worldTime;
    }
}
