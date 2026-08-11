package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S20PacketEntityProperties implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private final List<S20PacketEntityProperties.Snapshot> field_149444_b = Lists.newArrayList();

    public S20PacketEntityProperties() {
    }

    public S20PacketEntityProperties(int par0, Collection<IAttributeInstance> par1) {
        this.entityId = par0;

        for (IAttributeInstance var4 : par1) {
            this.field_149444_b
                .add(
                    new S20PacketEntityProperties.Snapshot(
                        var4.getAttribute().getAttributeUnlocalizedName(), var4.getBaseValue(), var4.func_111122_c()
                    )
                );
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        int var2 = par0.readInt();

        for (int var3 = 0; var3 < var2; var3++) {
            String var4 = par0.readStringFromBuffer(64);
            double var5 = par0.readDouble();
            ArrayList var7 = Lists.newArrayList();
            int var8 = par0.readVarIntFromBuffer();

            for (int var9 = 0; var9 < var8; var9++) {
                UUID var10 = par0.readUuid();
                var7.add(
                    new AttributeModifier(
                        var10, "Unknown synced attribute modifier", par0.readDouble(), par0.readByte()
                    )
                );
            }

            this.field_149444_b.add(new S20PacketEntityProperties.Snapshot(var4, var5, var7));
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeInt(this.field_149444_b.size());

        for (S20PacketEntityProperties.Snapshot var3 : this.field_149444_b) {
            par0.writeString(var3.func_151409_a());
            par0.writeDouble(var3.func_151410_b());
            par0.writeVarIntToBuffer(var3.func_151408_c().size());

            for (AttributeModifier var5 : var3.func_151408_c()) {
                par0.writeUuid(var5.getID());
                par0.writeDouble(var5.getAmount());
                par0.writeByte(var5.getOperation());
            }
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityProperties(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public List<S20PacketEntityProperties.Snapshot> func_149441_d() {
        return this.field_149444_b;
    }

    public class Snapshot {
        private final String field_151412_b;
        private final double field_151413_c;
        private final Collection<AttributeModifier> field_151411_d;

        public Snapshot(String par1, double par2, Collection<AttributeModifier> par3) {
            this.field_151412_b = par1;
            this.field_151413_c = par2;
            this.field_151411_d = par3;
        }

        public String func_151409_a() {
            return this.field_151412_b;
        }

        public double func_151410_b() {
            return this.field_151413_c;
        }

        public Collection<AttributeModifier> func_151408_c() {
            return this.field_151411_d;
        }
    }
}
