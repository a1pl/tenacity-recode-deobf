package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;

public class S3CPacketUpdateScore implements Packet<INetHandlerPlayClient> {
    private String name = "";
    private String objective = "";
    private int value;
    private S3CPacketUpdateScore.Action action;

    public S3CPacketUpdateScore() {
    }

    public S3CPacketUpdateScore(Score par0) {
        this.name = par0.getPlayerName();
        this.objective = par0.getObjective().getName();
        this.value = par0.getScorePoints();
        this.action = S3CPacketUpdateScore.Action.CHANGE;
    }

    public S3CPacketUpdateScore(String par0) {
        this.name = par0;
        this.objective = "";
        this.value = 0;
        this.action = S3CPacketUpdateScore.Action.REMOVE;
    }

    public S3CPacketUpdateScore(String par0, ScoreObjective par1) {
        this.name = par0;
        this.objective = par1.getName();
        this.value = 0;
        this.action = S3CPacketUpdateScore.Action.REMOVE;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.name = par0.readStringFromBuffer(40);
        this.action = par0.readEnumValue(S3CPacketUpdateScore.Action.class);
        this.objective = par0.readStringFromBuffer(16);
        if (this.action != S3CPacketUpdateScore.Action.REMOVE) {
            this.value = par0.readVarIntFromBuffer();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.name);
        par0.writeEnumValue(this.action);
        par0.writeString(this.objective);
        if (this.action != S3CPacketUpdateScore.Action.REMOVE) {
            par0.writeVarIntToBuffer(this.value);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleUpdateScore(this);
    }

    public String getPlayerName() {
        return this.name;
    }

    public String getObjectiveName() {
        return this.objective;
    }

    public int getScoreValue() {
        return this.value;
    }

    public S3CPacketUpdateScore.Action getScoreAction() {
        return this.action;
    }

    public enum Action {
        CHANGE,
        REMOVE;
    }
}
