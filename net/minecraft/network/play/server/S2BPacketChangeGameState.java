package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S2BPacketChangeGameState implements Packet<INetHandlerPlayClient> {
    public static final String[] MESSAGE_NAMES = new String[]{"tile.bed.notValid"};
    private int state;
    private float field_149141_c;

    public S2BPacketChangeGameState() {
    }

    public S2BPacketChangeGameState(int par0, float par1) {
        this.state = par0;
        this.field_149141_c = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.state = par0.readUnsignedByte();
        this.field_149141_c = par0.readFloat();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.state);
        par0.writeFloat(this.field_149141_c);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleChangeGameState(this);
    }

    public int getGameState() {
        return this.state;
    }

    public float func_149137_d() {
        return this.field_149141_c;
    }
}
