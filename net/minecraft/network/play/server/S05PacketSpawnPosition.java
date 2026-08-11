package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S05PacketSpawnPosition implements Packet<INetHandlerPlayClient> {
    private BlockPos spawnBlockPos;

    public S05PacketSpawnPosition() {
    }

    public S05PacketSpawnPosition(BlockPos par0) {
        this.spawnBlockPos = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.spawnBlockPos = par0.readBlockPos();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.spawnBlockPos);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnPosition(this);
    }

    public BlockPos getSpawnPos() {
        return this.spawnBlockPos;
    }
}
