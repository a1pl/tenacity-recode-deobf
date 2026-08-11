package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.ScoreObjective;

public class S3DPacketDisplayScoreboard implements Packet<INetHandlerPlayClient> {
    private int position;
    private String scoreName;

    public S3DPacketDisplayScoreboard() {
    }

    public S3DPacketDisplayScoreboard(int par0, ScoreObjective par1) {
        this.position = par0;
        if (par1 == null) {
            this.scoreName = "";
        } else {
            this.scoreName = par1.getName();
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.position = par0.readByte();
        this.scoreName = par0.readStringFromBuffer(16);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.position);
        par0.writeString(this.scoreName);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleDisplayScoreboard(this);
    }

    public int func_149371_c() {
        return this.position;
    }

    public String func_149370_d() {
        return this.scoreName;
    }
}
