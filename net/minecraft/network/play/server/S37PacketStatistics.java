package net.minecraft.network.play.server;

import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;

public class S37PacketStatistics implements Packet<INetHandlerPlayClient> {
    private Map<StatBase, Integer> field_148976_a;

    public S37PacketStatistics() {
    }

    public S37PacketStatistics(Map<StatBase, Integer> par0) {
        this.field_148976_a = par0;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleStatistics(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        int var2 = par0.readVarIntFromBuffer();
        this.field_148976_a = Maps.newHashMap();

        for (int var3 = 0; var3 < var2; var3++) {
            StatBase var4 = StatList.getOneShotStat(par0.readStringFromBuffer(32767));
            int var5 = par0.readVarIntFromBuffer();
            if (var4 != null) {
                this.field_148976_dev.tenacity.put(var4, var5);
            }
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.field_148976_dev.tenacity.size());

        for (Entry var3 : this.field_148976_dev.tenacity.entrySet()) {
            par0.writeString(((StatBase)var3.getKey()).statId);
            par0.writeVarIntToBuffer((Integer)var3.getValue());
        }
    }

    public Map<StatBase, Integer> func_148974_c() {
        return this.field_148976_a;
    }
}
