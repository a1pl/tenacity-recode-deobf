package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class S10PacketSpawnPainting implements Packet<INetHandlerPlayClient> {
    private int entityID;
    private BlockPos position;
    private EnumFacing facing;
    private String title;

    public S10PacketSpawnPainting() {
    }

    public S10PacketSpawnPainting(EntityPainting par0) {
        this.entityID = par0.getEntityId();
        this.position = par0.getHangingPosition();
        this.facing = par0.facingDirection;
        this.title = par0.art.title;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityID = par0.readVarIntFromBuffer();
        this.title = par0.readStringFromBuffer(EntityPainting.EnumArt.field_180001_A);
        this.position = par0.readBlockPos();
        this.facing = EnumFacing.getHorizontal(par0.readUnsignedByte());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityID);
        par0.writeString(this.title);
        par0.writeBlockPos(this.position);
        par0.writeByte(this.facing.getHorizontalIndex());
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnPainting(this);
    }

    public int getEntityID() {
        return this.entityID;
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public EnumFacing getFacing() {
        return this.facing;
    }

    public String getTitle() {
        return this.title;
    }
}
