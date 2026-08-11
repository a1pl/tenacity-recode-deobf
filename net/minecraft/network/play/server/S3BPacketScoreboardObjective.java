package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;

public class S3BPacketScoreboardObjective implements Packet<INetHandlerPlayClient> {
    private String objectiveName;
    private String objectiveValue;
    private IScoreObjectiveCriteria.EnumRenderType type;
    private int field_149342_c;

    public S3BPacketScoreboardObjective() {
    }

    public S3BPacketScoreboardObjective(ScoreObjective par0, int par1) {
        this.objectiveName = par0.getName();
        this.objectiveValue = par0.getDisplayName();
        this.type = par0.getCriteria().getRenderType();
        this.field_149342_c = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.objectiveName = par0.readStringFromBuffer(16);
        this.field_149342_c = par0.readByte();
        if (this.field_149342_c == 0 || this.field_149342_c == 2) {
            this.objectiveValue = par0.readStringFromBuffer(32);
            this.type = IScoreObjectiveCriteria.EnumRenderType.func_178795_a(par0.readStringFromBuffer(16));
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.objectiveName);
        par0.writeByte(this.field_149342_c);
        if (this.field_149342_c == 0 || this.field_149342_c == 2) {
            par0.writeString(this.objectiveValue);
            par0.writeString(this.type.func_178796_a());
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        try {
            par0.handleScoreboardObjective(this);
        } catch (Exception var3) {
        }
    }

    public String func_149339_c() {
        return this.objectiveName;
    }

    public String func_149337_d() {
        return this.objectiveValue;
    }

    public int func_149338_e() {
        return this.field_149342_c;
    }

    public IScoreObjectiveCriteria.EnumRenderType func_179817_d() {
        return this.type;
    }
}
