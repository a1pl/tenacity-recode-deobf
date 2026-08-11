package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.CombatTracker;

public class S42PacketCombatEvent implements Packet<INetHandlerPlayClient> {
    public S42PacketCombatEvent.Event eventType;
    public int field_179774_b;
    public int field_179775_c;
    public int field_179772_d;
    public String deathMessage;

    public S42PacketCombatEvent() {
    }

    public S42PacketCombatEvent(CombatTracker par0, S42PacketCombatEvent.Event par1) {
        this.eventType = par1;
        EntityLivingBase var3 = par0.func_94550_c();
        switch (par1) {
            case END_COMBAT:
                this.field_179772_d = par0.func_180134_f();
                this.field_179775_c = var3 == null ? -1 : var3.getEntityId();
                break;
            case ENTITY_DIED:
                this.field_179774_b = par0.getFighter().getEntityId();
                this.field_179775_c = var3 == null ? -1 : var3.getEntityId();
                this.deathMessage = par0.getDeathMessage().getUnformattedText();
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.eventType = par0.readEnumValue(S42PacketCombatEvent.Event.class);
        if (this.eventType == S42PacketCombatEvent.Event.END_COMBAT) {
            this.field_179772_d = par0.readVarIntFromBuffer();
            this.field_179775_c = par0.readInt();
        } else if (this.eventType == S42PacketCombatEvent.Event.ENTITY_DIED) {
            this.field_179774_b = par0.readVarIntFromBuffer();
            this.field_179775_c = par0.readInt();
            this.deathMessage = par0.readStringFromBuffer(32767);
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.eventType);
        if (this.eventType == S42PacketCombatEvent.Event.END_COMBAT) {
            par0.writeVarIntToBuffer(this.field_179772_d);
            par0.writeInt(this.field_179775_c);
        } else if (this.eventType == S42PacketCombatEvent.Event.ENTITY_DIED) {
            par0.writeVarIntToBuffer(this.field_179774_b);
            par0.writeInt(this.field_179775_c);
            par0.writeString(this.deathMessage);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleCombatEvent(this);
    }

    public enum Event {
        ENTER_COMBAT,
        END_COMBAT,
        ENTITY_DIED;
    }
}
