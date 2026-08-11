package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class C02PacketUseEntity implements Packet<INetHandlerPlayServer> {
    private int entityId;
    private C02PacketUseEntity.Action action;
    private Vec3 hitVec;

    public C02PacketUseEntity() {
    }

    public C02PacketUseEntity(Entity par0, C02PacketUseEntity.Action par1) {
        this.entityId = par0.getEntityId();
        this.action = par1;
    }

    public C02PacketUseEntity(Entity par0, Vec3 par1) {
        this(par0, C02PacketUseEntity.Action.INTERACT_AT);
        this.hitVec = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.action = par0.readEnumValue(C02PacketUseEntity.Action.class);
        if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
            this.hitVec = new Vec3(par0.readFloat(), par0.readFloat(), par0.readFloat());
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeEnumValue(this.action);
        if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
            par0.writeFloat((float)this.hitVec.xCoord);
            par0.writeFloat((float)this.hitVec.yCoord);
            par0.writeFloat((float)this.hitVec.zCoord);
        }
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processUseEntity(this);
    }

    public Entity getEntityFromWorld(World par0) {
        return par0.getEntityByID(this.entityId);
    }

    public C02PacketUseEntity.Action getAction() {
        return this.action;
    }

    public Vec3 getHitVec() {
        return this.hitVec;
    }

    @Override
    public int getID() {
        return 8;
    }

    public enum Action {
        INTERACT(0),
        ATTACK(1),
        INTERACT_AT(2);

        private final int id;

        Action(int par2) {
            this.id = par2;
        }

        public int getId() {
            return this.id;
        }
    }
}
