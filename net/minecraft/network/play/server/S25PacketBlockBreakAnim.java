package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S25PacketBlockBreakAnim implements Packet<INetHandlerPlayClient> {
    private int breakerId;
    private BlockPos position;
    private int progress;

    public S25PacketBlockBreakAnim() {
    }

    public S25PacketBlockBreakAnim(int par0, BlockPos par1, int par2) {
        this.breakerId = par0;
        this.position = par1;
        this.progress = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.breakerId = par0.readVarIntFromBuffer();
        this.position = par0.readBlockPos();
        this.progress = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.breakerId);
        par0.writeBlockPos(this.position);
        par0.writeByte(this.progress);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleBlockBreakAnim(this);
    }

    public int getBreakerId() {
        return this.breakerId;
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public int getProgress() {
        return this.progress;
    }
}
