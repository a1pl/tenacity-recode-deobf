package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0BPacketEntityAction implements Packet<INetHandlerPlayServer> {
    private int entityID;
    private C0BPacketEntityAction.Action action;
    private int auxData;

    public C0BPacketEntityAction() {
    }

    public C0BPacketEntityAction(Entity par0, C0BPacketEntityAction.Action par1) {
        this(par0, par1, 0);
    }

    public C0BPacketEntityAction(Entity par0, C0BPacketEntityAction.Action par1, int par2) {
        this.entityID = par0.getEntityId();
        this.action = par1;
        this.auxData = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityID = par0.readVarIntFromBuffer();
        this.action = par0.readEnumValue(C0BPacketEntityAction.Action.class);
        this.auxData = par0.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityID);
        par0.writeEnumValue(this.action);
        par0.writeVarIntToBuffer(this.auxData);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processEntityAction(this);
    }

    public C0BPacketEntityAction.Action getAction() {
        return this.action;
    }

    public int getAuxData() {
        return this.auxData;
    }

    @Override
    public int getID() {
        return 1;
    }

    public enum Action {
        START_SNEAKING(0),
        STOP_SNEAKING(1),
        STOP_SLEEPING(2),
        START_SPRINTING(3),
        STOP_SPRINTING(4),
        RIDING_JUMP(5),
        OPEN_INVENTORY(6);

        private final int id;

        Action(int par2) {
            this.id = par2;
        }

        public int getId() {
            return this.id;
        }
    }
}
