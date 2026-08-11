package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S36PacketSignEditorOpen implements Packet<INetHandlerPlayClient> {
    private BlockPos signPosition;

    public S36PacketSignEditorOpen() {
    }

    public S36PacketSignEditorOpen(BlockPos par0) {
        this.signPosition = par0;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSignEditorOpen(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.signPosition = par0.readBlockPos();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.signPosition);
    }

    public BlockPos getSignPosition() {
        return this.signPosition;
    }
}
