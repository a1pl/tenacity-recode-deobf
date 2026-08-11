package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C19PacketResourcePackStatus implements Packet<INetHandlerPlayServer> {
    private String hash;
    private C19PacketResourcePackStatus.Action status;

    public C19PacketResourcePackStatus() {
    }

    public C19PacketResourcePackStatus(String par0, C19PacketResourcePackStatus.Action par1) {
        if (par0.length() > 40) {
            par0 = par0.substring(0, 40);
        }

        this.hash = par0;
        this.status = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.hash = par0.readStringFromBuffer(40);
        this.status = par0.readEnumValue(C19PacketResourcePackStatus.Action.class);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.hash);
        par0.writeEnumValue(this.status);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.handleResourcePackStatus(this);
    }

    @Override
    public int getID() {
        return 25;
    }

    public enum Action {
        SUCCESSFULLY_LOADED,
        DECLINED,
        FAILED_DOWNLOAD,
        ACCEPTED;
    }
}
