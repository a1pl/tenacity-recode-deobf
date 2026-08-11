package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class C07PacketPlayerDigging implements Packet<INetHandlerPlayServer> {
    private BlockPos position;
    private EnumFacing facing;
    private C07PacketPlayerDigging.Action status;

    public C07PacketPlayerDigging() {
    }

    public C07PacketPlayerDigging(C07PacketPlayerDigging.Action par0, BlockPos par1, EnumFacing par2) {
        this.status = par0;
        this.position = par1;
        this.facing = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.status = par0.readEnumValue(C07PacketPlayerDigging.Action.class);
        this.position = par0.readBlockPos();
        this.facing = EnumFacing.getFront(par0.readUnsignedByte());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.status);
        par0.writeBlockPos(this.position);
        par0.writeByte(this.facing.getIndex());
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processPlayerDigging(this);
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public EnumFacing getFacing() {
        return this.facing;
    }

    public C07PacketPlayerDigging.Action getStatus() {
        return this.status;
    }

    @Override
    public int getID() {
        return 13;
    }

    public enum Action {
        START_DESTROY_BLOCK(0),
        ABORT_DESTROY_BLOCK(1),
        STOP_DESTROY_BLOCK(2),
        DROP_ALL_ITEMS(3),
        DROP_ITEM(4),
        RELEASE_USE_ITEM(5);

        private final int id;

        Action(int par2) {
            this.id = par2;
        }

        public int getId() {
            return this.id;
        }
    }
}
